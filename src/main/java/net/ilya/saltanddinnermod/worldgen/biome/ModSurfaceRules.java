package net.ilya.saltanddinnermod.worldgen.biome;

import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModSurfaceRules {
    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
    private static final SurfaceRules.RuleSource MUD = makeStateRule(Blocks.MUD);
    private static final SurfaceRules.RuleSource PODZOL = makeStateRule(Blocks.PODZOL);
    private static final SurfaceRules.RuleSource SAND = makeStateRule(Blocks.SAND);
    private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);
    private static final SurfaceRules.RuleSource RED_SAND = makeStateRule(Blocks.RED_SAND);
    private static final SurfaceRules.RuleSource RED_SANDSTONE = makeStateRule(Blocks.RED_SANDSTONE);
    private static final SurfaceRules.RuleSource TERRACOTTA = makeStateRule(Blocks.TERRACOTTA);
    private static final SurfaceRules.RuleSource ORANGE_TERRACOTTA = makeStateRule(Blocks.ORANGE_TERRACOTTA);
    private static final SurfaceRules.RuleSource ANDESITE = makeStateRule(Blocks.ANDESITE);
    private static final SurfaceRules.RuleSource LIMESTONE = makeStateRule(Modblocks.LIMESTONE.get());
    private static final SurfaceRules.RuleSource SALT_BLOCK = makeStateRule(Modblocks.SALT_BLOCK.get());
    private static final SurfaceRules.RuleSource SALT_ORE = makeStateRule(Modblocks.SALT_ORE.get());
    private static final SurfaceRules.RuleSource PALEOZOIC_FOSSIL_DEPOSIT = makeStateRule(Modblocks.PALEOZOIC_FOSSIL_DEPOSIT.get());
    private static final SurfaceRules.RuleSource COAL_ORE = makeStateRule(Blocks.COAL_ORE);
    private static final SurfaceRules.RuleSource COAL_BLOCK = makeStateRule(Blocks.COAL_BLOCK);
    private static final SurfaceRules.RuleSource BONE_BLOCK = makeStateRule(Blocks.BONE_BLOCK);

    public static SurfaceRules.RuleSource makeRules() {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);
        SurfaceRules.ConditionSource isMountainElevation = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(82), 0);
        SurfaceRules.ConditionSource isHighPeak = SurfaceRules.yBlockCheck(VerticalAnchor.absolute(94), 0);
        SurfaceRules.ConditionSource isSteepSlope = SurfaceRules.steep();

        SurfaceRules.RuleSource semiDesertMountainSurface = SurfaceRules.sequence(
                SurfaceRules.ifTrue(isSteepSlope, SurfaceRules.sequence(
                        SurfaceRules.ifTrue(isHighPeak, ORANGE_TERRACOTTA),
                        TERRACOTTA
                )),
                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, RED_SAND),
                SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, RED_SANDSTONE),
                TERRACOTTA
        );

        SurfaceRules.RuleSource semiDesertLowlandSurface = SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SAND),
                SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, SANDSTONE)
        );

        SurfaceRules.RuleSource semiDesertRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_SEMI_DESERT),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(isMountainElevation, semiDesertMountainSurface),
                        semiDesertLowlandSurface
                )
        );

        SurfaceRules.RuleSource hydrothermalFloorMix = SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.CALCITE, 0.25D, 0.55D), SALT_ORE),
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.GRAVEL, -0.15D, 0.35D), SALT_BLOCK),
                ANDESITE
        );

        SurfaceRules.RuleSource hydrothermalRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_HYDROTHERMAL_VENTS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, hydrothermalFloorMix),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, hydrothermalFloorMix)
                )
        );

        SurfaceRules.RuleSource seaRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_SEA),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SAND),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, LIMESTONE)
                )
        );

        SurfaceRules.RuleSource uplandRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_UPLAND_FOREST),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
                                SurfaceRules.ifTrue(isAtOrAboveWaterLevel, PODZOL)),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, DIRT)
                )
        );

        SurfaceRules.RuleSource plainsRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_PLAINS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
                                SurfaceRules.ifTrue(isAtOrAboveWaterLevel, GRASS_BLOCK)),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, DIRT)
                )
        );


        SurfaceRules.RuleSource swampRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.CARBON_BIOME),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR,
                                SurfaceRules.sequence(
                                        SurfaceRules.ifTrue(isAtOrAboveWaterLevel, GRASS_BLOCK),
                                        MUD
                                )),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, MUD)
                )
        );

     SurfaceRules.ConditionSource inAnyCarbonBiome = SurfaceRules.isBiome(
                ModBiomes.CARBON_BIOME,
                ModBiomes.CARBON_UPLAND_FOREST,
                ModBiomes.CARBON_PLAINS,
                ModBiomes.CARBON_SEMI_DESERT,
                ModBiomes.CARBON_SEA
        );
        SurfaceRules.ConditionSource betweenDirtAndStone = SurfaceRules.stoneDepthCheck(
                3, true, 5, CaveSurface.FLOOR
        );
        SurfaceRules.RuleSource paleozoicStratumRule = SurfaceRules.ifTrue(
                inAnyCarbonBiome,
                SurfaceRules.ifTrue(
                        betweenDirtAndStone,
                        SurfaceRules.sequence(
                                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.CALCITE, 0.48D, 0.58D), BONE_BLOCK),
                                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.GRAVEL, 0.50D, 0.62D), COAL_BLOCK),
                                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE_SECONDARY, -0.15D, 0.28D), PALEOZOIC_FOSSIL_DEPOSIT),
                                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE_SECONDARY, 0.28D, 0.48D), COAL_ORE),
                                LIMESTONE
                        )
                )
        );

        return SurfaceRules.sequence(
                semiDesertRules,
                hydrothermalRules,
                seaRules,
                uplandRules,
                plainsRules,
                swampRules,
                paleozoicStratumRule
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}