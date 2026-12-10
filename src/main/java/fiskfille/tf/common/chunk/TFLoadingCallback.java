package fiskfille.tf.common.chunk;

import java.util.List;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.common.ForgeChunkManager.Ticket;

import com.google.common.collect.Lists;

import fiskfille.tf.common.tileentity.IChunkLoaderTile;

public class TFLoadingCallback implements ForgeChunkManager.OrderedLoadingCallback {
	@Override
	public void ticketsLoaded(final List<Ticket> tickets, final World world) {
		for(final Ticket ticket : tickets) {
			final List<SubTicket> subTickets = SubTicket.getChildren(ticket);

			for(final SubTicket subTicket : subTickets) {
				final TileEntity tile = world.getTileEntity(subTicket.xCoord, subTicket.yCoord, subTicket.zCoord);

				if(tile instanceof IChunkLoaderTile) {
					((IChunkLoaderTile) tile).forceChunks(subTicket);
				}
			}
		}
	}

	@Override
	public List<Ticket> ticketsLoaded(final List<Ticket> tickets, final World world, final int maxTicketCount) {
		final List<Ticket> validTickets = Lists.newArrayList();

		for(final Ticket ticket : tickets) {
			final List<SubTicket> subTickets = SubTicket.getChildren(ticket);

			for(int i = 0; i < subTickets.size(); ++i) {
				final SubTicket subTicket = subTickets.get(i);

				if(world.getTileEntity(subTicket.xCoord, subTicket.yCoord, subTicket.zCoord) instanceof IChunkLoaderTile) {
					validTickets.add(ticket);
					break;
				}
				else {
					subTicket.remove();
				}
			}
		}

		return validTickets;
	}
}
