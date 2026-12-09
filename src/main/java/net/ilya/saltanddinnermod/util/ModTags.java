package net.ilya.saltanddinnermod.util;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Biomes {
        public static final TagKey<Biome> IS_CARBON = TagKey.create(
                Registries.BIOME,
                new ResourceLocation(Saltanddinnermod.MOD_ID, "is_carbon")
        );
    }

    public  static class Blocks {
        private static TagKey<Block> tag(String name) {
            return BlockTags.create(new ResourceLocation(Saltanddinnermod.MOD_ID, name));
        }
    }

    public static class Items {

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(new ResourceLocation(Saltanddinnermod.MOD_ID, name));
        }
    }
}
