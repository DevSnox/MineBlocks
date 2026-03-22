package cz.raixo.blocks.block;

import cz.raixo.blocks.MineBlocksPlugin;
import cz.raixo.blocks.block.cooldown.BlockCoolDown;
import cz.raixo.blocks.block.health.BlockHealth;
import cz.raixo.blocks.block.hologram.BlockHologram;
import cz.raixo.blocks.block.messages.BlockMessages;
import cz.raixo.blocks.block.reset.ResetOptions;
import cz.raixo.blocks.block.rewards.BlockRewards;
import cz.raixo.blocks.block.type.BlockType;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.LinkedList;

public class BlockFactory {

    private final MineBlocksPlugin plugin;

    public BlockFactory(MineBlocksPlugin plugin) {
        this.plugin = plugin;
    }

    public MineBlock createFromTemplate(MineBlock template, String id, Location location) {

        MineBlock block = new MineBlock(plugin);
        block.setId(id);
        block.setLocation(location.getBlock().getLocation());

        // TYPE
        block.setType(new BlockType(block, template.getType().getType()));

        // HEALTH
        block.setHealth(new BlockHealth(block, template.getHealth().getMaxHealth()));

        // HOLOGRAM
        block.setHologram(new BlockHologram(
                block,
                template.getHologram().getOffset(),
                new ArrayList<>(template.getHologram().getLines())
        ));

        // COOLDOWN
        block.setCoolDown(new BlockCoolDown(
                block,
                template.getCoolDown().getTime(),
                template.getCoolDown().getTypeOverride(),
                template.getCoolDown().getRespawnMessage()
        ));

        // RESET
        block.setResetOptions(new ResetOptions(
                block,
                template.getResetOptions().isOnRestart(),
                template.getResetOptions().getInactiveTime(),
                template.getResetOptions().getInactiveMessage()
        ));

        // MESSAGES
        block.setMessages(new BlockMessages(
                template.getMessages().getBreakMessage()
        ));

        // REWARDS
        block.setRewards(new BlockRewards(
                block,
                new LinkedList<>(template.getRewards().getRewards()),
                new LinkedList<>(template.getRewards().getLastRewards())
        ));

        // TOOL
        block.setRequiredTool(template.getRequiredTool().copy());

        return block;
    }
}