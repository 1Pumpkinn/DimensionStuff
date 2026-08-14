package net.saturn.dimensionStuff.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.util.StringUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SpawnBiomeTabCompleter implements TabCompleter {
    
    private static final List<String> BIOME_NAMES = Arrays.asList(
        "crystal", "crystal_forest", "crystalforest",
        "nether", "nether_wastes", "netherwastes", 
        "void", "void_lands", "voidlands"
    );
    
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        
        if (args.length == 1) {
            // Tab complete biome names
            completions = StringUtil.copyPartialMatches(args[0], BIOME_NAMES, new ArrayList<>());
        }
        
        return completions.stream()
            .sorted()
            .collect(Collectors.toList());
    }
}
