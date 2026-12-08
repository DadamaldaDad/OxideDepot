package net.dadamalda.oxide_depot;

import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ODItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Oxide_depot.MODID);

    public static void registerBlockItem(DeferredBlock<? extends Block> block) {
        ITEMS.registerSimpleBlockItem(block);
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
