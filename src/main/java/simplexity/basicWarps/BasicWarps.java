package simplexity.basicWarps;

import org.bukkit.plugin.java.JavaPlugin;

public final class BasicWarps extends JavaPlugin {

    private static BasicWarps instance;

    @Override
    public void onEnable() {
        instance = this;
        // Plugin startup logic

    }

    public static BasicWarps getInstance() {
        return instance;
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
