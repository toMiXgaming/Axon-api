package pl.axoncore.api;

import org.bukkit.Bukkit;
import pl.axoncore.api.guns.AxonGunsApi;
import pl.axoncore.api.plot.AxonPlotsApi;

import java.util.Optional;

/**
 * Wejście do API pluginów AxonCore. Każdy plugin rejestruje swoją część w {@code ServicesManager}
 * (np. AxonGuns: {@code Bukkit.getServicesManager().register(AxonGunsApi.class, impl, plugin, ServicePriority.Normal)}),
 * a pozostałe biorą ją stąd. Pusty wynik znaczy, że pluginu nie ma na serwerze albo jeszcze się nie włączył.
 */
public final class AxonApi {

    private AxonApi() {
    }

    /** API AxonGuns: bronie po id, przedmioty broni i strzały z dowolnej istoty. */
    public static Optional<AxonGunsApi> guns() {
        return Optional.ofNullable(Bukkit.getServicesManager().load(AxonGunsApi.class));
    }

    /** API AxonPlot: działki i rajdy. */
    public static Optional<AxonPlotsApi> plots() {
        return Optional.ofNullable(Bukkit.getServicesManager().load(AxonPlotsApi.class));
    }
}
