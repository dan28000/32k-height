package cz.dan.world;

import com.jcraft.jorbis.Block;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class World implements ModInitializer {
    public static final int SIZE_BITS_XZ = 26;
    public static final int SIZE_BITS_Y = 64 - 2 * SIZE_BITS_XZ;
    private static final long BITS_X = (1L << SIZE_BITS_XZ) - 1L;
    private static final long BITS_Y = (1L << SIZE_BITS_Y) - 1L;
    private static final long BITS_Z = (1L << SIZE_BITS_XZ) - 1L;
    private static final int BIT_SHIFT_Z = SIZE_BITS_Y;
    private static final int BIT_SHIFT_X = SIZE_BITS_Y + SIZE_BITS_XZ;
    public static final int MAX_XZ = (1 << SIZE_BITS_XZ) / 2 - 1;
    public static final int MAX_Y = (1 << SIZE_BITS_Y) / 2 - 1;


    public static final int MAX_HEIGHT = (1 << SIZE_BITS_Y) - 32;
    public static final int MAX_COLUMN_HEIGHT = (MAX_HEIGHT >> 1) - 1;
    public static final int MIN_HEIGHT = MAX_COLUMN_HEIGHT - MAX_HEIGHT + 1;
    public static final int field_35478 = MAX_COLUMN_HEIGHT << 4;
    public static final int field_35479 = MIN_HEIGHT << 4;

    @Override
    public void onInitialize() {
        int sizeBitsXz = BlockPos.SIZE_BITS_XZ;
        int sizeBitsY = BlockPos.SIZE_BITS_Y;
        System.out.println("Default XZ: " + sizeBitsXz + ", Y: " + sizeBitsY);
    }
}
