package fiskfille.tf.client.displayable;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public abstract class Displayable {
	protected final Minecraft mc = Minecraft.getMinecraft();

	public abstract void render(final ItemStack itemstack);

	protected void bindTexture(final ResourceLocation resourcelocation) {
		mc.getTextureManager().bindTexture(resourcelocation);
	}
}
