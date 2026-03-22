package cz.raixo.blocks.integration.fancyholograms;

import cz.raixo.blocks.integration.models.hologram.Hologram;
import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.data.TextHologramData;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Wrapper around FancyHolograms API.
 *
 * Converts MineBlocks hologram abstraction into FancyHolograms behavior.
 */
public class FancyHologram implements Hologram {

    private static final LegacyComponentSerializer LEGACY =
            LegacyComponentSerializer.legacyAmpersand();

    private final de.oliver.fancyholograms.api.hologram.Hologram hologram;
    private final TextHologramData data;

    /**
     * Create and register hologram immediately.
     */
    public FancyHologram(String name, Location location) {

        HologramManager manager = FancyHologramsPlugin.get().getHologramManager();

        // Ensure uniqueness (important for reloads)
        manager.getHologram(name).ifPresent(existing -> {
            manager.removeHologram(existing);
            existing.deleteHologram();
        });

        this.data = new TextHologramData(name, location);
        this.data.setPersistent(false);

        this.hologram = manager.create(data);
        manager.addHologram(hologram);

        hologram.createHologram();
    }

    /**
     * Updates hologram position.
     */
    @Override
    public void setLocation(Location location) {
        data.setLocation(location);
        hologram.queueUpdate();
    }

    /**
     * Updates a single line safely.
     */
    @Override
    public void setLine(int line, String text) {
        List<String> lines = new ArrayList<>(data.getText());

        while (lines.size() <= line) {
            lines.add("");
        }

        lines.set(line, text);
        data.setText(lines);

        hologram.queueUpdate();
    }

    /**
     * Replace all lines.
     */
    @Override
    public void setLines(List<String> lines) {
        data.setText(new ArrayList<>(lines));
        hologram.queueUpdate();
    }

    /**
     * Forces visual refresh.
     */
    @Override
    public void refresh() {
        hologram.queueUpdate();
        hologram.refreshForViewers();
    }

    /**
     * Show / hide hologram for all players.
     */
    @Override
    public void setVisible(boolean value) {
        if (value) {
            hologram.showHologram(Bukkit.getOnlinePlayers());
        } else {
            hologram.hideHologram(Bukkit.getOnlinePlayers());
        }
    }

    /**
     * Clean removal.
     */
    @Override
    public void delete() {
        FancyHologramsPlugin.get().getHologramManager().removeHologram(hologram);
        hologram.deleteHologram();
    }

    /**
     * Convert lines into Adventure components for preview rendering.
     */
    @Override
    public List<Component> getPreview() {
        return data.getText().stream()
                .map(LEGACY::deserialize)
                .collect(Collectors.toList());
    }

    /**
     * Strip color codes (& and §).
     */
    @Override
    public String stripColor(String value) {
        return value
                .replaceAll("(?i)§[0-9A-FK-ORX]", "")
                .replaceAll("(?i)&[0-9A-FK-ORX]", "");
    }
}