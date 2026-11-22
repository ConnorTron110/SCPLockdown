package io.github.connortron110.scplockdown.level.items.tools;

import io.github.connortron110.scplockdown.SCPLockdown;
import io.github.connortron110.scplockdown.registration.SCPItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public abstract class SCPArmorMaterials {
	public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, SCPLockdown.MOD_ID);

	public static final Holder<ArmorMaterial> SCP143 = ARMOR_MATERIALS.register("scp143", () -> new ArmorMaterial(
			Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
				map.put(ArmorItem.Type.HELMET, 2);
				map.put(ArmorItem.Type.CHESTPLATE, 4);
				map.put(ArmorItem.Type.LEGGINGS, 3);
				map.put(ArmorItem.Type.BOOTS, 1);
				map.put(ArmorItem.Type.BODY, 5);
			}),
			20,
			SoundEvents.ARMOR_EQUIP_IRON,
			() -> Ingredient.of(SCPItems.SCP143_INGOT),
			List.of(
					new ArmorMaterial.Layer(
							ResourceLocation.fromNamespaceAndPath(SCPLockdown.MOD_ID, "scp143")
					)
			),
			0.5F,
			0
	));

	public static final Holder<ArmorMaterial> SCP148 = ARMOR_MATERIALS.register("scp148", () -> new ArmorMaterial(
			Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
				map.put(ArmorItem.Type.HELMET, 3);
				map.put(ArmorItem.Type.CHESTPLATE, 6);
				map.put(ArmorItem.Type.LEGGINGS, 5);
				map.put(ArmorItem.Type.BOOTS, 2);
				map.put(ArmorItem.Type.BODY, 7);
			}),
			25,
			SoundEvents.ARMOR_EQUIP_IRON,
			() -> Ingredient.of(SCPItems.SCP148_INGOT),
			List.of(
					new ArmorMaterial.Layer(
							ResourceLocation.fromNamespaceAndPath(SCPLockdown.MOD_ID, "scp148")
					)
			),
			0.5F,
			0
	));
}
