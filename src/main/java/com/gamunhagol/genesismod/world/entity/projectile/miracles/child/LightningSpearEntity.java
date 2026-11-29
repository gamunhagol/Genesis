package com.gamunhagol.genesismod.world.entity.projectile.miracles.child;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.client.particle.LightningBoltParticleOptions;
import com.gamunhagol.genesismod.world.capability.projectile.ProjectileStatsProvider;
import com.gamunhagol.genesismod.world.entity.GenesisEntities;
import com.gamunhagol.genesismod.world.entity.projectile.magic.MagicEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.projectile.ProjectilePatch;

public class LightningSpearEntity extends MagicEntity implements ItemSupplier {
    private static final double SPEAR_SPEED = 2.8D;

    private static final LightningBoltParticleOptions HIT_BURST =
            LightningBoltParticleOptions.of(1.0F, 0.96F, 0.82F, 1.0F, 0.85F, 0.12F, 1.5F, 11);

    public LightningSpearEntity(EntityType<? extends LightningSpearEntity> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.maxLifeTicks = 600;
    }

    public LightningSpearEntity(Level level, LivingEntity owner, DamageSnapshot snapshot, Vec3 shootDir) {
        super(GenesisEntities.LIGHTNING_SPEAR.get(), level, owner, snapshot);
        this.setNoGravity(true);
        this.maxLifeTicks = 600;
        if (shootDir.lengthSqr() > 1.0E-7D) {
            this.setDeltaMovement(shootDir.normalize().scale(SPEAR_SPEED));
        } else {
            this.setDeltaMovement(Vec3.ZERO);
        }
        this.hasImpulse = true;
        this.updateRotation();

        this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(snapshot));
    }

    public void releaseSpear(DamageSnapshot snapshot, Vec3 shootDir) {
        this.damageSnapshot = snapshot;
        this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(snapshot));
        this.setDeltaMovement(shootDir.normalize().scale(SPEAR_SPEED));
        this.hasImpulse = true;
        this.updateRotation();
        this.setCharging(false);
    }

    @Override
    public ItemStack getItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isHit()) return;

        if (this.isCharging()) {
            if (this.getOwner() instanceof LivingEntity owner) {
                this.setYRot(-owner.getYRot());
                this.setXRot(-owner.getXRot());
                this.yRotO = this.getYRot();
                this.xRotO = this.getXRot();
            }
            return;
        }

        HitResult hitresult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitresult.getType() != HitResult.Type.MISS) {
            this.onHit(hitresult);
        }

        if (this.isRemoved() || this.isHit()) return;

        Vec3 motion = this.getDeltaMovement();
        this.updateRotation();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);
        this.checkInsideBlocks();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.isHit() || this.isCharging()) return;
        super.onHitEntity(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            Entity target = result.getEntity();
            Entity owner = this.getOwner();

            this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(this.damageSnapshot));
            DamageSource source = this.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY)
                    .filter(patch -> patch instanceof ProjectilePatch<?>)
                    .map(patch -> (DamageSource) ((ProjectilePatch<?>) patch).createEpicFightDamageSource())
                    .orElseGet(() -> this.damageSources().indirectMagic(this, owner));

            target.hurt(source, 1.0F);

            Vec3 start = this.position().add(0.0D, this.getBbHeight() * 0.5D, 0.0D);
            Vec3 end = start.add(this.getDeltaMovement());
            Vec3 hitLoc = target.getBoundingBox().inflate(0.2D).clip(start, end)
                    .orElseGet(() -> new Vec3(target.getX(), Mth.clamp(start.y, target.getY(), target.getY() + target.getBbHeight()), target.getZ()));

            serverLevel.sendParticles(HIT_BURST, hitLoc.x, hitLoc.y, hitLoc.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (this.isHit() || this.isCharging()) return;
        super.onHitBlock(result);
        if (this.level() instanceof ServerLevel serverLevel) {
            Vec3 hitLoc = result.getLocation();
            serverLevel.sendParticles(HIT_BURST, hitLoc.x, hitLoc.y, hitLoc.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            this.discard();
        }
    }
}
