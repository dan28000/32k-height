package cz.dan.world.mixin;

import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(BlockPos.class)
public class Bits {
    @ModifyConstant(
            method = "<clinit>",
            constant = @Constant(intValue = 30000000)
    )
    private static int modifyMaxWorldSize(int original) {
        return 8_000_000;
    }
}
