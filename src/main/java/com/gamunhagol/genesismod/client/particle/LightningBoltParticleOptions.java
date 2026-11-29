package com.gamunhagol.genesismod.client.particle;

import com.gamunhagol.genesismod.init.GenesisParticles;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.registries.ForgeRegistries;
import org.joml.Vector3f;

import java.util.Locale;

public record LightningBoltParticleOptions(
        Vector3f coreColor,
        Vector3f glowColor,
        float scale,
        int lifetime
) implements ParticleOptions {

    public static final Codec<LightningBoltParticleOptions> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("core_r").forGetter(o -> o.coreColor.x),
                    Codec.FLOAT.fieldOf("core_g").forGetter(o -> o.coreColor.y),
                    Codec.FLOAT.fieldOf("core_b").forGetter(o -> o.coreColor.z),
                    Codec.FLOAT.fieldOf("glow_r").forGetter(o -> o.glowColor.x),
                    Codec.FLOAT.fieldOf("glow_g").forGetter(o -> o.glowColor.y),
                    Codec.FLOAT.fieldOf("glow_b").forGetter(o -> o.glowColor.z),
                    Codec.FLOAT.fieldOf("scale").forGetter(LightningBoltParticleOptions::scale),
                    Codec.INT.fieldOf("lifetime").forGetter(LightningBoltParticleOptions::lifetime)
            ).apply(instance, (cr, cg, cb, gr, gg, gb, scale, life) ->
                    new LightningBoltParticleOptions(new Vector3f(cr, cg, cb), new Vector3f(gr, gg, gb), scale, life))
    );

    public static final Deserializer<LightningBoltParticleOptions> DESERIALIZER = new Deserializer<>() {
        @Override
        public LightningBoltParticleOptions fromCommand(ParticleType<LightningBoltParticleOptions> type, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            float cr = reader.readFloat();
            reader.expect(' ');
            float cg = reader.readFloat();
            reader.expect(' ');
            float cb = reader.readFloat();
            reader.expect(' ');
            float gr = reader.readFloat();
            reader.expect(' ');
            float gg = reader.readFloat();
            reader.expect(' ');
            float gb = reader.readFloat();
            reader.expect(' ');
            float scale = reader.readFloat();
            reader.expect(' ');
            int life = reader.readInt();
            return new LightningBoltParticleOptions(new Vector3f(cr, cg, cb), new Vector3f(gr, gg, gb), scale, life);
        }

        @Override
        public LightningBoltParticleOptions fromNetwork(ParticleType<LightningBoltParticleOptions> type, FriendlyByteBuf buf) {
            return new LightningBoltParticleOptions(
                    new Vector3f(buf.readFloat(), buf.readFloat(), buf.readFloat()),
                    new Vector3f(buf.readFloat(), buf.readFloat(), buf.readFloat()),
                    buf.readFloat(),
                    buf.readInt()
            );
        }
    };

    public static LightningBoltParticleOptions of(float coreR, float coreG, float coreB,
                                                  float glowR, float glowG, float glowB,
                                                  float scale, int lifetime) {
        return new LightningBoltParticleOptions(new Vector3f(coreR, coreG, coreB), new Vector3f(glowR, glowG, glowB), scale, lifetime);
    }

    @Override
    public ParticleType<?> getType() {
        return GenesisParticles.LIGHTNING_BOLT.get();
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf buf) {
        buf.writeFloat(this.coreColor.x);
        buf.writeFloat(this.coreColor.y);
        buf.writeFloat(this.coreColor.z);
        buf.writeFloat(this.glowColor.x);
        buf.writeFloat(this.glowColor.y);
        buf.writeFloat(this.glowColor.z);
        buf.writeFloat(this.scale);
        buf.writeInt(this.lifetime);
    }

    @Override
    public String writeToString() {
        return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f %.2f %.2f %.2f %d",
                ForgeRegistries.PARTICLE_TYPES.getKey(this.getType()),
                this.coreColor.x, this.coreColor.y, this.coreColor.z,
                this.glowColor.x, this.glowColor.y, this.glowColor.z,
                this.scale, this.lifetime);
    }
}
