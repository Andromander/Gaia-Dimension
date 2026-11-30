package androsa.gaiadimension.block.blockentity.magnetism;

import androsa.gaiadimension.block.magnetic.Magnetic;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.HashSet;

public class GeneratorBlockEntity extends MagneticBlockEntity implements MagnetOutput {

    protected final HashSet<BlockPos> outputs = Sets.newHashSet();

    public GeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MAGNETIC_GENERATOR.get(), pos, state);
    }

    @Override
    public int getRange() {
        return 6;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ValueOutput.TypedOutputList<BlockPos> positions = output.list("Outputs", BlockPos.CODEC);

        this.outputs.forEach(positions::add);

        if (positions.isEmpty()) {
            output.discard("Outputs");
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.outputs.clear();
        for (BlockPos pos : input.listOrEmpty("Outputs", BlockPos.CODEC)) {
            this.outputs.add(pos);
        }
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        this.outputs.forEach(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetInput magnet) {
                magnet.disconnectInput(pos);
            }
        });
    }

    public static void tick(Level level, BlockPos from, BlockState state, GeneratorBlockEntity entity) {
        if (level.isClientSide()) {
            entity.outputs.forEach(to -> entity.sendParticles(level, state, from, to));
        }
    }

    @Override
    public boolean connectOutput(BlockPos pos) {
        if (this.outputs.size() < 4 && this.getBlockPos().distChessboard(pos) < this.getRange()) {
            if (this.getLevel().getBlockState(pos).getBlock() instanceof Magnetic) {
                this.outputs.add(pos);
                this.sendUpdate();
                return true;
            }
        }
        return false;
    }

    @Override
    public void disconnectOutput(BlockPos pos) {
        this.outputs.removeIf(p -> p.equals(pos));
        this.sendUpdate();
    }

    @Override
    public void clearConnections() {
        this.preRemoveSideEffects(this.getBlockPos(), this.getBlockState());
        this.outputs.clear();
        this.sendUpdate();
    }

    @Override
    public void recheckConnections() {
        //Discards any invalid positions. We don't really need to check these over.
        this.outputs.forEach(pos -> {
            if (!(this.getLevel().getBlockEntity(pos) instanceof MagneticBlockEntity)) {
                this.disconnectOutput(pos);
            }
        });
    }

    @Override
    public void notifySignalState(boolean powered) {
        this.recheckConnections();
        this.outputs.forEach(p -> {
            //it's redundant, but the check is here to get the pattern matching
            if (this.getLevel().getBlockEntity(p) instanceof MagnetInput magnet) {
                magnet.receiveSignalState(powered);
            }
        });
    }
}
