package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Saltanddinnermod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(Modblocks.SALT_CRYSTAL_BLOCK.get(),
                        Modblocks.RAW_SALT_BLOCK.get(),
                        Modblocks.DEEPSLATE_SALT_ORE.get(),
                        Modblocks.SALT_ORE.get(),
                        Modblocks.LIMESTONE.get(),
                        Modblocks.RUGOSA_BLOCK.get(),
                        Modblocks.FAVOSITES_BLOCK.get(),
                        Modblocks.CANINIA_BLOCK.get(),
                        Modblocks.LITHOSTROTION_BLOCK.get(),
                        Modblocks.SYRINGOPORIDAE_BLOCK.get(),
                        Modblocks.SOLENOPORA_BLOCK.get()
                );

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(Modblocks.SALT_BLOCK.get());

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(Modblocks.SALT_CRYSTAL_BLOCK.get(),
                        Modblocks.RAW_SALT_BLOCK.get(),
                        Modblocks.DEEPSLATE_SALT_ORE.get(),
                        Modblocks.SALT_ORE.get()
                );

        this.tag(BlockTags.LOGS_THAT_BURN)
                .add(Modblocks.LEPIDODENDRON_LOG.get(), Modblocks.SIGILLARIA_LOG.get());
        this.tag(BlockTags.PLANKS)
                .add(Modblocks.LEPIDODENDRON_PLANKS.get(), Modblocks.SIGILLARIA_PLANKS.get());
        this.tag(BlockTags.LEAVES)
                .add(Modblocks.LEPIDODENDRON_LEAVES.get(), Modblocks.SIGILLARIA_LEAVES.get());

        this.tag(BlockTags.CORAL_PLANTS)
                .add(Modblocks.RUGOSA.get(),
                        Modblocks.FAVOSITES.get(),
                        Modblocks.SYRINGOPORIDAE.get(),
                        Modblocks.LITHOSTROTION.get(),
                        Modblocks.CANINIA.get());

        this.tag(BlockTags.LOGS_THAT_BURN)
                .add(Modblocks.LEPIDODENDRON_LOG.get())
                .add(Modblocks.SIGILLARIA_LOG.get());

        this.tag(BlockTags.LOGS)
                .add(Modblocks.LEPIDODENDRON_LOG.get())
                .add(Modblocks.SIGILLARIA_LOG.get());

        this.tag(BlockTags.PLANKS)
                .add(Modblocks.LEPIDODENDRON_PLANKS.get())
                .add(Modblocks.SIGILLARIA_PLANKS.get());

        this.tag(BlockTags.LEAVES)
                .add(Modblocks.LEPIDODENDRON_LEAVES.get())
                .add(Modblocks.SIGILLARIA_LEAVES.get());

        this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(Modblocks.LEPIDODENDRON_LOG.get())
                .add(Modblocks.LEPIDODENDRON_PLANKS.get())
                .add(Modblocks.SIGILLARIA_LOG.get())
                .add(Modblocks.SIGILLARIA_PLANKS.get());
    }
}