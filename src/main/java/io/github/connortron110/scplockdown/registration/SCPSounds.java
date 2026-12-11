
package io.github.connortron110.scplockdown.registration;

import io.github.connortron110.scplockdown.SCPLockdown;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SCPSounds {
	public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, SCPLockdown.MOD_ID);

	public static final Supplier<SoundEvent> KEYCARD_SUCCESS = register("keycard_success");
	public static final Supplier<SoundEvent> KEYCARD_FAIL = register("keycard_fail");
	public static final Supplier<SoundEvent> SLIDING_DOOR_OPEN = register("sliding_door_open");
	public static final Supplier<SoundEvent> SLIDING_DOOR_CLOSE = register("sliding_door_close");
	public static final Supplier<SoundEvent> MAGNETIZED_DOOR_OPEN = register("magnetized_door_open");
	public static final Supplier<SoundEvent> MAGNETIZED_DOOR_CLOSE = register("magnetized_door_close");
	public static final Supplier<SoundEvent> BLAST_DOOR_OPEN = register("blast_door_open");
	public static final Supplier<SoundEvent> BLAST_DOOR_CLOSE = register("blast_door_close");
	public static final Supplier<SoundEvent> CLOCK_TICKING = register("clockticking");
	public static final Supplier<SoundEvent> NECK_SNAP = register("neck_snap");

	public static final Supplier<SoundEvent> SCP009_SPREAD = register("scp009_spread");

	public static final Supplier<SoundEvent> SCP173_STEP = register("scp173_step");
	public static final Supplier<SoundEvent> SCP173_HURT = register("scp173_hurt");
	public static final Supplier<SoundEvent> SCP173_DEATH = register("scp173_death");

	public static final Supplier<SoundEvent> SCP914_REFINING_START = register("scp914_refining_start");
	public static final Supplier<SoundEvent> SCP914_REFINING = register("scp914_refining");
	public static final Supplier<SoundEvent> SCP914_REFINING_STOP = register("scp914_refining_stop");


	private static Supplier<SoundEvent> register(String name) {
		return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SCPLockdown.MOD_ID, name)));
	}
}
