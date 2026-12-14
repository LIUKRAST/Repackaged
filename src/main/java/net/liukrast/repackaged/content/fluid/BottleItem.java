package net.liukrast.repackaged.content.fluid;

import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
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
        consumer.accept(SimpleCustomRenderer.create(this, new BottleRenderer()));
    }
}
