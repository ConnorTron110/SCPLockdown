package io.github.connortron110.scplockdown.registration;

import io.github.connortron110.scplockdown.level.items.*;
import io.github.connortron110.scplockdown.level.items.biocontainer.SyringeItem;
import io.github.connortron110.scplockdown.level.items.biocontainer.VialItem;
import io.github.connortron110.scplockdown.level.items.tools.SCPArmorMaterials;
import io.github.connortron110.scplockdown.level.items.tools.SCPItemTiers;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

import static io.github.connortron110.scplockdown.SCPLockdown.MOD_ID;

public class SCPItems {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

	public static final DeferredItem<ScrewDriverItem> SCREWDRIVER = register("screwdriver", ScrewDriverItem::new);
	public static final DeferredItem<TothBrushItem> SCP063 = registerStacksTo("scp063", TothBrushItem::new, 1);
	public static final DeferredItem<WaterCanteenItem> SCP109 = registerStacksTo("scp109", WaterCanteenItem::new, 1);
	public static final DeferredItem<PanaceaPillItem> SCP500 = registerStacksTo("scp500", PanaceaPillItem::new, 47);	//	TODO Cure Player (Currently Cures Effects)

	public static final DeferredItem<Item> ASH = ITEMS.registerSimpleItem("ash");
	public static final DeferredItem<Item> BURNT_BONE = ITEMS.registerSimpleItem("burnt_bone");

	public static final DeferredItem<CardWriterItem> CARD_WRITER = register("card_writer", CardWriterItem::new);
	public static final DeferredItem<KeycardItem> KEYCARD = register("keycard", KeycardItem::new);

	//  FOOD Items
	public static final DeferredItem<SCPItem> PIZZA = registerStacksTo("pizza", properties -> new SCPItem(properties.food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).fast().build())), 12);
	public static final DeferredItem<CandyItem> RED_CANDY = register("red_candy", CandyItem::new);
	public static final DeferredItem<CandyItem> ORANGE_CANDY = register("orange_candy", CandyItem::new);
	public static final DeferredItem<CandyItem> YELLOW_CANDY = register("yellow_candy", CandyItem::new);
	public static final DeferredItem<CandyItem> GREEN_CANDY = register("green_candy", CandyItem::new);
	public static final DeferredItem<CandyItem> BLUE_CANDY = register("blue_candy", CandyItem::new);
	public static final DeferredItem<CandyItem> PURPLE_CANDY = register("purple_candy", CandyItem::new);

	public static final DeferredItem<Item> RODENT_TAIL = ITEMS.registerSimpleItem("rodent_tail");

	public static final DeferredItem<VialItem> VIAL = registerStacksTo("vial", VialItem::new, 1);
	public static final DeferredItem<SyringeItem> SYRINGE = registerStacksTo("syringe", SyringeItem::new, 1);
	public static final DeferredItem<Item> PUTRID_FLESH = register("putrid_flesh", Item::new);

	//	TODO 008 Multiple Entity Egg

	public static final DeferredItem<SCP005Item> SCP005 = register("scp005", SCP005Item::new);

	public static final DeferredItem<SCP035MaskItem> SCP035_MASK = registerStacksTo("scp035_mask", SCP035MaskItem::new, 1);

	public static final DeferredItem<SCP143PetalItem> SCP143_PETALS = register("scp143_petals", SCP143PetalItem::new);
	public static final DeferredItem<Item> SCP143_PROCESSED_LOG = ITEMS.registerSimpleItem("scp143_processed_log");
	public static final DeferredItem<Item> SCP143_INGOT = ITEMS.registerSimpleItem("scp143_ingot");
	public static final DeferredItem<SwordItem> SCP143_SWORD = register("scp143_sword", () -> new SwordItem(SCPItemTiers.SCP143, new Item.Properties().attributes(SwordItem.createAttributes(SCPItemTiers.SCP143, 1F, 1F))));
	public static final DeferredItem<AxeItem> SCP143_AXE = register("scp143_axe", () -> new AxeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(AxeItem.createAttributes(SCPItemTiers.SCP143, 1F, 1F))));
	public static final DeferredItem<PickaxeItem> SCP143_PICKAXE = register("scp143_pickaxe", () -> new PickaxeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(PickaxeItem.createAttributes(SCPItemTiers.SCP143, 1F, 1F))));
	public static final DeferredItem<ShovelItem> SCP143_SHOVEL = register("scp143_shovel", () -> new ShovelItem(SCPItemTiers.SCP143, new Item.Properties().attributes(ShovelItem.createAttributes(SCPItemTiers.SCP143, 1F, 1F))));
	public static final DeferredItem<HoeItem> SCP143_HOE = register("scp143_hoe", () -> new HoeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(HoeItem.createAttributes(SCPItemTiers.SCP143, 1F, 1F))));
	public static final DeferredItem<ArmorItem> SCP143_HELMET = register("scp143_helmet", () -> new ArmorItem(SCPArmorMaterials.SCP143, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(3))));
	public static final DeferredItem<ArmorItem> SCP143_CHESTPLATE = register("scp143_chestplate", () -> new ArmorItem(SCPArmorMaterials.SCP143, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(3))));
	public static final DeferredItem<ArmorItem> SCP143_LEGGINGS = register("scp143_leggings", () -> new ArmorItem(SCPArmorMaterials.SCP143, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(3))));
	public static final DeferredItem<ArmorItem> SCP143_BOOTS = register("scp143_boots", () -> new ArmorItem(SCPArmorMaterials.SCP143, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(3))));

	public static final DeferredItem<Item> SCP148_INGOT = ITEMS.registerSimpleItem("scp148_ingot");
	public static final DeferredItem<SwordItem> SCP148_SWORD = register("scp148_sword", () -> new SwordItem(SCPItemTiers.SCP143, new Item.Properties().attributes(SwordItem.createAttributes(SCPItemTiers.SCP143, 6F, 1.6F))));
	public static final DeferredItem<AxeItem> SCP148_AXE = register("scp148_axe", () -> new AxeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(AxeItem.createAttributes(SCPItemTiers.SCP143, 3.5F, 1.4F))));
	public static final DeferredItem<PickaxeItem> SCP148_PICKAXE = register("scp148_pickaxe", () -> new PickaxeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(PickaxeItem.createAttributes(SCPItemTiers.SCP143, 4F, 1.2F))));
	public static final DeferredItem<ShovelItem> SCP148_SHOVEL = register("scp148_shovel", () -> new ShovelItem(SCPItemTiers.SCP143, new Item.Properties().attributes(ShovelItem.createAttributes(SCPItemTiers.SCP143, 5F, 1F))));
	public static final DeferredItem<HoeItem> SCP148_HOE = register("scp148_hoe", () -> new HoeItem(SCPItemTiers.SCP143, new Item.Properties().attributes(HoeItem.createAttributes(SCPItemTiers.SCP143, 1F, 3.5F))));
	public static final DeferredItem<SCP148ArmorItem> SCP148_HELMET = register("scp148_helmet", () -> new SCP148ArmorItem(SCPArmorMaterials.SCP148, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(3))));

	public static <I extends Item> DeferredItem<I> register(String name, Supplier<I> builder) {
		return ITEMS.register(name, builder);
	}

	public static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, I> builder, Item.Properties properties) {
		return ITEMS.registerItem(name, builder, properties);
	}

	public static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, I> builder) {
		return ITEMS.registerItem(name, builder);
	}

	private static <I extends Item> DeferredItem<I> registerStacksTo(String name, Function<Item.Properties, I> builder, int maxStackSize) {
		return ITEMS.registerItem(name, builder, new Item.Properties().stacksTo(maxStackSize));
	}
}
