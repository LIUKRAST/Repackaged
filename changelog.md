Fixes
- [Package Shelves can be duplicated](https://github.com/LIUKRAST/Repackaged/issues/24)
- [Fluid packagers do not use Fluid fill/drain correctly](https://github.com/LIUKRAST/Repackaged/issues/23)
- [Battery charger creates empty batteries](https://github.com/LIUKRAST/Repackaged/issues/22)
- [Package Shelves crash when wrenched](https://github.com/LIUKRAST/Repackaged/issues/15)
- [Bottles & Batteries voiding on saws and when right-clicked](https://github.com/LIUKRAST/Repackaged/issues/7)
- [Rare bottles are missing models and translation key](https://github.com/LIUKRAST/Repackaged/issues/21)
- [Missing Packager Connector recipe](https://github.com/LIUKRAST/Repackaged/issues/25)
- [Battery Charger model has Z-fighting](https://github.com/LIUKRAST/Repackaged/issues/29)
- [Gauges do not send energy ingredient for recipes](https://github.com/LIUKRAST/Repackaged/issues/41)
- [Alt+scroll does not work in the recipe menu for energy gauges](https://github.com/LIUKRAST/Repackaged/issues/42)
- [Bottles and batteries can't be turned into Package Couriers planes](https://github.com/LIUKRAST/Repackaged/issues/44)

Features
- [Create Stock Bridge: fluids and energy (with Applied Flux) stored in AE2 can be ordered through a fluid packager or battery charger placed against the bridge](https://github.com/LIUKRAST/Repackaged/issues/19)
- [Battery Chargers accept energy from outside into an internal buffer, so they work with Create: Power Grid's Device Connector](https://github.com/LIUKRAST/Repackaged/issues/43)
- [Configurable bottle jar capacity](https://github.com/LIUKRAST/Repackaged/issues/16)
- Batteries will now spawn a lightning when opened if they contain more than 100.000⚡ (configurable)
- ValueEditBox implementation
- New Chinese (simplified), Russian, Japanese and German localisation

Compatibility
- Create Factory Logistics is marked as incompatible: Deployer and Extra Gauges now work with it, Repackaged does not yet (support is planned, see [fl.md](https://github.com/LIUKRAST/Deployer/blob/master/fl.md))
- Built against compat_manager 1.0.8, so the Create Stock Bridge mixins load only when that mod is installed
