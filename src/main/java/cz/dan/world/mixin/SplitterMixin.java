package cz.dan.world.mixin;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.network.handler.SplitterHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SplitterHandler.class)
public class SplitterMixin {
    @ModifyConstant(
            method = "shouldSplit",
            constant = @Constant(intValue = 3)
    )
    private static int modifyMaxWorldSize(int original) {
        return 30;
    }
    @Redirect(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/netty/buffer/Unpooled;directBuffer(I)Lio/netty/buffer/ByteBuf;"
            )
    )
    private ByteBuf redirectDirectBuffer(int initialCapacity) {
        return Unpooled.directBuffer(30);
    }
}
