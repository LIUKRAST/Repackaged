package net.liukrast.repackaged.mixin.compat.createstockbridge;

import com.simibubi.create.content.logistics.packager.PackagerBlockEntity;
import com.simibubi.create.content.redstone.displayLink.LinkWithBulbBlockEntity;
import net.createmod.catnip.data.Iterate;
import net.liukrast.deployer.lib.logistics.packager.AbstractPackagerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.tom.stockbridge.block.entity.AbstractStockBridgeBlockEntity", remap = false)
public abstract class StockBridgeBlockEntityMixin extends LinkWithBulbBlockEntity {

    private StockBridgeBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Inject(method = "getPackager0", at = @At("HEAD"), cancellable = true)
    private void repackaged$skipGenericPackagers(CallbackInfoReturnable<PackagerBlockEntity> cir) {
        PackagerBlockEntity found = null;
        for (Direction direction : Iterate.directions) {
            if (!level.isLoaded(worldPosition.relative(direction)))
                continue;
            if (level.getBlockEntity(worldPosition.relative(direction)) instanceof PackagerBlockEntity packager
                    && !(packager instanceof AbstractPackagerBlockEntity<?, ?, ?>)) {
                found = packager;
                break;
            }
        }
        cir.setReturnValue(found);
    }
}
