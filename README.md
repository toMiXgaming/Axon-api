# AxonAPI

Wspólne interfejsy pluginów AxonCore. Zastępuje wołanie metod innych pluginów po nazwie (refleksję):
zmiana po jednej stronie od razu psuje build, zamiast cicho wyłączać funkcję na serwerze.

W repo są tylko interfejsy, bez logiki i bez haseł, dlatego jest publiczne i pobiera się je przez JitPack.

## Na serwerze

`AxonAPI-<wersja>.jar` w `plugins/`. Sam nic nie robi, tylko daje wszystkim pluginom te same klasy.
AxonUpdater pobiera go jak inne pluginy (artefakt `AxonAPI`).

## W pluginie

`pom.xml`:

```xml
<repository>
    <id>jitpack</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.toMiXgaming</groupId>
    <artifactId>axon-api</artifactId>
    <version>COMMIT</version>
    <scope>provided</scope>
</dependency>
```

`plugin.yml`: `depend: [AxonAPI]` (albo `softdepend`, gdy plugin ma działać bez niego).
`COMMIT` to skrót commita z `main` (np. `f2abf08261`) albo tag, jeśli jest. JitPack buduje go przy pierwszym pobraniu.
Zakres `provided` jest ważny: API nie może trafić do jara pluginu, bo każda kopia to dla Javy inna klasa.

Plugin, który coś udostępnia, rejestruje to przy włączaniu:

```java
getServer().getServicesManager().register(AxonGunsApi.class, new GunsApiImpl(this), this, ServicePriority.Normal);
```

Plugin, który korzysta:

```java
AxonApi.guns().flatMap(g -> g.createGun("ak47")).ifPresent(player.getInventory()::addItem);
```

## Co jest

| Interfejs | Daje | Korzysta |
| --- | --- | --- |
| `AxonGunsApi` (bronie, statystyki, amunicja, wybuchowe) | AxonGuns | AxonItems, AXON-Structure, AxonNPC2 |
| `AxonPlotsApi` (działki, rajdy) | AxonPlot | AxonScoreboard |

Kolejne (AXON-Structure dla AxonNPC2, AxonItems, AxonPlot) dochodzą stopniowo.
