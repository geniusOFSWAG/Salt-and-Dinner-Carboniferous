package net.ilya.saltanddinnermod.worldgen.biome;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.worldgen.ModPlacedFeatures;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModBiomes {
    public static final ResourceKey<Biome> CARBON_BIOME = registerKey("carbon");
    public static final ResourceKey<Biome> CARBON_SEA = registerKey("carbon_sea");
    public static final ResourceKey<Biome> CARBON_UPLAND_FOREST = registerKey("carbon_upland_forest");
    public static final ResourceKey<Biome> CARBON_PLAINS = registerKey("carbon_plains");
    public static final ResourceKey<Biome> CARBON_SEMI_DESERT = registerKey("carbon_semi_desert");
    public static final ResourceKey<Biome> CARBON_HYDROTHERMAL_VENTS =
            ResourceKey.create(Registries.BIOME, new ResourceLocation(Saltanddinnermod.MOD_ID, "carbon_hydrothermal_vents"));

    private static ResourceKey<Biome> registerKey(String name) {
        return ResourceKey.create(Registries.BIOME, new ResourceLocation(Saltanddinnermod.MOD_ID, name));
    }

    public static void bootstrap(BootstapContext<Biome> context) {
        context.register(CARBON_BIOME, carbonSwampBiome(context));
        context.register(CARBON_SEA, carbonSeaBiome(context));
        context.register(CARBON_UPLAND_FOREST, carbonUplandForestBiome(context));
        context.register(CARBON_PLAINS, carbonPlainsBiome(context));
        context.register(CARBON_SEMI_DESERT, carbonSemiDesertBiome(context));
    }

    private static void addBaseCarbonUnderground(BiomeGenerationSettings.Builder builder) {
        BiomeDefaultFeatures.addDefaultCrystalFormations(builder);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(builder);
        builder.addFeature(GenerationStep.Decoration.FLUID_SPRINGS, MiscOverworldPlacements.SPRING_WATER);
        BiomeDefaultFeatures.addDefaultOres(builder);
        BiomeDefaultFeatures.addDefaultSoftDisks(builder);
    }

    private static void addCarbonVegetationOrdered(
            BiomeGenerationSettings.Builder builder,
            boolean hasTrees,
            boolean hasFallenTrees,
            boolean hasFerns,
            boolean hasTallFerns,
            boolean hasFloatingPlants,
            boolean hasWaterPlants,
            boolean hasCoralReefs,
            boolean hasMushrooms
    ) {
        if (hasTrees) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_VEGETATION_PLACED_KEY);
        }
        if (hasFallenTrees) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FALLEN_TREE_PLACED_KEY);
        }
        if (hasFerns) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_FERN_PATCH_PLACED_KEY);
        }
        if (hasTallFerns) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_TALL_FERNS_PLACED_KEY);
        }
        if (hasFloatingPlants) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_FLOATING_PLANTS_PLACED_KEY);
        }
        if (hasWaterPlants) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_WATER_PLANTS_PLACED_KEY);
        }
        if (hasCoralReefs) {
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CARBON_CORAL_REEF_PLACED_KEY);
        }
        if (hasMushrooms) {
            BiomeDefaultFeatures.addDefaultMushrooms(builder);
        }
    }

    private static void addAquaticSpawns(MobSpawnSettings.Builder spawnBuilder, int weightMult) {
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.HELICOPRION_BESSONOWI.get(), 6 * weightMult, 1, 1));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.HELICOPRION_DAVISII.get(), 4 * weightMult, 1, 1));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.EDESTUS.get(), 7 * weightMult, 1, 1));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.XENACANTHUS.get(), 10 * weightMult, 1, 2));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.CTENACANTHUS.get(), 9 * weightMult, 1, 2));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.HYBODUS.get(), 10 * weightMult, 1, 2));

        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.STETHACANTHUS.get(), 10 * weightMult, 1, 2));
        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.ORODUS.get(), 9 * weightMult, 1, 2));
        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.TRISTICHIUS.get(), 14 * weightMult, 2, 4));
        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.TULLIMONSTRUM.get(), 12 * weightMult, 1, 3));
        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.EURYNOTUS.get(), 16 * weightMult, 2, 4));
    }

    private static void addFreshwaterAmphibianSpawns(MobSpawnSettings.Builder spawnBuilder, int weightMult) {
        spawnBuilder.addSpawn(MobCategory.AXOLOTLS,
                new MobSpawnSettings.SpawnerData(ModEntities.DIPLOCAULUS.get(), 20, 1, 3));
        spawnBuilder.addSpawn(MobCategory.WATER_CREATURE,
                new MobSpawnSettings.SpawnerData(ModEntities.CRASSIGYRINUS.get(), 8 * weightMult, 1, 2));
        spawnBuilder.addSpawn(MobCategory.WATER_AMBIENT,
                new MobSpawnSettings.SpawnerData(ModEntities.ADELOGYRINUS.get(), 10 * weightMult, 1, 2));
    }

    public static Biome carbonSwampBiome(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.creatureGenerationProbability(0.32F);

        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.ARTHROPLEURA.get(), 16, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.GREERERPETON.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.PEDERPES.get(), 9, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.HYLONOMUS.get(), 8, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.AMPHIBAMUS.get(), 10, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.EUPHOBERIA.get(), 9, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.MEGALOCEPHALUS.get(), 9, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.BOJOPHLEBIA.get(), 9, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.PROTOPHASMA.get(), 9, 1, 3));

        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.MEGANEURA.get(), 8, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.MEGANEUROPSIS.get(), 8, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.PULMONOSCORPIUS.get(), 7, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.PROTEROGYRINUS.get(), 8, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.PHOLIDERPETON.get(), 8, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.ANTHRACOSAURUS.get(), 7, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.EOGYRINUS.get(), 7, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.ERYOPS.get(), 7, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.EDOPS.get(), 7, 1, 1));

        addAquaticSpawns(spawnBuilder, 1);
        addFreshwaterAmphibianSpawns(spawnBuilder, 1);

        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER)
        );
        addBaseCarbonUnderground(biomeBuilder);

        biomeBuilder.addFeature(GenerationStep.Decoration.LAKES, ModPlacedFeatures.CARBON_MARSH_PLACED_KEY);
        biomeBuilder.addFeature(GenerationStep.Decoration.LAKES, ModPlacedFeatures.CARBON_STREAM_PLACED_KEY);

        addCarbonVegetationOrdered(biomeBuilder, true, true, true, true, true, true, true, true);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .downfall(0.95F)
                .temperature(0.85F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x265C4E)
                        .waterFogColor(0x112E27)
                        .skyColor(0x7BB8A4)
                        .fogColor(0x98CFC0)
                        .grassColorOverride(0x326E35)
                        .foliageColorOverride(0x27592B)
                        .ambientParticle(new AmbientParticleSettings(ParticleTypes.SPORE_BLOSSOM_AIR, 0.018F))
                        .ambientLoopSound(SoundEvents.AMBIENT_BASALT_DELTAS_LOOP)
                        .ambientMoodSound(new AmbientMoodSettings(SoundEvents.AMBIENT_CRIMSON_FOREST_MOOD, 4500, 8, 2.0D))
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_LUSH_CAVES))
                        .build())
                .build();
    }

    public static Biome carbonSeaBiome(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.creatureGenerationProbability(0.32F);
        addAquaticSpawns(spawnBuilder, 2);

        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER)
        );
        addBaseCarbonUnderground(biomeBuilder);

        addCarbonVegetationOrdered(biomeBuilder, false, false, false, false, true, true, true, false);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .downfall(0.85F)
                .temperature(0.85F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x2E7D73)
                        .waterFogColor(0x143D38)
                        .skyColor(0x82C7BD)
                        .fogColor(0xA3DBD2)
                        .grassColorOverride(0x3B7A3E)
                        .foliageColorOverride(0x2F6B33)
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_UNDER_WATER))
                        .build())
                .build();
    }

    public static Biome carbonUplandForestBiome(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.creatureGenerationProbability(0.32F);

        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.ARTHROPLEURA.get(), 18, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.EUPHOBERIA.get(), 14, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.HYLONOMUS.get(), 14, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.PEDERPES.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.AMPHIBAMUS.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.PROTOPHASMA.get(), 12, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.BOJOPHLEBIA.get(), 10, 1, 3));

        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.MEGANEURA.get(), 9, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.MEGANEUROPSIS.get(), 9, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.PULMONOSCORPIUS.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.ERYOPS.get(), 7, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.EDOPS.get(), 7, 1, 1));

        addAquaticSpawns(spawnBuilder, 1);
        addFreshwaterAmphibianSpawns(spawnBuilder, 1);

        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER)
        );
        addBaseCarbonUnderground(biomeBuilder);

        biomeBuilder.addFeature(GenerationStep.Decoration.LAKES, ModPlacedFeatures.CARBON_MARSH_PLACED_KEY);
        biomeBuilder.addFeature(GenerationStep.Decoration.LAKES, ModPlacedFeatures.CARBON_STREAM_PLACED_KEY);

        addCarbonVegetationOrdered(biomeBuilder, true, true, true, true, true, true, true, true);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .downfall(0.75F)
                .temperature(0.85F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x2E6E5E)
                        .waterFogColor(0x163830)
                        .skyColor(0x88C7B4)
                        .fogColor(0xA6D9C8)
                        .grassColorOverride(0x3D7D3B)
                        .foliageColorOverride(0x2E692D)
                        .ambientParticle(new AmbientParticleSettings(ParticleTypes.SPORE_BLOSSOM_AIR, 0.010F))
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_LUSH_CAVES))
                        .build())
                .build();
    }

    public static Biome carbonPlainsBiome(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.creatureGenerationProbability(0.32F);

        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.HYLONOMUS.get(), 14, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.MEGALOCEPHALUS.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.AMPHIBAMUS.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.BOJOPHLEBIA.get(), 12, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.PROTOPHASMA.get(), 12, 1, 3));

        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.ERYOPS.get(), 8, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.EDOPS.get(), 8, 1, 1));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.MEGANEURA.get(), 8, 1, 2));

        addFreshwaterAmphibianSpawns(spawnBuilder, 1);

        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER)
        );
        addBaseCarbonUnderground(biomeBuilder);

        addCarbonVegetationOrdered(biomeBuilder, false, true, true, false, false, false, false, false);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .downfall(0.55F)
                .temperature(0.90F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x347A68)
                        .waterFogColor(0x184036)
                        .skyColor(0x8FD1BE)
                        .fogColor(0xB0E0D2)
                        .grassColorOverride(0x4E8A3E)
                        .foliageColorOverride(0x3F7832)
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_MEADOW))
                        .build())
                .build();
    }

    public static Biome carbonSemiDesertBiome(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        spawnBuilder.creatureGenerationProbability(0.12F);

        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.HYLONOMUS.get(), 16, 1, 3));
        spawnBuilder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(ModEntities.EUPHOBERIA.get(), 10, 1, 2));
        spawnBuilder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(ModEntities.PULMONOSCORPIUS.get(), 14, 1, 3));

        addFreshwaterAmphibianSpawns(spawnBuilder, 1);

        BiomeGenerationSettings.Builder biomeBuilder = new BiomeGenerationSettings.Builder(
                context.lookup(Registries.PLACED_FEATURE),
                context.lookup(Registries.CONFIGURED_CARVER)
        );
        addBaseCarbonUnderground(biomeBuilder);

        addCarbonVegetationOrdered(biomeBuilder, false, true, true, false, false, false, false, false);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0.15F)
                .temperature(1.35F)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(0x3D826E)
                        .waterFogColor(0x1C4237)
                        .skyColor(0x9ED1BA)
                        .fogColor(0xC9DEC9)
                        .grassColorOverride(0x6E8242)
                        .foliageColorOverride(0x5E7036)
                        .backgroundMusic(Musics.createGameMusic(SoundEvents.MUSIC_BIOME_BADLANDS))
                        .build())
                .build();
    }
}