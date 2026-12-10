package fiskfille.tf.common.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import fiskfille.tf.TransformersMod;
import fiskfille.tf.common.network.base.TFNetworkManager;
import fiskfille.tf.common.transformer.cloudtrap.CloudtrapJetpackManager;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class MessageCloudtrapJetpack implements IMessage {
	private int id;
	private boolean jetpacking;

	public MessageCloudtrapJetpack() {

	}

	public MessageCloudtrapJetpack(final EntityPlayer player, final boolean j) {
		id = player.getEntityId();
		jetpacking = j;
	}

	@Override
	public void fromBytes(final ByteBuf buf) {
		id = buf.readInt();
		jetpacking = buf.readBoolean();
	}

	@Override
	public void toBytes(final ByteBuf buf) {
		buf.writeInt(id);
		buf.writeBoolean(jetpacking);
	}

	public static class Handler implements IMessageHandler<MessageCloudtrapJetpack, IMessage> {
		@Override
		public IMessage onMessage(final MessageCloudtrapJetpack message, final MessageContext ctx) {
			if(ctx.side.isClient()) {
				final EntityPlayer player = TransformersMod.proxy.getPlayer();
				EntityPlayer from = null;
				final Entity entity = player.worldObj.getEntityByID(message.id);

				if(entity instanceof EntityPlayer) {
					from = (EntityPlayer) entity;
				}

				if(from != null && from != player) {
					CloudtrapJetpackManager.cloudtrapJetpacking.put(from, message.jetpacking);
				}
			}
			else {
				final EntityPlayer player = ctx.getServerHandler().playerEntity;

				TFNetworkManager.networkWrapper.sendToDimension(new MessageCloudtrapJetpack(player, message.jetpacking), player.dimension);
			}

			return null;
		}
	}
}
