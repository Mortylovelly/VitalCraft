package com.mortylovelly.vitalcraft;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(VitalCraft.MOD_ID)
public class VitalCraft {
    public static final String MOD_ID = "vitalcraft";

    public VitalCraft() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModEffects.EFFECTS.register(bus);
        ModCapabilities.register(bus);
    }
}
