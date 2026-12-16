package fiskfille.tf.client.displayable;

import fiskfille.tf.TransformersMod;
import fiskfille.tf.client.model.item.ModelSkystrikesCrossbow;
import fiskfille.tf.common.tick.ClientTickHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class DisplayableSkystrikesCrossbow extends Displayable {
	private final ModelSkystrikesCrossbow model = new ModelSkystrikesCrossbow();
	private final ResourceLocation texture = new ResourceLocation(TransformersMod.modid, "textures/models/weapons/skystrikes_crossbow.png");

	@Override
	public void render(final ItemStack itemstack) {
		bindTexture(texture);

		final float scale = 0.5F;
		GL11.glScalef(scale, scale, scale);

		final float ticks = mc.thePlayer.ticksExisted + ClientTickHandler.renderTick;
		GL11.glRotatef(ticks * 0.75F, 0F, 1F, 0F);

		final float rotation = MathHelper.sin(ticks / 15F) * 0.1F;
		GL11.glTranslatef(0F, 1.4F + rotation, -0.0625F);
		GL11.glRotatef(-90F, 1F, 0F, 0F);

		model.render();
	}
}
