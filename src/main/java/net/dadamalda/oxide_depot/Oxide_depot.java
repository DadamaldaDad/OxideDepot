package net.dadamalda.oxide_depot;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Oxide_depot.MODID)
public class Oxide_depot {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "oxide_depot";

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Oxide_depot(IEventBus modEventBus, ModContainer modContainer) {
        ODBlocks.register(modEventBus);
        ODItems.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.SERVER, ODConfig.SPEC);
    }
}
