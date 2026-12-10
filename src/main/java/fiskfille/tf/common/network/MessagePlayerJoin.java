package fiskfille.tf.common.network;

import io.netty.buffer.ByteBuf;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import fiskfille.tf.TransformersAPI;
import fiskfille.tf.TransformersMod;
import fiskfille.tf.common.data.TFData;
import fiskfille.tf.common.transformer.base.Transformer;
import fiskfille.tf.config.TFConfig;
import fiskfille.tf.helper.TFDimensionHelper;

public class MessagePlayerJoin extends MessageSyncBase {
	private Map<Transformer, Boolean> canTransform;
	private Map<Integer, String> dimensionNames = Maps.newHashMap();
	private Integer[] dimensionIDs;

	public MessagePlayerJoin() {
	}

	public MessagePlayerJoin(final EntityPlayer player) {
		super(player);
		canTransform = TFConfig.canTransform;

		if(canTransform.isEmpty() || !canTransform.keySet().containsAll(TransformersAPI.getTransformers())) {
			for(final Transformer transformer : TransformersAPI.getTransformers()) {
				if(!canTransform.containsKey(transformer)) {
					canTransform.put(transformer, true);
				}
			}
		}

		final Integer[] ids = DimensionManager.getIDs();
		dimensionNames = TFDimensionHelper.dimensionNames;

		for(int i = 0; i < ids.length; ++i) {
			final int id = ids[i];
			final WorldServer world = MinecraftServer.getServer().worldServerForDimension(id);

			if(world != null && world.provider != null) {
				dimensionNames.put(id, world.provider.getDimensionName());
			}
		}

		final List<Integer> list = Lists.newArrayList();

		for(int i = 0; i < ids.length; ++i) {
			final int id = ids[i];

			if(DimensionManager.shouldLoadSpawn(id)) {
				list.add(id);
			}
		}

		Collections.sort(list, new Comparator<Integer>() {
			@Override
			public int compare(final Integer arg0, final Integer arg1) {
				return Double.valueOf(arg0).compareTo(Double.valueOf(arg1));
			}
		});

		TFDimensionHelper.dimensionIDs = dimensionIDs = list.toArray(new Integer[list.size()]);
	}

	@Override
	public void fromBytes(final ByteBuf buf) {
		super.fromBytes(buf);
		canTransform = Maps.newHashMap();

		for(final Transformer transformer : TransformersAPI.getTransformers()) {
			canTransform.put(transformer, buf.readBoolean());
		}

		final int length = buf.readInt();

		for(int i = 0; i < length; ++i) {
			dimensionNames.put(buf.readInt(), ByteBufUtils.readUTF8String(buf));
		}

		dimensionIDs = new Integer[buf.readInt()];

		for(int i = 0; i < dimensionIDs.length; ++i) {
			dimensionIDs[i] = buf.readInt();
		}
	}

	@Override
	public void toBytes(final ByteBuf buf) {
		super.toBytes(buf);

		for(final Map.Entry<Transformer, Boolean> transformable : canTransform.entrySet()) {
			buf.writeBoolean(transformable.getValue());
		}

		buf.writeInt(dimensionNames.size());

		for(final Map.Entry<Integer, String> e : dimensionNames.entrySet()) {
			buf.writeInt(e.getKey());
			ByteBufUtils.writeUTF8String(buf, e.getValue());
		}

		buf.writeInt(dimensionIDs.length);

		for(int i = 0; i < dimensionIDs.length; ++i) {
			buf.writeInt(dimensionIDs[i]);
		}
	}

	public static class Handler implements IMessageHandler<MessagePlayerJoin, IMessage> {
		@Override
		public IMessage onMessage(final MessagePlayerJoin message, final MessageContext ctx) {
			if(ctx.side.isClient()) {
				final EntityPlayer player = TransformersMod.proxy.getPlayer();

				for(final Map.Entry<TFData, Object> e : message.playerData.entrySet()) {
					e.getKey().setWithoutNotify(player, e.getValue());
				}

				if(message.canTransform != null) {
					TFConfig.canTransform = message.canTransform;
				}

				TFDimensionHelper.dimensionNames = message.dimensionNames;
				TFDimensionHelper.dimensionIDs = message.dimensionIDs;
			}

			return null;
		}
	}
}
