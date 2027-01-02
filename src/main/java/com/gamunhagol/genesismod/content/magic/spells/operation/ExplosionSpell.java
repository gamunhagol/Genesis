package com.gamunhagol.genesismod.content.magic.spells.operation;

import com.gamunhagol.genesismod.api.DamageSnapshot;
import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.content.magic.MagicSpell;
import com.gamunhagol.genesismod.content.magic.SorcerySchool;
import com.gamunhagol.genesismod.content.magic.SpellTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.Set;

public class ExplosionSpell extends MagicSpell {
    public ExplosionSpell() { super("explosion"); }

    @Override
    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.MAGIC);
    }


    @Override
    public Map<StatType, Integer> getRequiredStats() {
        return Map.of(StatType.INTELLIGENCE, 15);
    }

    @Override
    public SorcerySchool getSchool() {
        return SorcerySchool.CREATION;
    }

    @Override
    public float getMentalCost() { return 5.0f; }

    @Override
    public int getMemoryCost() { return 1; }

    @Override
    protected DamageSnapshot calculateSpellSnapshot(LivingEntity caster, DamageSnapshot catalyst) {
        return DamageSnapshot.EMPTY;
    }

    @Override
    protected void onExecute(Level level, LivingEntity caster, DamageSnapshot spellSnapshot) {
        if (level.isClientSide) return;

        double range = 20.0D;
        HitResult hitResult = caster.pick(range, 1.0F, false);
        Vec3 hitPos = hitResult.getLocation();

        level.explode(
                null,
                hitPos.x, hitPos.y, hitPos.z,
                3.0F,
                Level.ExplosionInteraction.TNT
        );
    }
}
