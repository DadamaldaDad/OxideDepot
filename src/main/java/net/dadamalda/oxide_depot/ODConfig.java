package net.dadamalda.oxide_depot;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = Oxide_depot.MODID)
public class ODConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.BooleanValue DISABLE_DYE_BASKET_PAINTING = BUILDER
            .comment("If set to true, dye baskets can't be painted with the sprayer for balance reasons. Set to false to preserve vanilla behaviour.")
            .define("disable_dye_backet_painting", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    public static boolean disable_dye_basket_painting;

    @SubscribeEvent
    public static void load(ModConfigEvent event) {
        disable_dye_basket_painting = DISABLE_DYE_BASKET_PAINTING.get();
    }
}
