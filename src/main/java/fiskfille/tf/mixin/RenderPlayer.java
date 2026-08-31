package fiskfille.tf.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.renderer.entity.RenderPlayer.class)
public final class RenderPlayer {
	@Redirect(
		method = "renderLivingAt(Lnet/minecraft/entity/EntityLivingBase;DDD)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/entity/RenderPlayer;renderLivingAt(Lnet/minecraft/client/entity/AbstractClientPlayer;DDD)V"
		)
	)
	void injection(net.minecraft.client.renderer.entity.RenderPlayer instance, AbstractClientPlayer p_77039_1_, double p_77039_2_, double p_77039_4_, double p_77039_6_){
		if(p_77039_1_ == Minecraft.getMinecraft().thePlayer) {
			GL11.glTranslatef(0, p_77039_1_.yOffset - 1.62F, 0);
		}

		GL11.glTranslated(p_77039_2_, p_77039_4_, p_77039_6_);
	}
}
