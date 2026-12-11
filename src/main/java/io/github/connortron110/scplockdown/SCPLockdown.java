package io.github.connortron110.scplockdown;

import com.mojang.logging.LogUtils;
import io.github.connortron110.scplockdown.level.items.tools.SCPArmorMaterials;
import io.github.connortron110.scplockdown.registration.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(SCPLockdown.MOD_ID)
public class SCPLockdown {
	public static final Logger LOGGER = LogUtils.getLogger();
	public static final String MOD_ID = "scplockdown";

	public static SCPLockdown Instance;

	//public final RemappingWorldHook remappingWorldHook;

	public SCPLockdown(IEventBus modEventBus, ModContainer modContainer) {
		Instance = this;

		SCPEntities.ENTITY_TYPES.register(modEventBus);
		SCPArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
		SCPItems.ITEMS.register(modEventBus);
		SCPBlocks.BLOCKS.register(modEventBus);
		SCPCreativeTabs.TABS.register(modEventBus);
		SCPBlockEntities.BLOCK_ENTITIES.register(modEventBus);
		//SCPFluids.FLUIDS.register(bus);

		SCPMenuTypes.MENUS.register(modEventBus);
		SCPRecipes.RECIPE_SERIALIZERS.register(modEventBus);

		SCPSounds.SOUND_EVENTS.register(modEventBus);
		SCPEffects.EFFECTS.register(modEventBus);

		//  Stuff for config
		modContainer.registerConfig(ModConfig.Type.COMMON, LockdownConfig.COMMON_SPEC);
		modContainer.registerConfig(ModConfig.Type.CLIENT, LockdownConfig.CLIENT_SPEC);

		//FIXME Causes Client to brick world
		//remappingWorldHook = new RemappingWorldHook();
		//WorldPersistenceHooks.addHook(remappingWorldHook);
		//WorldPersistenceHooks.addHook(new RemappingWrappedFMLWrapperHook());
	}
}
