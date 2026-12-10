package fiskfille.tf.client.model.tools;

import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.Vec3;

public class TexturedQuadPartial {
	private PositionTextureVertex[] vertexPositions;

	public TexturedQuadPartial(final PositionTextureVertex[] vertices) {
		vertexPositions = vertices;
	}

	public TexturedQuadPartial(final PositionTextureVertex[] vertices, final double f, final double f1, final double f2, final double f3, final double width, final double height) {
		this(vertices);
		vertices[0] = vertices[0].setTexturePosition((float) (f2 / width), (float) (f1 / height));
		vertices[1] = vertices[1].setTexturePosition((float) (f / width), (float) (f1 / height));
		vertices[2] = vertices[2].setTexturePosition((float) (f / width), (float) (f3 / height));
		vertices[3] = vertices[3].setTexturePosition((float) (f2 / width), (float) (f3 / height));
	}

	public void flipFace() {
		final PositionTextureVertex[] vertex = new PositionTextureVertex[vertexPositions.length];

		for(int i = 0; i < vertexPositions.length; ++i) {
			vertex[i] = vertexPositions[vertexPositions.length - i - 1];
		}

		vertexPositions = vertex;
	}

	public void draw(final Tessellator tessellator, final double f) {
		final Vec3 vec3 = vertexPositions[1].vector3D.subtract(vertexPositions[0].vector3D);
		final Vec3 vec31 = vertexPositions[1].vector3D.subtract(vertexPositions[2].vector3D);
		final Vec3 vec32 = vec31.crossProduct(vec3).normalize();

		tessellator.startDrawingQuads();
		tessellator.setNormal((float) vec32.xCoord, (float) vec32.yCoord, (float) vec32.zCoord);

		for(int i = 0; i < 4; ++i) {
			final PositionTextureVertex vertex = vertexPositions[i];
			tessellator.addVertexWithUV(vertex.vector3D.xCoord * f, vertex.vector3D.yCoord * f, vertex.vector3D.zCoord * f, vertex.texturePositionX, vertex.texturePositionY);
		}

		tessellator.draw();
	}
}
