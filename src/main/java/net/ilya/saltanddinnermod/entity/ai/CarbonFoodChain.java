package net.ilya.saltanddinnermod.entity.ai;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.custom.CarbonSharkEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.player.Player;

import java.util.Set;
import java.util.function.Predicate;

public class CarbonFoodChain {

    public static final Set<EntityType<?>> APEX_LAND_AMPHIBIANS = Set.of(
            ModEntities.EOGYRINUS.get(),
            ModEntities.ANTHRACOSAURUS.get(),
            ModEntities.PROTEROGYRINUS.get(),
            ModEntities.PHOLIDERPETON.get(),
            ModEntities.ERYOPS.get(),
            ModEntities.EDOPS.get()
    );

    public static final Set<EntityType<?>> MEDIUM_AMPHIBIANS = Set.of(
            ModEntities.GREERERPETON.get(),
            ModEntities.MEGALOCEPHALUS.get()
    );

    public static final Set<EntityType<?>> SMALL_TETRAPODS = Set.of(
            ModEntities.HYLONOMUS.get(),
            ModEntities.AMPHIBAMUS.get(),
            ModEntities.PEDERPES.get()
    );

    public static final Set<EntityType<?>> SMALL_INSECTS = Set.of(
            ModEntities.BOJOPHLEBIA.get(),
            ModEntities.PROTOPHASMA.get()
    );

    public static final Set<EntityType<?>> SMALL_AQUATIC_PREY = Set.of(
            ModEntities.EURYNOTUS.get(),
            ModEntities.TULLIMONSTRUM.get(),
            ModEntities.ADELOGYRINUS.get()
    );

    public static void apply(PathfinderMob mob) {
        EntityType<?> type = mob.getType();

        if (type == ModEntities.ARTHROPLEURA.get()) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType()), 10.0F, 1.15D, 1.35D);
            return;
        }
        if (type == ModEntities.EUPHOBERIA.get()) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType())
                    || MEDIUM_AMPHIBIANS.contains(e.getType())
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.PULMONOSCORPIUS.get(), 9.0F, 1.25D, 1.45D);
            return;
        }
        if (SMALL_INSECTS.contains(type)) {
            addAvoid(mob, e -> e.getType() == ModEntities.MEGANEURA.get()
                    || e.getType() == ModEntities.MEGANEUROPSIS.get()
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.PULMONOSCORPIUS.get(), 10.0F, 1.30D, 1.55D);
            return;
        }
        if (type == ModEntities.EURYNOTUS.get() || type == ModEntities.TULLIMONSTRUM.get()) {
            addAvoid(mob, e -> e instanceof CarbonSharkEntity
                    || e.getType() == ModEntities.XENACANTHUS.get()
                    || e.getType() == ModEntities.CTENACANTHUS.get()
                    || e.getType() == ModEntities.CRASSIGYRINUS.get()
                    || e.getType() == ModEntities.DIPLOCAULUS.get()
                    || MEDIUM_AMPHIBIANS.contains(e.getType()), 10.0F, 1.30D, 1.55D);
            return;
        }

        if (SMALL_TETRAPODS.contains(type)) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType())
                    || MEDIUM_AMPHIBIANS.contains(e.getType())
                    || e.getType() == ModEntities.PULMONOSCORPIUS.get()
                    || e.getType() == ModEntities.MEGANEUROPSIS.get()
                    || e.getType() == ModEntities.MEGANEURA.get(), 11.0F, 1.25D, 1.50D);

            addHunt(mob, 2, e -> SMALL_INSECTS.contains(e.getType())
                    || e.getType() == ModEntities.EUPHOBERIA.get()
                    || e instanceof Silverfish
                    || e instanceof Spider);
            return;
        }

        if (type == ModEntities.DIPLOCAULUS.get() || type == ModEntities.ADELOGYRINUS.get()) {
            addAvoid(mob, e -> e instanceof CarbonSharkEntity
                    || e.getType() == ModEntities.XENACANTHUS.get()
                    || e.getType() == ModEntities.CTENACANTHUS.get()
                    || e.getType() == ModEntities.CRASSIGYRINUS.get()
                    || APEX_LAND_AMPHIBIANS.contains(e.getType())
                    || MEDIUM_AMPHIBIANS.contains(e.getType()), 11.0F, 1.25D, 1.50D);

            addHunt(mob, 2, e -> e.getType() == ModEntities.EURYNOTUS.get()
                    || e.getType() == ModEntities.TULLIMONSTRUM.get()
                    || e instanceof AbstractFish);
            return;
        }

        if (type == ModEntities.MEGANEURA.get()) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType()), 9.0F, 1.20D, 1.40D);
            addHunt(mob, 2, e -> SMALL_INSECTS.contains(e.getType())
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.EUPHOBERIA.get());
            return;
        }
        if (type == ModEntities.MEGANEUROPSIS.get()) {
            addHunt(mob, 2, e -> e instanceof Player);
            addHunt(mob, 3, e -> SMALL_INSECTS.contains(e.getType())
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.EUPHOBERIA.get());
            return;
        }

        if (type == ModEntities.PULMONOSCORPIUS.get()) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType()), 10.0F, 1.20D, 1.40D);
            addHunt(mob, 2, e -> e instanceof Player);
            addHunt(mob, 3, e -> SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.EUPHOBERIA.get()
                    || SMALL_INSECTS.contains(e.getType()));
            return;
        }

        if (MEDIUM_AMPHIBIANS.contains(type)) {
            addAvoid(mob, e -> APEX_LAND_AMPHIBIANS.contains(e.getType()), 10.0F, 1.20D, 1.40D);
            addHunt(mob, 2, e -> SMALL_AQUATIC_PREY.contains(e.getType())
                    || e.getType() == ModEntities.DIPLOCAULUS.get()
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e instanceof AbstractFish);
            return;
        }

        if (APEX_LAND_AMPHIBIANS.contains(type)) {
            addHunt(mob, 2, e -> e instanceof Player);
            addHunt(mob, 3, e -> MEDIUM_AMPHIBIANS.contains(e.getType())
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e.getType() == ModEntities.PULMONOSCORPIUS.get()
                    || e.getType() == ModEntities.DIPLOCAULUS.get()
                    || e.getType() == ModEntities.ADELOGYRINUS.get()
                    || e.getType() == ModEntities.XENACANTHUS.get()
                    || e.getType() == ModEntities.EURYNOTUS.get());
            return;
        }

        if (type == ModEntities.CRASSIGYRINUS.get()) {
            addHunt(mob, 2, e -> e instanceof Player);
            addHunt(mob, 3, e -> SMALL_AQUATIC_PREY.contains(e.getType())
                    || e.getType() == ModEntities.DIPLOCAULUS.get()
                    || SMALL_TETRAPODS.contains(e.getType())
                    || e instanceof AbstractFish);
            return;
        }

        if (type == ModEntities.XENACANTHUS.get() || type == ModEntities.CTENACANTHUS.get()) {
            addAvoid(mob, e -> e instanceof CarbonSharkEntity shark
                    && (shark.getSpecies() == CarbonSharkEntity.SharkSpecies.HELICOPRION_DAVISII
                    || shark.getSpecies() == CarbonSharkEntity.SharkSpecies.HELICOPRION_BESSONOWI), 12.0F, 1.25D, 1.50D);

            addHunt(mob, 2, e -> SMALL_AQUATIC_PREY.contains(e.getType())
                    || e.getType() == ModEntities.DIPLOCAULUS.get()
                    || (e instanceof CarbonSharkEntity shark
                    && shark.getSpecies() == CarbonSharkEntity.SharkSpecies.TRISTICHIUS)
                    || e instanceof AbstractFish);
        }
    }

    private static void addHunt(PathfinderMob mob, int priority, Predicate<LivingEntity> targetPredicate) {
        mob.targetSelector.addGoal(priority, new NearestAttackableTargetGoal<>(
                mob, LivingEntity.class, 12, true, false, targetPredicate
        ));
    }

    private static void addAvoid(PathfinderMob mob, Predicate<LivingEntity> threatPredicate,
                                 float maxDist, double walkSpeedModifier, double sprintSpeedModifier) {
        mob.goalSelector.addGoal(1, new AvoidEntityGoal<>(
                mob, LivingEntity.class, threatPredicate, maxDist, walkSpeedModifier, sprintSpeedModifier, e -> true
        ));
    }
}