package net.saturn.dimensionStuff.terrain;

import dev.wyck.worldgen.biome.BiomeSource;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import dev.wyck.worldgen.climate.ClimatePoint;
import dev.wyck.worldgen.noise.Noise;
import net.saturn.dimensionStuff.biome.Biomes;

public class CrystalForestTerrainGenerator {
    
    public static ChunkGenerator create() {
        // Create biome source with crystal forest biome
        BiomeSource biomeSource = BiomeSource.multiNoise()
            .add(Biomes.createCrystalForest(), ClimatePoint.spanAll(0.0f))
            .build();
        
        // Use amplified noise for extreme hills (crystal shard effect)
        return ChunkGenerator.noise()
            .biomeSource(biomeSource)
            .noise(Noise.amplified())
            .build();
    }
}

