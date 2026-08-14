package net.saturn.dimensionStuff;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import dev.wyck.registry.bootstrap.BootstrapBiomeRegistry;
import dev.wyck.registry.bootstrap.Composer;
import net.saturn.dimensionStuff.biome.Biomes;

public class DimensionStuffBootstrapper implements PluginBootstrap {
    
    @Override
    public void bootstrap(BootstrapContext context) {
        context.getLogger().info("Starting biome registration in bootstrapper...");
        
        try {
            BootstrapBiomeRegistry registry = BootstrapBiomeRegistry.compose(context, Composer.INJECTOR);

            // If an exception is thrown in this block, the server will not start.
            registry.deferring(() -> {
                context.getLogger().info("Queueing Crystal Forest biome...");
                registry.queue(Biomes.createCrystalForest());
                
                context.getLogger().info("Queueing Nether Wastes biome...");
                registry.queue(Biomes.createNetherWastes());
                
                context.getLogger().info("Queueing Void Lands biome...");
                registry.queue(Biomes.createVoidLands());
            });

            context.getLogger().info("Finished registering custom biomes.");
        } catch (Exception e) {
            context.getLogger().error("Failed to register biomes in bootstrapper: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
