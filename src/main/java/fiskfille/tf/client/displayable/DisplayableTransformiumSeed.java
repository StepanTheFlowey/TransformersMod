package fiskfille.tf.client.displayable;

import fiskfille.tf.common.tick.ClientTickHandler;
import fiskfille.tf.common.tileentity.TileEntityTransformiumSeed;
import fiskfille.tf.helper.TFRenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import org.lwjgl.opengl.GL11;

public class DisplayableTransformiumSeed extends Displayable {
	@Override
	public void render(final ItemStack itemstack) {
		TFRenderHelper.renderTag(StatCollector.translateToLocalFormatted("tile.display_pedestal.amount", itemstack.stackSize), 0F, 0.05F, 0F);

		GL11.glPushMatrix();

		final float ticks = mc.thePlayer.ticksExisted + ClientTickHandler.renderTick;
		GL11.glRotatef(ticks * 0.75F, 0F, 1F, 0F);

		final float rotation = MathHelper.sin(ticks / 15.0F) * 0.07F;
		GL11.glTranslatef(0F, 0.6F + rotation, 0F);
		GL11.glRotatef(180F, 1F, 0F, 0F);

		final float scale = 0.5F;
		GL11.glScalef(scale, scale, scale);

		TileEntityRendererDispatcher.instance.renderTileEntityAt(new TileEntityTransformiumSeed(), -0.5F, -0.5F, -0.5F, 0.0F);
		GL11.glPopMatrix();
	}
}
