package net.ilya.saltanddinnermod.event;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.effect.ModEffects;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.ilya.saltanddinnermod.entity.custom.ArthropleuraEntity;
import net.ilya.saltanddinnermod.entity.custom.GiantCentipedeEntity;
import net.ilya.saltanddinnermod.entity.custom.KingLarvaEntity;
import net.ilya.saltanddinnermod.entity.custom.SaltLarvaEntity;
import net.ilya.saltanddinnermod.fluid.ModFluidTypes;
import net.ilya.saltanddinnermod.fluid.ModFluids;
import net.ilya.saltanddinnermod.item.Moditems;
import net.ilya.saltanddinnermod.util.ModTags;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Saltanddinnermod.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onModMobMeleeAttack(LivingAttackEvent event) {
        if (event.getSource().getEntity() instanceof Mob attacker && !event.getSource().isIndirect()) {
            LivingEntity target = event.getEntity();

            if (target instanceof Player && !CarbonCombatHelper.isWithinMeleeRange(attacker, target, CarbonCombatHelper.PLAYER_MELEE_RANGE)) {
                event.setCanceled(true);
                return;
            }

            ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(attacker.getType());
            if (id != null && id.getNamespace().equals(Saltanddinnermod.MOD_ID)) {
                if (!CarbonCombatHelper.hasClearMeleeLineOfSight(attacker, target)) {
                    event.setCanceled(true);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        Level level = entity.level();
        if (level.isClientSide()) return;

        if (entity instanceof SaltLarvaEntity larva && larva.getLarvaSize() == 1) {
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Items.SLIME_BALL, 1 + level.random.nextInt(2))));
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Moditems.CRUSHED_SALT.get(), 1 + level.random.nextInt(3))));
        }

        if (entity instanceof ArthropleuraEntity) {
            Item meat = entity.isOnFire() ? Moditems.COOKED_ARTHROPLEURA_MEAT.get() : Moditems.RAW_ARTHROPLEURA_MEAT.get();
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(meat, 2 + level.random.nextInt(3))));
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Moditems.ARTHROPLEURA_SHELL_PIECE.get(), 1 + level.random.nextInt(2))));
        }

        if (entity instanceof GiantCentipedeEntity) {
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Moditems.CENTIPEDE_FANG.get(), 1 + level.random.nextInt(2))));
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Moditems.SALT_CRYSTAL.get(), 1 + level.random.nextInt(2))));
        }

        if (entity instanceof KingLarvaEntity) {
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Items.SLIME_BLOCK, 2 + level.random.nextInt(3))));
            event.getDrops().add(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(),
                    new ItemStack(Moditems.SALT_CRYSTAL.get(), 6 + level.random.nextInt(6))));
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (event.getPlayer() != null && event.getPlayer().isCreative()) return;

        BlockState state = event.getState();
        BlockPos pos = event.getPos();

        if (state.is(Modblocks.LEPIDODENDRON_LOG.get()) || state.is(Modblocks.SIGILLARIA_LOG.get())) {
            if (level.random.nextFloat() < 0.25F) {
                level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D,
                        new ItemStack(Moditems.LEPIDODENDRON_RESIN.get(), 1)));
            }
        } else if (state.is(Modblocks.CALAMOSTACHYS.get())
                || state.is(Modblocks.EQUISETALES.get())
                || state.is(Modblocks.CHALONERIA.get())
                || state.is(Modblocks.MEDULLOSA.get())
                || state.is(Modblocks.PSARONIUS.get())) {
            if (level.random.nextFloat() < 0.45F) {
                level.addFreshEntity(new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D,
                        new ItemStack(Moditems.SPORE_DUST.get(), 1 + level.random.nextInt(2))));
            }
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();

        if (!entity.level().isClientSide() && entity.isInFluidType(ModFluidTypes.HYDROCHLORIC_ACID_FLUID_TYPE.get())) {
            if (!(entity instanceof SaltLarvaEntity) && !(entity instanceof KingLarvaEntity)) {
                if (entity.tickCount % 10 == 0) {
                    entity.hurt(entity.damageSources().magic(), 3.0F);
                    entity.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 1));
                }
            }
        }

        if (entity.isInFluidType(ModFluidTypes.SALT_SOLUTION_FLUID_TYPE.get())) {
            entity.setAirSupply(entity.getMaxAirSupply());
            Vec3 motion = entity.getDeltaMovement();
            if (motion.y < 0.04D && !entity.isShiftKeyDown()) {
                entity.setDeltaMovement(motion.x, Math.min(0.12D, motion.y + 0.08D), motion.z);
            }
        }

        if (!entity.level().isClientSide() && entity.tickCount % 5 == 0) {
            BlockPos feetPos = entity.blockPosition();
            BlockPos eyePos = BlockPos.containing(entity.getEyePosition());
            if (isInsideBlackSmokerPlume(entity.level(), feetPos) || isInsideBlackSmokerPlume(entity.level(), eyePos)) {
                entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 70, 0, false, true));
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 70, 1, false, true));
            }
        }
    }

    private static boolean isInsideBlackSmokerPlume(Level level, BlockPos pos) {
        for (int dy = 0; dy <= 3; dy++) {
            BlockPos checkPos = pos.below(dy);
            BlockState state = level.getBlockState(checkPos);
            if (state.is(Modblocks.BLACK_SMOKER.get())) {
                return true;
            }
            if (dy > 0 && state.isSolidRender(level, checkPos)) {
                return false;
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void onRightClickBottle(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (!stack.is(Items.GLASS_BOTTLE)) return;

        Level level = event.getLevel();
        Vec3 eyePos = player.getEyePosition();
        float xRot = player.getXRot();
        float yRot = player.getYRot();
        float f2 = Mth.cos(-yRot * Mth.DEG_TO_RAD - Mth.PI);
        float f3 = Mth.sin(-yRot * Mth.DEG_TO_RAD - Mth.PI);
        float f4 = -Mth.cos(-xRot * Mth.DEG_TO_RAD);
        float f5 = Mth.sin(-xRot * Mth.DEG_TO_RAD);
        Vec3 endPos = eyePos.add((double) (f3 * f4) * 5.0D, (double) f5 * 5.0D, (double) (f2 * f4) * 5.0D);

        BlockHitResult hitResult = level.clip(new ClipContext(
                eyePos, endPos, ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = hitResult.getBlockPos();
            if (level.getFluidState(pos).is(ModFluids.SOURCE_SALT_SOLUTION.get())) {
                level.playSound(player, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
                if (!level.isClientSide()) {
                    ItemStack filled = ItemUtils.createFilledResult(stack, player, new ItemStack(Moditems.SALT_SOLUTION_BOTTLE.get()));
                    player.setItemInHand(event.getHand(), filled);
                }
                event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.SLIMY.get())) {
            Vec3 motion = entity.getDeltaMovement();
            entity.setDeltaMovement(motion.x, 0.25D, motion.z);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide()) return;

        Player player = event.player;
        Level level = player.level();

        if (player.getMainHandItem().is(Moditems.CARBON_AMBER.get()) || player.getOffhandItem().is(Moditems.CARBON_AMBER.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false, true));
        }

        boolean inCarbonBiome = level.getBiome(player.blockPosition()).is(ModTags.Biomes.IS_CARBON);
        if (inCarbonBiome) {
            MobEffectInstance oxygenEffect = player.getEffect(ModEffects.OXYGEN_SATURATION.get());
            if (oxygenEffect == null || oxygenEffect.getDuration() <= 25) {
                player.addEffect(new MobEffectInstance(
                        ModEffects.OXYGEN_SATURATION.get(),
                        60,
                        0,
                        true,
                        true,
                        true
                ));
            }

            if (player.tickCount % 40 == 0 && player.getAirSupply() < player.getMaxAirSupply() && !player.isInWater()) {
                player.setAirSupply(Math.min(player.getMaxAirSupply(), player.getAirSupply() + 15));
            }
        } else if (player.hasEffect(ModEffects.OXYGEN_SATURATION.get())) {
            player.removeEffect(ModEffects.OXYGEN_SATURATION.get());

            MobEffectInstance nightVision = player.getEffect(MobEffects.NIGHT_VISION);
            if (nightVision != null && nightVision.getDuration() <= 240) {
                player.removeEffect(MobEffects.NIGHT_VISION);
            }

            MobEffectInstance slowFalling = player.getEffect(MobEffects.SLOW_FALLING);
            if (slowFalling != null && slowFalling.getDuration() <= 60) {
                player.removeEffect(MobEffects.SLOW_FALLING);
            }
        }

        if (player.isCreative() || player.isSpectator()) return;

        CompoundTag data = player.getPersistentData();
        int saltTicks = data.getInt("SaltCaveExposureTicks");

        if (player.tickCount % 20 == 0) {
            boolean inSaltEnvironment = !level.canSeeSky(player.blockPosition()) && isNearSaltBlocks(level, player.blockPosition(), 6);

            if (inSaltEnvironment) {
                saltTicks += 20;
            } else if (saltTicks > 0) {
                saltTicks = Math.max(0, saltTicks - 40);
            }
            data.putInt("SaltCaveExposureTicks", saltTicks);
        }

        if (saltTicks >= 6000) {
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 0, false, false));
        }

        if (saltTicks >= 24000) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0, false, false));
        }
    }

    private static boolean isNearSaltBlocks(Level level, BlockPos center, int radius) {
        int saltCount = 0;
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, -radius, -radius), center.offset(radius, radius, radius))) {
            BlockState state = level.getBlockState(pos);
            if (state.is(Modblocks.SALT_BLOCK.get()) ||
                    state.is(Modblocks.RAW_SALT_BLOCK.get()) ||
                    state.is(Modblocks.SALT_CRYSTAL_BLOCK.get()) ||
                    state.is(Modblocks.BUDDING_SALT_BLOCK.get()) ||
                    state.is(Modblocks.POINTED_SALT.get()) ||
                    state.is(Modblocks.SALT_ORE.get()) ||
                    state.is(Modblocks.DEEPSLATE_SALT_ORE.get())) {
                saltCount++;
                if (saltCount >= 8) return true;
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void onFluidPlaceInCarbon(BlockEvent.FluidPlaceBlockEvent event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            if (serverLevel.getBiome(event.getPos()).is(ModBiomes.CARBON_BIOME)) {
                if (event.getNewState().getFluidState().is(FluidTags.LAVA)) {
                    event.setNewState(Blocks.WATER.defaultBlockState());
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLavaNeighborUpdateInCarbon(BlockEvent.NeighborNotifyEvent event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            BlockPos pos = event.getPos();
            if (serverLevel.getBiome(pos).is(ModBiomes.CARBON_BIOME)) {
                if (event.getState().getFluidState().is(FluidTags.LAVA)) {
                    serverLevel.setBlock(pos, Blocks.STONE.defaultBlockState(), 3);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onCheckSpawn(MobSpawnEvent.PositionCheck event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            BlockPos pos = BlockPos.containing(event.getX(), event.getY(), event.getZ());
            if (serverLevel.getBiome(pos).is(ModBiomes.CARBON_BIOME)) {
                EntityType<?> type = event.getEntity().getType();
                ResourceLocation entityId = ForgeRegistries.ENTITY_TYPES.getKey(type);

                boolean isOurMod = entityId != null && entityId.getNamespace().equals(Saltanddinnermod.MOD_ID);
                boolean isBannedInCarbon = type == ModEntities.GIANT_CENTIPEDE.get()
                        || type == ModEntities.SALT_LARVA.get()
                        || type == ModEntities.KING_LARVA.get();

                if (!isOurMod || isBannedInCarbon) {
                    event.setResult(Event.Result.DENY);
                    return;
                }

                MobSpawnType spawnType = event.getSpawnType();
                if (spawnType == MobSpawnType.SPAWN_EGG || spawnType == MobSpawnType.COMMAND || spawnType == MobSpawnType.DISPENSER) {
                    return;
                }

                if (pos.getY() < 58) {
                    event.setResult(Event.Result.DENY);
                    return;
                }

                BlockState atPos = serverLevel.getBlockState(pos);
                BlockState belowPos = serverLevel.getBlockState(pos.below());
                if (atPos.is(BlockTags.LEAVES) || atPos.is(BlockTags.LOGS)
                        || belowPos.is(BlockTags.LEAVES) || belowPos.is(BlockTags.LOGS)) {
                    event.setResult(Event.Result.DENY);
                    return;
                }

                int maxQuota = getSpeciesQuota(type);
                AABB searchBox = new AABB(pos).inflate(80.0D);
                int currentCount = serverLevel.getEntitiesOfClass(
                        LivingEntity.class,
                        searchBox,
                        e -> e.isAlive() && e.getType() == type
                ).size();
                if (currentCount >= maxQuota) {
                    event.setResult(Event.Result.DENY);
                }
            }
        }
    }

    private static int getSpeciesQuota(EntityType<?> type) {
        if (type == ModEntities.EURYNOTUS.get()) return 6;
        if (type == ModEntities.ARTHROPLEURA.get()
                || type == ModEntities.DIPLOCAULUS.get()
                || type == ModEntities.HYLONOMUS.get()
                || type == ModEntities.AMPHIBAMUS.get()
                || type == ModEntities.EUPHOBERIA.get()
                || type == ModEntities.BOJOPHLEBIA.get()
                || type == ModEntities.PROTOPHASMA.get()
                || type == ModEntities.TULLIMONSTRUM.get()
                || type == ModEntities.ADELOGYRINUS.get()) {
            return 4;
        }
        if (type == ModEntities.GREERERPETON.get()
                || type == ModEntities.PEDERPES.get()
                || type == ModEntities.MEGALOCEPHALUS.get()
                || type == ModEntities.CRASSIGYRINUS.get()
                || type == ModEntities.XENACANTHUS.get()
                || type == ModEntities.MEGANEURA.get()
                || type == ModEntities.MEGANEUROPSIS.get()
                || type == ModEntities.PULMONOSCORPIUS.get()) {
            return 3;
        }
        return 2;
    }
}