package net.dadamalda.oxide_depot;

import com.ninni.dye_depot.registry.DDDyes;
import com.ordana.oxide.reg.ModBlocks;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;

public class ODRustables {
    public static Map<Block, Block> EXTRA_RUSTABLES = new HashMap<>();

    static {
        for(DDDyes dye : DDDyes.values()) {
            EXTRA_RUSTABLES.put(
                    ODBlocks.CORRUGATED_IRON.get(dye.get()).get(),
                    ODBlocks.WEATHERED_CORRUGATED_IRON.get(dye.get()).get()
            );
            EXTRA_RUSTABLES.put(
                    ODBlocks.WEATHERED_CORRUGATED_IRON.get(dye.get()).get(),
                    ModBlocks.RUSTED_CORRUGATED_IRON.get()
            );

            EXTRA_RUSTABLES.put(
                    ODBlocks.CORRUGATED_IRON_STAIRS.get(dye.get()).get(),
                    ODBlocks.WEATHERED_CORRUGATED_IRON_STAIRS.get(dye.get()).get()
            );
            EXTRA_RUSTABLES.put(
                    ODBlocks.WEATHERED_CORRUGATED_IRON_STAIRS.get(dye.get()).get(),
                    ModBlocks.RUSTED_CORRUGATED_IRON_STAIRS.get()
            );

            EXTRA_RUSTABLES.put(
                    ODBlocks.CORRUGATED_IRON_SLABS.get(dye.get()).get(),
                    ODBlocks.WEATHERED_CORRUGATED_IRON_SLABS.get(dye.get()).get()
            );
            EXTRA_RUSTABLES.put(
                    ODBlocks.WEATHERED_CORRUGATED_IRON_SLABS.get(dye.get()).get(),
                    ModBlocks.RUSTED_CORRUGATED_IRON_SLAB.get()
            );
        }
    }
}
