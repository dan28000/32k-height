package cz.dan.world.mixin;

import net.minecraft.network.packet.s2c.play.ChunkData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ChunkData.class)
public class ChunkDataMixin {
    @ModifyConstant(
            method = "<init>(Lnet/minecraft/network/RegistryByteBuf;II)V",
            constant = @Constant(intValue = 2097152)
    )
    private int modifyMaxSectionDataSize(int original) {
        return Integer.MAX_VALUE;
    }
}
