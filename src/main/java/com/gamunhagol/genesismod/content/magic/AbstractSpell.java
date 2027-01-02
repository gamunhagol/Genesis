package com.gamunhagol.genesismod.content.magic;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.stats.StatCapabilityProvider;
import com.gamunhagol.genesismod.world.item.weapon.CatalystItem;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.Set;

public abstract class AbstractSpell {
    private final String id;

    public AbstractSpell(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getDescriptionId() {
        return "spell.genesis." + this.id;
    }

    public Component getName() {
        return Component.translatable(getDescriptionId());
    }

    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.NONE);
    }

    public boolean hasTag(SpellTag tag) {
        return getTags().contains(tag);
    }

    public int getMaxChargeTicks() {
        return 0;
    }

    public int getMinChargeTicks() {
        return 0;
    }

    public abstract Map<StatType, Integer> getRequiredStats();

    public abstract float getMentalCost();
    public abstract boolean canCast(LivingEntity caster);
    public abstract int getMemoryCost();

    @Nullable
    public SimpleParticleType getEmblemParticle() {
        return null;
    }

    protected Vec3 getEmblemOffset() {
        return new Vec3(0.7D, 0.35D, -0.25D);
    }

    protected boolean spawnEmblemOnChargeStart() {
        return false;
    }

    protected void spawnEmblemParticle(Level level, LivingEntity caster) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        SimpleParticleType emblem = getEmblemParticle();
        if (emblem == null) return;

        Vec3 offset = getEmblemOffset();
        Vec3 spawnPos = getCatalystHandPosition(caster, offset.x, offset.y, offset.z);

        serverLevel.sendParticles(
                emblem,
                spawnPos.x, spawnPos.y, spawnPos.z,
                1,
                0.0D, 0.0D, 0.0D,
                0.0D
        );
    }

    public boolean isChargeable(LivingEntity caster) {
        return getMaxChargeTicks() > 0;
    }

    public boolean isChargePhase(LivingEntity caster) {
        return isChargeable(caster);
    }

    public boolean isContinuous(LivingEntity caster) {
        return false;
    }

    public int getContinuousTickInterval() {
        return 1;
    }

    public float getContinuousMentalCost() {
        return 0.0f;
    }

    protected DamageSnapshot scaleSnapshot(DamageSnapshot snapshot, float multiplier) {
        if (snapshot == null || multiplier == 1.0f) {
            return snapshot;
        }
        return new DamageSnapshot(
                snapshot.physical() * multiplier,
                snapshot.magic() * multiplier,
                snapshot.fire() * multiplier,
                snapshot.lightning() * multiplier,
                snapshot.frost() * multiplier,
                snapshot.holy() * multiplier,
                snapshot.destruction() * multiplier
        );
    }

    public void executeChargeTick(Level level, LivingEntity caster, int chargeTicks) {
        if (!level.isClientSide) {
            if (spawnEmblemOnChargeStart() && chargeTicks == 1) {
                spawnEmblemParticle(level, caster);
            }
            onChargeTick(level, caster, chargeTicks);
        }
    }

    protected void onChargeTick(Level level, LivingEntity caster, int chargeTicks) {
    }

    public void executeContinuousTick(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot, int ticksUsing) {
        executeContinuousTick(level, caster, catalystSnapshot, ticksUsing, 1.0f);
    }

    public void executeContinuousTick(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot, int ticksUsing, float finalMultiplier) {
        if (!level.isClientSide) {
            if (ticksUsing % getContinuousTickInterval() == 0) {
                if (ticksUsing <= getContinuousTickInterval()) {
                    spawnEmblemParticle(level, caster);
                }
                DamageSnapshot spellSnapshot = scaleSnapshot(calculateSpellSnapshot(caster, catalystSnapshot), finalMultiplier);
                onExecuteContinuous(level, caster, spellSnapshot, ticksUsing, finalMultiplier);
                consumeContinuousMental(caster);
            }
        }
    }

    protected void onExecuteContinuous(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int ticksUsing) {
    }

    protected void onExecuteContinuous(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int ticksUsing, float powerMultiplier) {
        onExecuteContinuous(level, caster, spellSnapshot, ticksUsing);
    }

    public void consumeContinuousMental(LivingEntity caster) {
        if (getContinuousMentalCost() <= 0) return;

        if (caster instanceof Player player) {
            player.getCapability(StatCapabilityProvider.STAT_CAPABILITY).ifPresent(stats -> {
                stats.setMental(Math.max(0, stats.getMental() - getContinuousMentalCost()));
            });
        }
    }

    public void executeCast(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot) {
        executeCast(level, caster, catalystSnapshot, 1.0f);
    }

    public void executeCast(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot, float finalMultiplier) {
        if (!level.isClientSide) {
            spawnEmblemParticle(level, caster);
            DamageSnapshot spellSnapshot = scaleSnapshot(calculateSpellSnapshot(caster, catalystSnapshot), finalMultiplier);
            onExecute(level, caster, spellSnapshot, finalMultiplier);
            consumeMental(caster);
        }
    }

    public void executeCastCharged(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot, int chargeTicks) {
        executeCastCharged(level, caster, catalystSnapshot, chargeTicks, 1.0f);
    }

    public void executeCastCharged(Level level, LivingEntity caster, DamageSnapshot catalystSnapshot, int chargeTicks, float finalMultiplier) {
        if (!level.isClientSide) {
            if (!spawnEmblemOnChargeStart()) {
                spawnEmblemParticle(level, caster);
            }
            DamageSnapshot spellSnapshot = scaleSnapshot(calculateSpellSnapshot(caster, catalystSnapshot), finalMultiplier);
            onExecuteCharged(level, caster, spellSnapshot, chargeTicks, finalMultiplier);
            consumeMental(caster);
        }
    }

    protected abstract DamageSnapshot calculateSpellSnapshot(LivingEntity caster, DamageSnapshot catalystSnapshot);

    protected abstract void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot);

    protected void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, float powerMultiplier) {
        onExecute(level, caster, spellSnapshot);
    }

    protected void onExecuteCharged(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int chargeTicks) {
        onExecute(level, caster, spellSnapshot);
    }

    protected void onExecuteCharged(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int chargeTicks, float powerMultiplier) {
        onExecuteCharged(level, caster, spellSnapshot, chargeTicks);
    }

    public void consumeMental(LivingEntity caster) {
        if (caster instanceof Player player) {
            player.getCapability(StatCapabilityProvider.STAT_CAPABILITY).ifPresent(stats -> {
                stats.setMental(Math.max(0, stats.getMental() - getMentalCost()));
            });
        }
    }

    protected Vec3 getCatalystHandPosition(LivingEntity caster, double forwardDist, double sideOffset, double heightOffset) {
        Vec3 lookVec = caster.getLookAngle();
        Vec3 rightVec = lookVec.cross(new Vec3(0, 1, 0));
        if (rightVec.lengthSqr() < 1.0E-4D) {
            rightVec = Vec3.directionFromRotation(0.0F, caster.getYRot() + 90.0F);
        } else {
            rightVec = rightVec.normalize();
        }

        boolean isMainHand = caster.getMainHandItem().getItem() instanceof CatalystItem
                || !(caster.getOffhandItem().getItem() instanceof CatalystItem);
        if (caster.isUsingItem()) {
            isMainHand = caster.getUsedItemHand() == InteractionHand.MAIN_HAND;
        }

        boolean isRightHand = isMainHand;
        if (caster instanceof Player player && player.getMainArm() == HumanoidArm.LEFT) {
            isRightHand = !isRightHand;
        }

        double sideMultiplier = isRightHand ? 1.0D : -1.0D;

        return new Vec3(
                caster.getX() + lookVec.x * forwardDist + rightVec.x * sideOffset * sideMultiplier,
                caster.getEyeY() + heightOffset + lookVec.y * forwardDist,
                caster.getZ() + lookVec.z * forwardDist + rightVec.z * sideOffset * sideMultiplier
        );
    }
}
