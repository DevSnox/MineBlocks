package cz.raixo.blocks.integration.fancyholograms;

import cz.raixo.blocks.MineBlocksPlugin;
import cz.raixo.blocks.integration.Integration;
import cz.raixo.blocks.integration.models.hologram.Hologram;
import cz.raixo.blocks.integration.models.hologram.HologramProvider;
import org.bukkit.Location;

/**
 * Integration entry for FancyHolograms.
 *
 * Responsibilities:
 * - Detect plugin presence
 * - Provide hologram instances
 * - Define priority (higher = preferred over others)
 */
public class FancyHologramIntegration implements Integration, HologramProvider {

    public static final String PLUGIN_NAME = "FancyHolograms";

    public FancyHologramIntegration(MineBlocksPlugin mineBlocksPlugin) {
    }

    @Override
    public String getPluginName() {
        return PLUGIN_NAME;
    }

    /**
     * Priority > DecentHolograms (100)
     * Ensures FancyHolograms is preferred if both are installed.
     */
    @Override
    public int getPriority() {
        return 110;
    }

    /**
     * Creates a new hologram instance.
     */
    @Override
    public Hologram provide(String name, Location location) {
        return new FancyHologram(name, location);
    }
}