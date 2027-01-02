package com.gamunhagol.genesismod.content.magic.spells.summon;

import com.gamunhagol.genesismod.api.StatType;
import com.gamunhagol.genesismod.content.magic.AbstractSummonSpell;
import com.gamunhagol.genesismod.content.magic.SorcerySchool;
import com.gamunhagol.genesismod.content.magic.SpellTag;
import com.gamunhagol.genesismod.world.entity.GenesisEntities;
import com.gamunhagol.genesismod.world.entity.mob.summon.SummonedBlazeEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class SummonBlazeSpell extends AbstractSummonSpell {

    public SummonBlazeSpell() {
        super("summon_blaze");
    }

    @Override
    public Set<SpellTag> getTags() {
        return Set.of(SpellTag.SUMMON);
    }

    @Override
    public Map<StatType, Integer> getRequiredStats() {
        return Map.of(StatType.ARCANE, 14,
                StatType.INTELLIGENCE, 13);
    }

    @Override
    public SorcerySchool getSchool() {
        return SorcerySchool.ELEMENTALISM;
    }

    @Override
    public float getMentalCost() {
        return 7.0f;
    }

    @Override
    public int getMemoryCost() {
        return 1;
    }

    @Override
    public boolean canCast(LivingEntity caster) {
        if (!super.canCast(caster)) {
            return false;
        }

        if (caster instanceof Player player) {
            List<SummonedBlazeEntity> existingBlazes = player.level().getEntitiesOfClass(
                    SummonedBlazeEntity.class,
                    player.getBoundingBox().inflate(128.0D),
                    blaze -> player.getUUID().equals(blaze.getOwnerUUID())
            );
            return existingBlazes.size() < 5;
        }

        return true;
    }

    @Override
    protected double getDamageScaleRatio() {
        return 0.7D;
    }

    @Override
    protected Mob createSummonEntity(ServerLevel level, Player caster) {
        return new SummonedBlazeEntity(GenesisEntities.SUMMONED_BLAZE.get(), level);
    }
}
