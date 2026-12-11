package io.github.connortron110.scplockdown.registration;

import io.github.connortron110.scplockdown.SCPLockdown;
import io.github.connortron110.scplockdown.level.inventory.CardWriterMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SCPMenuTypes {
	public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, SCPLockdown.MOD_ID);

	public static final Supplier<MenuType<CardWriterMenu>> CARD_WRITER = MENUS.register("card_writer", () -> IMenuTypeExtension.create(CardWriterMenu::new));
}
