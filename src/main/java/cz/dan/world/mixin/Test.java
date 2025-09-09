package cz.dan.world.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.chunk.SerializedChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(SerializedChunk.class)
public class Test {
    @Inject(
            method = "fromNbt",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/nbt/NbtCompound;getByte(Ljava/lang/String;B)B",
                    shift = At.Shift.BY,
                    by = 2
            )
    )
    private static void afterNAssignment(
            HeightLimitView world,
            DynamicRegistryManager registryManager,
            NbtCompound nbt,
            CallbackInfoReturnable<SerializedChunk> cir,
            @Local(ordinal = 2) NbtCompound nbtCompound,
            @Local(ordinal = 1) LocalIntRef n
    ) {
        Optional<Integer> optional = nbtCompound.getInt("Y");
        optional.ifPresent(n::set);

    }

    @Redirect(
            method = "serialize",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/nbt/NbtCompound;putByte(Ljava/lang/String;B)V"
            )
    )
    private void afterYPut(NbtCompound compound, String key, byte value, @Local SerializedChunk.SectionData sectionData) {
        compound.remove("Y");
        compound.putInt("Y", sectionData.y());
    }
}
