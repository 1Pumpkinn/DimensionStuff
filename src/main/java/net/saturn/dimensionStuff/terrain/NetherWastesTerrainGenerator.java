package net.saturn.dimensionStuff.terrain;

import dev.wyck.worldgen.biome.BiomeSource;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import dev.wyck.worldgen.climate.ClimatePoint;
import dev.wyck.worldgen.noise.Noise;
import net.saturn.dimensionStuff.biome.Biomes;

public class NetherWastesTerrainGenerator {
    
    public static ChunkGenerator create() {
        // Create biome source with nether wastes biome
        BiomeSource biomeSource = BiomeSource.multiNoise()
            .add(Biomes.createNetherWastes(), ClimatePoint.spanAll(0.0f))
            .build();
        
        // Use caves noise for more cavernous, chaotic terrain
        return ChunkGenerator.noise()
            .biomeSource(biomeSource)
            .noise(Noise.caves())
            .build();
    }
}
