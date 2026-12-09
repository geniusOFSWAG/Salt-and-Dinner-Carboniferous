package net.ilya.saltanddinnermod.block;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.custom.*;
import net.ilya.saltanddinnermod.fluid.ModFluids;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class Modblocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<Block> SALT_BLOCK = registerBlock("salt_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CALCITE).sound(SoundType.CALCITE).strength(1.5F)));

    public static final RegistryObject<Block> RAW_SALT_BLOCK = registerBlock("raw_salt_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).sound(SoundType.STONE).strength(2.0F)));

    public static final RegistryObject<Block> SALT_CRYSTAL_BLOCK = registerBlock("salt_crystal_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).sound(SoundType.AMETHYST).strength(1.8F)));

    public static final RegistryObject<Block> BUDDING_SALT_BLOCK = registerBlock("budding_salt_block",
            () -> new BuddingSaltBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST).randomTicks().sound(SoundType.AMETHYST).strength(1.8F)));

    public static final RegistryObject<Block> SALT_ORE = registerBlock("salt_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.IRON_ORE).strength(3.0F)));

    public static final RegistryObject<Block> DEEPSLATE_SALT_ORE = registerBlock("deepslate_salt_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_IRON_ORE).strength(4.5F)));

    public static final RegistryObject<Block> SALT_CLUSTER = registerBlock("salt_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).noOcclusion().lightLevel(s -> 5)));

    public static final RegistryObject<Block> LARGE_SALT_BUD = registerBlock("large_salt_bud",
            () -> new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD).noOcclusion().lightLevel(s -> 4)));

    public static final RegistryObject<Block> MEDIUM_SALT_BUD = registerBlock("medium_salt_bud",
            () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD).noOcclusion().lightLevel(s -> 2)));

    public static final RegistryObject<Block> SMALL_SALT_BUD = registerBlock("small_salt_bud",
            () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD).noOcclusion().lightLevel(s -> 1)));

    public static final RegistryObject<Block> POINTED_SALT = registerBlock("pointed_salt",
            () -> new PointedSaltBlock(BlockBehaviour.Properties.copy(Blocks.POINTED_DRIPSTONE)
                    .noOcclusion().randomTicks().sound(SoundType.AMETHYST_CLUSTER).strength(1.2F)));

    public static final RegistryObject<LiquidBlock> HYDROCHLORIC_ACID_BLOCK = BLOCKS.register("hydrochloric_acid_block",
            () -> new LiquidBlock(ModFluids.SOURCE_HYDROCHLORIC_ACID, BlockBehaviour.Properties.copy(Blocks.WATER).noLootTable()));

    public static final RegistryObject<LiquidBlock> SALT_SOLUTION_BLOCK = BLOCKS.register("salt_solution_block",
            () -> new LiquidBlock(ModFluids.SOURCE_SALT_SOLUTION, BlockBehaviour.Properties.copy(Blocks.WATER).noLootTable()));

    public static final RegistryObject<Block> LEPIDODENDRON_LOG = registerBlock("lepidodendron_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).strength(2.5F)));
    public static final RegistryObject<Block> LEPIDODENDRON_PLANKS = registerBlock("lepidodendron_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> LEPIDODENDRON_LEAVES = registerBlock("lepidodendron_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));

    public static final RegistryObject<Block> SIGILLARIA_LOG = registerBlock("sigillaria_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_LOG).strength(2.5F)));
    public static final RegistryObject<Block> SIGILLARIA_PLANKS = registerBlock("sigillaria_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SPRUCE_PLANKS)));
    public static final RegistryObject<Block> SIGILLARIA_LEAVES = registerBlock("sigillaria_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_LEAVES)));

    public static final RegistryObject<Block> CALAMITES_STALK = registerBlock("calamites_stalk",
            () -> new CalamitesBlock(BlockBehaviour.Properties.copy(Blocks.BAMBOO)
                    .sound(SoundType.BAMBOO).noOcclusion().randomTicks()));

    public static final RegistryObject<Block> CARBON_FERN = registerBlock("carbon_fern",
            () -> new TallGrassBlock(BlockBehaviour.Properties.copy(Blocks.FERN)
                    .noCollission().instabreak().sound(SoundType.GRASS)));

    public static final RegistryObject<Block> PALAEOCHARA = registerBlock("palaeochara",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS)
                    .noCollission().instabreak().sound(SoundType.WET_GRASS)));

    public static final RegistryObject<Block> ASTEROPHYLLITES = registerBlock("asterophyllites",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS)
                    .noCollission().instabreak().sound(SoundType.WET_GRASS)));

    public static final RegistryObject<Block> SPHENOPHYLLUM = registerBlock("sphenophyllum",
            () -> new CarbonLandPlantBlock(BlockBehaviour.Properties.copy(Blocks.FERN).noCollission().instabreak().sound(SoundType.GRASS)));
    public static final RegistryObject<Block> LYCOPODIOPSIDA = registerBlock("lycopodiopsida",
            () -> new CarbonLandPlantBlock(BlockBehaviour.Properties.copy(Blocks.FERN).noCollission().instabreak().sound(SoundType.GRASS)));
    public static final RegistryObject<Block> SELAGINELLA = registerBlock("selaginella",
            () -> new CarbonLandPlantBlock(BlockBehaviour.Properties.copy(Blocks.FERN).noCollission().instabreak().sound(SoundType.MOSS)));
    public static final RegistryObject<Block> EPIDRYOS = registerBlock("epidryos",
            () -> new CarbonLandPlantBlock(BlockBehaviour.Properties.copy(Blocks.FERN).noCollission().instabreak().sound(SoundType.GRASS)));

    public static final RegistryObject<Block> MEDULLOSA = registerBlock("medullosa",
            () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.LARGE_FERN).noCollission().instabreak().sound(SoundType.GRASS)));
    public static final RegistryObject<Block> PSARONIUS = registerBlock("psaronius",
            () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.LARGE_FERN).noCollission().instabreak().sound(SoundType.GRASS)));

    public static final RegistryObject<Block> ANNULARIA = registerBlock("annularia",
            () -> new CarbonFloatingPlantBlock(BlockBehaviour.Properties.copy(Blocks.LILY_PAD).noCollission().instabreak().sound(SoundType.LILY_PAD)));

    public static final RegistryObject<Block> CHAROPHYTA = registerBlock("charophyta",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> CALAMOSTACHYS = registerBlock("calamostachys",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> CHALONERIA = registerBlock("chaloneria",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> DASYCLADALES = registerBlock("dasycladales",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> RED_ALGAE = registerBlock("red_algae",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> ISOETES = registerBlock("isoetes",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> EQUISETALES = registerBlock("equisetales",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));

    public static final RegistryObject<Block> RUGOSA = registerBlock("rugosa",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> FAVOSITES = registerBlock("favosites",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.BRAIN_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> EUGONOPHYLLUM = registerBlock("eugonophyllum",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> IVANOVIA = registerBlock("ivanovia",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS).noCollission().instabreak().sound(SoundType.WET_GRASS)));
    public static final RegistryObject<Block> SYRINGOPORIDAE = registerBlock("syringoporidae",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> LITHOSTROTION = registerBlock("lithostrotion",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.HORN_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> CANINIA = registerBlock("caninia",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> SOLENOPORA = registerBlock("solenopora",
            () -> new CarbonWaterPlantBlock(BlockBehaviour.Properties.copy(Blocks.BRAIN_CORAL).noCollission().instabreak().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> LIMESTONE = registerBlock("limestone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CALCITE).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final RegistryObject<Block> RUGOSA_BLOCK = registerBlock("rugosa_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> FAVOSITES_BLOCK = registerBlock("favosites_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRAIN_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> CANINIA_BLOCK = registerBlock("caninia_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> LITHOSTROTION_BLOCK = registerBlock("lithostrotion_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.HORN_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> SYRINGOPORIDAE_BLOCK = registerBlock("syringoporidae_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.FIRE_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> SOLENOPORA_BLOCK = registerBlock("solenopora_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRAIN_CORAL_BLOCK).strength(1.5F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> EUGONOPHYLLUM_BLOCK = registerBlock("eugonophyllum_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK).strength(1.2F, 4.0F).sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> IVANOVIA_BLOCK = registerBlock("ivanovia_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK).strength(1.2F, 4.0F).sound(SoundType.CORAL_BLOCK)));
    public static final RegistryObject<Block> GIANT_HORSETAIL = registerBlock("giant_horsetail",
            () -> new GiantHorsetailBlock(BlockBehaviour.Properties.copy(Blocks.SUGAR_CANE)
                    .noOcclusion()
                    .sound(SoundType.GRASS)));

    public static final RegistryObject<Block> SHORELINE_DEBRIS = registerBlock("shoreline_debris",
            () -> new ShorelineDebrisBlock(BlockBehaviour.Properties.copy(Blocks.SEAGRASS)
                    .strength(0.4F)
                    .noOcclusion()
                    .sound(SoundType.WET_GRASS)));

    public static final RegistryObject<Block> BLACK_SMOKER = registerBlock("black_smoker",
            () -> new BlackSmokerBlock(BlockBehaviour.Properties.copy(Blocks.ANDESITE)
                    .strength(2.5F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));

    public static final RegistryObject<Block> PALEOZOIC_FOSSIL_DEPOSIT = registerBlock("paleozoic_fossil_deposit",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.COAL_ORE)
                    .strength(2.4F, 4.5F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE),
                    UniformInt.of(1, 3)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        Moditems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}