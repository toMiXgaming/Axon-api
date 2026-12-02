package pl.axoncore.api.guns;

/**
 * Statystyki broni AxonGuns potrzebne innym pluginom (opis w warsztacie, kadencja NPC).
 *
 * @param id          id broni (np. {@code ak47})
 * @param displayName nazwa do opisu
 * @param damage      obrażenia bazowe jednego pocisku
 * @param headDamage  obrażenia w głowę
 * @param pellets     pociski w jednym strzale (śrut)
 * @param rpm         strzały na minutę
 * @param automatic   ogień ciągły
 * @param range       zasięg w blokach
 * @param ammoType    typ amunicji (np. {@code 9mm})
 * @param magazine    pojemność magazynka
 * @param capacity    najwięcej naboi w broni (magazynek i ewentualny nabój w komorze)
 * @param reloadTicks czas przeładowania
 * @param oneAtATime  ładowanie nabój po naboju (strzelby, rewolwery)
 * @param roundTicks  czas włożenia jednego naboju przy ładowaniu po naboju
 * @param explosive   pocisk wybucha (RPG, granatnik)
 */
public record GunInfo(String id, String displayName, double damage, double headDamage, int pellets, double rpm,
                      boolean automatic, double range, String ammoType, int magazine, int capacity, int reloadTicks,
                      boolean oneAtATime, int roundTicks, boolean explosive) {
}
