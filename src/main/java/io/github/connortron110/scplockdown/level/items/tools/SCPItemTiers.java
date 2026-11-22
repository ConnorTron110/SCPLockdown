package io.github.connortron110.scplockdown.level.items.tools;

import io.github.connortron110.scplockdown.registration.SCPItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public abstract class SCPItemTiers {
	public static final SimpleTier SCP143 = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 16F, 6F, 0, () -> Ingredient.of(SCPItems.SCP143_INGOT));
}
