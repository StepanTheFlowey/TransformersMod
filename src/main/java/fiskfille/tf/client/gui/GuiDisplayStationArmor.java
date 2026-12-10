package fiskfille.tf.client.gui;

import java.util.List;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

import com.google.common.collect.Lists;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fiskfille.tf.TransformersAPI;
import fiskfille.tf.TransformersMod;
import fiskfille.tf.client.gui.GuiHandlerTF.TFGui;
import fiskfille.tf.common.container.ContainerDisplayStationArmor;
import fiskfille.tf.common.network.MessageOpenGui;
import fiskfille.tf.common.network.base.TFNetworkManager;
import fiskfille.tf.common.tileentity.TileEntityDisplayStation;
import fiskfille.tf.common.transformer.base.Transformer;
import fiskfille.tf.helper.TFArmorHelper;
import fiskfille.tf.helper.TFHelper;
import fiskfille.tf.helper.TFRenderHelper;

@SideOnly(Side.CLIENT)
public class GuiDisplayStationArmor extends GuiContainer {
	private static final ResourceLocation guiTextures = new ResourceLocation(TransformersMod.modid, "textures/gui/container/display_station_armor.png");
	private final TileEntityDisplayStation tileentity;

	public GuiDisplayStationArmor(final InventoryPlayer inventoryPlayer, final TileEntityDisplayStation tile) {
		super(new ContainerDisplayStationArmor(inventoryPlayer, tile));
		tileentity = tile;
		ySize = 186;
	}

	@Override
	protected void keyTyped(final char c, final int key) {
		if(key == 1 || key == mc.gameSettings.keyBindInventory.getKeyCode()) {
			TFNetworkManager.networkWrapper.sendToServer(new MessageOpenGui(mc.thePlayer, TFGui.DISPLAY_STATION.guiId, tileentity.xCoord, tileentity.yCoord, tileentity.zCoord));
		}
	}

	@Override
	protected void drawGuiContainerForegroundLayer(final int mouseX, final int mouseY) {
		final String s = I18n.format(tileentity.getInventoryName());
		fontRendererObj.drawString(s, xSize / 2 - fontRendererObj.getStringWidth(s) / 2, 6, 4210752);
		fontRendererObj.drawString(I18n.format("container.inventory"), 8, ySize - 94, 4210752);
	}

	@Override
	protected void drawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		mc.getTextureManager().bindTexture(guiTextures);
		final int x = (width - xSize) / 2;
		final int y = (height - ySize) / 2;
		drawTexturedModalRect(x, y, 0, 0, xSize, ySize);

		final ContainerDisplayStationArmor container = (ContainerDisplayStationArmor) inventorySlots;
		final List<Transformer> list = Lists.newArrayList();

		for(int i = 0; i < 4; ++i) {
			final ItemStack itemstack = tileentity.getStackInSlot(i);
			final ItemStack itemstack1 = container.craftMatrix.getStackInSlot(i);

			if(itemstack != null) {
				final Transformer transformer = TFHelper.getTransformerFromArmor(itemstack);

				if(transformer != null && !list.contains(transformer)) {
					list.add(transformer);
				}

				if(itemstack1 != null) {
					final int amount = TFArmorHelper.getArmorValue(mc.thePlayer, itemstack1, i) - TFArmorHelper.getArmorValue(mc.thePlayer, new ItemStack(itemstack.getItem()), i);
					final String s = (amount < 0 ? EnumChatFormatting.DARK_RED : EnumChatFormatting.DARK_BLUE) + I18n.format(amount < 0 ? "gui.display_station.armor.neg" : "gui.display_station.armor", amount < 0 ? -amount : amount);

					fontRendererObj.drawString(s, x + 71, y + 22 + i * 18, -1);
				}
			}
		}

		Transformer transformer = TransformersAPI.getTransformers().get((mc.thePlayer.ticksExisted / 20) % TransformersAPI.getTransformers().size());

		if(list.size() == 1) {
			transformer = list.get(0);
		}

		if(transformer != null) {
			final Item[] items = {transformer.getHelmet(), transformer.getChestplate(), transformer.getLeggings(), transformer.getBoots()};
			final boolean prevColor = itemRender.renderWithColor;

			TFRenderHelper.setupRenderItemIntoGUI();
			GL11.glColor4f(0.6F, 0.6F, 0.6F, 0.25F);
			itemRender.renderWithColor = false;

			for(int i = 0; i < 4; ++i) {
				if(tileentity.getStackInSlot(i) == null) {
					itemRender.renderItemAndEffectIntoGUI(mc.fontRenderer, mc.getTextureManager(), new ItemStack(items[i], 1, 0), x + 25, y + 18 + i * 18);
				}
			}

			itemRender.renderWithColor = prevColor;
			GL11.glColor4f(1, 1, 1, 1);
			TFRenderHelper.finishRenderItemIntoGUI();
		}
	}
}
