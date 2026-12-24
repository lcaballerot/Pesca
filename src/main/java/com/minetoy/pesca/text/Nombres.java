package com.minetoy.pesca.text;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;

import java.util.UUID;

/**
 * How a player is named in anything other players can read. Whoever wears an /identidad identity
 * (Core-PlayersHandlers marks them with metadata) keeps their real {@code getName()}, which must never
 * be shown. No dependency on that module: without the mark this is just the player's name.
 */
public final class Nombres {

    private static final String MARK = "minetoy_identidad";

    private Nombres() {
    }

    public static String of(Player player) {
        for (MetadataValue value : player.getMetadata(MARK)) {
            String identity = value.asString();
            if (identity != null && !identity.isEmpty()) {
                return identity;
            }
        }
        return player.getName();
    }

    /** A ranking entry: the identity worn right now if there is one, else the name it was recorded with. */
    public static String ranked(UUID uuid, String recorded) {
        return ranked(Bukkit.getPlayer(uuid), recorded);
    }

    static String ranked(Player online, String recorded) {
        return online != null && online.hasMetadata(MARK) ? of(online) : recorded;
    }
}
