package com.example;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class AnchorDrop extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("AnchorDrop enabled!");
    }

    @EventHandler
    public void onAnchorUse(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item.getType() == Material.RESPAWN_ANCHOR) {
            Block block = event.getClickedBlock();

            if (block != null) {
                player.setBedSpawnLocation(block.getLocation());

                player.getWorld().spawnParticle(
                    Particle.END_ROD,
                    block.getLocation().add(0.5, 1, 0.5),
                    50,
                    0.3, 0.5, 0.3
                );

                player.getWorld().playSound(
                    block.getLocation(),
                    "block.respawn_anchor.charge",
                    1.0f,
                    1.0f
                );
            }
        }
    }
}