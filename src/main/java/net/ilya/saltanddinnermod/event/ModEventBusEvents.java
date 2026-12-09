package net.ilya.saltanddinnermod.event;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.custom.*;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;

public class ModEventBusEvents {

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SALT_LARVA.get(), SaltLarvaEntity.createAttributes().build());
        event.put(ModEntities.GIANT_CENTIPEDE.get(), GiantCentipedeEntity.createAttributes().build());
        event.put(ModEntities.ARTHROPLEURA.get(), ArthropleuraEntity.createAttributes().build());
        event.put(ModEntities.KING_LARVA.get(), KingLarvaEntity.createAttributes().build());
        event.put(ModEntities.MEGANEURA.get(), MeganeuraEntity.createAttributes().build());
        event.put(ModEntities.PULMONOSCORPIUS.get(), PulmonoscorpiusEntity.createAttributes().build());
        event.put(ModEntities.DIPLOCAULUS.get(), DiplocaulusEntity.createAttributes().build());
        event.put(ModEntities.XENACANTHUS.get(), XenacanthusEntity.createAttributes().build());
        event.put(ModEntities.MEGANEUROPSIS.get(), CarbonFlyingInsectEntity.createAttributes(22.0D, 0.48D, 5.0D).build());
        event.put(ModEntities.BOJOPHLEBIA.get(), CarbonFlyingInsectEntity.createAttributes(12.0D, 0.42D, 1.0D).build());
        event.put(ModEntities.PROTOPHASMA.get(), CarbonFlyingInsectEntity.createAttributes(10.0D, 0.38D, 1.0D).build());

        event.put(ModEntities.PROTEROGYRINUS.get(), CarbonAmphibianEntity.createAttributes(32.0D, 0.30D, 7.0D).build());
        event.put(ModEntities.GREERERPETON.get(), CarbonAmphibianEntity.createAttributes(24.0D, 0.28D, 4.0D).build());
        event.put(ModEntities.PHOLIDERPETON.get(), CarbonAmphibianEntity.createAttributes(34.0D, 0.30D, 7.5D).build());
        event.put(ModEntities.PEDERPES.get(), CarbonAmphibianEntity.createAttributes(20.0D, 0.28D, 3.0D).build());
        event.put(ModEntities.HYLONOMUS.get(), CarbonAmphibianEntity.createAttributes(8.0D, 0.34D, 1.0D).build());
        event.put(ModEntities.AMPHIBAMUS.get(), CarbonAmphibianEntity.createAttributes(8.0D, 0.30D, 1.0D).build());
        event.put(ModEntities.EUPHOBERIA.get(), CarbonAmphibianEntity.createAttributes(12.0D, 0.26D, 2.0D).build());

        event.put(ModEntities.CTENACANTHUS.get(), CarbonAquaticEntity.createAttributes(36.0D, 1.15D, 8.0D).build());
        event.put(ModEntities.TULLIMONSTRUM.get(), CarbonAquaticEntity.createAttributes(12.0D, 0.90D, 1.0D).build());
        event.put(ModEntities.ADELOGYRINUS.get(), CarbonAquaticEntity.createAttributes(14.0D, 0.95D, 2.0D).build());
        event.put(ModEntities.EURYNOTUS.get(), CarbonAquaticEntity.createAttributes(10.0D, 1.00D, 1.0D).build());
        event.put(ModEntities.ANTHRACOSAURUS.get(), CarbonAmphibianEntity.createAttributes(42.0D, 0.25D, 8.0D).build());
        event.put(ModEntities.CRASSIGYRINUS.get(), CarbonAquaticEntity.createAttributes(32.0D, 0.30D, 7.0D).build());
        event.put(ModEntities.EOGYRINUS.get(), CarbonAmphibianEntity.createAttributes(48.0D, 0.24D, 9.0D).build());
        event.put(ModEntities.ERYOPS.get(), CarbonAmphibianEntity.createAttributes(36.0D, 0.23D, 7.0D).build());
        event.put(ModEntities.MEGALOCEPHALUS.get(), CarbonAmphibianEntity.createAttributes(26.0D, 0.24D, 5.0D).build());
        event.put(ModEntities.EDOPS.get(), CarbonAmphibianEntity.createAttributes(38.0D, 0.23D, 7.5D).build());

        event.put(ModEntities.HELICOPRION_BESSONOWI.get(), CarbonSharkEntity.createAttributes(64.0D, 1.25D, 11.0D, 4.0D).build());
        event.put(ModEntities.HELICOPRION_DAVISII.get(), CarbonSharkEntity.createAttributes(82.0D, 1.20D, 13.5D, 5.0D).build());
        event.put(ModEntities.EDESTUS.get(), CarbonSharkEntity.createAttributes(54.0D, 1.32D, 10.0D, 3.0D).build());
        event.put(ModEntities.HYBODUS.get(), CarbonSharkEntity.createAttributes(32.0D, 1.18D, 7.0D, 2.0D).build());
        event.put(ModEntities.STETHACANTHUS.get(), CarbonSharkEntity.createAttributes(22.0D, 1.05D, 4.5D, 2.0D).build());
        event.put(ModEntities.ORODUS.get(), CarbonSharkEntity.createAttributes(36.0D, 0.85D, 5.0D, 6.0D).build());
        event.put(ModEntities.TRISTICHIUS.get(), CarbonSharkEntity.createAttributes(14.0D, 1.15D, 3.0D, 1.0D).build());
    }

    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        registerNonCarbonCaveMonster(event, ModEntities.SALT_LARVA.get());
        registerNonCarbonCaveMonster(event, ModEntities.KING_LARVA.get());
        registerNonCarbonCaveMonster(event, ModEntities.GIANT_CENTIPEDE.get());

        SpawnPlacements.SpawnPredicate<Mob> amphibianGroundPredicate = (type, level, reason, pos, random) -> {
            if (reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND) return true;

            var biome = level.getBiome(pos);
            boolean allowedBiome = biome.is(ModBiomes.CARBON_BIOME)
                    || biome.is(ModBiomes.CARBON_UPLAND_FOREST)
                    || biome.is(ModBiomes.CARBON_PLAINS)
                    || biome.is(ModBiomes.CARBON_SEMI_DESERT);
            if (!allowedBiome) return false;

            BlockState below = level.getBlockState(pos.below());
            return (below.is(BlockTags.DIRT) || below.is(Blocks.MUD) || below.is(Blocks.SAND) || below.isSolidRender(level, pos.below()))
                    && level.getBlockState(pos).getFluidState().isEmpty();
        };

        SpawnPlacements.SpawnPredicate<Mob> amphibianWaterPredicate = (type, level, reason, pos, random) -> {
            if (reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND) return true;

            var biome = level.getBiome(pos);
            boolean allowedBiome = biome.is(ModBiomes.CARBON_BIOME)
                    || biome.is(ModBiomes.CARBON_UPLAND_FOREST)
                    || biome.is(ModBiomes.CARBON_PLAINS)
                    || biome.is(ModBiomes.CARBON_SEMI_DESERT);
            return allowedBiome && level.getFluidState(pos).is(FluidTags.WATER);
        };

        SpawnPlacements.SpawnPredicate<Mob> generalCarbonGroundPredicate = (type, level, reason, pos, random) -> {
            if (reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND) return true;

            BlockState below = level.getBlockState(pos.below());
            return (below.is(BlockTags.DIRT) || below.is(Blocks.MUD) || below.is(Blocks.SAND) || below.isSolidRender(level, pos.below()))
                    && level.getBlockState(pos).getFluidState().isEmpty();
        };

        SpawnPlacements.SpawnPredicate<Mob> pureAquaticPredicate = (type, level, reason, pos, random) ->
                reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND || level.getFluidState(pos).is(FluidTags.WATER);

        registerGround(event, ModEntities.ARTHROPLEURA.get(), generalCarbonGroundPredicate);
        registerGround(event, ModEntities.PULMONOSCORPIUS.get(), generalCarbonGroundPredicate);
        registerGround(event, ModEntities.EUPHOBERIA.get(), generalCarbonGroundPredicate);

        registerWater(event, ModEntities.DIPLOCAULUS.get(), amphibianWaterPredicate);
        registerWater(event, ModEntities.CRASSIGYRINUS.get(), amphibianWaterPredicate);
        registerWater(event, ModEntities.ADELOGYRINUS.get(), amphibianWaterPredicate);

        registerGround(event, ModEntities.PROTEROGYRINUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.GREERERPETON.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.PHOLIDERPETON.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.PEDERPES.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.HYLONOMUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.AMPHIBAMUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.ANTHRACOSAURUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.EOGYRINUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.ERYOPS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.MEGALOCEPHALUS.get(), amphibianGroundPredicate);
        registerGround(event, ModEntities.EDOPS.get(), amphibianGroundPredicate);

        registerWater(event, ModEntities.HELICOPRION_BESSONOWI.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.HELICOPRION_DAVISII.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.EDESTUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.HYBODUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.STETHACANTHUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.ORODUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.TRISTICHIUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.XENACANTHUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.CTENACANTHUS.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.TULLIMONSTRUM.get(), pureAquaticPredicate);
        registerWater(event, ModEntities.EURYNOTUS.get(), pureAquaticPredicate);

        registerAir(event, ModEntities.MEGANEURA.get());
        registerAir(event, ModEntities.MEGANEUROPSIS.get());
        registerAir(event, ModEntities.BOJOPHLEBIA.get());
        registerAir(event, ModEntities.PROTOPHASMA.get());
    }

    private static <T extends Monster> void registerNonCarbonCaveMonster(SpawnPlacementRegisterEvent event, EntityType<T> type) {
        event.register(type, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, level, reason, pos, random) -> {
                    if (reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND) return true;

                    var biome = level.getBiome(pos);
                    boolean isCarbon = biome.is(ModBiomes.CARBON_BIOME)
                            || biome.is(ModBiomes.CARBON_UPLAND_FOREST)
                            || biome.is(ModBiomes.CARBON_PLAINS)
                            || biome.is(ModBiomes.CARBON_SEMI_DESERT)
                            || biome.is(ModBiomes.CARBON_SEA);
                    return !isCarbon && Monster.checkMonsterSpawnRules(entityType, level, reason, pos, random);
                },
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Mob> void registerGround(SpawnPlacementRegisterEvent event, EntityType<T> type,
                                                       SpawnPlacements.SpawnPredicate<Mob> predicate) {
        event.register(type, SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, level, reason, pos, random) ->
                        predicate.test((EntityType<Mob>) entityType, level, reason, pos, random),
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Mob> void registerWater(SpawnPlacementRegisterEvent event, EntityType<T> type,
                                                      SpawnPlacements.SpawnPredicate<Mob> predicate) {
        event.register(type, SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, level, reason, pos, random) ->
                        predicate.test((EntityType<Mob>) entityType, level, reason, pos, random),
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static <T extends Mob> void registerAir(SpawnPlacementRegisterEvent event, EntityType<T> type) {
        event.register(type, SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (entityType, level, reason, pos, random) ->
                        reason == MobSpawnType.SPAWN_EGG || reason == MobSpawnType.COMMAND || level.getBlockState(pos).isAir(),
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}