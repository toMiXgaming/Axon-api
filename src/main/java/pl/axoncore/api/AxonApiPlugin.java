package pl.axoncore.api;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * Plugin, który tylko wczytuje interfejsy AxonAPI, żeby wszystkie pluginy AxonCore widziały te same klasy.
 * Pluginy dają go w {@code depend} albo {@code softdepend} w plugin.yml i NIE dołączają API do swojego jara.
 */
public final class AxonApiPlugin extends JavaPlugin {
}
