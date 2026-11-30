package androsa.gaiadimension.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

import javax.annotation.Nullable;

public class MagnetParticle extends SingleQuadParticle {

    private final SpriteSet sprites;

    protected MagnetParticle(ClientLevel world, double xPos, double yPos, double zPos, double xDist, double yDist, double zDist, SpriteSet sprite) {
        super(world, xPos, yPos, zPos, xDist, yDist, zDist, sprite.first());
        this.xd = xDist;
        this.yd = yDist;
        this.zd = zDist;
        this.sprites = sprite;
        float baseFactor = this.random.nextFloat() * 0.4F + 0.6F;
        this.rCol = randomizeColor(0.0F, baseFactor);
        this.gCol = randomizeColor(1.0F, baseFactor);
        this.bCol = randomizeColor(1.0F, baseFactor);
        this.hasPhysics = false;
        this.setSpriteFromAge(sprites);
    }

    protected float randomizeColor(float color, float baseFactor) {
        return (this.random.nextFloat() * 0.2F + 0.8F) * color * baseFactor;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ < this.lifetime) {
            this.xd *= 0.9F;
            this.zd *= 0.9F;
            this.move(this.xd, this.yd, this.zd);
        } else {
            this.remove();
        }
        this.setSpriteFromAge(this.sprites);
    }

    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {

        private final SpriteSet sprite;

        public Factory(SpriteSet sprite) {
            this.sprite = sprite;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double xPos, double yPos, double zPos, double xDist, double yDist, double zDist, RandomSource rand) {
            return new MagnetParticle(level, xPos, yPos, zPos, xDist, yDist, zDist, sprite);
        }
    }
}
