package com.minetoy.pesca.text;

import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.plugin.Plugin;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NombresTest {

    private static Player player(String real, String identity) {
        Plugin owner = (Plugin) Proxy.newProxyInstance(NombresTest.class.getClassLoader(), new Class<?>[] {Plugin.class},
                (p, method, args) -> method.getName().equals("isEnabled") ? true : null);
        return (Player) Proxy.newProxyInstance(NombresTest.class.getClassLoader(), new Class<?>[] {Player.class},
                (p, method, args) -> switch (method.getName()) {
                    case "getName" -> real;
                    case "hasMetadata" -> identity != null;
                    case "getMetadata" -> identity == null ? List.of() : List.of(new FixedMetadataValue(owner, identity));
                    default -> throw new UnsupportedOperationException(method.getName());
                });
    }

    @Test
    void identityReplacesTheRealName() {
        assertEquals("Fake", Nombres.of(player("Real", "Fake")));
        assertEquals("Real", Nombres.of(player("Real", null)));
    }

    @Test
    void rankingKeepsTheRecordedNameUnlessAnIdentityIsWornNow() {
        assertEquals("Fake", Nombres.ranked(player("Real", "Fake"), "Real"));
        assertEquals("Fake", Nombres.ranked(player("Real", null), "Fake"));
        assertEquals("Fake", Nombres.ranked((Player) null, "Fake"));
    }
}
