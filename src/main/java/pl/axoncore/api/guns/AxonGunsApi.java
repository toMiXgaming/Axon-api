package pl.axoncore.api.guns;

import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

/** Broń AxonGuns dla innych pluginów. Implementuje AxonGuns, reszta woła przez {@code AxonApi.guns()}. */
public interface AxonGunsApi {

    /** Id wszystkich broni (np. {@code ak47}, {@code rpg}). */
    Set<String> gunIds();

    /** Czy jest broń o tym id albo aliasie. */
    boolean hasGun(String idOrAlias);

    /** Nowy przedmiot broni o tym id albo aliasie; pusty, gdy takiej broni nie ma. */
    Optional<ItemStack> createGun(String idOrAlias);

    /** Id broni AxonGuns w tym przedmiocie; pusty, gdy to nie broń AxonGuns. */
    Optional<String> gunId(ItemStack item);

    /**
     * Strzał bronią AxonGuns z dowolnej istoty (NPC). Lot pocisku, przebijanie, obrażenia i efekty jak u gracza;
     * kadencję i amunicję prowadzi wywołujący.
     *
     * @param spread dodatkowy rozrzut w stopniach
     * @return {@code false}, gdy nie ma takiej broni
     */
    boolean shoot(LivingEntity shooter, String gunId, Location eye, Vector direction, double spread);

    /**
     * Strzał mieszkańca z regułą, kogo pocisk może zranić (sprawdzaną przy locie, trafieniu i późniejszych
     * obrażeniach). Tylko bronie bez wybuchu i tylko strzelec, który nie jest graczem.
     */
    boolean shootResident(LivingEntity shooter, String gunId, Location eye, Vector direction, double spread,
                          Predicate<LivingEntity> permitsVictim);
}
