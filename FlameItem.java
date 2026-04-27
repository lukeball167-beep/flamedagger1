package com.flame;

import org.bukkit.plugin.java.JavaPlugin;

public class FlameDaggerPlugin extends JavaPlugin {
    private static FlameDaggerPlugin instance;

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(new FlameListener(), this);
        getCommand("flamedagger").setExecutor(new GiveCommand());
    }

    public static FlameDaggerPlugin getInstance() {
        return instance;
    }
}
