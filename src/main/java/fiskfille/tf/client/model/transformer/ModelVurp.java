package fiskfille.tf.client.model.transformer;

import fiskfille.tf.TransformerManager;
import fiskfille.tf.client.model.AnimationModifier;
import fiskfille.tf.client.model.AnimationModifier.Type;
import fiskfille.tf.client.model.tools.ModelRendererTF;
import fiskfille.tf.client.model.transformer.vehicle.ModelVurpVehicle;
import fiskfille.tf.common.item.ItemVurpsSniper;
import fiskfille.tf.common.transformer.TransformerSkystrike;
import fiskfille.tf.common.transformer.base.Transformer;
import fiskfille.tf.helper.ModelOffset;
import fiskfille.tf.helper.TFHelper;
import fiskfille.tf.helper.TFModelHelper;
import fiskfille.tf.helper.TFRenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

import static fiskfille.tf.common.data.TFPredicates.isBacking;

public class ModelVurp extends ModelTransformerBase {
	public final ModelRendererTF armbaseL;
	public final ModelRendererTF armbaseR;
	public final ModelRendererTF backplate1;
	public final ModelRendererTF backplate2;
	public final ModelRendererTF connector1;
	public final ModelRendererTF connector2;
	public final ModelRendererTF fistL;
	public final ModelRendererTF fistR;
	public final ModelRendererTF footL1;
	public final ModelRendererTF footL2;
	public final ModelRendererTF footL3;
	public final ModelRendererTF footR1;
	public final ModelRendererTF footR2;
	public final ModelRendererTF footR3;
	public final ModelRendererTF footbaseL;
	public final ModelRendererTF footbaseR;
	public final ModelRendererTF frontL1;
	public final ModelRendererTF frontL2;
	public final ModelRendererTF frontR1;
	public final ModelRendererTF frontR2;
	public final ModelRendererTF fronttorso;
	public final ModelRendererTF head;
	public final ModelRendererTF headback1;
	public final ModelRendererTF headback2;
	public final ModelRendererTF headback3;
	public final ModelRendererTF hood1;
	public final ModelRendererTF hood2;
	public final ModelRendererTF hood3;
	public final ModelRendererTF hood4;
	public final ModelRendererTF kneeL;
	public final ModelRendererTF kneeR;
	public final ModelRendererTF lowerArmL2;
	public final ModelRendererTF lowerArmL;
	public final ModelRendererTF lowerArmR2;
	public final ModelRendererTF lowerArmR;
	public final ModelRendererTF lowerLegL;
	public final ModelRendererTF lowerLegR;
	public final ModelRendererTF lowerlegL2;
	public final ModelRendererTF lowerlegL3;
	public final ModelRendererTF lowerlegL4;
	public final ModelRendererTF lowerlegL5;
	public final ModelRendererTF lowerlegL6;
	public final ModelRendererTF lowerlegL7;
	public final ModelRendererTF lowerlegR2;
	public final ModelRendererTF lowerlegR3;
	public final ModelRendererTF lowerlegR4;
	public final ModelRendererTF lowerlegR5;
	public final ModelRendererTF lowerlegR6;
	public final ModelRendererTF lowerlegR7;
	public final ModelRendererTF neck1;
	public final ModelRendererTF ribs1;
	public final ModelRendererTF ribs2;
	public final ModelRendererTF shoulderL1;
	public final ModelRendererTF shoulderR1;
	public final ModelRendererTF shoulderpadL;
	public final ModelRendererTF shoulderpadR;
	public final ModelRendererTF torsoBase;
	public final ModelRendererTF torsoConnector1;
	public final ModelRendererTF torsoDetail1;
	public final ModelRendererTF torsoDetail2;
	public final ModelRendererTF torsoDetail3;
	public final ModelRendererTF torsoDetail4;
	public final ModelRendererTF upperArmL1;
	public final ModelRendererTF upperArmL2;
	public final ModelRendererTF upperArmR1;
	public final ModelRendererTF upperArmR2;
	public final ModelRendererTF upperLegL1;
	public final ModelRendererTF upperLegL2;
	public final ModelRendererTF upperLegR1;
	public final ModelRendererTF upperLegR2;
	public final ModelRendererTF visor1;
	public final ModelRendererTF visor2;
	public final ModelRendererTF visor3;
	public final ModelRendererTF visor4;
	public final ModelRendererTF waist1;
	public final ModelRendererTF waist2;
	public final ModelRendererTF waist3;
	public final ModelRendererTF waist;
	public final ModelRendererTF waistconnector1;

	public ModelVurp() {
		super(1, 0.8F, new AnimationModifier(Type.DEGREE, isBacking(), 0.5F));

		textureWidth = 128;
		textureHeight = 128;
		waist1 = new ModelRendererTF(this, 0, 64);
		waist1.mirror = true;
		waist1.setRotationPoint(0, 0, -2);
		waist1.addBox(0, 0, 0, 3, 2, 1);
		setRotateAngle(waist1, 0, -0.12217304763960307F, -0.19198621771937624F);
		fistL = new ModelRendererTF(this, 72, 64);
		fistL.mirror = true;
		fistL.setRotationPoint(0, 3.8F, -0.5F);
		fistL.addBox(-1.2F, -0.5F, -1, 2, 2, 2);
		setRotateAngle(fistL, 0, 0, 0.12217304763960307F);
		lowerlegL4 = new ModelRendererTF(this, 8, 83);
		lowerlegL4.setRotationPoint(-0.3F, 4, 0.5F);
		lowerlegL4.addBox(-0.6F, -2, -2, 1, 3, 2);
		setRotateAngle(lowerlegL4, 0.19198621771937624F, -0.2792526803190927F, 0);
		torsoConnector1 = new ModelRendererTF(this, 35, 60);
		torsoConnector1.setRotationPoint(0, 0.1F, -0.4F);
		torsoConnector1.addBox(-1, -4, -1, 2, 4, 2);
		setRotateAngle(torsoConnector1, 0, 0.7853981633974483F, 0);
		lowerlegR7 = new ModelRendererTF(this, 14, 85);
		lowerlegR7.setRotationPoint(0, -0.2F, -1);
		lowerlegR7.addBox(-2.5F, 0, -1, 3, 2, 1);
		setRotateAngle(lowerlegR7, 0.4363323129985824F, 0.017453292519943295F, 0);
		shoulderL1 = new ModelRendererTF(this, 78, 60);
		shoulderL1.mirror = true;
		shoulderL1.setRotationPoint(2.3F, -0.2F, 0.4F);
		shoulderL1.addBox(-1, -1.5F, -1.5F, 1, 3, 3);
		setRotateAngle(shoulderL1, 0.017453292519943295F, 0.05235987755982988F, -0.20943951023931953F);
		torsoDetail2 = new ModelRendererTF(this, 45, 78);
		torsoDetail2.setRotationPoint(2, 0, 1);
		torsoDetail2.addBox(-1.5F, -1, -1, 2, 2, 2);
		setRotateAngle(torsoDetail2, 0.13962634015954636F, -0.03490658503988659F, 0.15707963267948966F);
		shoulderpadR = new ModelRendererTF(this, 55, 68);
		shoulderpadR.setRotationPoint(-2, -3, 1);
		shoulderpadR.addBox(-0.2F, -2, -1, 1, 2, 2);
		setRotateAngle(shoulderpadR, -0.20943951023931953F, 0, -1.064650843716541F);
		frontL1 = new ModelRendererTF(this, 35, 77);
		frontL1.mirror = true;
		frontL1.setRotationPoint(1.8F, -2.1F, 1.4F);
		frontL1.addBox(-0.5F, -1, -4, 2, 2, 3);
		setRotateAngle(frontL1, 0.5410520681182421F, -0.03490658503988659F, -0.20943951023931953F);
		lowerlegL3 = new ModelRendererTF(this, 0, 85);
		lowerlegL3.mirror = true;
		lowerlegL3.setRotationPoint(0, 4, 0);
		lowerlegL3.addBox(0, 0, 0, 2, 2, 1);
		setRotateAngle(lowerlegL3, 0, -0.296705972839036F, 0);
		footL1 = new ModelRendererTF(this, 5, 92);
		footL1.mirror = true;
		footL1.setRotationPoint(0, 3, 0);
		footL1.addBox(-1.5F, -0.5F, -2, 3, 1, 3);
		setRotateAngle(footL1, 0.3839724354387525F, 0, 0);
		upperArmR1 = new ModelRendererTF(this, 74, 60);
		upperArmR1.setRotationPoint(-1.5F, 0, 1);
		upperArmR1.addBox(0, 0.8F, -0.5F, 1, 3, 1);
		setRotateAngle(upperArmR1, 0.22689280275926282F, 0, 0);
		backplate1 = new ModelRendererTF(this, 51, 74);
		backplate1.setRotationPoint(0, -3, 3);
		backplate1.addBox(0, -1, 0, 3, 5, 1);
		setRotateAngle(backplate1, 0.017453292519943295F, 0.12217304763960307F, -0.10471975511965977F);
		lowerlegR2 = new ModelRendererTF(this, 10, 75);
		lowerlegR2.setRotationPoint(0.5F, 0, 0);
		lowerlegR2.addBox(0, 0, 0, 1, 6, 2);
		setRotateAngle(lowerlegR2, -0.33161255787892263F, 0, -0.03490658503988659F);
		upperLegR2 = new ModelRendererTF(this, 6, 72);
		upperLegR2.setRotationPoint(-2, -0.5F, -0.5F);
		upperLegR2.addBox(0, 0, 0, 1, 4, 1);
		setRotateAngle(upperLegR2, 0, 0.05235987755982988F, -0.03490658503988659F);
		upperLegL1 = new ModelRendererTF(this, 0, 71);
		upperLegL1.setRotationPoint(1, 2, 0);
		upperLegL1.addBox(0, -1, -1, 1, 4, 2);
		setRotateAngle(upperLegL1, -0.148352986419518F, 0.017453292519943295F, -0.12217304763960307F);
		fronttorso = new ModelRendererTF(this, 35, 73);
		fronttorso.setRotationPoint(-2, -2, -0.5F);
		fronttorso.addBox(0, 0, 0, 4, 2, 2);
		setRotateAngle(fronttorso, -1.1519173063162573F, 0, 0);
		upperLegR1 = new ModelRendererTF(this, 0, 71);
		upperLegR1.setRotationPoint(-1, 2, 0);
		upperLegR1.addBox(-1, -1, -1, 1, 4, 2);
		setRotateAngle(upperLegR1, -0.148352986419518F, -0.017453292519943295F, 0.12217304763960307F);
		kneeR = new ModelRendererTF(this, 10, 71);
		kneeR.setRotationPoint(0, 2.7F, 0);
		kneeR.addBox(-2, 0, -1, 2, 2, 2);
		setRotateAngle(kneeR, 0.148352986419518F, 0.017453292519943295F, -0.12217304763960307F);
		shoulderR1 = new ModelRendererTF(this, 78, 60);
		shoulderR1.setRotationPoint(-2.3F, -0.2F, 0.4F);
		shoulderR1.addBox(0, -1.5F, -1.5F, 1, 3, 3);
		setRotateAngle(shoulderR1, 0.017453292519943295F, -0.05235987755982988F, 0.20943951023931953F);
		footR1 = new ModelRendererTF(this, 5, 92);
		footR1.setRotationPoint(0, 3, 0);
		footR1.addBox(-1.5F, -0.5F, -2, 3, 1, 3);
		setRotateAngle(footR1, 0.3839724354387525F, 0, 0);
		ribs1 = new ModelRendererTF(this, 35, 82);
		ribs1.setRotationPoint(0, -1.8F, 0);
		ribs1.addBox(-1, 0, -2, 2, 1, 4);
		setRotateAngle(ribs1, 0, 0.7853981633974483F, 0);
		headback2 = new ModelRendererTF(this, 40, 98);
		headback2.setRotationPoint(0, 0, 0);
		headback2.addBox(0, 0, -2, 1, 1, 3);
		setRotateAngle(headback2, 0.10471975511965977F, -0.08726646259971647F, 0.12217304763960307F);
		armbaseL = new ModelRendererTF(this, 64, 60);
		armbaseL.mirror = true;
		armbaseL.setRotationPoint(3, -2, 1);
		armbaseL.addBox(-0.3F, -1, -1, 2, 2, 3);
		setRotateAngle(armbaseL, 0, -0.10471975511965977F, -0.17453292519943295F);
		armbaseR = new ModelRendererTF(this, 64, 60);
		armbaseR.setRotationPoint(-3, -2, 1);
		armbaseR.addBox(-1.7F, -1, -1, 2, 2, 3);
		setRotateAngle(armbaseR, 0, 0.10471975511965977F, 0.17453292519943295F);
		lowerArmL2 = new ModelRendererTF(this, 74, 68);
		lowerArmL2.mirror = true;
		lowerArmL2.setRotationPoint(0.9F, 0.8F, -1.6F);
		lowerArmL2.addBox(-1, 0, -2, 1, 3, 2);
		setRotateAngle(lowerArmL2, 0, 1.117010721276371F, 0);
		ribs2 = new ModelRendererTF(this, 47, 80);
		ribs2.setRotationPoint(0, -3.5F, 0);
		ribs2.addBox(-0.9F, 0, -3, 2, 1, 6);
		setRotateAngle(ribs2, 0, 0.7853981633974483F, 0);
		lowerlegR6 = new ModelRendererTF(this, 15, 82);
		lowerlegR6.setRotationPoint(1.25F, 0, 2);
		lowerlegR6.addBox(-2, 0, 0, 2, 2, 1);
		setRotateAngle(lowerlegR6, -0.45378560551852565F, 0, 0);
		lowerLegL = new ModelRendererTF(this, 0, 77);
		lowerLegL.mirror = true;
		lowerLegL.setRotationPoint(1, 0.4F, -1);
		lowerLegL.addBox(-1.5F, 0, 0, 3, 6, 2);
		setRotateAngle(lowerLegL, 0.24434609527920614F, 0, 0);
		lowerlegR5 = new ModelRendererTF(this, 16, 75);
		lowerlegR5.setRotationPoint(-0.5F, 0, 0);
		lowerlegR5.addBox(-1, 0, 0, 1, 6, 1);
		setRotateAngle(lowerlegR5, -0.17453292519943295F, 0.05235987755982988F, 0);
		lowerlegR3 = new ModelRendererTF(this, 0, 85);
		lowerlegR3.setRotationPoint(0, 4, 0);
		lowerlegR3.addBox(-2, 0, 0, 2, 2, 1);
		setRotateAngle(lowerlegR3, 0, 0.296705972839036F, -0);
		waist = new ModelRendererTF(this, 0, 60);
		waist.setRotationPoint(0, 11.1F, 1);
		waist.addBox(-2, 0, -1, 4, 1, 3);
		lowerArmR = new ModelRendererTF(this, 64, 65);
		lowerArmR.mirror = true;
		lowerArmR.setRotationPoint(0, 3.3F, -0.6F);
		lowerArmR.addBox(-0.9F, -0.2F, -1.6F, 2, 4, 3);
		setRotateAngle(lowerArmR, -0.5235987755982988F, -0.06981317007977318F, -0.12217304763960307F);
		waist3 = new ModelRendererTF(this, 12, 64);
		waist3.setRotationPoint(0, -0.2F, -0.5F);
		waist3.addBox(-3, 0, 0, 6, 2, 2);
		setRotateAngle(waist3, -0.24434609527920614F, 0, 0);
		fistR = new ModelRendererTF(this, 72, 64);
		fistR.setRotationPoint(0, 3.8F, -0.5F);
		fistR.addBox(-0.8F, -0.5F, -1, 2, 2, 2);
		setRotateAngle(fistR, 0, 0, -0.12217304763960307F);
		visor1 = new ModelRendererTF(this, 43, 90);
		visor1.setRotationPoint(-1, -2.9F, -1);
		visor1.addBox(0, 0, 0, 2, 2, 1);
		setRotateAngle(visor1, -0.17453292519943295F, 0, 0);
		footL2 = new ModelRendererTF(this, 0, 96);
		footL2.mirror = true;
		footL2.setRotationPoint(-1.5F, 0, -2);
		footL2.addBox(0, -0.5F, -1, 3, 1, 4);
		setRotateAngle(footL2, -0.33161255787892263F, 0, 0);
		backplate2 = new ModelRendererTF(this, 51, 74);
		backplate2.mirror = true;
		backplate2.setRotationPoint(0, -3, 3);
		backplate2.addBox(-3, -1, 0, 3, 5, 1);
		setRotateAngle(backplate2, 0.017453292519943295F, -0.12217304763960307F, 0.12217304763960307F);
		neck1 = new ModelRendererTF(this, 35, 90);
		neck1.setRotationPoint(0, -1.7F, -0.5F);
		neck1.addBox(-1, -2, 0, 2, 1, 2);
		visor4 = new ModelRendererTF(this, 45, 96);
		visor4.setRotationPoint(3, 1, 0);
		visor4.addBox(-1, 0, -2, 1, 1, 2);
		setRotateAngle(visor4, 0.10471975511965977F, 0.2792526803190927F, 0);
		footR2 = new ModelRendererTF(this, 0, 96);
		footR2.setRotationPoint(1.5F, 0, -2);
		footR2.addBox(-3, -0.5F, -1, 3, 1, 4);
		setRotateAngle(footR2, -0.33161255787892263F, 0, 0);
		headback3 = new ModelRendererTF(this, 40, 98);
		headback3.setRotationPoint(3, 0, 0);
		headback3.addBox(-1, 0, -2, 1, 1, 3);
		setRotateAngle(headback3, 0.10471975511965977F, 0.08726646259971647F, -0.12217304763960307F);
		waistconnector1 = new ModelRendererTF(this, 4, 64);
		waistconnector1.setRotationPoint(0, 0, 0);
		waistconnector1.addBox(-1, -0.1F, -2.3F, 2, 3, 4);
		setRotateAngle(waistconnector1, 0.008726646259971648F, 0, 0);
		headback1 = new ModelRendererTF(this, 35, 97);
		headback1.setRotationPoint(-1.5F, -3, 1);
		headback1.addBox(0, 0, 0, 3, 3, 1);
		setRotateAngle(headback1, -0.10471975511965977F, 0, 0);
		footbaseR = new ModelRendererTF(this, 0, 91);
		footbaseR.setRotationPoint(0, 4, 0.7F);
		footbaseR.addBox(-1, 1, -1, 2, 2, 2);
		setRotateAngle(footbaseR, -0.24434609527920614F, 0, 0);
		upperArmL1 = new ModelRendererTF(this, 74, 60);
		upperArmL1.mirror = true;
		upperArmL1.setRotationPoint(0.5F, 0, 1);
		upperArmL1.addBox(0, 0.8F, -0.5F, 1, 3, 1);
		setRotateAngle(upperArmL1, 0.22689280275926282F, 0, 0);
		lowerArmR2 = new ModelRendererTF(this, 74, 68);
		lowerArmR2.setRotationPoint(-0.9F, 0.8F, -1.6F);
		lowerArmR2.addBox(0, 0, -2, 1, 3, 2);
		setRotateAngle(lowerArmR2, 0, -1.117010721276371F, 0);
		footL3 = new ModelRendererTF(this, 0, 101);
		footL3.mirror = true;
		footL3.setRotationPoint(0, 3.4F, 0.4F);
		footL3.addBox(-1, -1.2F, -2, 2, 2, 4);
		setRotateAngle(footL3, 0, -0.008726646259971648F, 0);
		lowerlegL6 = new ModelRendererTF(this, 15, 82);
		lowerlegL6.mirror = true;
		lowerlegL6.setRotationPoint(-1.25F, 0, 2);
		lowerlegL6.addBox(0, 0, 0, 2, 2, 1);
		setRotateAngle(lowerlegL6, -0.45378560551852565F, 0, 0);
		frontR2 = new ModelRendererTF(this, 48, 70);
		frontR2.setRotationPoint(0, 0, 0);
		frontR2.addBox(-1.5F, -2, -3.7F, 2, 1, 3);
		setRotateAngle(frontR2, 0.24434609527920614F, 0, -0.017453292519943295F);
		visor2 = new ModelRendererTF(this, 44, 93);
		visor2.setRotationPoint(0.5F, 0.1F, 0);
		visor2.addBox(0, 0, -2, 2, 1, 2);
		setRotateAngle(visor2, 0.10471975511965977F, 0, 0);
		shoulderpadL = new ModelRendererTF(this, 55, 68);
		shoulderpadL.mirror = true;
		shoulderpadL.setRotationPoint(2, -3, 1);
		shoulderpadL.addBox(-0.8F, -2, -1, 1, 2, 2);
		setRotateAngle(shoulderpadL, -0.20943951023931953F, 0, 1.064650843716541F);
		waist2 = new ModelRendererTF(this, 0, 64);
		waist2.setRotationPoint(0, 0, -2);
		waist2.addBox(-3, 0, 0, 3, 2, 1);
		setRotateAngle(waist2, 0, 0.12217304763960307F, 0.19198621771937624F);
		kneeL = new ModelRendererTF(this, 10, 71);
		kneeL.setRotationPoint(0, 2.7F, 0);
		kneeL.addBox(0, 0, -1, 2, 2, 2);
		setRotateAngle(kneeL, 0.148352986419518F, -0.017453292519943295F, 0.12217304763960307F);
		visor3 = new ModelRendererTF(this, 45, 96);
		visor3.setRotationPoint(0, 1, 0);
		visor3.addBox(0, 0, -2, 1, 1, 2);
		setRotateAngle(visor3, 0.10471975511965977F, -0.2792526803190927F, 0);
		lowerlegL7 = new ModelRendererTF(this, 14, 85);
		lowerlegL7.mirror = true;
		lowerlegL7.setRotationPoint(0, -0.2F, -1);
		lowerlegL7.addBox(-0.5F, 0, -1, 3, 2, 1);
		setRotateAngle(lowerlegL7, 0.4363323129985824F, -0.017453292519943295F, 0);
		hood4 = new ModelRendererTF(this, 51, 65);
		hood4.setRotationPoint(0, 0, 0);
		hood4.addBox(-1.5F, -0.1F, -1.4F, 3, 2, 1);
		setRotateAngle(hood4, 0.8656833089891874F, 0, 0);
		hood3 = new ModelRendererTF(this, 47, 65);
		hood3.setRotationPoint(0, 0, 0);
		hood3.addBox(-1.8F, -3.3F, -1, 1, 4, 1);
		setRotateAngle(hood3, 0, -0.0017453292519943296F, -0.19198621771937624F);
		connector2 = new ModelRendererTF(this, 43, 61);
		connector2.mirror = true;
		connector2.setRotationPoint(1.5F, 0, 2);
		connector2.addBox(-1, -0.1F, -0.5F, 1, 4, 1);
		setRotateAngle(connector2, -0.13962634015954636F, 0, 0.13962634015954636F);
		hood2 = new ModelRendererTF(this, 47, 65);
		hood2.setRotationPoint(0, 0, 0);
		hood2.addBox(0.8F, -3.3F, -1, 1, 4, 1);
		setRotateAngle(hood2, 0, 0.0017453292519943296F, 0.19198621771937624F);
		frontR1 = new ModelRendererTF(this, 35, 77);
		frontR1.setRotationPoint(-1.8F, -2.1F, 1.4F);
		frontR1.addBox(-1.5F, -1, -4, 2, 2, 3);
		setRotateAngle(frontR1, 0.5410520681182421F, 0.03490658503988659F, 0.20943951023931953F);
		lowerlegL2 = new ModelRendererTF(this, 10, 75);
		lowerlegL2.mirror = true;
		lowerlegL2.setRotationPoint(-0.5F, 0, 0);
		lowerlegL2.addBox(-1, 0, 0, 1, 6, 2);
		setRotateAngle(lowerlegL2, -0.33161255787892263F, 0, 0.03490658503988659F);
		upperArmL2 = new ModelRendererTF(this, 74, 60);
		upperArmL2.setRotationPoint(0, -0.6F, -1.3F);
		upperArmL2.addBox(0, 0.8F, -0.5F, 1, 3, 1);
		torsoBase = new ModelRendererTF(this, 35, 66);
		torsoBase.setRotationPoint(0, -4, 0);
		torsoBase.addBox(-2, -3, -0.7F, 4, 3, 4);
		setRotateAngle(torsoBase, 0, -0.7853981633974483F, 0);
		torsoDetail1 = new ModelRendererTF(this, 45, 78);
		torsoDetail1.setRotationPoint(-2, 0, 1);
		torsoDetail1.addBox(-0.5F, -1, -1, 2, 2, 2);
		setRotateAngle(torsoDetail1, 0.13962634015954636F, 0.03490658503988659F, -0.15707963267948966F);
		lowerlegL5 = new ModelRendererTF(this, 16, 75);
		lowerlegL5.mirror = true;
		lowerlegL5.setRotationPoint(0.5F, 0, 0);
		lowerlegL5.addBox(0, 0, 0, 1, 6, 1);
		setRotateAngle(lowerlegL5, -0.17453292519943295F, -0.05235987755982988F, 0);
		upperArmR2 = new ModelRendererTF(this, 74, 60);
		upperArmR2.mirror = true;
		upperArmR2.setRotationPoint(0, -0.6F, -1.3F);
		upperArmR2.addBox(0, 0.8F, -0.5F, 1, 3, 1);
		hood1 = new ModelRendererTF(this, 47, 60);
		hood1.setRotationPoint(0, -0.5F, -1.8F);
		hood1.addBox(-1.5F, -3, -1, 3, 4, 1);
		setRotateAngle(hood1, -0.5061454830783556F, 0, 0);
		lowerArmL = new ModelRendererTF(this, 64, 65);
		lowerArmL.setRotationPoint(1, 3.3F, -0.6F);
		lowerArmL.addBox(-1.1F, -0.2F, -1.6F, 2, 4, 3);
		setRotateAngle(lowerArmL, -0.5235987755982988F, 0.06981317007977318F, 0.12217304763960307F);
		upperLegL2 = new ModelRendererTF(this, 6, 72);
		upperLegL2.setRotationPoint(2, -0.5F, -0.5F);
		upperLegL2.addBox(-1, 0, 0, 1, 4, 1);
		setRotateAngle(upperLegL2, 0, -0.05235987755982988F, 0.03490658503988659F);
		lowerlegR4 = new ModelRendererTF(this, 8, 83);
		lowerlegR4.setRotationPoint(0.3F, 4, 0.5F);
		lowerlegR4.addBox(-0.4F, -2, -2, 1, 3, 2);
		setRotateAngle(lowerlegR4, 0.19198621771937624F, 0.2792526803190927F, 0);
		head = new ModelRendererTF(this, 35, 93);
		head.setRotationPoint(0, -1.9F, 0.6F);
		head.addBox(-1.5F, -1, -1.5F, 3, 1, 3);
		frontL2 = new ModelRendererTF(this, 48, 70);
		frontL2.mirror = true;
		frontL2.setRotationPoint(0, 0, 0);
		frontL2.addBox(-0.5F, -2, -3.7F, 2, 1, 3);
		setRotateAngle(frontL2, 0.24434609527920614F, 0, 0.017453292519943295F);
		footR3 = new ModelRendererTF(this, 0, 101);
		footR3.setRotationPoint(0, 3.4F, 0.4F);
		footR3.addBox(-1, -1.2F, -2, 2, 2, 4);
		setRotateAngle(footR3, 0, 0.008726646259971648F, 0);
		connector1 = new ModelRendererTF(this, 43, 61);
		connector1.setRotationPoint(-1.5F, 0, 2);
		connector1.addBox(0, -0.1F, -0.5F, 1, 4, 1);
		setRotateAngle(connector1, -0.13962634015954636F, 0, -0.13962634015954636F);
		torsoDetail3 = new ModelRendererTF(this, 55, 61);
		torsoDetail3.setRotationPoint(-2, -2, 1);
		torsoDetail3.addBox(-1, -1, -1, 1, 2, 2);
		setRotateAngle(torsoDetail3, 0, 0.13962634015954636F, 0.33161255787892263F);
		footbaseL = new ModelRendererTF(this, 0, 91);
		footbaseL.mirror = true;
		footbaseL.setRotationPoint(0, 4, 0.7F);
		footbaseL.addBox(-1, 1, -1, 2, 2, 2);
		setRotateAngle(footbaseL, -0.24434609527920614F, 0, 0);
		torsoDetail4 = new ModelRendererTF(this, 55, 61);
		torsoDetail4.setRotationPoint(2, -2, 1);
		torsoDetail4.addBox(0, -1, -1, 1, 2, 2);
		setRotateAngle(torsoDetail4, 0, -0.13962634015954636F, -0.33161255787892263F);
		lowerLegR = new ModelRendererTF(this, 0, 77);
		lowerLegR.setRotationPoint(-1, 0.4F, -1);
		lowerLegR.addBox(-1.5F, 0, 0, 3, 6, 2);
		setRotateAngle(lowerLegR, 0.24434609527920614F, 0, 0);

		armbaseL.addChild(shoulderL1);
		armbaseL.addChild(upperArmL1);
		armbaseR.addChild(shoulderR1);
		armbaseR.addChild(upperArmR1);
		footL1.addChild(footL2);
		footR1.addChild(footR2);
		footbaseL.addChild(footL1);
		footbaseL.addChild(footL3);
		footbaseR.addChild(footR1);
		footbaseR.addChild(footR3);
		frontL1.addChild(frontL2);
		frontR1.addChild(frontR2);
		head.addChild(headback1);
		head.addChild(visor1);
		headback1.addChild(headback2);
		headback1.addChild(headback3);
		headback1.addChild(visor2);
		headback1.addChild(visor3);
		headback1.addChild(visor4);
		hood1.addChild(hood2);
		hood1.addChild(hood3);
		hood1.addChild(hood4);
		kneeL.addChild(lowerLegL);
		kneeL.addChild(lowerlegL7);
		kneeR.addChild(lowerLegR);
		kneeR.addChild(lowerlegR7);
		lowerArmL.addChild(fistL);
		lowerArmL.addChild(lowerArmL2);
		lowerArmR.addChild(fistR);
		lowerArmR.addChild(lowerArmR2);
		lowerLegL.addChild(footbaseL);
		lowerLegL.addChild(lowerlegL2);
		lowerLegL.addChild(lowerlegL4);
		lowerLegL.addChild(lowerlegL5);
		lowerLegL.addChild(lowerlegL6);
		lowerLegR.addChild(footbaseR);
		lowerLegR.addChild(lowerlegR2);
		lowerLegR.addChild(lowerlegR4);
		lowerLegR.addChild(lowerlegR5);
		lowerLegR.addChild(lowerlegR6);
		lowerlegL2.addChild(lowerlegL3);
		lowerlegR2.addChild(lowerlegR3);
		neck1.addChild(head);
		torsoBase.addChild(armbaseL);
		torsoBase.addChild(armbaseR);
		torsoBase.addChild(backplate1);
		torsoBase.addChild(backplate2);
		torsoBase.addChild(connector1);
		torsoBase.addChild(connector2);
		torsoBase.addChild(frontL1);
		torsoBase.addChild(frontR1);
		torsoBase.addChild(fronttorso);
		torsoBase.addChild(hood1);
		torsoBase.addChild(neck1);
		torsoBase.addChild(shoulderpadL);
		torsoBase.addChild(shoulderpadR);
		torsoBase.addChild(torsoDetail1);
		torsoBase.addChild(torsoDetail2);
		torsoBase.addChild(torsoDetail3);
		torsoBase.addChild(torsoDetail4);
		torsoConnector1.addChild(ribs1);
		torsoConnector1.addChild(ribs2);
		torsoConnector1.addChild(torsoBase);
		upperArmL1.addChild(lowerArmL);
		upperArmL1.addChild(upperArmL2);
		upperArmR1.addChild(lowerArmR);
		upperArmR1.addChild(upperArmR2);
		upperLegL1.addChild(kneeL);
		upperLegL1.addChild(upperLegL2);
		upperLegR1.addChild(kneeR);
		upperLegR1.addChild(upperLegR2);
		waist.addChild(torsoConnector1);
		waist.addChild(waist1);
		waist.addChild(waist2);
		waist.addChild(waist3);
		waist.addChild(waistconnector1);
		waistconnector1.addChild(upperLegL1);
		waistconnector1.addChild(upperLegR1);

		setInitPose();

		final float scale = 1.25F;
		shoulderpadR.setScale(scale, scale, scale);
		shoulderpadL.setScale(scale, scale, scale);
		lowerlegR6.setScale(scale, scale, scale);
		lowerlegL6.setScale(scale, scale, scale);
	}

	@Override
	public Transformer getTransformer() {
		return TransformerManager.VURP;
	}

	@Override
	public ModelRendererTF getWaist() {
		return waist;
	}

	@Override
	public void setupOffsets(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		final ModelOffset offsets = TFModelHelper.getOffsets(player);
		head.rotationPointX += offsets.headOffsetX;
		head.rotationPointY += offsets.headOffsetY;
		head.rotationPointZ += offsets.headOffsetZ;

		if(wearingHead) {
			faceTarget(head, 1, rotationYaw, rotationPitch);
		}

		if(!wearingChest) {
			head.rotationPointY += 2;
		}
		else {
			head.rotationPointY -= 3.5F;
			offsets.headOffsetY = 3.5F;

			if(!wearingLegs) {
				waist.rotationPointY -= 1;
				waist.rotationPointZ -= 1;

				offsets.headOffsetY -= 1;
				head.rotationPointY += 1;

				if(TFHelper.getTransformerFromArmor(player, 3) instanceof TransformerSkystrike) {
					waist.rotationPointY -= 3;
					offsets.headOffsetY -= 3;
					head.rotationPointY += 3;
				}
			}
		}

		if(TFHelper.getTransformerFromArmor(player, 2) instanceof TransformerSkystrike) {
			head.rotationPointY -= 1;
			head.rotationPointZ -= 1;
		}
	}

	@Override
	public void doActiveAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		applyDefaultHoldingAnimation(upperArmR1, upperArmL1, lowerArmR, lowerArmL);
		applyDefaultHittingAnimation(armbaseR, armbaseL, head, torsoBase, lowerArmR, lowerArmL);

		if(aimedBow) {
			upperArmR1.rotateAngleY += -0.1F + head.rotateAngleY;
			upperArmL1.rotateAngleY += 0.1F + head.rotateAngleY + 0.4F;
			upperArmR1.rotateAngleX += -(PI / 2) + head.rotateAngleX;
			upperArmL1.rotateAngleX += -(PI / 2) + head.rotateAngleX;
			upperArmR1.rotateAngleZ += MathHelper.cos(ticks * 0.09F) * 0.05F + 0.05F;
			upperArmL1.rotateAngleZ -= MathHelper.cos(ticks * 0.09F) * 0.05F + 0.05F;
			upperArmR1.rotateAngleX += MathHelper.sin(ticks * 0.067F) * 0.05F;
			upperArmL1.rotateAngleX -= MathHelper.sin(ticks * 0.067F) * 0.05F;
		}

		if(isRiding) {
			upperArmR1.rotateAngleX -= PI / 5;
			upperArmL1.rotateAngleX -= PI / 5;
			upperLegR1.rotateAngleX -= PI * 2 / 5;
			upperLegL1.rotateAngleX -= PI * 2 / 5;

			upperLegR1.rotateAngleY += PI / 10;
			upperLegL1.rotateAngleY -= PI / 10;
		}
	}

	@Override
	public void doWalkingAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		waist.rotationPointY -= 3;

		if(!isRiding) {
			upperLegR1.rotateAngleY += 0.2F;
			upperLegL1.rotateAngleY -= 0.2F;
		}

		upperLegR1.rotateAngleX -= 0.1F;
		upperLegL1.rotateAngleX -= 0.1F;
		lowerLegL.rotateAngleX += 0.1F;
		lowerLegR.rotateAngleX += 0.1F;
		lowerArmL.rotateAngleX -= 0.1F;
		lowerArmR.rotateAngleX -= 0.1F;
		head.rotateAngleX += 0.1F;

		bob(waist, globalSpeed, 1.7F * globalDegree, false, limbSwing, limbSwingAmount);
		waist.rotationPointY += limbSwingAmount + 3;
		walk(waist, globalSpeed, 0.05F * globalDegree, false, 1, 0.15F * limbSwingAmount * backwardInverter, limbSwing, limbSwingAmount);
		walk(torsoBase, globalSpeed, 0.05F * globalDegree, false, 1, 0.15F * limbSwingAmount * backwardInverter, limbSwing, limbSwingAmount);
		swing(torsoBase, 0.5F * globalSpeed, 0.6F * globalDegree, true, 0, 0, limbSwing, limbSwingAmount);
		swing(waist, 0.5F * globalSpeed, 0.2F * globalDegree, false, 0, 0, limbSwing, limbSwingAmount);
		walk(head, globalSpeed, -0.1F * globalDegree, false, 1, -0.3F * limbSwingAmount * backwardInverter, limbSwing, limbSwingAmount);

		swing(head, 0.5F * globalSpeed, 0.4F * globalDegree, false, 0, 0, limbSwing, limbSwingAmount);
		head.rotationPointX += 0.6F * globalDegree * limbSwingAmount * MathHelper.cos(limbSwing * 0.5F * globalSpeed);

		swing(upperLegR1, 0.5F * globalSpeed, 0.2F * globalDegree, true, 0, -0.2F, limbSwing, limbSwingAmount);
		swing(upperLegL1, 0.5F * globalSpeed, 0.2F * globalDegree, true, 0, 0.2F, limbSwing, limbSwingAmount);

		walk(upperLegR1, 0.5F * globalSpeed, 1.2F * globalDegree, false, 0, 0, limbSwing, limbSwingAmount);
		walk(upperLegL1, 0.5F * globalSpeed, 1.2F * globalDegree, true, 0, 0, limbSwing, limbSwingAmount);
		walk(lowerLegR, 0.5F * globalSpeed, 1.2F * globalDegree, false, -2.2F * backwardInverter, 0.6F, limbSwing, limbSwingAmount);
		walk(lowerLegL, 0.5F * globalSpeed, 1.2F * globalDegree, true, -2.2F * backwardInverter, 0.6F, limbSwing, limbSwingAmount);
		walk(upperArmR1, 0.5F * globalSpeed, 0.5F * globalDegree, true, 0, -0.3F * limbSwingAmount * backwardInverter, limbSwing, limbSwingAmount);
		walk(upperArmL1, 0.5F * globalSpeed, 0.5F * globalDegree, false, 0, -0.3F * limbSwingAmount * backwardInverter, limbSwing, limbSwingAmount);
		walk(lowerArmR, 0.5F * globalSpeed, 0.5F * globalDegree, true, -backwardInverter, -0.5F * limbSwingAmount, limbSwing, limbSwingAmount);
		walk(lowerArmL, 0.5F * globalSpeed, 0.5F * globalDegree, false, -backwardInverter, -0.5F * limbSwingAmount, limbSwing, limbSwingAmount);

		if(player.isSneaking()) {
			waist.rotationPointY -= limbSwingAmount;
			waist.rotateAngleX += 0.35F;
			upperLegR1.rotateAngleX -= 1;
			upperLegL1.rotateAngleX -= 1;
			upperLegR1.rotateAngleY += 0.1F;
			upperLegL1.rotateAngleY -= 0.1F;
			lowerLegR.rotateAngleX += 1;
			lowerLegL.rotateAngleX += 1;
			lowerLegR.rotationPointY += 2;
			lowerLegL.rotationPointY += 2;
			upperArmR1.rotateAngleX -= 0.35F;
			upperArmL1.rotateAngleX -= 0.35F;
			upperArmR1.rotateAngleY += 0.15F;
			upperArmL1.rotateAngleY -= 0.15F;
			upperArmR1.rotateAngleZ += 0.05F;
			upperArmL1.rotateAngleZ -= 0.05F;
			footbaseR.rotateAngleX -= 0.35F;
			footbaseL.rotateAngleX -= 0.35F;
			head.rotateAngleX -= 0.35F;
		}
	}

	@Override
	public void doIdleAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		walk(fronttorso, 0.08F, 0.1F, true, 1, 0, ticks, 1);
		walk(torsoBase, 0.08F, 0.15F, false, 1, 0, ticks, 1);
		walk(head, 0.08F, 0.05F, true, 1, 0, ticks, 1);
		walk(upperArmR1, 0.08F, 0.05F, true, 1, 0, ticks, 1);
		walk(upperArmL1, 0.08F, 0.05F, true, 1, 0, ticks, 1);

		flap(upperArmR1, 0.08F, 0.05F, true, 1, 0, ticks, 1);
		flap(upperArmL1, 0.08F, 0.05F, false, 1, 0, ticks, 1);
		walk(lowerArmR, 0.08F, 0.1F, true, 1, 0, ticks, 1);
		walk(lowerArmL, 0.08F, 0.1F, true, 1, 0, ticks, 1);
	}

	@Override
	public void doFallingAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		final double motionY = TFRenderHelper.getMotionY(player);

		final float upwardPose = (float) (1 / (1 + Math.exp(-20 * (motionY + 0.2))));
		final float downwardPose = (float) (1 / (1 + Math.exp(10 * (motionY + 0.2))));

		waist.rotateAngleX += 0.2F * limbSwingAmount * backwardInverter;

		fronttorso.rotateAngleX += 0.2F * upwardPose;
		torsoBase.rotateAngleX -= 0.4F * upwardPose;
		head.rotateAngleX += 0.6F * upwardPose;

		upperArmR1.rotateAngleX += 0.1F * upwardPose;
		upperArmL1.rotateAngleX += 0.1F * upwardPose;
		upperArmR1.rotateAngleZ -= 0.1F * upwardPose;
		upperArmL1.rotateAngleZ += 0.1F * upwardPose;
		lowerArmR.rotateAngleX += 0.2F * upwardPose;
		lowerArmL.rotateAngleX += 0.2F * upwardPose;

		upperLegR1.rotateAngleX += 0.2F * upwardPose;
		upperLegL1.rotateAngleX -= upwardPose;
		lowerLegR.rotateAngleX += 0.3F * upwardPose;
		lowerLegL.rotateAngleX += 1.5F * upwardPose;

		walk(upperLegR1, 0.5F * globalSpeed, 0.2F * globalDegree * downwardPose, false, 0, 0, limbSwing, limbSwingAmount);
		walk(upperLegL1, 0.5F * globalSpeed, 0.2F * globalDegree * downwardPose, true, 0, 0, limbSwing, limbSwingAmount);
		walk(lowerLegR, 0.5F * globalSpeed, 0.2F * globalDegree * downwardPose, false, -2.2F * backwardInverter, 0, limbSwing, limbSwingAmount);
		walk(lowerLegL, 0.5F * globalSpeed, 0.2F * globalDegree * downwardPose, true, -2.2F * backwardInverter, 0, limbSwing, limbSwingAmount);

		waist.rotateAngleX -= 0.2F * downwardPose;
		fronttorso.rotateAngleX += 0.3F * downwardPose;
		torsoBase.rotateAngleX += 0.3F * downwardPose;
		head.rotateAngleX += 0.3F * downwardPose;
		upperLegR1.rotateAngleX -= 1.2F * downwardPose;
		upperLegL1.rotateAngleX -= 0.2F * downwardPose;
		lowerLegR.rotateAngleX += 2 * downwardPose;
		lowerLegL.rotateAngleX += 0.5F * downwardPose;
		upperArmR1.rotateAngleZ += 0.5F * downwardPose;
		upperArmL1.rotateAngleZ -= 0.5F * downwardPose;
		lowerArmR.rotateAngleX -= downwardPose;
		lowerArmL.rotateAngleX -= downwardPose;
	}

	@Override
	public void doPartialAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		waist.rotationPointY += 1;
		upperArmL1.rotateAngleX += MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
		upperArmR1.rotateAngleX += MathHelper.cos(limbSwing * 0.6662F + PI) * 1.4F * limbSwingAmount;

		upperLegR1.rotateAngleX += MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
		upperLegL1.rotateAngleX += MathHelper.cos(limbSwing * 0.6662F + PI) * 1.4F * limbSwingAmount;

		waist.rotationPointY -= 0.8F;

		if(isSneak) {
			waist.rotationPointY -= 0.8F;
			waist.rotateAngleX += 0.4F;
			waist.rotationPointZ += 3;
			upperArmR1.rotateAngleX -= 0.1F;
			upperArmL1.rotateAngleX -= 0.1F;
			upperLegR1.rotateAngleX -= 0.4F;
			upperLegL1.rotateAngleX -= 0.4F;

			if(wearingChest) {
				head.rotateAngleX -= 0.4F;
			}
		}
	}

	@Override
	public void doTransformationAnimations(final EntityPlayer player, final float progress, final float limbSwing, final float limbSwingAmount, final float ticks, final float rotationYaw, final float rotationPitch, final boolean wearingHead, final boolean wearingChest, final boolean wearingLegs, final boolean wearingFeet) {
		final ModelVurpVehicle vehicle = (ModelVurpVehicle) getTransformerModel().getVehicleModel();

		if(TFHelper.getTransformationTimer(player) != 0) {
			final float f = 1 - progress;

			setToInitPose();
			rotateTo(waist, vehicle.vehicleBase, progress);
			setRotateAngle(kneeR, 0, 0, 0);
			setRotateAngle(kneeL, 0, 0, 0);
			setRotateAngle(lowerLegR, 0, 0, 0);
			setRotateAngle(lowerLegL, 0, 0, 0);
			setRotateAngle(upperLegR1, 0, 0, 0);
			setRotateAngle(upperLegL1, 0, 0, 0);
			lowerLegR.rotateAngleX = 0.24434609527920614F + (PI - 0.24434609527920614F) * progress;
			lowerLegL.rotateAngleX = 0.24434609527920614F + (PI - 0.24434609527920614F) * progress;
			lowerLegR.setRotationPoint(-1 + progress / 2.1F, 0.4F + 2.5F * progress, -1 + 2.5F * progress);
			lowerLegL.setRotationPoint(1 - progress / 2.1F, 0.4F + 2.5F * progress, -1 + 2.5F * progress);
			footbaseR.rotateAngleX = -0.24434609527920614F + progress * 1.7F;
			footbaseR.rotationPointZ = 0.7F - 2.5F * progress;
			footbaseL.rotateAngleX = -0.24434609527920614F + progress * 1.7F;
			footbaseL.rotationPointZ = 0.7F - 2.5F * progress;
			head.rotateAngleX = PI * progress;
			footbaseR.rotationPointX = progress;
			footbaseL.rotationPointX = -progress;
			lowerlegR7.setRotationPoint(0.5F, -0.2F + progress * 1.25F, -1 + 3 * progress);
			lowerlegL7.setRotationPoint(-0.5F, -0.2F + progress * 1.25F, -1 + 3 * progress);
			lowerlegR6.setRotationPoint(1 - 2 * progress, 2 * progress, 2 + progress / 2);
			lowerlegR6.rotateAngleY = -PI / 2 * progress;
			lowerlegR6.rotateAngleX = 0.45378560551852565F * f;
			lowerlegL6.setRotationPoint(-1 + 2 * progress, 2 * progress, 2 + progress / 2);
			lowerlegL6.rotateAngleY = PI / 2 * progress;
			lowerlegL6.rotateAngleX = -0.45378560551852565F * f;
			backplate2.setRotationPoint(progress * -2.01F, -3 + 4.5F * progress, 3);
			setRotateAngle(backplate2, 0.017453292519943295F * f, 0.12217304763960307F * f - progress * PI / 2, -0.10471975511965977F * f);
			backplate1.setRotationPoint(progress * 2.01F, -3 + 4.5F * progress, 3);
			setRotateAngle(backplate1, 0.017453292519943295F * f, 0.12217304763960307F * f + progress * PI / 2, -0.10471975511965977F * f);
			fistL.rotateAngleZ = progress * PI / 2;
			setRotateAngle(lowerArmL, -0.5235987755982988F * f, 0.06981317007977318F * f, 0.12217304763960307F * f);
			setRotateAngle(upperArmL1, 0.22689280275926282F * f, 0, 0);
			setRotateAngle(armbaseL, 0, -0.10471975511965977F * f - 1.3F * progress, -0.17453292519943295F * f);
			armbaseL.setRotationPoint(3 - progress * 1.8F, -2 + progress * 2.5F, 1);
			lowerArmL.setRotationPoint(1 + progress / 5, 3.3F - 1.75F * progress, -0.6F);
			fistR.rotateAngleZ = progress * -PI / 2;
			setRotateAngle(lowerArmR, -0.5235987755982988F * f, -0.06981317007977318F * f, -0.12217304763960307F * f);
			setRotateAngle(upperArmR1, 0.22689280275926282F * f, 0, 0);
			setRotateAngle(armbaseR, 0, 0.10471975511965977F * f + 1.3F * progress, 0.17453292519943295F * f);
			armbaseR.setRotationPoint(-3 + progress * 2F, -2 + progress * 2.5F, 1);
			lowerArmR.setRotationPoint(-progress / 5, 3.3F - 1.75F * progress, -0.6F);
			waist1.rotationPointZ += progress;
			waist2.rotationPointZ += progress;
			rotateTo(frontR1, vehicle.vehiclefrontR1, progress);
			rotateTo(frontL1, vehicle.vehiclefrontL1, progress);
			rotateTo(hood1, vehicle.vehiclehood1, progress);
			frontR1.rotateAngleX -= PI / 2;
			frontL1.rotateAngleX -= PI / 2;
			hood1.rotateAngleX -= PI / 2;
			frontR1.rotationPointZ += 1.75F * progress;
			frontL1.rotationPointZ += 1.75F * progress;
			hood1.setRotationPoint(0, -0.5F - 2.2F * progress, -1.8F + 3.2F * progress);
			shoulderpadR.setRotationPoint(-2 - progress * 1.5F, -3 + progress * 2, 1 - progress * 0.7F);
			shoulderpadL.setRotationPoint(2 + progress * 1.5F, -3 + progress * 2, 1 - progress * 0.7F);
			setRotateAngle(shoulderpadR, 0.20943951023931953F * f, 0, 1.064650843716541F * f);
			setRotateAngle(shoulderpadL, -0.20943951023931953F * f, 0, 1.064650843716541F * f);
		}

		final ItemStack heldItemStack = player.getHeldItem();
		final boolean holdingSniper = heldItemStack != null && heldItemStack.getItem() instanceof ItemVurpsSniper;

		if(holdingSniper) {
			upperArmR1.rotateAngleX = -0.3F;
			lowerArmR.rotateAngleX = -1;
			lowerArmR.rotateAngleY = -0.5F;
			lowerArmR.rotateAngleZ = -0.3F;
			upperArmL1.rotateAngleX = -0.8F;
			upperArmL1.rotateAngleZ = 0.3F;
			lowerArmL.rotateAngleX = -0.3F;
			lowerArmL.rotateAngleY = 0.7F;
			lowerArmL.rotateAngleZ = 0.7F;
		}
	}

	@Override
	public void renderArmorPiece(final int armorPiece) {
		setToInitPose();

		switch(armorPiece) {
			case 0:
				GL11.glTranslatef(0, 0.15F, -0.15F);
				head.render(0.0625F);
				break;
			case 1:
				GL11.glTranslatef(0, -0.2F, 0.03125F);
				upperLegL1.showModel = false;
				upperLegR1.showModel = false;
				head.showModel = false;
				waist.render(0.0625F);
				upperLegL1.showModel = true;
				upperLegR1.showModel = true;
				head.showModel = true;
				break;
			case 2:
				GL11.glTranslatef(0, 0.075F, 0);
				footbaseL.showModel = false;
				footbaseR.showModel = false;
				upperLegL1.render(0.0625F);
				upperLegR1.render(0.0625F);
				footbaseL.showModel = true;
				footbaseR.showModel = true;
				break;
			case 3:
				GL11.glTranslatef(0, 0, -0.125F);
				GL11.glRotatef(12, 1, 0, 0);
				footbaseL.rotationPointX -= 2.5F;
				footbaseR.rotationPointX += 2.5F;
				footbaseL.rotateAngleX += 0.2F;
				footbaseL.rotateAngleY += 0.2F;
				footbaseR.rotateAngleX += 0.2F;
				footbaseR.rotateAngleY -= 0.2F;
				footbaseL.render(0.0625F);
				footbaseR.render(0.0625F);
				break;
		}
	}
}
