package cz.dan.world.mixin;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.packet.s2c.play.ChunkData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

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
