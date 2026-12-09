package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.ModWorldPresets;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.WorldPresetTagsProvider;
import net.minecraft.tags.WorldPresetTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModWorldPresetTagGenerator extends WorldPresetTagsProvider {
    public ModWorldPresetTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pProvider, Saltanddinnermod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(WorldPresetTags.NORMAL)
                .add(ModWorldPresets.CARBON_WORLD);
    }
}