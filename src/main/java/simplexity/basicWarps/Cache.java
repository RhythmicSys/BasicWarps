package simplexity.basicWarps;

import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Cache {

    public static final Map<String, Location> warpMap = new HashMap<>();

    public static void loadAllWarps() {
        Map<String, Location> savedWarps = SqlHandler.loadWarps();
        warpMap.clear();
        warpMap.putAll(savedWarps);
    }

    public static boolean saveWarp(String name, Location location) {
        if (SqlHandler.saveWarp(name, location)) {
            warpMap.put(name, location);
            return true;
        }
        return false;
    }

    public static boolean deleteWarp(String name) {
        if (SqlHandler.deleteWarp(name)) {
            warpMap.remove(name);
            return true;
        }
        return false;
    }

    @NotNull
    public static Set<String> getWarpNames(){
        return warpMap.keySet();
    }

    @Nullable
    public static Location getWarp(String name) {
        return warpMap.get(name);
    }

}
