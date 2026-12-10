package pl.axoncore.api.plot;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Działki i rajdy AxonPlot dla innych pluginów (np. AxonScoreboard). Implementuje AxonPlot, reszta woła przez
 * {@code AxonApi.plots()}. Wszystko czyta pamięć AxonPlot, bez plików i bez ładowania chunków.
 */
public interface AxonPlotsApi {

    /** Wszystkie działki teraz (kopie). */
    Collection<PlotInfo> plots();

    /** Czy trwa rajd (z harmonogramu albo włączony ręcznie przez admina komendą /rajd). */
    boolean raidActive();

    /** Koniec trwającego rajdu; pusty, gdy rajdu nie ma albo admin włączył go ręcznie (bez końca). */
    Optional<ZonedDateTime> raidEnd();

    /** Najbliższy początek rajdu z harmonogramu; pusty, gdy go nie ma albo admin ustawił rajd ręcznie. */
    Optional<ZonedDateTime> nextRaidStart();

    /** Działka gracza: najpierw własna, potem ta, w której jest członkiem. */
    default Optional<PlotInfo> plotOf(UUID player) {
        PlotInfo member = null;
        for (PlotInfo p : plots()) {
            if (p.owner().equals(player)) return Optional.of(p);
            if (member == null && p.members().contains(player)) member = p;
        }
        return Optional.ofNullable(member);
    }

    /** Wszystkie działki zawierające punkt (działki mogą się stykać). */
    default List<PlotInfo> plotsAt(String world, double x, double z) {
        List<PlotInfo> out = new ArrayList<>();
        for (PlotInfo p : plots()) if (p.contains(world, x, z)) out.add(p);
        return out;
    }
}
