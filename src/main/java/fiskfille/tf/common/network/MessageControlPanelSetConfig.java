package fiskfille.tf.common.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import fiskfille.tf.common.item.ItemCSD.DimensionalCoords;
import fiskfille.tf.common.tileentity.TileEntityControlPanel;
import io.netty.buffer.ByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class MessageControlPanelSetConfig implements IMessage {
	private DimensionalCoords coordinates;
	private DimensionalCoords configuration;

	public MessageControlPanelSetConfig() {

	}

	public MessageControlPanelSetConfig(final DimensionalCoords coords, final DimensionalCoords dest) {
		this.coordinates = coords;
		this.configuration = dest;
	}

	@Override
	public void fromBytes(final ByteBuf buf) {
		coordinates = new DimensionalCoords().fromBytes(buf);
		configuration = new DimensionalCoords().fromBytes(buf);
	}

	@Override
	public void toBytes(final ByteBuf buf) {
		coordinates.toBytes(buf);
		configuration.toBytes(buf);
	}

	public static class Handler implements IMessageHandler<MessageControlPanelSetConfig, IMessage> {
		@Override
		public IMessage onMessage(final MessageControlPanelSetConfig message, final MessageContext ctx) {
			if(ctx.side.isServer()) {
				final DimensionalCoords coords = message.coordinates;
				final World world = MinecraftServer.getServer().worldServerForDimension(coords.dimension);

				if(world != null) {
					final TileEntityControlPanel tile = (TileEntityControlPanel) world.getTileEntity(coords.posX, coords.posY, coords.posZ);

					if(tile != null) {
						tile.setSwitchesTo(message.configuration);
						tile.markBlockForUpdate();
					}
				}
			}

			return null;
		}
	}
}
