package net.liukrast.repackaged.mixin.compat.createstockbridge;

import com.simibubi.create.content.logistics.packagerLink.LogisticallyLinkedBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.createmod.catnip.data.Iterate;
import net.createmod.catnip.data.Pair;
import net.liukrast.deployer.lib.logistics.packager.AbstractInventorySummary;
import net.liukrast.deployer.lib.logistics.packager.AbstractPackagerBlockEntity;
import net.liukrast.deployer.lib.logistics.packager.GenericPackagingRequest;
import net.liukrast.deployer.lib.logistics.packager.IdentifiedContainer;
import net.liukrast.deployer.lib.logistics.packager.StockInventoryType;
import net.liukrast.deployer.lib.logistics.stockTicker.GenericOrderContained;
import net.liukrast.deployer.lib.mixinExtensions.LLBExtension;
import net.minecraft.core.Direction;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

@Pseudo
@Mixin(targets = "com.tom.stockbridge.block.entity.BridgeBehaviour", remap = false)
public abstract class BridgeBehaviourMixin extends LogisticallyLinkedBehaviour implements LLBExtension {

    private BridgeBehaviourMixin(SmartBlockEntity be, boolean global) {
        super(be, global);
    }

    @Override
    public <K, V, H> AbstractInventorySummary<K, V> deployer$getSummary(StockInventoryType<K, V, H> type, @Nullable IdentifiedContainer<H> ignoredHandler) {
        AbstractPackagerBlockEntity<K, V, H> packager = repackaged$getPackager(type);
        if (packager == null || packager.isTargetingSameContainer(ignoredHandler))
            return type.networkHandler().empty();
        return packager.getAvailableStacks();
    }

    @Override
    public <K, V, H> Pair<AbstractPackagerBlockEntity<K, V, H>, GenericPackagingRequest<V>> deployer$processRequests(StockInventoryType<K, V, H> type, V stack, int amount, String address, int linkIndex, MutableBoolean finalLink, int orderId, @Nullable GenericOrderContained<V> context, @Nullable IdentifiedContainer<H> ignoredHandler) {
        AbstractPackagerBlockEntity<K, V, H> packager = repackaged$getPackager(type);
        if (packager == null || packager.isTargetingSameContainer(ignoredHandler))
            return null;
        int available = packager.getAvailableStacks().getCountOf(stack);
        if (available == 0)
            return null;
        return Pair.of(packager, GenericPackagingRequest.create(stack, Math.min(amount, available), address, linkIndex, finalLink, 0, orderId, context));
    }

    @Unique
    @SuppressWarnings("unchecked")
    private <K, V, H> AbstractPackagerBlockEntity<K, V, H> repackaged$getPackager(StockInventoryType<K, V, H> type) {
        if (redstonePower == 15 || getWorld() == null)
            return null;
        for (Direction direction : Iterate.directions) {
            if (!getWorld().isLoaded(getPos().relative(direction)))
                continue;
            if (getWorld().getBlockEntity(getPos().relative(direction)) instanceof AbstractPackagerBlockEntity<?, ?, ?> packager
                    && packager.getStockType() == type)
                return (AbstractPackagerBlockEntity<K, V, H>) packager;
        }
        return null;
    }
}
