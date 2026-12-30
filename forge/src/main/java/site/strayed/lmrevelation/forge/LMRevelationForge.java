package site.strayed.lmrevelation.forge;

import site.strayed.lmrevelation.LMRevelation;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(LMRevelation.MOD_ID)
public final class LMRevelationForge {
    public LMRevelationForge() {
        // Submit our event bus to let Architectury API register our content on the right time.
        EventBuses.registerModEventBus(LMRevelation.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());

        // Run our common setup.
        LMRevelation.init();
    }
}
