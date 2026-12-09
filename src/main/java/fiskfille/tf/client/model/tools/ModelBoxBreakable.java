package fiskfille.tf.client.model.tools;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.Tessellator;

public class ModelBoxBreakable extends ModelBox {
	private final TexturedQuad[] quadList;

	public final ModelRendererBreakable model;

	public ModelBoxBreakable(final ModelRendererBreakable modelRenderer, final int textureX, final int textureY, float x, float y, float z, final int width, final int height, final int depth, final float mcScale) {
		super(modelRenderer, textureX, textureY, x, y, z, width, height, depth, mcScale);
		model = modelRenderer;
		quadList = new TexturedQuad[6];

		float x2 = x + width;
		float y2 = y + height;
		float z2 = z + depth;
		x -= mcScale;
		y -= mcScale;
		z -= mcScale;
		x2 += mcScale;
		y2 += mcScale;
		z2 += mcScale;

		final PositionTextureVertex positiontexturevertex7 = new PositionTextureVertex(x, y, z, 0, 0);
		final PositionTextureVertex positiontexturevertex = new PositionTextureVertex(x2, y, z, 0, 8);
		final PositionTextureVertex positiontexturevertex1 = new PositionTextureVertex(x2, y2, z, 8, 8);
		final PositionTextureVertex positiontexturevertex2 = new PositionTextureVertex(x, y2, z, 8, 0);
		final PositionTextureVertex positiontexturevertex3 = new PositionTextureVertex(x, y, z2, 0, 0);
		final PositionTextureVertex positiontexturevertex4 = new PositionTextureVertex(x2, y, z2, 0, 8);
		final PositionTextureVertex positiontexturevertex5 = new PositionTextureVertex(x2, y2, z2, 8, 8);
		final PositionTextureVertex positiontexturevertex6 = new PositionTextureVertex(x, y2, z2, 8, 0);
		final int textureSize = 16;
		quadList[0] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex4, positiontexturevertex, positiontexturevertex1, positiontexturevertex5}, textureX + depth + width, textureY + depth, textureX + depth + width + depth, textureY + depth + height, textureSize, textureSize);
		quadList[1] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex7, positiontexturevertex3, positiontexturevertex6, positiontexturevertex2}, textureX, textureY + depth, textureX + depth, textureY + depth + height, textureSize, textureSize);
		quadList[2] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex4, positiontexturevertex3, positiontexturevertex7, positiontexturevertex}, textureX + depth, textureY, textureX + depth + width, textureY + depth, textureSize, textureSize);
		quadList[3] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex1, positiontexturevertex2, positiontexturevertex6, positiontexturevertex5}, textureX + depth + width, textureY + depth, textureX + depth + width + width, textureY, textureSize, textureSize);
		quadList[4] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex, positiontexturevertex7, positiontexturevertex2, positiontexturevertex1}, textureX + depth, textureY + depth, textureX + depth + width, textureY + depth + height, textureSize, textureSize);
		quadList[5] = new TexturedQuad(new PositionTextureVertex[]{positiontexturevertex3, positiontexturevertex4, positiontexturevertex5, positiontexturevertex6}, textureX + depth + width + depth, textureY + depth, textureX + depth + width + depth + width, textureY + depth + height, textureSize, textureSize);
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void render(final Tessellator tessellator, final float f) {
		if(model.breaking) {
			for(final TexturedQuad texturedQuad : quadList) {
				texturedQuad.draw(tessellator, f);
			}
		}
		else {
			super.render(tessellator, f);
		}
	}
}
