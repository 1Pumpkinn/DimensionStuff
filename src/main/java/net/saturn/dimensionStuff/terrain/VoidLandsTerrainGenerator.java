package net.saturn.dimensionStuff.terrain;

import dev.wyck.worldgen.biome.BiomeSource;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import dev.wyck.worldgen.climate.ClimatePoint;
import dev.wyck.worldgen.noise.Noise;
import net.saturn.dimensionStuff.biome.Biomes;

public class VoidLandsTerrainGenerator {
    
    public static ChunkGenerator create() {
        // Create biome source with void lands biome
        BiomeSource biomeSource = BiomeSource.multiNoise()
            .add(Biomes.createVoidLands(), ClimatePoint.spanAll(0.0f))
            .build();
        
        // Use floating islands noise for gaps leading to void
        return ChunkGenerator.noise()
            .biomeSource(biomeSource)
            .noise(Noise.floatingIslands())
            .build();
    }
}
