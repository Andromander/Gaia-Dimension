package androsa.gaiadimension.block.blockentity.magnetism;

import androsa.gaiadimension.block.magnetic.Magnetic;
import androsa.gaiadimension.registry.registration.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public abstract class MagneticBlockEntity extends BlockEntity {

    public MagneticBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveCustomOnly(registries);
    }

    /*
     * The acceptable range of a magnetic block. Used to validate the distance of a block.
     * To put it simply: the block with the shortest distance is used. Long range needs to be in a short range before it can send a distant signal.
     * So, if something needs a short range, both need to be close.
     */
    public abstract int getRange();

    /*
     * Serves as a way to clear every connection on a block. Affects inputs and outputs.
     */
    public abstract void clearConnections();

    /*
     * This method tells the block to validate connections. Often in cases where a block is broken or removed.
     */
    public abstract void recheckConnections();

    /*
     * Notifies the block as changed and sends updates. Reduces on repeated code.
     */
    public void sendUpdate() {
        this.setChanged();
        this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
    }

    /*
     * Particle emission. Should generally be the same across every block.
     */
    public void sendParticles(Level level, BlockState state, BlockPos from, BlockPos to) {
        if (state.hasProperty(Magnetic.POWERED) && state.getValue(Magnetic.POWERED)) {
            Vec3 vecFrom = from.getCenter();
            Vec3 vecTo = to.getCenter();

            double lerpPos = level.getRandom().nextDouble();
            double xPos = Mth.clampedLerp(lerpPos, vecFrom.x(), vecTo.x());
            double yPos = Mth.clampedLerp(lerpPos, vecFrom.y(), vecTo.y());
            double zPos = Mth.clampedLerp(lerpPos, vecFrom.z(), vecTo.z());

            Vec3 velocity = vecTo.subtract(vecFrom).normalize().scale(0.05D);

            level.addParticle(ModParticles.MAGNETISM.get(), xPos, yPos, zPos, velocity.x(), velocity.y(), velocity.z());
        }
    }
}
