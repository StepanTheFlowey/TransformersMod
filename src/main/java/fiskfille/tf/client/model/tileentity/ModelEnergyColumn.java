package fiskfille.tf.client.model.tileentity;

import fiskfille.tf.client.model.tools.ModelRendererBreakable;
import fiskfille.tf.client.model.tools.MowzieModelBase;
import fiskfille.tf.client.model.tools.MowzieModelRenderer;
import fiskfille.tf.common.item.TFItems;
import fiskfille.tf.common.tileentity.TileEntityColumn;
import org.lwjgl.opengl.GL11;

public class ModelEnergyColumn extends MowzieModelBase {
	private final MowzieModelRenderer bottom1;
	private final MowzieModelRenderer columnBase1;
	private final MowzieModelRenderer connector1;
	private final MowzieModelRenderer top1;

	public ModelEnergyColumn() {
		textureWidth = 128;
		textureHeight = 64;

		top1 = new ModelRendererBreakable(this, 0, 36);
		top1.setRotationPoint(0F, -8F, 0F);
		top1.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);

		final MowzieModelRenderer top7 = new ModelRendererBreakable(this, 0, 36);
		top7.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top7, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer connector5 = new ModelRendererBreakable(this, 18, 41);
		connector5.setRotationPoint(0F, -3F, 0F);
		connector5.addBox(-1F, -3F, 0F, 2, 3, 2, 0F);
		setRotateAngle(connector5, -0.3490658503988659F, 0F, 0F);

		final MowzieModelRenderer connector4 = new ModelRendererBreakable(this, 22, 36);
		connector4.setRotationPoint(0F, -3F, 0F);
		connector4.addBox(-1F, -3F, 0F, 2, 3, 2, 0F);
		setRotateAngle(connector4, -0.3490658503988659F, 0F, 0F);

		final MowzieModelRenderer bottom3 = new ModelRendererBreakable(this, 0, 31);
		bottom3.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom3, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer bottom2 = new ModelRendererBreakable(this, 0, 31);
		bottom2.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom2, 0F, 0.7853981633974483F, 0F);

		connector1 = new ModelRendererBreakable(this, 0, 41);
		connector1.setRotationPoint(0F, 16F, 0F);
		connector1.addBox(-1F, -4F, -8F, 2, 4, 2, 0F);
		setRotateAngle(connector1, 0F, 0.5235987755982988F, 0F);

		final MowzieModelRenderer columnBase5 = new ModelRendererBreakable(this, 40, 0);
		columnBase5.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase5, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer top5 = new ModelRendererBreakable(this, 0, 36);
		top5.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top5, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer bottom6 = new ModelRendererBreakable(this, 0, 31);
		bottom6.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom6, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer top3 = new ModelRendererBreakable(this, 0, 36);
		top3.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top3, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer connector3 = new ModelRendererBreakable(this, 22, 31);
		connector3.setRotationPoint(0F, -14F, -8F);
		connector3.addBox(-1F, -3F, 0F, 2, 3, 2, 0F);
		setRotateAngle(connector3, -0.17453292519943295F, 0F, 0F);

		final MowzieModelRenderer connector2 = new ModelRendererBreakable(this, 14, 31);
		connector2.setRotationPoint(0F, 0F, -8F);
		connector2.addBox(-1F, 0F, 0F, 2, 7, 2, 0F);
		setRotateAngle(connector2, 0.6632251157578453F, 0F, 0F);

		final MowzieModelRenderer top8 = new ModelRendererBreakable(this, 0, 36);
		top8.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top8, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer top4 = new ModelRendererBreakable(this, 0, 36);
		top4.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top4, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer bottom7 = new ModelRendererBreakable(this, 0, 31);
		bottom7.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom7, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer columnBase3 = new ModelRendererBreakable(this, 20, 0);
		columnBase3.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase3, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer columnBase6 = new ModelRendererBreakable(this, 50, 0);
		columnBase6.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase6, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer columnBase8 = new ModelRendererBreakable(this, 70, 0);
		columnBase8.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase8, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer top6 = new ModelRendererBreakable(this, 0, 36);
		top6.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top6, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer bottom5 = new ModelRendererBreakable(this, 0, 31);
		bottom5.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom5, 0F, 0.7853981633974483F, 0F);

		columnBase1 = new ModelRendererBreakable(this, 0, 0);
		columnBase1.setRotationPoint(0F, 24F, 0F);
		columnBase1.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);

		final MowzieModelRenderer columnBase7 = new ModelRendererBreakable(this, 60, 0);
		columnBase7.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase7, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer top2 = new ModelRendererBreakable(this, 0, 36);
		top2.addBox(-1.5F, 0F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(top2, 0F, 0.7853981633974483F, 0F);

		bottom1 = new ModelRendererBreakable(this, 0, 31);
		bottom1.setRotationPoint(0F, 24F, 0F);
		bottom1.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);

		final MowzieModelRenderer columnBase2 = new ModelRendererBreakable(this, 10, 0);
		columnBase2.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase2, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer panel = new ModelRendererBreakable(this, 8, 41);
		panel.setRotationPoint(0F, -17F, 4.3F);
		panel.addBox(-2F, -3F, 0F, 4, 6, 1, 0F);

		final MowzieModelRenderer bottom8 = new ModelRendererBreakable(this, 0, 31);
		bottom8.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom8, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer bottom4 = new ModelRendererBreakable(this, 0, 31);
		bottom4.addBox(-1.5F, -1F, -0.38F, 3, 1, 4, 0F);
		setRotateAngle(bottom4, 0F, 0.7853981633974483F, 0F);

		final MowzieModelRenderer columnBase4 = new ModelRendererBreakable(this, 30, 0);
		columnBase4.addBox(-2F, -31F, 3.83F, 4, 30, 1, 0F);
		setRotateAngle(columnBase4, 0F, 0.7853981633974483F, 0F);

		bottom1.addChild(bottom2);
		bottom2.addChild(bottom3);
		bottom3.addChild(bottom4);
		bottom4.addChild(bottom5);
		bottom5.addChild(bottom6);
		bottom6.addChild(bottom7);
		bottom7.addChild(bottom8);
		columnBase1.addChild(columnBase2);
		columnBase2.addChild(columnBase3);
		columnBase3.addChild(columnBase4);
		columnBase4.addChild(columnBase5);
		columnBase5.addChild(columnBase6);
		columnBase5.addChild(panel);
		columnBase6.addChild(columnBase7);
		columnBase7.addChild(columnBase8);
		connector1.addChild(connector2);
		connector1.addChild(connector3);
		connector3.addChild(connector4);
		connector4.addChild(connector5);
		top1.addChild(top2);
		top2.addChild(top3);
		top3.addChild(top4);
		top4.addChild(top5);
		top5.addChild(top6);
		top6.addChild(top7);
		top7.addChild(top8);

		setInitPose();
	}

	public void render(final TileEntityColumn tile) {
		setToInitPose();

		GL11.glPushMatrix();
		GL11.glTranslatef(top1.offsetX, top1.offsetY, top1.offsetZ);
		GL11.glTranslatef(top1.rotationPointX * 0.0625F, top1.rotationPointY * 0.0625F, top1.rotationPointZ * 0.0625F);
		GL11.glScaled(1.2D, 1.2D, 1.2D);
		GL11.glTranslatef(-top1.offsetX, -top1.offsetY, -top1.offsetZ);
		GL11.glTranslatef(-top1.rotationPointX * 0.0625F, -top1.rotationPointY * 0.0625F, -top1.rotationPointZ * 0.0625F);
		top1.render(0.0625F);
		GL11.glPopMatrix();
		columnBase1.render(0.0625F);
		GL11.glPushMatrix();
		GL11.glTranslatef(bottom1.offsetX, bottom1.offsetY, bottom1.offsetZ);
		GL11.glTranslatef(bottom1.rotationPointX * 0.0625F, bottom1.rotationPointY * 0.0625F, bottom1.rotationPointZ * 0.0625F);
		GL11.glScaled(1.2D, 1.2D, 1.2D);
		GL11.glTranslatef(-bottom1.offsetX, -bottom1.offsetY, -bottom1.offsetZ);
		GL11.glTranslatef(-bottom1.rotationPointX * 0.0625F, -bottom1.rotationPointY * 0.0625F, -bottom1.rotationPointZ * 0.0625F);
		bottom1.render(0.0625F);
		GL11.glPopMatrix();

		for(int i = 0; i < tile.getSizeInventory(); ++i) {
			if(tile.getStackInSlot(i) != null && tile.getStackInSlot(i).getItem() == TFItems.powerCanister) {
				connector1.rotateAngleY = (float) Math.toRadians((i + 0.5F) * 360F / tile.getSizeInventory());
				connector1.render(0.0625F);
			}
		}
	}
}
