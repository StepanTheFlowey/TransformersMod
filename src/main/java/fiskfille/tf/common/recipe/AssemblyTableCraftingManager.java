package fiskfille.tf.common.recipe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.block.Block;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;

import com.google.common.collect.Maps;

public class AssemblyTableCraftingManager {
	private static final AssemblyTableCraftingManager instance = new AssemblyTableCraftingManager();
	private final List recipes = new ArrayList();

	public static AssemblyTableCraftingManager getInstance() {
		return instance;
	}

	public AssemblyTableRecipe addRecipe(final ItemStack result, final ItemStack[] dyes, final Object... ingredients) {
		String s = "";
		int i = 0;
		int j = 0;
		int k = 0;

		if(ingredients[i] instanceof String[]) {
			final String[] astring = (String[]) ingredients[i++];

			for(final String s1 : astring) {
				++k;
				j = s1.length();
				s = s + s1;
			}
		}
		else {
			while(ingredients[i] instanceof String) {
				final String s2 = (String) ingredients[i++];
				++k;
				j = s2.length();
				s = s + s2;
			}
		}

		final HashMap hashmap;

		for(hashmap = new HashMap(); i < ingredients.length; i += 2) {
			final Character character = (Character) ingredients[i];
			ItemStack itemstack1 = null;

			if(ingredients[i + 1] instanceof Item) {
				itemstack1 = new ItemStack((Item) ingredients[i + 1]);
			}
			else if(ingredients[i + 1] instanceof Block) {
				itemstack1 = new ItemStack((Block) ingredients[i + 1], 1, 32767);
			}
			else if(ingredients[i + 1] instanceof ItemStack) {
				itemstack1 = (ItemStack) ingredients[i + 1];
			}
			else if(ingredients[i + 1] instanceof ItemStack[]) {
				itemstack1 = ((ItemStack[]) ingredients[i + 1])[1];
			}

			hashmap.put(character, itemstack1);
		}

		final ItemStack[] itemstacks = new ItemStack[j * k];

		for(int i1 = 0; i1 < j * k; ++i1) {
			final char c = s.charAt(i1);

			if(hashmap.containsKey(c)) {
				itemstacks[i1] = ((ItemStack) hashmap.get(c)).copy();
			}
			else {
				itemstacks[i1] = null;
			}
		}

		final ItemStack[] aitemstack = new ItemStack[3];

		for(int l = 0; l < dyes.length; ++l) {
			aitemstack[l] = dyes[l];
		}

		final AssemblyTableRecipe recipe = new AssemblyTableRecipe(j, k, itemstacks, aitemstack, result);
		recipes.add(recipe);

		return recipe;
	}

	public ItemStack findMatchingRecipe(final InventoryCrafting inventory, final World world) {
		ItemStack itemstack = null;
		ItemStack itemstack1 = null;
		int i = 0;
		int j;

		for(j = 0; j < inventory.getSizeInventory(); ++j) {
			final ItemStack itemstack2 = inventory.getStackInSlot(j);

			if(itemstack2 != null) {
				if(i == 0) {
					itemstack = itemstack2;
				}

				if(i == 1) {
					itemstack1 = itemstack2;
				}

				++i;
			}
		}

		if(i == 2 && itemstack.getItem() == itemstack1.getItem() && itemstack.stackSize == 1 && itemstack1.stackSize == 1 && itemstack.getItem().isRepairable()) {
			final Item item = itemstack.getItem();
			final int j1 = item.getMaxDamage() - itemstack.getItemDamageForDisplay();
			final int k = item.getMaxDamage() - itemstack1.getItemDamageForDisplay();
			final int l = j1 + k + item.getMaxDamage() * 5 / 100;
			int i1 = item.getMaxDamage() - l;

			if(i1 < 0) {
				i1 = 0;
			}

			return new ItemStack(itemstack.getItem(), 1, i1);
		}
		else {
			for(j = 0; j < recipes.size(); ++j) {
				final IRecipe irecipe = (IRecipe) recipes.get(j);

				if(irecipe.matches(inventory, world)) {
					return irecipe.getCraftingResult(inventory);
				}
			}

			return null;
		}
	}

	public Map<Integer, Integer> getDecrMap(final ItemStack result) {
		final Map<Integer, Integer> map = Maps.newHashMap();

		for(final IRecipe recipe : (List<IRecipe>) getRecipeList()) {
			final ItemStack itemstack = recipe.getRecipeOutput();

			if(itemstack != null && result != null && itemstack.getItem() == result.getItem() && itemstack.getItemDamage() == result.getItemDamage()) {
				final AssemblyTableRecipe recipe1 = (AssemblyTableRecipe) recipe;

				for(int i = 0; i < recipe1.recipeItems.length; ++i) {
					final ItemStack itemstack1 = recipe1.recipeItems[i];

					if(itemstack1 != null) {
						map.put(i, itemstack1.stackSize);
					}
				}

				final int[] aint = {0, 4, 20};

				for(int i = 0; i < recipe1.recipeDyes.length; ++i) {
					final ItemStack itemstack1 = recipe1.recipeDyes[i];

					if(itemstack1 != null) {
						map.put(aint[i], itemstack1.stackSize);
					}
				}
			}
		}

		return map;
	}

	public List getRecipeList() {
		return recipes;
	}
}
