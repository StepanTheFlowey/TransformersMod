package fiskfille.tf.client.model.tileentity;

import fiskfille.tf.common.entity.EntityTransformiumSeed;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import org.lwjgl.opengl.GL11;

public class ModelTransformiumSeed extends ModelBase {
	private final ModelRenderer antenna;
	private final ModelRenderer shape1;
	private final ModelRenderer shape2;
	private final ModelRenderer shape3;
	private final ModelRenderer shape4;
	private final ModelRenderer shape5;
	private final ModelRenderer shape6;
	private final ModelRenderer shape7;
	private final ModelRenderer wingA;
	private final ModelRenderer wingB;
	private final ModelRenderer wingC;
	private final ModelRenderer wingD;

	public ModelTransformiumSeed() {
		textureWidth = 64;
		textureHeight = 32;

		shape1 = new ModelRenderer(this, 0, 0);
		shape1.setRotationPoint(0F, 4F, 0F);
		shape1.addBox(-1F, 0F, -1F, 2, 1, 2, 0F);

		shape2 = new ModelRenderer(this, 0, 3);
		shape2.setRotationPoint(0F, 5F, 0F);
		shape2.addBox(-1.5F, 0F, -1.5F, 3, 6, 3, 0F);

		shape5 = new ModelRenderer(this, 0, 19);
		shape5.setRotationPoint(0F, 6F, 0F);
		shape5.addBox(-2F, 0F, -2F, 4, 1, 4, 0F);

		antenna = new ModelRenderer(this, 14, 7);
		antenna.setRotationPoint(0F, 12.5F, 0F);
		antenna.addBox(-0.5F, 0F, -0.5F, 1, 4, 1, 0F);

		shape6 = new ModelRenderer(this, 8, 8);
		shape6.setRotationPoint(0F, 14F, 0F);
		shape6.addBox(-0.5F, -0.5F, -2F, 1, 2, 4, 0F);
		setRotation(shape6, 0F, 1.5707963267948966F, 0F);

		shape7 = new ModelRenderer(this, 8, 8);
		shape7.setRotationPoint(0F, 14F, 0F);
		shape7.addBox(-0.5F, -0.5F, -2F, 1, 2, 4, 0F);

		wingA = new ModelRenderer(this, 12, 0);
		wingA.setRotationPoint(0F, 14F, -1.5F);
		wingA.addBox(-1F, -5F, -0.5F, 2, 6, 1, 0F);
		setRotation(wingA, 0.06981317007977318F, 0F, 0F);

		wingB = new ModelRenderer(this, 18, 0);
		wingB.setRotationPoint(-1.5F, 14F, 0F);
		wingB.addBox(-0.5F, -5F, -1F, 1, 6, 2, 0F);
		setRotation(wingB, 0F, 0F, -0.06981317007977318F);

		shape4 = new ModelRenderer(this, 0, 19);
		shape4.setRotationPoint(0F, 8F, 0F);
		shape4.addBox(-2F, 0F, -2F, 4, 1, 4, 0F);

		shape3 = new ModelRenderer(this, 0, 12);
		shape3.setRotationPoint(0F, 11F, 0F);
		shape3.addBox(-1F, 0F, -1F, 2, 5, 2, 0F);

		wingC = new ModelRenderer(this, 24, 0);
		wingC.setRotationPoint(0F, 14F, 1.5F);
		wingC.addBox(-1F, -5F, -0.5F, 2, 6, 1, 0F);
		setRotation(wingC, -0.06981317007977318F, 0F, 0F);

		wingD = new ModelRenderer(this, 30, 0);
		wingD.setRotationPoint(1.5F, 14F, 0F);
		wingD.addBox(-0.5F, -5F, -1F, 1, 6, 2, 0F);
		setRotation(wingD, 0F, 0F, 0.06981317007977318F);
	}

	public void render(final EntityTransformiumSeed seed) {
		setRotationAngles(seed);

		GL11.glPushMatrix();
		GL11.glTranslatef(0F, -0.85F, 0F);
		final float scale = 1.3F;
		GL11.glScalef(scale, scale, scale);

		final float f5 = 0.0625F;
		antenna.render(f5);
		shape1.render(f5);
		shape2.render(f5);
		shape3.render(f5);
		shape4.render(f5);
		shape5.render(f5);
		shape6.render(f5);
		shape7.render(f5);
		wingA.render(f5);
		wingB.render(f5);
		wingC.render(f5);
		wingD.render(f5);

		GL11.glPopMatrix();
	}

	public void setRotation(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(final EntityTransformiumSeed seed) {
		super.setRotationAngles(0, 0, 0, 0, 0, 0, seed);

		final float t = Math.min(seed.ticksExisted, 50) / 50F;
		final float i = 1F - t;

		setRotation(wingA, 0.06981317007977318F * i + (float) Math.PI / 2 * t, 0F, 0F);
		setRotation(wingB, 0F, 0F, -(0.06981317007977318F * i + (float) Math.PI / 2 * t));
		setRotation(wingC, -(0.06981317007977318F * i + (float) Math.PI / 2 * t), 0F, 0F);
		setRotation(wingD, 0F, 0F, 0.06981317007977318F * i + (float) Math.PI / 2 * t);
		antenna.setRotationPoint(0F, 12.5F + t * 3.5F, 0F);
	}
}
