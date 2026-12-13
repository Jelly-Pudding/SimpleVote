package com.jellypudding.simpleVote.integration;

import com.jellypudding.discordRelay.DiscordRelayAPI;
import org.bukkit.Bukkit;

import java.awt.Color;

// See https://github.com/Jelly-Pudding/minecraft-discord-relay
public final class DiscordHook {

    private static final Color VOTE_COLOUR = new Color(85, 255, 255);

    private DiscordHook() {}

    public static void announceVote(String playerName, String serviceName) {
        if (!Bukkit.getPluginManager().isPluginEnabled("DiscordRelay")) return;
        try {
            if (DiscordRelayAPI.isReady()) {
                DiscordRelayAPI.sendPlayerEvent(playerName, "voted for the server on " + serviceName, VOTE_COLOUR);
            }
        } catch (LinkageError ignored) {
        }
    }
}
