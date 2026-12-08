package net.dadamalda.oxide_depot.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ordana.oxide.blocks.rusty.Rustable;
import net.dadamalda.oxide_depot.ODRustables;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(Rustable.class)
public interface RustableMixin {
    @ModifyReturnValue(method = "getIncreasedRustBlock", at = @At("RETURN"))
    private static Optional<Block> getIncreasedRustBlock(Optional<Block> original, Block block) {
        if(original.isPresent()) return original;
        Block nextStage = ODRustables.EXTRA_RUSTABLES.getOrDefault(block, null);
        if(nextStage != null) return Optional.of(nextStage);
        return original;
    }
}
