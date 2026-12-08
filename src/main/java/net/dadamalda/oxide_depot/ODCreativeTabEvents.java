package net.dadamalda.oxide_depot;

import com.ninni.dye_depot.registry.DDDyes;
import com.ordana.oxide.configs.CommonConfigs;
import com.ordana.oxide.reg.ModBlocks;
import com.ordana.oxide.reg.ModCreativeTab;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = Oxide_depot.MODID)
public class ODCreativeTabEvents {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (
                (
                    !CommonConfigs.General.CREATIVE_TAB.get() &&
                    (
                        event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS || event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS
                    )
                ) || (
                    CommonConfigs.General.CREATIVE_TAB.get() &&
                    event.getTabKey() == ModCreativeTab.MOD_TAB.getKey()
                )
        ) {
            insertAfter(
                    event, DDDyes.ROSE,
                    ModBlocks.BROWN_CORRUGATED_IRON,
                    ModBlocks.BROWN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.BROWN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.MAROON,
                    ModBlocks.BROWN_CORRUGATED_IRON,
                    ModBlocks.BROWN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.BROWN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_BROWN_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.GINGER,
                    ModBlocks.RED_CORRUGATED_IRON,
                    ModBlocks.RED_CORRUGATED_IRON_STAIRS,
                    ModBlocks.RED_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.CORAL,
                    ModBlocks.RED_CORRUGATED_IRON,
                    ModBlocks.RED_CORRUGATED_IRON_STAIRS,
                    ModBlocks.RED_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_RED_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.BEIGE,
                    ModBlocks.ORANGE_CORRUGATED_IRON,
                    ModBlocks.ORANGE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.ORANGE_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.TAN,
                    ModBlocks.ORANGE_CORRUGATED_IRON,
                    ModBlocks.ORANGE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.ORANGE_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_ORANGE_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.AMBER,
                    ModBlocks.YELLOW_CORRUGATED_IRON,
                    ModBlocks.YELLOW_CORRUGATED_IRON_STAIRS,
                    ModBlocks.YELLOW_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.OLIVE,
                    ModBlocks.YELLOW_CORRUGATED_IRON,
                    ModBlocks.YELLOW_CORRUGATED_IRON_STAIRS,
                    ModBlocks.YELLOW_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_YELLOW_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.FOREST,
                    ModBlocks.LIME_CORRUGATED_IRON,
                    ModBlocks.LIME_CORRUGATED_IRON_STAIRS,
                    ModBlocks.LIME_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_LIME_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_LIME_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_LIME_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.TEAL,
                    ModBlocks.GREEN_CORRUGATED_IRON,
                    ModBlocks.GREEN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.GREEN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.VERDANT,
                    ModBlocks.GREEN_CORRUGATED_IRON,
                    ModBlocks.GREEN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.GREEN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_GREEN_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.MINT,
                    ModBlocks.CYAN_CORRUGATED_IRON,
                    ModBlocks.CYAN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.CYAN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.AQUA,
                    ModBlocks.CYAN_CORRUGATED_IRON,
                    ModBlocks.CYAN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.CYAN_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_CYAN_CORRUGATED_IRON_SLAB
            );

            insertAfter(
                    event, DDDyes.INDIGO,
                    ModBlocks.BLUE_CORRUGATED_IRON,
                    ModBlocks.BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.BLUE_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.SLATE,
                    ModBlocks.BLUE_CORRUGATED_IRON,
                    ModBlocks.BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.BLUE_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_SLAB
            );
            insertAfter(
                    event, DDDyes.NAVY,
                    ModBlocks.BLUE_CORRUGATED_IRON,
                    ModBlocks.BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.BLUE_CORRUGATED_IRON_SLAB,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_STAIRS,
                    ModBlocks.WEATHERED_BLUE_CORRUGATED_IRON_SLAB
            );
        }
    }

    private static void insertAfter(
            BuildCreativeModeTabContentsEvent event,
            DDDyes dye,
            Supplier<Block> cleanBefore,
            Supplier<Block> cleanStairsBefore,
            Supplier<Block> cleanSlabBefore,
            Supplier<Block> weatheredBefore,
            Supplier<Block> weatheredStairsBefore,
            Supplier<Block> weatheredSlabBefore
    ) {
        event.insertAfter(
                new ItemStack(cleanBefore.get()),
                new ItemStack(ODBlocks.CORRUGATED_IRON.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
        event.insertAfter(
                new ItemStack(cleanStairsBefore.get()),
                new ItemStack(ODBlocks.CORRUGATED_IRON_STAIRS.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
        event.insertAfter(
                new ItemStack(cleanSlabBefore.get()),
                new ItemStack(ODBlocks.CORRUGATED_IRON_SLABS.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
        if(event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) return;
        event.insertAfter(
                new ItemStack(weatheredBefore.get()),
                new ItemStack(ODBlocks.WEATHERED_CORRUGATED_IRON.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
        event.insertAfter(
                new ItemStack(weatheredStairsBefore.get()),
                new ItemStack(ODBlocks.WEATHERED_CORRUGATED_IRON_STAIRS.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
        event.insertAfter(
                new ItemStack(weatheredSlabBefore.get()),
                new ItemStack(ODBlocks.WEATHERED_CORRUGATED_IRON_SLABS.get(dye.get())),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
    }
}
