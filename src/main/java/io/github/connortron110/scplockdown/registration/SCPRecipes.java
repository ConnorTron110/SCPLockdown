package io.github.connortron110.scplockdown.registration;

import io.github.connortron110.scplockdown.SCPLockdown;
import io.github.connortron110.scplockdown.level.recipe.SCP914Recipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SCPRecipes {
	public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, SCPLockdown.MOD_ID);

	public static final Supplier<RecipeSerializer<SCP914Recipe>> SCP914_REFINING_SERIALIZER = RECIPE_SERIALIZERS.register("scp914", () -> SCP914Recipe.Serializer.INSTANCE);
}
