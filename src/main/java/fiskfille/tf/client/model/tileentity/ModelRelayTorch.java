package fiskfille.tf.client.model.tileentity;

import fiskfille.tf.client.model.tools.ModelRendererBreakable;
import fiskfille.tf.client.model.tools.MowzieModelRenderer;
import fiskfille.tf.common.tileentity.TileEntityRelayTower;

public class ModelRelayTorch extends ModelRelayTower {
	final MowzieModelRenderer shape01;
	final MowzieModelRenderer shape02;
	final MowzieModelRenderer shape03;
	final MowzieModelRenderer shape04;
	final MowzieModelRenderer shape05;
	final MowzieModelRenderer shape06;
	final MowzieModelRenderer shape07;
	final MowzieModelRenderer shape08;
	final MowzieModelRenderer shape09;
	final MowzieModelRenderer shape10;
	final MowzieModelRenderer shape11;
	final MowzieModelRenderer shape12;
	final MowzieModelRenderer shape13;
	final MowzieModelRenderer shape14;
	final MowzieModelRenderer shape15;
	final MowzieModelRenderer shape16;
	final MowzieModelRenderer shape17;
	final MowzieModelRenderer shape18;
	final MowzieModelRenderer shape19;
	final MowzieModelRenderer shape20;
	final MowzieModelRenderer shape21;
	final MowzieModelRenderer shape22;
	final MowzieModelRenderer shape23;
	final MowzieModelRenderer shape24;
	final MowzieModelRenderer shape25;
	final MowzieModelRenderer shape26;
	final MowzieModelRenderer shape27;
	final MowzieModelRenderer shape28;
	final MowzieModelRenderer shape29;
	final MowzieModelRenderer shape30;

	public ModelRelayTorch() {
		textureWidth = textureHeight = 32;

		shape26 = new ModelRendererBreakable(this, 0, 22);
		shape26.setRotationPoint(0F, 0F, -1F);
		shape26.addBox(-1.5F, -0.1F, 2F, 3, 1, 1, 0F);
		setRotateAngle(shape26, 0F, 3.141592653589793F, 0F);

		shape11 = new ModelRendererBreakable(this, 0, 8);
		shape11.addBox(-0.5F, 1F, 0.2F, 1, 2, 2, 0F);
		setRotateAngle(shape11, 0F, 0.7853981633974483F, 0F);

		shape18 = new ModelRendererBreakable(this, 0, 22);
		shape18.setRotationPoint(1F, 0F, 0F);
		shape18.addBox(-1.5F, -0.1F, 2F, 3, 1, 1, 0F);
		setRotateAngle(shape18, 0F, 1.5707963267948966F, 0F);

		shape13 = new ModelRendererBreakable(this, 1, 18);
		shape13.setRotationPoint(0F, 4F, 0F);
		shape13.addBox(-1.5F, 0F, -1.5F, 3, 1, 3, 0F);

		shape24 = new ModelRendererBreakable(this, 0, 24);
		shape24.addBox(-1.3F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape24, 0F, -0.03490658503988659F, 0F);

		shape14 = new ModelRendererBreakable(this, 0, 22);
		shape14.setRotationPoint(0F, 0F, 1F);
		shape14.addBox(-1.5F, -0.1F, 2F, 3, 1, 1, 0F);

		shape22 = new ModelRendererBreakable(this, 0, 22);
		shape22.setRotationPoint(-1F, 0F, 0F);
		shape22.addBox(-1.5F, -0.1F, 2F, 3, 1, 1, 0F);
		setRotateAngle(shape22, 0F, -1.5707963267948966F, 0F);

		shape19 = new ModelRendererBreakable(this, 0, 24);
		shape19.addBox(0.2F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape19, 0F, 0.03490658503988659F, 0F);

		shape08 = new ModelRendererBreakable(this, 0, 12);
		shape08.setRotationPoint(0.1F, 0F, 0.2F);
		shape08.addBox(0F, -7F, 0F, 1, 7, 1, 0F);

		shape27 = new ModelRendererBreakable(this, 0, 24);
		shape27.addBox(0.2F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape27, 0F, 0.03490658503988659F, 0F);

		shape01 = new ModelRendererBreakable(this, 0, 4);
		shape01.setRotationPoint(0F, 19F, 0F);
		shape01.addBox(-1.5F, 0F, -1.5F, 3, 1, 3, 0F);

		shape16 = new ModelRendererBreakable(this, 0, 24);
		shape16.addBox(-1.3F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape16, 0F, -0.03490658503988659F, 0F);

		shape30 = new ModelRendererBreakable(this, 0, 0);
		shape30.addBox(-0.5F, 1F, -0.5F, 1, 3, 1, 0F);

		shape10 = new ModelRendererBreakable(this, 8, 12);
		shape10.setRotationPoint(0.1F, 0F, 0.2F);
		shape10.addBox(-0.1F, -3.6F, -1.3F, 1, 4, 1, 0F);

		shape06 = new ModelRendererBreakable(this, 0, 8);
		shape06.addBox(-0.5F, 1F, 0.2F, 1, 2, 2, 0F);
		setRotateAngle(shape06, 0F, -2.356194490192345F, 0F);

		shape20 = new ModelRendererBreakable(this, 0, 24);
		shape20.addBox(-1.3F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape20, 0F, -0.03490658503988659F, 0F);

		shape28 = new ModelRendererBreakable(this, 0, 24);
		shape28.addBox(-1.3F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape28, 0F, -0.03490658503988659F, 0F);

		shape21 = new ModelRendererBreakable(this, 4, 24);
		shape21.addBox(-0.5F, -0.4F, -0.5F, 1, 1, 3, 0F);
		setRotateAngle(shape21, -0.12217304763960307F, 0F, 0F);

		shape29 = new ModelRendererBreakable(this, 4, 24);
		shape29.addBox(-0.5F, -0.4F, -0.5F, 1, 1, 3, 0F);
		setRotateAngle(shape29, -0.12217304763960307F, 0F, 0F);

		shape04 = new ModelRendererBreakable(this, 0, 8);
		shape04.addBox(-0.5F, 1F, 0.2F, 1, 2, 2, 0F);
		setRotateAngle(shape04, 0F, 2.356194490192345F, 0F);

		shape09 = new ModelRendererBreakable(this, 4, 12);
		shape09.setRotationPoint(0.1F, 0F, 0.2F);
		shape09.addBox(-1.3F, -5F, -0.5F, 1, 5, 1, 0F);

		shape15 = new ModelRendererBreakable(this, 0, 24);
		shape15.addBox(0.2F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape15, 0F, 0.03490658503988659F, 0F);

		shape25 = new ModelRendererBreakable(this, 4, 24);
		shape25.addBox(-0.5F, -0.4F, -0.5F, 1, 1, 3, 0F);
		setRotateAngle(shape25, -0.12217304763960307F, 0F, 0F);

		shape02 = new ModelRendererBreakable(this, 0, 8);
		shape02.addBox(-0.5F, 1F, 0.2F, 1, 2, 2, 0F);
		setRotateAngle(shape02, 0F, -0.7853981633974483F, 0F);

		shape12 = new ModelRendererBreakable(this, 6, 8);
		shape12.mirror = true;
		shape12.setRotationPoint(0F, 1F, 1.8F);
		shape12.addBox(-1.5F, -0.6F, 0F, 3, 3, 1, 0F);
		setRotateAngle(shape12, 0.08726646259971647F, 0F, 0F);

		shape05 = new ModelRendererBreakable(this, 6, 8);
		shape05.setRotationPoint(0F, 1F, 1.8F);
		shape05.addBox(-1.5F, -0.6F, 0F, 3, 3, 1, 0F);
		setRotateAngle(shape05, 0.08726646259971647F, 0F, 0F);

		shape03 = new ModelRendererBreakable(this, 6, 8);
		shape03.setRotationPoint(0F, 1F, 1.8F);
		shape03.addBox(-1.5F, -0.6F, 0F, 3, 3, 1, 0F);
		setRotateAngle(shape03, 0.08726646259971647F, 0F, 0F);

		shape07 = new ModelRendererBreakable(this, 6, 8);
		shape07.mirror = true;
		shape07.setRotationPoint(0F, 1F, 1.8F);
		shape07.addBox(-1.5F, -0.6F, 0F, 3, 3, 1, 0F);
		setRotateAngle(shape07, 0.08726646259971647F, 0F, 0F);

		shape17 = new ModelRendererBreakable(this, 4, 24);
		shape17.addBox(-0.5F, -0.4F, -0.5F, 1, 1, 3, 0F);
		setRotateAngle(shape17, -0.12217304763960307F, 0F, 0F);

		shape23 = new ModelRendererBreakable(this, 0, 24);
		shape23.addBox(0.2F, -1F, 2.4F, 1, 2, 1, 0F);
		setRotateAngle(shape23, 0F, 0.03490658503988659F, 0F);

		shape13.addChild(shape26);
		shape01.addChild(shape11);
		shape13.addChild(shape18);
		shape01.addChild(shape13);
		shape22.addChild(shape24);
		shape13.addChild(shape14);
		shape13.addChild(shape22);
		shape18.addChild(shape19);
		shape01.addChild(shape08);
		shape26.addChild(shape27);
		shape14.addChild(shape16);
		shape01.addChild(shape30);
		shape01.addChild(shape10);
		shape01.addChild(shape06);
		shape18.addChild(shape20);
		shape26.addChild(shape28);
		shape18.addChild(shape21);
		shape26.addChild(shape29);
		shape01.addChild(shape04);
		shape01.addChild(shape09);
		shape14.addChild(shape15);
		shape22.addChild(shape25);
		shape01.addChild(shape02);
		shape11.addChild(shape12);
		shape04.addChild(shape05);
		shape02.addChild(shape03);
		shape06.addChild(shape07);
		shape14.addChild(shape17);
		shape22.addChild(shape23);

		setInitPose();
	}

	@Override
	public void render(final TileEntityRelayTower tile, final float partialTicks) {
		setToInitPose();
		shape01.render(0.0625F);
	}
}
