package net.saturn.dimensionStuff.command;

import dev.wyck.biome.CustomBiome;
import dev.wyck.keys.ResourceKey;
import dev.wyck.level.LevelCreator;
import dev.wyck.level.dimension.Dimension;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import net.saturn.dimensionStuff.biome.Biomes;
import net.saturn.dimensionStuff.terrain.CrystalForestTerrainGenerator;
import net.saturn.dimensionStuff.terrain.NetherWastesTerrainGenerator;
import net.saturn.dimensionStuff.terrain.VoidLandsTerrainGenerator;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpawnBiomeCommand implements CommandExecutor {
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "This command can only be used by players.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            sendUsage(player);
            return true;
        }

        String biomeName = args[0].toLowerCase();
        CustomBiome biome = getBiome(biomeName);

        if (biome == null) {
            player.sendMessage(ChatColor.RED + "Unknown biome: " + biomeName);
            player.sendMessage(ChatColor.YELLOW + "Creating biome on the fly...");

            biome = createBiomeOnFly(biomeName);
            if (biome == null) {
                player.sendMessage(ChatColor.RED + "Failed to create biome: " + biomeName);
                sendUsage(player);
                return true;
            }

            player.sendMessage(ChatColor.GREEN + "Created biome on the fly: " + biomeName);
        }

        String worldName = biomeName + "_world";

        try {
            // Check if world already exists
            World existingWorld = Bukkit.getWorld(worldName);
            if (existingWorld != null) {
                player.sendMessage(ChatColor.YELLOW + "World '" + worldName + "' already exists. Teleporting...");
                teleportPlayer(player, existingWorld);
                return true;
            }

            // Create custom chunk generator based on biome type
            ChunkGenerator chunkGenerator = createCustomChunkGenerator(biomeName);

            // Create a new world using Wyck's LevelCreator
            LevelCreator.builder()
                .resourceKey(ResourceKey.of("dimensionstuff", worldName))
                .name(worldName)
                .generateStructures(true)
                .bonusChest(true)
                .dimension(Dimension.reference(ResourceKey.minecraft("overworld")))
                .generator(chunkGenerator)
                .create();

            // Wait a moment for world to load
            World newWorld = Bukkit.getWorld(worldName);
            if (newWorld == null) {
                player.sendMessage(ChatColor.RED + "Failed to create world '" + worldName + "'");
                return true;
            }

            player.sendMessage(ChatColor.GREEN + "Created world '" + worldName + "' with " + biomeName + " biome and custom terrain!");
            player.sendMessage(ChatColor.YELLOW + "Teleporting to the new world...");

            teleportPlayer(player, newWorld);

        } catch (Exception e) {
            player.sendMessage(ChatColor.RED + "Failed to create world: " + e.getMessage());
            e.printStackTrace();
        }

        return true;
    }

    private CustomBiome getBiome(String name) {
        try {
            return switch (name) {
                case "crystal", "crystal_forest", "crystalforest" -> Biomes.createCrystalForest();
                case "nether", "nether_wastes", "netherwastes" -> Biomes.createNetherWastes();
                case "void", "void_lands", "voidlands" -> Biomes.createVoidLands();
                default -> null;
            };
        } catch (Exception e) {
            return null;
        }
    }

    private CustomBiome createBiomeOnFly(String name) {
        try {
            CustomBiome biome = getBiome(name);
            if (biome != null) {
                biome.register();
            }
            return biome;
        } catch (Exception e) {
            return null;
        }
    }

    private ChunkGenerator createCustomChunkGenerator(String biomeName) {
        return switch (biomeName) {
            case "crystal", "crystal_forest", "crystalforest" -> 
                CrystalForestTerrainGenerator.create();
            case "nether", "nether_wastes", "netherwastes" -> 
                NetherWastesTerrainGenerator.create();
            case "void", "void_lands", "voidlands" -> 
                VoidLandsTerrainGenerator.create();
            default -> 
                CrystalForestTerrainGenerator.create(); // Default to crystal forest
        };
    }

    private void teleportPlayer(Player player, World world) {
        Location spawnLocation = world.getSpawnLocation();
        player.teleport(spawnLocation);
        player.sendMessage(ChatColor.GREEN + "Teleported to " + world.getName() + "!");
    }

    private void sendUsage(Player player) {
        player.sendMessage(ChatColor.YELLOW + "Usage: /spawnbiome <biome>");
        player.sendMessage(ChatColor.GRAY + "Creates a new world filled with the specified biome and custom terrain");
        player.sendMessage(ChatColor.GRAY + "Available biomes: crystal, nether, void");
        player.sendMessage(ChatColor.GRAY + "Example: /spawnbiome crystal");
    }
}