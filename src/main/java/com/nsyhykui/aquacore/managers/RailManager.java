package com.nsyhykui.aquacore.managers;

import com.nsyhykui.aquacore.utils.RailConfigLoader;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.*;

public class RailManager {

    private final JavaPlugin plugin;
    private final RailConfigLoader configLoader;
    private final Map<UUID, BukkitTask> tasks = new HashMap<>();
    private final Map<UUID, String> templates = new HashMap<>();
    private final Map<UUID, Integer> counts = new HashMap<>();
    private final Map<UUID, Location> lastPos = new HashMap<>();
    private final Map<UUID, String> dirs = new HashMap<>();

    public RailManager(JavaPlugin plugin, RailConfigLoader configLoader) {
        this.plugin = plugin;
        this.configLoader = configLoader;
    }

    public boolean isRunning(Player p) {
        return tasks.containsKey(p.getUniqueId());
    }

    public String getCurrentTemplate(Player p) {
        return templates.getOrDefault(p.getUniqueId(), configLoader.getDefaultTemplate());
    }

    public boolean setTemplate(Player p, String name) {
        if (configLoader.templateExists(name)) {
            templates.put(p.getUniqueId(), name);
            return true;
        }
        return false;
    }

    public boolean templateExists(String name) {
        return configLoader.templateExists(name);
    }

    public int getBlockCount(Player p) {
        return counts.getOrDefault(p.getUniqueId(), 0);
    }

    public void start(Player p, String dir, String tmpl) {
        UUID id = p.getUniqueId();
        if (tasks.containsKey(id)) return;

        templates.put(id, tmpl);
        dirs.put(id, dir);
        counts.put(id, 0);
        lastPos.put(id, p.getLocation().getBlock().getLocation());

        int interval = configLoader.getCheckInterval();

        BukkitTask task = new BukkitRunnable() {
            @Override
            public void run() {
                if (!p.isOnline()) {
                    stop(p);
                    return;
                }

                Location now = p.getLocation().getBlock().getLocation();
                Location last = lastPos.get(id);
                if (now.equals(last)) return;

                lastPos.put(id, now);
                placeRail(p, now, dirs.get(id), templates.get(id));
                counts.put(id, counts.get(id) + 1);
            }
        }.runTaskTimer(plugin, 0L, interval);

        tasks.put(id, task);
    }

    public void stop(Player p) {
        UUID id = p.getUniqueId();
        BukkitTask task = tasks.remove(id);
        if (task != null) task.cancel();
        lastPos.remove(id);
        dirs.remove(id);
        counts.remove(id);
    }

    @SuppressWarnings("unchecked")
    private void placeRail(Player p, Location loc, String dir, String tmpl) {
        Location target = getTarget(loc, dir, p);
        if (target == null) return;

        Block b = target.getBlock();

        String railType = configLoader.getRailType(tmpl, dir);
        Material railMat = Material.getMaterial(railType);
        if (railMat == null) railMat = Material.RAIL;

        List<Map<String, Object>> decorations = configLoader.getDecorations(tmpl, dir);
        int count = counts.getOrDefault(p.getUniqueId(), 0) + 1;

        for (Map<String, Object> deco : decorations) {
            Integer interval = (Integer) deco.get("interval");
            if (interval != null && interval > 0 && count % interval != 0) continue;

            List<Integer> offset = (List<Integer>) deco.get("offset");
            int x = offset.get(0);
            int y = offset.get(1);
            int z = offset.get(2);
            String matName = (String) deco.get("material");

            Location dl = target.clone().add(x, y, z);
            Block db = dl.getBlock();
            Material m = Material.getMaterial(matName);
            if (m != null) db.setType(m);
        }

        b.setType(railMat);
    }

    private Location getTarget(Location loc, String dir, Player p) {
        Location target = loc.clone();
        Vector v = p.getLocation().getDirection().normalize();
        int dx = (int) Math.round(v.getX());
        int dz = (int) Math.round(v.getZ());

        switch (dir) {
            case "forward":
                target.add(dx, 0, dz);
                break;
            case "up":
                target.add(0, 1, 0);
                break;
            case "down":
                target.add(0, -1, 0);
                break;
            case "left":
                target.add(-dz, 0, dx);
                break;
            case "right":
                target.add(dz, 0, -dx);
                break;
            case "side":
                target.add(-dz, 0, dx);
                break;
            default:
                return null;
        }

        return target.getBlock().getLocation();
    }

    public void createStation(World world, Location center, Player p, String templateName) {
        List<Map<String, Object>> layout = configLoader.getStationLayout(templateName);
        if (layout == null || layout.isEmpty()) {
            layout = configLoader.getStationLayout("default");
        }

        Vector v = p.getLocation().getDirection().normalize();
        int fx = (int) Math.round(v.getX());
        int fz = (int) Math.round(v.getZ());
        int rx = -fz;
        int rz = fx;

        int centerX = center.getBlockX() + fx * 3;
        int centerZ = center.getBlockZ() + fz * 3;
        int groundY = center.getBlockY();

        // 地基
        for (int x = 0; x < 6; x++) {
            for (int z = 0; z < 6; z++) {
                int wx = centerX + fx * x + rx * z;
                int wz = centerZ + fz * x + rz * z;
                Location target = new Location(world, wx, groundY - 1, wz);
                target.getBlock().setType(Material.OAK_PLANKS);
            }
        }

        // 顶层
        for (Map<String, Object> rowMap : layout) {
            List<List<Object>> blocks = (List<List<Object>>) rowMap.get("blocks");
            if (blocks == null) continue;

            for (List<Object> blockData : blocks) {
                int lx = Integer.parseInt(blockData.get(0).toString());
                int ly = Integer.parseInt(blockData.get(1).toString());
                int lz = Integer.parseInt(blockData.get(2).toString());
                String matName = blockData.get(3).toString();

                if (matName.equals("AIR")) continue;

                int wx = centerX + fx * lx + rx * lz;
                int wz = centerZ + fz * lx + rz * lz;
                int wy = groundY + ly;

                Location target = new Location(world, wx, wy, wz);
                Block b = target.getBlock();
                Material m = Material.getMaterial(matName);
                if (m != null && (b.getType() == Material.AIR || b.isPassable())) {
                    b.setType(m);
                }
            }
        }
    }
}
