package net.ilya.saltanddinnermod.block.custom;

import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PointedSaltBlock extends Block implements Fallable, SimpleWaterloggedBlock {
    public static final DirectionProperty TIP_DIRECTION = BlockStateProperties.VERTICAL_DIRECTION;
    public static final EnumProperty<DripstoneThickness> THICKNESS = BlockStateProperties.DRIPSTONE_THICKNESS;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    private static final VoxelShape TIP_UP_SHAPE = Block.box(5.0D, 0.0D, 5.0D, 11.0D, 11.0D, 11.0D);
    private static final VoxelShape TIP_DOWN_SHAPE = Block.box(5.0D, 5.0D, 5.0D, 11.0D, 16.0D, 11.0D);
    private static final VoxelShape FRUSTUM_SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 16.0D, 12.0D);
    private static final VoxelShape MIDDLE_SHAPE = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 16.0D, 13.0D);
    private static final VoxelShape BASE_SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);

    public PointedSaltBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(TIP_DIRECTION, Direction.UP)
                .setValue(THICKNESS, DripstoneThickness.TIP)
                .setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(TIP_DIRECTION, THICKNESS, WATERLOGGED);
    }

    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        Direction dir = pState.getValue(TIP_DIRECTION);
        BlockPos supportPos = pPos.relative(dir.getOpposite());
        BlockState supportState = pLevel.getBlockState(supportPos);
        return supportState.isFaceSturdy(pLevel, supportPos, dir) || isPointedSaltWithDirection(supportState, dir);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        LevelAccessor level = pContext.getLevel();
        BlockPos pos = pContext.getClickedPos();
        Direction clickedFace = pContext.getClickedFace();
        Direction tipDir = (clickedFace == Direction.DOWN) ? Direction.DOWN : Direction.UP;

        BlockPos oppositePos = pos.relative(tipDir.getOpposite());
        BlockState oppositeState = level.getBlockState(oppositePos);
        if (!oppositeState.isFaceSturdy(level, oppositePos, tipDir) && !isPointedSaltWithDirection(oppositeState, tipDir)) {
            tipDir = tipDir.getOpposite();
        }

        DripstoneThickness thickness = calculateThickness(level, pos, tipDir, false);
        return this.defaultBlockState()
                .setValue(TIP_DIRECTION, tipDir)
                .setValue(THICKNESS, thickness)
                .setValue(WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER);
    }

    @Override
    public BlockState updateShape(BlockState pState, Direction pDirection, BlockState pNeighborState,
                                  LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pNeighborPos) {
        if (pState.getValue(WATERLOGGED)) {
            pLevel.scheduleTick(pCurrentPos, Fluids.WATER, Fluids.WATER.getTickDelay(pLevel));
        }

        Direction tipDir = pState.getValue(TIP_DIRECTION);
        if (pDirection == tipDir.getOpposite() && !this.canSurvive(pState, pLevel, pCurrentPos)) {
            // Если опора разрушена: сталактит падает вниз как падающий блок, а сталагмит ломается
            pLevel.scheduleTick(pCurrentPos, this, 1);
            return pState;
        }

        boolean merge = pDirection == tipDir && isPointedSaltWithDirection(pNeighborState, tipDir.getOpposite());
        DripstoneThickness newThickness = calculateThickness(pLevel, pCurrentPos, tipDir, merge);
        return pState.setValue(THICKNESS, newThickness);
    }

    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (!this.canSurvive(pState, pLevel, pPos)) {
            if (pState.getValue(TIP_DIRECTION) == Direction.DOWN) {
                spawnFallingSalt(pState, pLevel, pPos);
            } else {
                pLevel.destroyBlock(pPos, true);
            }
        }
    }

    private static void spawnFallingSalt(BlockState pState, ServerLevel pLevel, BlockPos pPos) {
        BlockPos.MutableBlockPos cursor = pPos.mutable();
        BlockState current = pState;
        while (isPointedSaltWithDirection(current, Direction.DOWN)) {
            FallingBlockEntity falling = FallingBlockEntity.fall(pLevel, cursor, current);
            falling.setHurtsEntities(2.5F, 40);
            cursor.move(Direction.DOWN);
            current = pLevel.getBlockState(cursor);
        }
    }

    @Override
    public void onLand(Level pLevel, BlockPos pPos, BlockState pState, BlockState pReplaceableState, FallingBlockEntity pFallingBlock) {
        if (!pLevel.isClientSide()) {
            List<LivingEntity> victims = pLevel.getEntitiesOfClass(LivingEntity.class, new AABB(pPos).inflate(1.2D));
            for (LivingEntity victim : victims) {
                applyDehydrationEffect(victim);
            }
            pLevel.levelEvent(2001, pPos, Block.getId(pState));
        }
        pLevel.destroyBlock(pPos, true);
    }

    @Override
    public void onBrokenAfterFall(Level pLevel, BlockPos pPos, FallingBlockEntity pFallingBlock) {
        if (!pLevel.isClientSide()) {
            List<LivingEntity> victims = pLevel.getEntitiesOfClass(LivingEntity.class, new AABB(pPos).inflate(1.2D));
            for (LivingEntity victim : victims) {
                applyDehydrationEffect(victim);
            }
        }
    }

    @Override
    public DamageSource getFallDamageSource(Entity pEntity) {
        return pEntity.damageSources().fallingStalactite(pEntity);
    }

    @Override
    public void fallOn(Level pLevel, BlockState pState, BlockPos pPos, Entity pEntity, float pFallDistance) {
        if (pState.getValue(TIP_DIRECTION) == Direction.UP && pState.getValue(THICKNESS) == DripstoneThickness.TIP) {
            pEntity.causeFallDamage(pFallDistance + 3.0F, 2.5F, pLevel.damageSources().stalagmite());
            if (!pLevel.isClientSide() && pEntity instanceof LivingEntity living) {
                applyDehydrationEffect(living);
            }
        } else {
            super.fallOn(pLevel, pState, pPos, pEntity, pFallDistance);
        }
    }

    private static void applyDehydrationEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(MobEffects.POISON, 140, 1));
        entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 0));
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pState.getValue(TIP_DIRECTION) == Direction.DOWN && pState.getValue(THICKNESS) == DripstoneThickness.TIP) {
            if (pRandom.nextFloat() < 0.12F) {
                double x = pPos.getX() + 0.5D + (pRandom.nextDouble() - 0.5D) * 0.25D;
                double y = pPos.getY() + 0.15D;
                double z = pPos.getZ() + 0.5D + (pRandom.nextDouble() - 0.5D) * 0.25D;
                pLevel.addParticle(ParticleTypes.DRIPPING_DRIPSTONE_WATER, x, y, z, 0.0D, 0.0D, 0.0D);
            }
        }
    }

    @Override
    public boolean isRandomlyTicking(BlockState pState) {
        return pState.getValue(THICKNESS) == DripstoneThickness.TIP;
    }

    @Override
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pRandom.nextFloat() > 0.15F) return;

        Direction dir = pState.getValue(TIP_DIRECTION);
        int length = 1;
        BlockPos.MutableBlockPos cursor = pPos.mutable();

        while (length < 6 && isPointedSaltWithDirection(pLevel.getBlockState(cursor.relative(dir.getOpposite())), dir)) {
            cursor.move(dir.getOpposite());
            length++;
        }

        if (length >= 6) return;

        BlockPos baseBlockPos = cursor.relative(dir.getOpposite());
        BlockState baseState = pLevel.getBlockState(baseBlockPos);
        boolean isSaltFoundation = baseState.is(Modblocks.SALT_BLOCK.get()) ||
                baseState.is(Modblocks.RAW_SALT_BLOCK.get()) ||
                baseState.is(Modblocks.SALT_CRYSTAL_BLOCK.get()) ||
                baseState.is(Modblocks.BUDDING_SALT_BLOCK.get());

        BlockPos growPos = pPos.relative(dir);
        if (isSaltFoundation && pLevel.isEmptyBlock(growPos)) {
            pLevel.setBlock(growPos, this.defaultBlockState()
                    .setValue(TIP_DIRECTION, dir)
                    .setValue(THICKNESS, DripstoneThickness.TIP), 3);
        }
    }

    private static DripstoneThickness calculateThickness(LevelReader pLevel, BlockPos pPos, Direction pDir, boolean pIsTipMerge) {
        Direction opposite = pDir.getOpposite();
        BlockState aheadState = pLevel.getBlockState(pPos.relative(pDir));

        if (isPointedSaltWithDirection(aheadState, opposite)) {
            return pIsTipMerge ? DripstoneThickness.TIP_MERGE : DripstoneThickness.TIP;
        }
        if (!isPointedSaltWithDirection(aheadState, pDir)) {
            return DripstoneThickness.TIP;
        }

        DripstoneThickness aheadThickness = aheadState.getValue(THICKNESS);
        if (aheadThickness != DripstoneThickness.TIP && aheadThickness != DripstoneThickness.TIP_MERGE) {
            BlockState behindState = pLevel.getBlockState(pPos.relative(opposite));
            return !isPointedSaltWithDirection(behindState, pDir) ? DripstoneThickness.BASE : DripstoneThickness.MIDDLE;
        }
        return DripstoneThickness.FRUSTUM;
    }

    private static boolean isPointedSaltWithDirection(BlockState pState, Direction pDir) {
        return pState.is(Modblocks.POINTED_SALT.get()) && pState.getValue(TIP_DIRECTION) == pDir;
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        DripstoneThickness thickness = pState.getValue(THICKNESS);
        if (thickness == DripstoneThickness.TIP || thickness == DripstoneThickness.TIP_MERGE) {
            return pState.getValue(TIP_DIRECTION) == Direction.DOWN ? TIP_DOWN_SHAPE : TIP_UP_SHAPE;
        }
        if (thickness == DripstoneThickness.FRUSTUM) return FRUSTUM_SHAPE;
        if (thickness == DripstoneThickness.MIDDLE) return MIDDLE_SHAPE;
        return BASE_SHAPE;
    }

    @Override
    public FluidState getFluidState(BlockState pState) {
        return pState.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(pState);
    }
}