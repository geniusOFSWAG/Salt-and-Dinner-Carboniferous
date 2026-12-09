package net.ilya.saltanddinnermod.entity;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.entity.custom.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<EntityType<SaltLarvaEntity>> SALT_LARVA =
            ENTITY_TYPES.register("salt_larva", () -> EntityType.Builder.of(SaltLarvaEntity::new, MobCategory.MONSTER)
                    .sized(0.75F, 0.45F)
                    .build("salt_larva"));

    public static final RegistryObject<EntityType<KingLarvaEntity>> KING_LARVA =
            ENTITY_TYPES.register("king_larva", () -> EntityType.Builder.of(KingLarvaEntity::new, MobCategory.MONSTER)
                    .sized(2.4F, 1.3F)
                    .build("king_larva"));

    public static final RegistryObject<EntityType<GiantCentipedeEntity>> GIANT_CENTIPEDE =
            ENTITY_TYPES.register("giant_centipede", () -> EntityType.Builder.of(GiantCentipedeEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.7F)
                    .build("giant_centipede"));

    public static final RegistryObject<EntityType<ArthropleuraEntity>> ARTHROPLEURA =
            ENTITY_TYPES.register("arthropleura", () -> EntityType.Builder.of(ArthropleuraEntity::new, MobCategory.CREATURE)
                    .sized(1.8F, 0.65F)
                    .build("arthropleura"));

    public static final RegistryObject<EntityType<MeganeuraEntity>> MEGANEURA =
            ENTITY_TYPES.register("meganeura", () -> EntityType.Builder.of(MeganeuraEntity::new, MobCategory.MONSTER)
                    .sized(1.2F, 0.6F)
                    .build("meganeura"));

    public static final RegistryObject<EntityType<PulmonoscorpiusEntity>> PULMONOSCORPIUS =
            ENTITY_TYPES.register("pulmonoscorpius", () -> EntityType.Builder.of(PulmonoscorpiusEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.75F)
                    .build("pulmonoscorpius"));

    public static final RegistryObject<EntityType<XenacanthusEntity>> XENACANTHUS =
            ENTITY_TYPES.register("xenacanthus", () -> EntityType.Builder.of(XenacanthusEntity::new, MobCategory.WATER_CREATURE)
                    .sized(0.65F, 0.30F)
                    .build("xenacanthus"));

    public static final RegistryObject<EntityType<DiplocaulusEntity>> DIPLOCAULUS =
            ENTITY_TYPES.register("diplocaulus", () -> EntityType.Builder.of(DiplocaulusEntity::new, MobCategory.AXOLOTLS)
                    .sized(0.55F, 0.28F)
                    .build("diplocaulus"));

    public static final RegistryObject<EntityType<CarbonFlyingInsectEntity>> MEGANEUROPSIS =
            ENTITY_TYPES.register("meganeuropsis", () -> EntityType.Builder.<CarbonFlyingInsectEntity>of(
                            (t, l) -> new CarbonFlyingInsectEntity(t, l, "animation.meganeuropsis.fly"), MobCategory.MONSTER)
                    .sized(1.20F, 0.60F).build("meganeuropsis"));

    public static final RegistryObject<EntityType<CarbonFlyingInsectEntity>> BOJOPHLEBIA =
            ENTITY_TYPES.register("bojophlebia", () -> EntityType.Builder.<CarbonFlyingInsectEntity>of(
                            (t, l) -> new CarbonFlyingInsectEntity(t, l, "animation.bojophlebia.fly"), MobCategory.AMBIENT)
                    .sized(1.05F, 0.55F).build("bojophlebia"));

    public static final RegistryObject<EntityType<CarbonFlyingInsectEntity>> PROTOPHASMA =
            ENTITY_TYPES.register("protophasma", () -> EntityType.Builder.<CarbonFlyingInsectEntity>of(
                            (t, l) -> new CarbonFlyingInsectEntity(t, l, "animation.protophasma.fly"), MobCategory.AMBIENT)
                    .sized(1.00F, 0.50F).build("protophasma"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> PROTEROGYRINUS =
            ENTITY_TYPES.register("proterogyrinus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.proterogyrinus.move", true), MobCategory.MONSTER)
                    .sized(1.45F, 0.70F).build("proterogyrinus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> GREERERPETON =
            ENTITY_TYPES.register("greererpeton", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.greererpeton.move", true), MobCategory.CREATURE)
                    .sized(1.35F, 0.55F).build("greererpeton"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> PHOLIDERPETON =
            ENTITY_TYPES.register("pholiderpeton", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.pholiderpeton.move", true), MobCategory.MONSTER)
                    .sized(1.50F, 0.70F).build("pholiderpeton"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> PEDERPES =
            ENTITY_TYPES.register("pederpes", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.pederpes.move", true), MobCategory.CREATURE)
                    .sized(1.15F, 0.55F).build("pederpes"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> HYLONOMUS =
            ENTITY_TYPES.register("hylonomus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.hylonomus.move", false), MobCategory.CREATURE)
                    .sized(1.00F, 0.45F).build("hylonomus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> AMPHIBAMUS =
            ENTITY_TYPES.register("amphibamus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.amphibamus.move", true), MobCategory.CREATURE)
                    .sized(1.00F, 0.45F).build("amphibamus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> EUPHOBERIA =
            ENTITY_TYPES.register("euphoberia", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.euphoberia.move", false), MobCategory.CREATURE)
                    .sized(1.05F, 0.45F).build("euphoberia"));

    public static final RegistryObject<EntityType<CarbonAquaticEntity>> CTENACANTHUS =
            ENTITY_TYPES.register("ctenacanthus", () -> EntityType.Builder.<CarbonAquaticEntity>of(
                            (t, l) -> new CarbonAquaticEntity(t, l, "animation.ctenacanthus.swim"), MobCategory.WATER_CREATURE)
                    .sized(1.65F, 0.80F).build("ctenacanthus"));

    public static final RegistryObject<EntityType<CarbonAquaticEntity>> TULLIMONSTRUM =
            ENTITY_TYPES.register("tullimonstrum", () -> EntityType.Builder.<CarbonAquaticEntity>of(
                            (t, l) -> new CarbonAquaticEntity(t, l, "animation.tullimonstrum.swim"), MobCategory.WATER_AMBIENT)
                    .sized(1.05F, 0.50F).build("tullimonstrum"));

    public static final RegistryObject<EntityType<CarbonAquaticEntity>> ADELOGYRINUS =
            ENTITY_TYPES.register("adelogyrinus", () -> EntityType.Builder.<CarbonAquaticEntity>of(
                            (t, l) -> new CarbonAquaticEntity(t, l, "animation.adelogyrinus.swim"), MobCategory.WATER_AMBIENT)
                    .sized(1.05F, 0.45F).build("adelogyrinus"));

    public static final RegistryObject<EntityType<CarbonAquaticEntity>> EURYNOTUS =
            ENTITY_TYPES.register("eurynotus", () -> EntityType.Builder.<CarbonAquaticEntity>of(
                            (t, l) -> new CarbonAquaticEntity(t, l, "animation.eurynotus.swim"), MobCategory.WATER_AMBIENT)
                    .sized(1.00F, 0.55F).build("eurynotus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> ANTHRACOSAURUS =
            ENTITY_TYPES.register("anthracosaurus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.anthracosaurus.move", true), MobCategory.MONSTER)
                    .sized(1.75F, 0.85F).build("anthracosaurus"));

    public static final RegistryObject<EntityType<CarbonAquaticEntity>> CRASSIGYRINUS =
            ENTITY_TYPES.register("crassigyrinus", () -> EntityType.Builder.<CarbonAquaticEntity>of(
                            (t, l) -> new CarbonAquaticEntity(t, l, "animation.crassigyrinus.swim"), MobCategory.WATER_CREATURE)
                    .sized(1.35F, 0.65F).build("crassigyrinus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> EOGYRINUS =
            ENTITY_TYPES.register("eogyrinus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.eogyrinus.move", true), MobCategory.MONSTER)
                    .sized(1.85F, 0.85F).build("eogyrinus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> ERYOPS =
            ENTITY_TYPES.register("eryops", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.eryops.move", true), MobCategory.MONSTER)
                    .sized(1.50F, 0.75F).build("eryops"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> MEGALOCEPHALUS =
            ENTITY_TYPES.register("megalocephalus", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.megalocephalus.move", true), MobCategory.CREATURE)
                    .sized(1.30F, 0.60F).build("megalocephalus"));

    public static final RegistryObject<EntityType<CarbonAmphibianEntity>> EDOPS =
            ENTITY_TYPES.register("edops", () -> EntityType.Builder.<CarbonAmphibianEntity>of(
                            (t, l) -> new CarbonAmphibianEntity(t, l, "animation.edops.move", true), MobCategory.MONSTER)
                    .sized(1.60F, 0.80F).build("edops"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> HELICOPRION_BESSONOWI =
            ENTITY_TYPES.register("helicoprion_bessonowi", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.HELICOPRION_BESSONOWI),
                            MobCategory.WATER_CREATURE)
                    .sized(2.3F, 1.1F).build("helicoprion_bessonowi"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> HELICOPRION_DAVISII =
            ENTITY_TYPES.register("helicoprion_davisii", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.HELICOPRION_DAVISII),
                            MobCategory.WATER_CREATURE)
                    .sized(2.7F, 1.25F).build("helicoprion_davisii"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> EDESTUS =
            ENTITY_TYPES.register("edestus", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.EDESTUS),
                            MobCategory.WATER_CREATURE)
                    .sized(2.0F, 0.95F).build("edestus"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> HYBODUS =
            ENTITY_TYPES.register("hybodus", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.HYBODUS),
                            MobCategory.WATER_CREATURE)
                    .sized(1.35F, 0.65F).build("hybodus"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> STETHACANTHUS =
            ENTITY_TYPES.register("stethacanthus", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.STETHACANTHUS),
                            MobCategory.WATER_AMBIENT)
                    .sized(1.15F, 0.55F).build("stethacanthus"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> ORODUS =
            ENTITY_TYPES.register("orodus", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.ORODUS),
                            MobCategory.WATER_AMBIENT)
                    .sized(1.45F, 0.65F).build("orodus"));

    public static final RegistryObject<EntityType<CarbonSharkEntity>> TRISTICHIUS =
            ENTITY_TYPES.register("tristychius", () -> EntityType.Builder.<CarbonSharkEntity>of(
                            (t, l) -> new CarbonSharkEntity(t, l, CarbonSharkEntity.SharkSpecies.TRISTICHIUS),
                            MobCategory.WATER_AMBIENT)
                    .sized(0.85F, 0.42F).build("tristychius"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}