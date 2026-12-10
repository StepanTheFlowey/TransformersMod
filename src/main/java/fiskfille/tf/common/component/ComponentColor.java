package fiskfille.tf.common.component;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import fiskfille.tf.client.gui.GuiHandlerTF.TFGui;
import fiskfille.tf.common.tileentity.TileEntityDisplayStation;
import fiskfille.tf.common.transformer.base.Transformer;
import fiskfille.tf.helper.TFHelper;

public class ComponentColor extends Component {
	@Override
	public boolean canLoad(final TileEntityDisplayStation tile, final int slot) {
		final ItemStack head = tile.getStackInSlot(0);
		final ItemStack chest = tile.getStackInSlot(1);
		final ItemStack legs = tile.getStackInSlot(2);
		final ItemStack feet = tile.getStackInSlot(3);
		final Transformer helmetTransformer = TFHelper.getTransformerFromArmor(head);
		final Transformer chestTransformer = TFHelper.getTransformerFromArmor(chest);
		final Transformer legsTransformer = TFHelper.getTransformerFromArmor(legs);
		final Transformer feetTransformer = TFHelper.getTransformerFromArmor(feet);

		return helmetTransformer != null && helmetTransformer == chestTransformer && chestTransformer == legsTransformer && legsTransformer == feetTransformer && super.canLoad(tile, slot);
	}

	@Override
	public void load(final TileEntityDisplayStation tile, final int slot, final EntityPlayer player) {
		TFGui.DISPLAY_STATION_COLOR.open(player, tile);
	}
}
