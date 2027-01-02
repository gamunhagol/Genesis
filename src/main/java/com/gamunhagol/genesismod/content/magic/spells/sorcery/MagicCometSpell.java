package com.gamunhagol.genesismod.content.magic.spells.sorcery;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.content.magic.MagicSpell;
import com.gamunhagol.genesismod.content.magic.SorcerySchool;
import com.gamunhagol.genesismod.content.magic.SpellTag;
import com.gamunhagol.genesismod.world.capability.projectile.ProjectileStatsProvider;
import com.gamunhagol.genesismod.world.entity.projectile.magic.child.MagicComet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.Set;

public class MagicCometSpell extends MagicSpell {
    public MagicCometSpell() { super("magic_comet"); }

    @Override
    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.MAGIC);
    }


    @Override
    public int getMaxChargeTicks() { return 80; }

    @Override
    public boolean isChargeable(LivingEntity caster) { return true; }

    @Override
    public boolean isChargePhase(LivingEntity caster) { return true; }

    @Override
    public Map<StatType, Integer> getRequiredStats() {
        return Map.of(StatType.INTELLIGENCE, 23);
    }

    @Override
    public SorcerySchool getSchool() {
        return SorcerySchool.STAR_SLING;
    }

    @Override
    public float getMentalCost() { return 7.5f; }

    @Override
    public int getMemoryCost() { return 1; }

    @Override
    protected DamageSnapshot calculateSpellSnapshot(LivingEntity caster, DamageSnapshot catalyst) {
        float baseMagic = 15.0f;
        float finalMagic = baseMagic + (catalyst.magic() * 1.15f);
        return new DamageSnapshot(0, finalMagic, 0, 0, 0, 0, 0);
    }

    @Override
    protected void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot) {
        shootComet(level, caster, spellSnapshot, 1.0f,0.0F);
    }

    @Override
    protected void onExecuteCharged(Level level, LivingEntity caster, DamageSnapshot spellSnapshot, int chargeTicks) {
        float ratio = Math.min(1.0f, (float) chargeTicks / (float) getMaxChargeTicks());
        float damageMultiplier = 1.0f;
        float scale = 1.0f;

        if (ratio >= 0.75f) {
            damageMultiplier = 1.5f;
            scale = 2.0f;
        } else if (ratio >= 0.5f) {
            damageMultiplier = 1.25f;
            scale = 1.5f;
        }

        DamageSnapshot chargedSnapshot = new DamageSnapshot(
                0, spellSnapshot.magic() * damageMultiplier, 0, 0, 0, 0, 0
        );
        shootComet(level, caster, chargedSnapshot, scale, ratio);
    }

    private void shootComet(Level level, LivingEntity caster, DamageSnapshot snapshot, float scale, float ratio) {
        MagicComet comet = new MagicComet(level, caster, snapshot);
        comet.setScale(scale);
        comet.setChargeRatio(ratio);

        Vec3 look = caster.getLookAngle();
        comet.setPos(caster.getX(), caster.getEyeY() - 0.1D, caster.getZ());
        comet.setDeltaMovement(look.scale(1.25D));

        comet.getCapability(ProjectileStatsProvider.CAPABILITY).ifPresent(cap -> cap.setSnapshot(snapshot));
        level.addFreshEntity(comet);
    }
}
