package net.saturn.dimensionStuff.biome;

import dev.wyck.biome.CustomBiome;
import dev.wyck.keys.ResourceKey;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import org.bukkit.Material;

public class Biomes {
    
    public static CustomBiome createCrystalForest() {
        return CustomBiome.builder()
            .resourceKey(ResourceKey.of("dimensionstuff", "crystal_forest"))
            .fogColor("#E0FFFF")
            .foliageColor("#98FB98")
            .skyColor("#87CEEB")
            .waterColor("#40E0D0")
            .waterFogColor("#20B2AA")
            .grassColor("#90EE90")
            .replace(Material.GRASS_BLOCK, Material.DIRT)
            .replace(Material.STONE, Material.POLISHED_ANDESITE)
            .build();
    }
    
    public static CustomBiome createNetherWastes() {
        return CustomBiome.builder()
            .resourceKey(ResourceKey.of("dimensionstuff", "nether_wastes"))
            .fogColor("#330000")
            .foliageColor("#800000")
            .skyColor("#1A0A0A")
            .waterColor("#FF0000")
            .waterFogColor("#330000")
            .grassColor("#660000")
            .replace(Material.GRASS_BLOCK, Material.NETHERRACK)
            .replace(Material.DIRT, Material.SOUL_SAND)
            .build();
    }
    
    public static CustomBiome createVoidLands() {
        return CustomBiome.builder()
            .resourceKey(ResourceKey.of("dimensionstuff", "void_lands"))
            .fogColor("#1A1A1A")
            .foliageColor("#2F2F2F")
            .skyColor("#0A0A0A")
            .waterColor("#000000")
            .waterFogColor("#000000")
            .grassColor("#333333")
            .replace(Material.GRASS_BLOCK, Material.BEDROCK)
            .replace(Material.STONE, Material.BEDROCK)
            .build();
    }
    
    public static ResourceKey getCrystalForestKey() {
        return ResourceKey.of("dimensionstuff", "crystal_forest");
    }
    
    public static ResourceKey getNetherWastesKey() {
        return ResourceKey.of("dimensionstuff", "nether_wastes");
    }
    
    public static ResourceKey getVoidLandsKey() {
        return ResourceKey.of("dimensionstuff", "void_lands");
    }
}
