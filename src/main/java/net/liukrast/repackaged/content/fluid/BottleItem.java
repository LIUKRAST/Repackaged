package net.liukrast.repackaged.content.fluid;

import net.liukrast.deployer.lib.logistics.packager.CustomPackageStyle;
import net.liukrast.deployer.lib.logistics.packager.StockInventoryType;
import net.liukrast.repackaged.content.UnwrappablePackageItem;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class BottleItem extends UnwrappablePackageItem {
    public BottleItem(Properties properties, CustomPackageStyle style, Supplier<StockInventoryType<?, ?, ?>> type, String descriptionId) {
        super(properties, style, type, descriptionId);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        // Built inside BottleRenderer: a renderer created here would make the verifier load
        // client-only classes when BottleItem is loaded on a dedicated server
        consumer.accept(BottleRenderer.clientExtensions(this));
    }
}
