package net.ilya.saltanddinnermod.entity.ai;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;

public final class CarbonCombatHelper {

    public static final double PLAYER_MELEE_RANGE = 0.4D;

    private CarbonCombatHelper() {}

    public static boolean isWithinMeleeRange(Entity attacker, Entity target, double maxRange) {
        AABB targetBox = target.getBoundingBox();
        if (attacker.getBoundingBox().inflate(maxRange).intersects(targetBox)) {
            return true;
        }
        if (attacker.isMultipartEntity()) {
            PartEntity<?>[] parts = attacker.getParts();
            if (parts != null) {
                for (PartEntity<?> part : parts) {
                    if (part.getBoundingBox().inflate(maxRange).intersects(targetBox)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean hasClearMeleeLineOfSight(Entity attacker, Entity target) {
        if (attacker.level() != target.level()) {
            return false;
        }
        Vec3 attackerEyes = attacker.getEyePosition();
        Vec3 targetEyes = target.getEyePosition();
        if (isRayClear(attacker, attackerEyes, targetEyes)) {
            return true;
        }
        Vec3 attackerCenter = attacker.getBoundingBox().getCenter();
        Vec3 targetCenter = target.getBoundingBox().getCenter();
        return isRayClear(attacker, attackerCenter, targetCenter);
    }

    private static boolean isRayClear(Entity attacker, Vec3 from, Vec3 to) {
        HitResult result = attacker.level().clip(new ClipContext(
                from,
                to,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                attacker
        ));
        return result.getType() == HitResult.Type.MISS;
    }

    public static class LineOfSightMeleeGoal extends MeleeAttackGoal {
        private final double extraReachSqr;

        public LineOfSightMeleeGoal(PathfinderMob mob, double speedModifier, boolean followingTargetEvenIfNotSeen) {
            this(mob, speedModifier, followingTargetEvenIfNotSeen, 0.0D);
        }

        public LineOfSightMeleeGoal(PathfinderMob mob, double speedModifier, boolean followingTargetEvenIfNotSeen, double extraReachSqr) {
            super(mob, speedModifier, followingTargetEvenIfNotSeen);
            this.extraReachSqr = extraReachSqr;
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity target, double distToEnemySqr) {
            boolean inRange;
            if (target instanceof Player) {
                inRange = CarbonCombatHelper.isWithinMeleeRange(this.mob, target, PLAYER_MELEE_RANGE);
            } else {
                double reach = this.getAttackReachSqr(target) + this.extraReachSqr;
                inRange = distToEnemySqr <= reach;
            }

            if (inRange
                    && this.getTicksUntilNextAttack() <= 0
                    && CarbonCombatHelper.hasClearMeleeLineOfSight(this.mob, target)) {
                this.resetAttackCooldown();
                this.mob.swing(this.mob.getUsedItemHand());
                this.mob.doHurtTarget(target);
            }
        }
    }
}