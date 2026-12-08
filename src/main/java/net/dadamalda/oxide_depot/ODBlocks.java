package net.dadamalda.oxide_depot;

import com.ninni.dye_depot.registry.DDDyes;
import com.ordana.oxide.blocks.PaintBlock;
import com.ordana.oxide.blocks.rusty.Rustable;
import com.ordana.oxide.blocks.rusty.RustableCorrugatedIronBlock;
import com.ordana.oxide.blocks.rusty.RustableRotatableSlabBlock;
import com.ordana.oxide.blocks.rusty.RustableStairsBlock;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;

public class ODBlocks {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Oxide_depot.MODID);

    public static final Map<DyeColor, DeferredBlock<RustableCorrugatedIronBlock>> CORRUGATED_IRON = new HashMap<>();
    public static final Map<DyeColor, DeferredBlock<RustableCorrugatedIronBlock>> WEATHERED_CORRUGATED_IRON = new HashMap<>();

    public static final Map<DyeColor, DeferredBlock<RustableStairsBlock>> CORRUGATED_IRON_STAIRS = new HashMap<>();
    public static final Map<DyeColor, DeferredBlock<RustableStairsBlock>> WEATHERED_CORRUGATED_IRON_STAIRS = new HashMap<>();

    public static final Map<DyeColor, DeferredBlock<RustableRotatableSlabBlock>> CORRUGATED_IRON_SLABS = new HashMap<>();
    public static final Map<DyeColor, DeferredBlock<RustableRotatableSlabBlock>> WEATHERED_CORRUGATED_IRON_SLABS = new HashMap<>();

    public static final Map<DyeColor, DeferredBlock<PaintBlock>> PAINT = new HashMap<>();

    static {
        for(DDDyes dye : DDDyes.values()) {
            CORRUGATED_IRON.put(dye.get(),
                    BLOCKS.register(
                            dye+"_corrugated_iron",
                            () -> new RustableCorrugatedIronBlock(
                                    Rustable.RustLevel.CLEAN,
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(CORRUGATED_IRON.get(dye.get()));
            WEATHERED_CORRUGATED_IRON.put(dye.get(),
                    BLOCKS.register(
                            "weathered_"+dye+"_corrugated_iron",
                            () -> new RustableCorrugatedIronBlock(
                                    Rustable.RustLevel.WEATHERED,
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(WEATHERED_CORRUGATED_IRON.get(dye.get()));

            CORRUGATED_IRON_STAIRS.put(dye.get(),
                    BLOCKS.register(
                            dye+"_corrugated_iron_stairs",
                            () -> new RustableStairsBlock(
                                    Rustable.RustLevel.CLEAN,
                                    () -> CORRUGATED_IRON.get(dye.get()).get(),
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(CORRUGATED_IRON_STAIRS.get(dye.get()));
            WEATHERED_CORRUGATED_IRON_STAIRS.put(dye.get(),
                    BLOCKS.register(
                            "weathered_"+dye+"_corrugated_iron_stairs",
                            () -> new RustableStairsBlock(
                                    Rustable.RustLevel.WEATHERED,
                                    () -> WEATHERED_CORRUGATED_IRON.get(dye.get()).get(),
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(WEATHERED_CORRUGATED_IRON_STAIRS.get(dye.get()));

            CORRUGATED_IRON_SLABS.put(dye.get(),
                    BLOCKS.register(
                            dye+"_corrugated_iron_slab",
                            () -> new RustableRotatableSlabBlock(
                                    Rustable.RustLevel.CLEAN,
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(CORRUGATED_IRON_SLABS.get(dye.get()));
            WEATHERED_CORRUGATED_IRON_SLABS.put(dye.get(),
                    BLOCKS.register(
                            "weathered_"+dye+"_corrugated_iron_slab",
                            () -> new RustableRotatableSlabBlock(
                                    Rustable.RustLevel.WEATHERED,
                                    BlockBehaviour.Properties
                                            .ofFullCopy(Blocks.IRON_BLOCK)
                                            .sound(SoundType.NETHERITE_BLOCK)
                                            .mapColor(dye.getMapColor())
                            )
                    )
            );
            ODItems.registerBlockItem(WEATHERED_CORRUGATED_IRON_SLABS.get(dye.get()));

            PAINT.put(dye.get(),
                    BLOCKS.register(
                            dye+"_paint",
                            () -> new PaintBlock(
                                    BlockBehaviour.Properties
                                            .of()
                                            .randomTicks()
                                            .replaceable()
                                            .noCollission()
                                            .instabreak()
                                            .pushReaction(PushReaction.DESTROY)
                                            .sound(SoundType.MUD).mapColor(dye.getMapColor())
                            )
                    )
            );
        }
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
