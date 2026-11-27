package net.liukrast.repackaged.datagen.tags;

import com.simibubi.create.AllTags;
import net.liukrast.repackaged.Repackaged;
import net.liukrast.repackaged.registry.RepackagedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.system.NonnullDefault;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@NonnullDefault
public class RepackagedItemTagsProvider extends ItemTagsProvider {
    public RepackagedItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Repackaged.CONSTANTS.getModId(), existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var packages = tag(AllTags.AllItemTags.PACKAGES.tag);
        Stream.of(RepackagedItems.STANDARD_BOTTLES, RepackagedItems.RARE_BOTTLES, RepackagedItems.STANDARD_BATTERIES, RepackagedItems.RARE_BATTERIES)
                .flatMap(list -> list.stream())
                .forEach(item -> packages.add(item.get()));
    }
}
