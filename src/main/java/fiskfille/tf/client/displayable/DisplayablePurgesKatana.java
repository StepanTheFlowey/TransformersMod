package fiskfille.tf.client.displayable;

import fiskfille.tf.TransformersMod;
import fiskfille.tf.client.model.item.ModelPurgesKatana;
import fiskfille.tf.common.tick.ClientTickHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class DisplayablePurgesKatana extends Displayable {
	private final ModelPurgesKatana model = new ModelPurgesKatana();

	@Override
	public void render(final ItemStack itemstack) {
		bindTexture(new ResourceLocation(TransformersMod.modid, "textures/models/purge/purge.png"));

		final float ticks = mc.thePlayer.ticksExisted + ClientTickHandler.renderTick;
		GL11.glRotatef(ticks * 0.75F, 0F, 1F, 0F);

		final float rotation = MathHelper.sin(ticks / 15F) * 0.1F;
		GL11.glTranslatef(0F, 0.7F + rotation, -0.55F);
		GL11.glRotatef(-90F, 1F, 0F, 0F);

		model.render();
	}
}
