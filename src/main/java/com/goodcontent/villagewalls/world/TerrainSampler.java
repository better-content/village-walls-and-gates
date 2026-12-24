package com.goodcontent.villagewalls.world;

@FunctionalInterface
public interface TerrainSampler {
    int surfaceY(int x, int z);
}
