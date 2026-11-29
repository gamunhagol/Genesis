package com.gamunhagol.genesismod.world.entity.projectile.miracles.child;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.client.particle.LightningBoltParticleOptions;
import com.gamunhagol.genesismod.world.capability.projectile.ProjectileStatsProvider;
import com.gamunhagol.genesismod.world.entity.GenesisEntities;
import com.gamunhagol.genesismod.world.entity.projectile.magic.MagicEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.projectile.ProjectilePatch;

import java.util.List;

public class ValaArrowEntity extends MagicEntity implements ItemSupplier {
    private static final double AOE_RADIUS = 2.5D;

    private static final LightningBoltParticleOptions HIT_BURST =
            LightningBoltParticleOptions.of(1.0F, 0.88F, 0.65F, 1.0F, 0.52F, 0.06F, 2.6F, 12);

    public ValaArrowEntity(EntityType<? extends ValaArrowEntity> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.maxLifeTicks = 600;
    }

    public ValaArrowEntity(Level level, LivingEntity owner, DamageSnapshot snapshot, Vec3 motion) {
        super(GenesisEntities.VALA_ARROW.get(), level, owner, snapshot);
        this.setNoGravity(true);
        this.maxLifeTicks = 600;
        this.setDeltaMovement(motion);
        this.hasImpulse = true;
        this.updateRotation();
    }

    public void releaseArrow(DamageSnapshot snapshot, Vec3 motion) {
        this.damageSnapshot = snapshot;
        this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(snapshot));
        this.setDeltaMovement(motion);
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
        if (!this.level().isClientSide) {
            Entity target = result.getEntity();
            Entity owner = this.getOwner();

            this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(this.damageSnapshot));
            DamageSource source = this.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY)
                    .filter(patch -> patch instanceof ProjectilePatch<?>)
                    .map(patch -> (DamageSource) ((ProjectilePatch<?>) patch).createEpicFightDamageSource())
                    .orElseGet(() -> this.damageSources().indirectMagic(this, owner));
            target.hurt(source, 1.0F);

            triggerImpactEffects(result.getLocation(), target);
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (this.isHit() || this.isCharging()) return;
        super.onHitBlock(result);
        if (!this.level().isClientSide) {
            triggerImpactEffects(result.getLocation(), null);
            this.discard();
        }
    }

    private void triggerImpactEffects(Vec3 hitPos, Entity directTarget) {
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        Entity owner = this.getOwner();

        serverLevel.sendParticles(HIT_BURST, hitPos.x, hitPos.y, hitPos.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);

        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(serverLevel);
        if (bolt != null) {
            bolt.moveTo(hitPos.x, hitPos.y, hitPos.z);
            if (owner instanceof ServerPlayer serverPlayer) {
                bolt.setCause(serverPlayer);
            }
            serverLevel.addFreshEntity(bolt);
        }

        AABB strikeBox = new AABB(
                hitPos.x - AOE_RADIUS, hitPos.y - 1.0D, hitPos.z - AOE_RADIUS,
                hitPos.x + AOE_RADIUS, hitPos.y + 2.0D, hitPos.z + AOE_RADIUS
        );

        List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                strikeBox,
                e -> e.isAlive() && e != owner && e != directTarget
        );

        double radiusSqr = AOE_RADIUS * AOE_RADIUS;
        for (LivingEntity target : targets) {
            if (target.distanceToSqr(hitPos) <= radiusSqr) {
                this.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(this.damageSnapshot));
                target.hurt(this.damageSources().indirectMagic(this, owner), 1.0F);
            }
        }
    }
}
