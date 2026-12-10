package fiskfille.tf.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class ModelLaser extends ModelBase {
	final ModelRenderer laserInner;
	final ModelRenderer laserOuter;

	public ModelLaser() {
		textureWidth = 64;
		textureHeight = 16;

		laserOuter = new ModelRenderer(this, 17, 0);
		laserOuter.addBox(-1.0F, -1.0F, -4.0F, 2, 2, 8);

		laserInner = new ModelRenderer(this, 0, 0);
		laserInner.addBox(-0.5F, -0.5F, -3.5F, 1, 1, 7);
		laserInner.addChild(laserOuter);
	}

	@Override
	public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
		GL11.glPushMatrix();

		laserInner.render(f5);

		GL11.glPopMatrix();
	}
}
