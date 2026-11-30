package androsa.gaiadimension.block.blockentity.magnetism;

import androsa.gaiadimension.block.magnetic.Magnetic;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;
import java.util.Set;

public class SplitterBlockEntity extends MagneticBlockEntity implements MagnetInput, MagnetOutput {

    public Optional<BlockPos> inputSignal = Optional.empty();
    public Set<BlockPos> outputs = Sets.newHashSet();

    public SplitterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MAGNETIC_SPLITTER.get(), pos, state);
    }

    public static void tick(Level level, BlockPos from, BlockState state, SplitterBlockEntity entity) {
        if (level.isClientSide()) {
            entity.outputs.forEach(to -> entity.sendParticles(level, state, from, to));
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        this.inputSignal.ifPresent(pos -> output.store("Input", BlockPos.CODEC, pos));

        ValueOutput.TypedOutputList<BlockPos> positions = output.list("Outputs", BlockPos.CODEC);
        this.outputs.forEach(positions::add);

        if (positions.isEmpty()) {
            output.discard("Outputs");
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.inputSignal = input.read("Input", BlockPos.CODEC);

        this.outputs.clear();
        for (BlockPos pos : input.listOrEmpty("Outputs", BlockPos.CODEC)) {
            this.outputs.add(pos);
        }
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        this.inputSignal.ifPresent(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetOutput output) {
                output.disconnectOutput(pos);
            }
        });
        this.outputs.forEach(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetInput magnet) {
                magnet.disconnectInput(pos);
            }
        });
    }

    @Override
    public boolean connectInput(BlockPos pos) {
        if (this.inputSignal.isEmpty() && this.getBlockPos().distChessboard(pos) < this.getRange()) {
            BlockState inputState = this.getLevel().getBlockState(pos);
            if (inputState.getBlock() instanceof Magnetic) {
                this.inputSignal = Optional.of(pos);

                //Get the powered state of the input
                if (inputState.hasProperty(Magnetic.POWERED)) {
                    this.receiveSignalState(inputState.getValue(Magnetic.POWERED));
                }

                this.sendUpdate();
                return true;
            }
        }
        return false;
    }

    @Override
    public void disconnectInput(BlockPos pos) {
        this.inputSignal = Optional.empty();
        if (this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, false), 3);
            this.outputs.forEach(p -> {
                if (this.getLevel().getBlockEntity(p) instanceof MagnetInput input) {
                    input.receiveSignalState(false);
                }
            });
        }
        this.sendUpdate();
    }

    @Override
    public void receiveSignalState(boolean powered) {
        if (this.getBlockState().getBlock() instanceof Magnetic && this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, powered), 3);
            this.outputs.forEach(pos -> {
                if (this.getLevel().getBlockEntity(pos) instanceof MagnetInput magnet) {
                    magnet.receiveSignalState(powered);
                }
            });
        }
    }

    @Override
    public boolean connectOutput(BlockPos pos) {
        if (this.outputs.size() < 2 && this.getBlockPos().distChessboard(pos) < this.getRange()) {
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
    public void notifySignalState(boolean powered) {
        this.recheckConnections();
        this.outputs.forEach(p -> {
            //it's redundant, but the check is here to get the pattern matching
            if (this.getLevel().getBlockEntity(p) instanceof MagnetInput magnet) {
                magnet.receiveSignalState(powered);
            }
        });
    }

    @Override
    public int getRange() {
        return 4;
    }

    @Override
    public void clearConnections() {
        this.preRemoveSideEffects(this.getBlockPos(), this.getBlockState());
        this.inputSignal = Optional.empty();
        this.outputs.clear();
        if (this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, false), 3);
        }
        this.sendUpdate();
    }

    @Override
    public void recheckConnections() {
        this.outputs.forEach(pos -> {
            if (!(this.level.getBlockState(pos).getBlock() instanceof Magnetic)) {
                this.disconnectOutput(pos);
            }
        });
        if (this.inputSignal.isPresent() && !(this.level.getBlockState(this.inputSignal.get()).getBlock() instanceof Magnetic)) {
            //not a magnet
            this.disconnectInput(this.inputSignal.get());
        }
    }
}
