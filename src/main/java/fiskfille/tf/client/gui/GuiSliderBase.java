package fiskfille.tf.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

import org.lwjgl.opengl.GL11;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiSliderBase extends GuiButton {
	public float percentage;
	public float prevPercentage;
	public boolean dragging;

	public GuiSliderBase(final int id, final int x, final int y, final int width, final int height, final String s) {
		super(id, x, y, width, height, s);
		percentage = 1.0F;
		prevPercentage = 1.0F;
	}

	@Override
	public int getHoverState(final boolean b) {
		return 0;
	}

	@Override
	protected void mouseDragged(final Minecraft mc, final int mouseX, final int mouseY) {
		if(visible) {
			if(dragging) {
				percentage = (float) (mouseX - (xPosition + 4)) / (float) (width - 8);

				if(percentage < 0.0F) {
					percentage = 0.0F;
				}

				if(percentage > 1.0F) {
					percentage = 1.0F;
				}
			}

			GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
			drawTexturedModalRect(xPosition + (int) (percentage * (width - 8)), yPosition, 0, 66, 4, 20);
			drawTexturedModalRect(xPosition + (int) (percentage * (width - 8)) + 4, yPosition, 196, 66, 4, 20);
		}
	}

	@Override
	public boolean mousePressed(final Minecraft mc, final int mouseX, final int mouseY) {
		if(super.mousePressed(mc, mouseX, mouseY)) {
			percentage = (float) (mouseX - (xPosition + 4)) / (float) (width - 8);

			if(percentage < 0.0F) {
				percentage = 0.0F;
			}

			if(percentage > 1.0F) {
				percentage = 1.0F;
			}

			dragging = true;
			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public void mouseReleased(final int mouseX, final int mouseY) {
		dragging = false;
	}
}
