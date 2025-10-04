package simplexity.basicWarps;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.java.JavaPlugin;
import simplexity.basicWarps.commands.DelWarp;
import simplexity.basicWarps.commands.SetWarp;
import simplexity.basicWarps.commands.Warp;
import simplexity.basicWarps.config.LocaleHandler;
import simplexity.basicWarps.saving.Cache;
import simplexity.basicWarps.saving.SqlHandler;

public final class BasicWarps extends JavaPlugin {

    private static BasicWarps instance;
    private static final MiniMessage miniMessage = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        instance = this;
        LocaleHandler.getInstance().reloadLocale();
        registerCommands();
        registerPermission();
        SqlHandler.init();
        Cache.loadAllWarps();

        // Plugin startup logic

    }

    private void registerPermission(){
        for (WarpPermission permission : WarpPermission.values()) {
            getServer().getPluginManager().addPermission(permission.getPermission());
        }
    }

    private void registerCommands(){
        getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS, commands -> {
                    commands.registrar().register(SetWarp.createCommand());
                    commands.registrar().register(DelWarp.createCommand());
                    commands.registrar().register(Warp.createCommand());
                }
        );
    }

    public static BasicWarps getInstance() {
        return instance;
    }

    public static MiniMessage getMiniMessage() {
        return miniMessage;
    }

    @Override
    public void onDisable() {
        SqlHandler.closeConnection();
        // Plugin shutdown logic
    }
}
