package fiskfille.tf.client.displayable;

import fiskfille.tf.TransformersMod;
import fiskfille.tf.client.model.item.ModelFlamethrower;
import fiskfille.tf.common.tick.ClientTickHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class DisplayableFlamethrower extends Displayable {
	private final ModelFlamethrower model = new ModelFlamethrower();
	private final ResourceLocation texture = new ResourceLocation(TransformersMod.modid, "textures/models/weapons/flame_thrower.png");

	@Override
	public void render(final ItemStack itemstack) {
		bindTexture(texture);

		final float scale = 0.7F;
		GL11.glScalef(scale, scale, scale);

		final float ticks = mc.thePlayer.ticksExisted + ClientTickHandler.renderTick;
		GL11.glRotatef(ticks * 0.75F, 0F, 1F, 0F);

		final float rotation = MathHelper.sin(ticks / 15F) * 0.05F;
		GL11.glTranslatef(-0.2F, 0.95F + rotation, 0F);

		model.render();
	}
}
