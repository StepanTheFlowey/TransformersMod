package fiskfille.tf.client.model.tools;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.Arrays;

public class ModelRendererTF extends MowzieModelRenderer {
	private final ArrayList<ModelRenderer> hideUntil = new ArrayList<>();

	public ModelRendererTF(final ModelBase modelBase, final String name) {
		super(modelBase, name);
	}

	public ModelRendererTF(final ModelBase modelBase, final int x, final int y) {
		super(modelBase, x, y);
	}

	public ModelRendererTF(final ModelBase modelBase) {
		super(modelBase);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void render(final float f) {
		if(!isHidden && showModel) {
			GL11.glPushMatrix();

			if(!compiled && hideUntil.isEmpty()) {
				compileDisplayList(f);
			}

			GL11.glTranslatef(rotationPointX * f, rotationPointY * f, rotationPointZ * f);
			GL11.glTranslatef(offsetX, offsetY, offsetZ);
			GL11.glScalef(scaleX, scaleY, scaleZ);

			if(rotateAngleZ != 0) {
				GL11.glRotatef(rotateAngleZ * (180 / (float) Math.PI), 0, 0, 1);
			}
			if(rotateAngleY != 0) {
				GL11.glRotatef(rotateAngleY * (180 / (float) Math.PI), 0, 1, 0);
			}
			if(rotateAngleX != 0) {
				GL11.glRotatef(rotateAngleX * (180 / (float) Math.PI), 1, 0, 0);
			}

			renderThis();
			renderChildren(f);

			GL11.glPopMatrix();
		}
	}

	protected void renderThis() {
		if(hideUntil.isEmpty()) {
			GL11.glCallList(displayList);
		}
	}

	protected void renderChildren(final float f) {
		if(childModels != null) {
			for(final Object childModel : childModels) {
				final ModelRendererTF model = (ModelRendererTF) childModel;

				model.hideUntil.clear();
				if(!hideUntil.contains(model)) {
					model.hideUntil.addAll(hideUntil);
				}

				model.render(f);
			}
		}
	}

	public void hideUntil(final ModelRenderer... modelRenderers) {
		if(modelRenderers.length == 0) {
			hideUntil.clear();

			if(childModels != null) {
				for(final Object childModel : childModels) {
					((ModelRendererTF) childModel).hideUntil();
				}
			}

			return;
		}

		hideUntil.addAll(Arrays.asList(modelRenderers));
	}
}
