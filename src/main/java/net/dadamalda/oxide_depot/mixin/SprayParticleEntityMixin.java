package net.dadamalda.oxide_depot.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.ninni.dye_depot.block.DyeBasketBlock;
import com.ninni.dye_depot.registry.DDDyes;
import com.ordana.oxide.blocks.PaintBlock;
import com.ordana.oxide.entities.SprayParticleEntity;
import com.ordana.oxide.reg.ModBlocks;
import net.dadamalda.oxide_depot.ODBlocks;
import net.dadamalda.oxide_depot.ODConfig;
import net.mehvahdjukaar.moonlight.api.fluids.SoftFluid;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SprayParticleEntity.class)
public class SprayParticleEntityMixin {
    @ModifyReturnValue(method = "getDye", at = @At("RETURN"))
    private DyeColor getDye(DyeColor original, SoftFluid fluid) {
        if(original != DyeColor.WHITE) return original;
        int colour = fluid.getTintColor();
        return switch(colour) {
            case 0x7B2713 -> DDDyes.MAROON.get();
            case 0xFF5E64 -> DDDyes.ROSE.get();
            case 0xDF7758 -> DDDyes.CORAL.get();
            case 0x331E57 -> DDDyes.INDIGO.get();
            case 0x153D64 -> DDDyes.NAVY.get();
            case 0x4C5E86 -> DDDyes.SLATE.get();
            case 0x8C8F2A -> DDDyes.OLIVE.get();
            case 0xD7AF00 -> DDDyes.AMBER.get();
            case 0xE1D5A3 -> DDDyes.BEIGE.get();
            case 0x2F7B67 -> DDDyes.TEAL.get();
            case 0x38CE7D -> DDDyes.MINT.get();
            case 0x5EF0CC -> DDDyes.AQUA.get();
            case 0x255714 -> DDDyes.VERDANT.get();
            case 0x32A326 -> DDDyes.FOREST.get();
            case 0xCF6121 -> DDDyes.GINGER.get();
            case 0xF49C5D -> DDDyes.TAN.get();
            default -> original;
        };
    }

    @ModifyReturnValue(method = "getPaint", at = @At("RETURN"))
    private Block getPaint(Block original, SoftFluid fluid) {
        if(original != ModBlocks.WHITE_PAINT.get()) return original;
        DyeColor dye = getDye(DyeColor.WHITE, fluid);
        DeferredBlock<PaintBlock> block = ODBlocks.PAINT.getOrDefault(dye, null);
        if(block == null) return original;
        return block.get();
    }

    @ModifyReturnValue(method = "getCorrugatedIron", at = @At("RETURN"))
    private Block getCorrugatedIron(Block original, BlockState state, SoftFluid fluid) {
        if(original != ModBlocks.WHITE_CORRUGATED_IRON.get()) return original;
        DyeColor dye = getDye(DyeColor.WHITE, fluid);
        DeferredBlock<? extends Block> block = null;
        if(state.is(BlockTags.SLABS)) {
            block = ODBlocks.CORRUGATED_IRON_SLABS.getOrDefault(dye, null);
        } else if(state.is(BlockTags.STAIRS)) {
            block = ODBlocks.CORRUGATED_IRON_STAIRS.getOrDefault(dye, null);
        } else {
            block = ODBlocks.CORRUGATED_IRON.getOrDefault(dye, null);
        }
        if(block == null) return original;
        return block.get();
    }

    @WrapOperation(method = "placePaint", at = @At(value = "INVOKE", target = "Lnet/mehvahdjukaar/moonlight/api/set/BlocksColorAPI;changeColor(Lnet/minecraft/world/level/block/Block;Lnet/minecraft/world/item/DyeColor;)Lnet/minecraft/world/level/block/Block;"))
    private Block disableDyeBasketPainting(Block old, DyeColor newColor, Operation<Block> original) {
        if(
                ODConfig.disable_dye_basket_painting &&
                old instanceof DyeBasketBlock
        ) return null;
        return original.call(old, newColor);
    }
}
