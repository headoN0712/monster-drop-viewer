package com.monsterdrops;

import com.google.inject.Provides;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
        name = "Monster Drop Viewer"
)
public class MonsterDropPlugin extends Plugin
{
    @Provides
    MonsterDropConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(MonsterDropConfig.class);
    }

    @Override
    protected void startUp()
    {
        log.info("Monster Drop Viewer started!");
    }

    @Override
    protected void shutDown()
    {
        log.info("Monster Drop Viewer stopped!");
    }
}