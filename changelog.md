Features
- The fluid and energy parts of the mod can be turned off separately with `fluidModule` and `energyModule` in `config/repackaged-startup.toml` ([#51](https://github.com/LIUKRAST/Repackaged/issues/51)). A disabled part hides its items from the creative tab and JEI, removes their recipes and its Stock Keeper and Redstone Requester tabs. Its items stay registered, so worlds that already use them keep working. Requires a restart

Fixes
- [Battery Chargers did not charge from Create: Electro Energetics converters](https://github.com/LIUKRAST/Repackaged/issues/49): a storage behind the charger that reports energy but gives none no longer blocks the charger. The internal buffer now always takes energy pushed into the charger and is used after the storage behind it, and the Stock Ticker only counts energy the charger can actually take
- Battery Chargers no longer play the charging effect when no energy was moved
