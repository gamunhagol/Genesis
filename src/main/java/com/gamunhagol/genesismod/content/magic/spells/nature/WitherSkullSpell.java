package com.gamunhagol.genesismod.content.magic.spells.nature;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.content.magic.MagicSpell;
import com.gamunhagol.genesismod.content.magic.SorcerySchool;
import com.gamunhagol.genesismod.content.magic.SpellTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.WitherSkull;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.Set;

public class WitherSkullSpell extends MagicSpell {
    public WitherSkullSpell() { super("wither_skull"); }

    @Override
    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.NONE);
    }


    @Override
    public Map<StatType, Integer> getRequiredStats() {
        return Map.of(StatType.INTELLIGENCE, 16);
    }

    @Override
    public SorcerySchool getSchool() {
        return SorcerySchool.DISTORTED_IMITATION;
    }

    @Override
    public float getMentalCost() { return 5.5f; }

    @Override
    public int getMemoryCost() { return 1; }

    @Override
    protected DamageSnapshot calculateSpellSnapshot(LivingEntity caster, DamageSnapshot catalyst) {
        return DamageSnapshot.EMPTY;
    }

    @Override
    protected void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot) {
        Vec3 look = caster.getLookAngle();
        WitherSkull skull = new WitherSkull(level, caster, look.x, look.y, look.z);
        skull.setPos(caster.getX(), caster.getEyeY(), caster.getZ());
        skull.setDangerous(false);

        level.addFreshEntity(skull);
    }
}
