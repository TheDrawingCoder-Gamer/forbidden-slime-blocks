package net.fettlol.coloredslime.mixin;

import net.fettlol.coloredslime.blocks.ColoredHoneyBlock;
import net.fettlol.coloredslime.blocks.ColoredSlimeBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PistonStructureResolver.class, priority = 450)
public abstract class PistonHandlerMixin {

    @Inject(method = "isSticky", at = @At("HEAD"), cancellable = true)
    private static void isBlockSticky(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.getBlock() instanceof ColoredSlimeBlock  || state.getBlock() instanceof ColoredHoneyBlock) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "canStickToEachOther", at = @At("HEAD"), cancellable = true)
    private static void isAdjacentBlockStuck(BlockState blockState1, BlockState blockState2, CallbackInfoReturnable<Boolean> ci) {
        Block block1 = blockState1.getBlock();
        Block block2 = blockState2.getBlock();

        // Colored Slime Blocks do not stick to Slime, Honey or Colored Honey
        if (block1 instanceof ColoredSlimeBlock) {
            if (block2 == Blocks.SLIME_BLOCK || block2 == Blocks.HONEY_BLOCK || block2 instanceof ColoredHoneyBlock) {
                ci.setReturnValue(false);
            }
        }

        if (block2 instanceof ColoredSlimeBlock) {
            if (block1 == Blocks.SLIME_BLOCK || block1 == Blocks.HONEY_BLOCK || block2 instanceof ColoredHoneyBlock) {
                ci.setReturnValue(false);
            }
        }

        // Colored Honey Blocks do not stick to Slime, Honey or Colored Slime
        if (block1 instanceof ColoredHoneyBlock) {
            if (block2 == Blocks.SLIME_BLOCK || block2 == Blocks.HONEY_BLOCK || block2 instanceof ColoredSlimeBlock) {
                ci.setReturnValue(false);
            }
        }

        if (block2 instanceof ColoredHoneyBlock) {
            if (block1 == Blocks.SLIME_BLOCK || block1 == Blocks.HONEY_BLOCK || block2 instanceof ColoredSlimeBlock) {
                ci.setReturnValue(false);
            }
        }

        // Colored slime blocks do not stick to colored slime blocks of other colors, but they
        // do stick to colored slime blocks of the SAME color.
        if (block1 != block2 && block1 instanceof ColoredSlimeBlock && block2 instanceof ColoredSlimeBlock) {
            ci.setReturnValue(false);
        }

        // Colored honey blocks do not stick to colored honey blocks of other colors, but they
        // do stick to colored honey blocks of the SAME color.
        if (block1 != block2 && block1 instanceof ColoredHoneyBlock && block2 instanceof ColoredHoneyBlock) {
            ci.setReturnValue(false);
        }
    }

}
