package net.ilya.saltanddinnermod.entity.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.entity.PartEntity;

public class CarbonSharkPartEntity extends PartEntity<CarbonSharkEntity> {
    public final CarbonSharkEntity parentMob;
    public final String partName;
    private final float baseWidth;
    private final float baseHeight;

    public CarbonSharkPartEntity(CarbonSharkEntity parent, String name, float width, float height) {
        super(parent);
        this.parentMob = parent;
        this.partName = name;
        this.baseWidth = width;
        this.baseHeight = height;
        this.refreshDimensions();
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return !this.isInvulnerableTo(source) && this.parentMob.hurt(source, amount);
    }

    @Override
    public boolean is(Entity entity) {
        return this == entity || this.parentMob == entity;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        throw new UnsupportedOperationException();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        float scale = this.parentMob != null ? this.parentMob.getSpeciesRenderScale() : 1.0F;
        return EntityDimensions.scalable(this.baseWidth * scale, this.baseHeight * scale);
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }
}