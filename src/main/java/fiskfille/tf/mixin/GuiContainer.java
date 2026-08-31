package fiskfille.tf.mixin;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.inventory.Slot;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.gui.inventory.GuiContainer.class)
public final class GuiContainer {
	@Inject(
		method = "func_146977_a",
		at = @At("RETURN")
	)
	void methodInjection(Slot slotIn, CallbackInfo ci) {
		OpenGlHelper.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
	}
}
