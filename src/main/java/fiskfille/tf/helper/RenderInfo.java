package fiskfille.tf.helper;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.util.IIcon;

public final class RenderInfo {
	public double minX = 0D;
	public double minY = 0D;
	public double minZ = 0D;
	public double maxX = 1D;
	public double maxY = 1D;
	public double maxZ = 1D;
	public Block baseBlock = Blocks.sand;
	public IIcon texture = null;
	public IIcon[] textureArray = null;
	public final boolean[] renderSide = new boolean[]{true, true, true, true, true, true};

	public IIcon getBlockTextureFromSide(final int i) {
		if(texture != null) {
			return texture;
		}

		int index = i;

		if(textureArray == null || textureArray.length == 0) {
			return baseBlock.getBlockTextureFromSide(index);
		}
		else {
			if(index >= textureArray.length) {
				index = 0;
			}

			return textureArray[index];
		}
	}

	public void renderBlock(final RenderBlocks renderBlocks) {
		final Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();

		renderBlocks.setRenderBounds(minX, minY, minZ, maxX, maxY, maxZ);

		if(renderSide[0]) {
			tessellator.setNormal(0, -1, 0);
			renderBlocks.renderFaceYNeg(baseBlock, 0, 0, 0, getBlockTextureFromSide(0));
		}
		if(renderSide[1]) {
			tessellator.setNormal(0, 1, 0);
			renderBlocks.renderFaceYPos(baseBlock, 0, 0, 0, getBlockTextureFromSide(1));
		}
		if(renderSide[2]) {
			tessellator.setNormal(0, 0, -1);
			renderBlocks.renderFaceZNeg(baseBlock, 0, 0, 0, getBlockTextureFromSide(2));
		}
		if(renderSide[3]) {
			tessellator.setNormal(0, 0, 1);
			renderBlocks.renderFaceZPos(baseBlock, 0, 0, 0, getBlockTextureFromSide(3));
		}
		if(renderSide[4]) {
			tessellator.setNormal(-1, 0, 0);
			renderBlocks.renderFaceXNeg(baseBlock, 0, 0, 0, getBlockTextureFromSide(4));
		}
		if(renderSide[5]) {
			tessellator.setNormal(1, 0, 0);
			renderBlocks.renderFaceXPos(baseBlock, 0, 0, 0, getBlockTextureFromSide(5));
		}

		tessellator.draw();
	}
}
