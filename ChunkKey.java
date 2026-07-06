
package com.towny.mod.claim;

import net.minecraft.util.math.ChunkPos;

public class ChunkKey {
    public static String of(ChunkPos pos){
        return pos.x + ":" + pos.z;
    }
}
