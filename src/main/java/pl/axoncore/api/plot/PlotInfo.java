package pl.axoncore.api.plot;

import java.util.Set;
import java.util.UUID;

/**
 * Działka AxonPlot w chwili zapytania (kopia, nie zmienia się sama).
 *
 * @param id           id działki
 * @param owner        właściciel
 * @param members      członkowie (bez właściciela)
 * @param world        nazwa świata rdzenia
 * @param x            X rdzenia
 * @param y            Y rdzenia
 * @param z            Z rdzenia
 * @param level        poziom działki
 * @param radius       promień działki w blokach od rdzenia (kwadrat)
 * @param expireAt     chwila (ms), w której kończy się paliwo reaktora
 * @param maxFuelHours ile godzin paliwa mieści reaktor na tym poziomie (0 = nieznane)
 */
public record PlotInfo(String id, UUID owner, Set<UUID> members, String world, int x, int y, int z, int level,
                       int radius, long expireAt, int maxFuelHours) {

    public PlotInfo {
        members = Set.copyOf(members);
    }

    /** Czy punkt leży w działce (kwadrat o boku 2 × promień + 1 wokół rdzenia). */
    public boolean contains(String world, double x, double z) {
        return this.world.equals(world) && Math.abs(Math.floor(x) - this.x) <= radius
                && Math.abs(Math.floor(z) - this.z) <= radius;
    }

    /** Czy gracz jest właścicielem albo członkiem. */
    public boolean belongsTo(UUID player) {
        return owner.equals(player) || members.contains(player);
    }

    /** Czy reaktor ma jeszcze paliwo. */
    public boolean powered(long nowMillis) {
        return expireAt > nowMillis;
    }
}
