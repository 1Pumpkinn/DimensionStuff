package net.saturn.dimensionStuff;

import dev.wyck.biome.CustomBiome;
import dev.wyck.keys.ResourceKey;
import dev.wyck.level.LevelCreator;
import dev.wyck.level.dimension.Dimension;
import dev.wyck.registry.BiomeRegistry;
import dev.wyck.worldgen.biome.BiomeSource;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import dev.wyck.worldgen.climate.ClimatePoint;
import dev.wyck.worldgen.noise.Noise;
import net.saturn.dimensionStuff.biome.Biomes;
import net.saturn.dimensionStuff.command.SpawnBiomeCommand;
import net.saturn.dimensionStuff.command.SpawnBiomeTabCompleter;
import org.bukkit.plugin.java.JavaPlugin;

public final class DimensionStuff extends JavaPlugin {

    private CustomBiome crystalForest;
    private CustomBiome netherWastes;
    private CustomBiome voidLands;

    @Override
    public void onEnable() {
        getLogger().info("DimensionStuff is enabling...");
        
        try {
            // Register biomes directly in onEnable
            registerBiomes();
            
            // Get references to the biomes from registry
            BiomeRegistry registry = BiomeRegistry.registry();
            
            crystalForest = registry.getBiome(Biomes.getCrystalForestKey());
            getLogger().info("Crystal Forest biome: " + (crystalForest != null ? "found" : "not found"));
            
            netherWastes = registry.getBiome(Biomes.getNetherWastesKey());
            getLogger().info("Nether Wastes biome: " + (netherWastes != null ? "found" : "not found"));
            
            voidLands = registry.getBiome(Biomes.getVoidLandsKey());
            getLogger().info("Void Lands biome: " + (voidLands != null ? "found" : "not found"));
            
            if (crystalForest != null && netherWastes != null && voidLands != null) {
                getLogger().info("Successfully retrieved biomes from registry");
                
                // Create custom world with custom biomes
                createCustomWorld();
                
                // Register commands
                registerCommands();
            } else {
                getLogger().warning("Some biomes not found in registry, but command will create them on the fly");
                registerCommands();
            }
        } catch (NoClassDefFoundError e) {
            getLogger().severe("Wyck plugin not found! Please install Wyck plugin.");
            getLogger().severe("Download from: https://github.com/LumaLibre/Wyck/releases");
        } catch (Exception e) {
            getLogger().severe("Error initializing biomes: " + e.getMessage());
            e.printStackTrace();
        }
        
        getLogger().info("DimensionStuff has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("DimensionStuff has been disabled!");
    }
    
    private void registerBiomes() {
        try {
            getLogger().info("Registering custom biomes...");
            
            crystalForest = Biomes.createCrystalForest();
            crystalForest.register();
            getLogger().info("Registered Crystal Forest biome");
            
            netherWastes = Biomes.createNetherWastes();
            netherWastes.register();
            getLogger().info("Registered Nether Wastes biome");
            
            voidLands = Biomes.createVoidLands();
            voidLands.register();
            getLogger().info("Registered Void Lands biome");
            
        } catch (Exception e) {
            getLogger().severe("Failed to register biomes: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void registerCommands() {
        this.getCommand("spawnbiome").setExecutor(new SpawnBiomeCommand());
        this.getCommand("spawnbiome").setTabCompleter(new SpawnBiomeTabCompleter());
        getLogger().info("Registered spawnbiome command with tab completion");
    }
    
    private void createCustomWorld() {
        try {
            // Create climate points that span all ranges for each biome
            ClimatePoint allClimate = ClimatePoint.spanAll(0.0f);
            
            // Create a multi-noise biome source with our biomes
            BiomeSource customBiomeSource = BiomeSource.multiNoise()
                .add(crystalForest, allClimate)
                .add(netherWastes, allClimate)
                .add(voidLands, allClimate)
                .build();
            
            // Create chunk generator with custom biome source
            ChunkGenerator chunkGenerator = ChunkGenerator.noise()
                .biomeSource(customBiomeSource)
                .noise(Noise.overworld())
                .build();
            
            // Create custom world
            LevelCreator.builder()
                .resourceKey(ResourceKey.of("dimensionstuff", "custom_world"))
                .name("dimension_world")
                .generateStructures(true)
                .bonusChest(true)
                .dimension(Dimension.reference(ResourceKey.minecraft("overworld")))
                .generator(chunkGenerator)
                .create();
            
            getLogger().info("Created custom world 'dimension_world' with custom biomes");
            
        } catch (Exception e) {
            getLogger().severe("Failed to create custom world: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

