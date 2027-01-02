package com.gamunhagol.genesismod.content.magic.spells.sorcery;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.content.magic.MagicSpell;
import com.gamunhagol.genesismod.content.magic.SorcerySchool;
import com.gamunhagol.genesismod.content.magic.SpellTag;
import com.gamunhagol.genesismod.world.capability.projectile.ProjectileStatsProvider;
import com.gamunhagol.genesismod.world.entity.projectile.magic.child.MagicMeteor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.Set;

public class MeteorBarrageSpell extends MagicSpell {
    public MeteorBarrageSpell() { super("meteor_barrage"); }

    @Override
    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.MAGIC);
    }


    @Override public int getMaxChargeTicks() { return 60; }
    @Override public boolean isChargeable(LivingEntity caster) { return true; }
    @Override public boolean isChargePhase(LivingEntity caster) { return true; }

    @Override
    public Map<StatType, Integer> getRequiredStats() {
        return Map.of(StatType.INTELLIGENCE, 24);
    }

    @Override
    public SorcerySchool getSchool() {
        return SorcerySchool.METEOR;
    }


    @Override public float getMentalCost() { return 7.0f; }
    @Override public int getMemoryCost() { return 2; }

    @Override
    protected DamageSnapshot calculateSpellSnapshot(LivingEntity caster, DamageSnapshot catalyst) {
        float finalMagic = 8.0f + (catalyst.magic() * 0.85f);
        return new DamageSnapshot(0, finalMagic, 0, 0, 0, 0, 0);
    }

    @Override
    protected void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot) {
        fireMeteors(level, caster, spellSnapshot, 7, 0.45D);
    }

    @Override
    protected void onExecuteCharged(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int chargeTicks) {
        float ratio = Math.min(1.0f, (float) chargeTicks / (float) getMaxChargeTicks());
        float damageMultiplier = 1.0f;
        int meteorCount = 7;

        if (ratio >= 0.75f) {
            damageMultiplier = 1.25f;
            meteorCount += 3;
        } else if (ratio >= 0.5f) {
            damageMultiplier = 1.15f;
        }

        DamageSnapshot chargedSnapshot = new DamageSnapshot(
                0, spellSnapshot.magic() * damageMultiplier, 0, 0, 0, 0, 0
        );
        fireMeteors(level, caster, chargedSnapshot, meteorCount, 0.45D);
    }

    private void fireMeteors(Level level, LivingEntity caster, DamageSnapshot snapshot, int count, double spread) {
        Vec3 look = caster.getLookAngle();
        Vec3 right = look.cross(new Vec3(0, 1, 0)).normalize();
        double angleStep = (count > 1) ? (spread * 2) / (count - 1) : 0;
        double startOffset = -spread;

        for (int i = 0; i < count; i++) {
            double currentOffset = (count > 1) ? startOffset + (angleStep * i) : 0.0D;
            Vec3 dir = look.add(right.scale(currentOffset)).normalize();

            MagicMeteor meteor = new MagicMeteor(level, caster, snapshot);
            meteor.setPos(caster.getX(), caster.getEyeY() - 0.1D, caster.getZ());
            meteor.setDeltaMovement(dir.scale(0.25D));

            meteor.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(snapshot));
            level.addFreshEntity(meteor);
        }
    }
}
