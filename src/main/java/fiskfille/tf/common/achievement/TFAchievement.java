package fiskfille.tf.common.achievement;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.Achievement;

public class TFAchievement extends Achievement {
	private ItemStack displayItem;

	public TFAchievement(final String name, final int x, final int y, final Achievement parent) {
		super("achievement.tf." + name, "tf." + name, x, y, Items.fish, parent);
	}

	public void setDisplayItem(final ItemStack itemstack) {
		displayItem = itemstack;
	}

	public ItemStack getDisplayItem() {
		return displayItem;
	}
}
