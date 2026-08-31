package fiskfille.tf.mixin;

import fiskfille.tf.helper.ModelOffset;
import fiskfille.tf.helper.TFModelHelper;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.model.ModelBiped.class)
public final class ModelBiped {
	@Shadow public ModelRenderer bipedHead;
	@Shadow public ModelRenderer bipedHeadwear;

	@Inject(
		method = "render",
		at = @At(
						value = "INVOKE",
						target = "Lnet/minecraft/client/model/ModelBiped;setRotationAngles(FFFFFFLnet/minecraft/entity/Entity;)V",
						shift = At.Shift.AFTER
		)
	)
	void injection(Entity p_78088_1_, float p_78088_2_, float p_78088_3_, float p_78088_4_, float p_78088_5_, float p_78088_6_, float p_78088_7_, CallbackInfo ci) {
		ModelOffset offset = TFModelHelper.getOffsets(p_78088_1_);

		if(!offset.isInitialized()) {
			offset = new ModelOffset(true);
			offset.headOffsetX = bipedHead.rotationPointX;
			offset.headOffsetY = bipedHead.rotationPointY;
			offset.headOffsetZ = bipedHead.rotationPointZ;

			TFModelHelper.offsets.put(p_78088_1_, offset);
		}

		if(offset.isInitialized()) {
			bipedHead.rotationPointY = offset.headOffsetY;
			bipedHeadwear.rotationPointY = offset.headOffsetY;
			bipedHead.rotationPointX = offset.headOffsetX;
			bipedHeadwear.rotationPointX = offset.headOffsetX;
			bipedHead.rotationPointZ = offset.headOffsetZ;
			bipedHeadwear.rotationPointZ = offset.headOffsetZ;
		}
	}
}
