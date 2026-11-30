package androsa.gaiadimension.block.blockentity.magnetism;

import androsa.gaiadimension.block.magnetic.Magnetic;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class TransmitterBlockEntity extends MagneticBlockEntity implements MagnetInput, MagnetOutput {

    private Optional<BlockPos> inputSignal = Optional.empty();
    private Optional<BlockPos> outputSignal = Optional.empty();

    public TransmitterBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.MAGNETIC_TRANSMITTER.get(), worldPosition, blockState);
    }

    @Override
    public int getRange() {
        return 8;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        this.inputSignal.ifPresent(pos -> output.store("Input", BlockPos.CODEC, pos));
        this.outputSignal.ifPresent(pos -> output.store("Output", BlockPos.CODEC, pos));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.inputSignal = input.read("Input", BlockPos.CODEC);
        this.outputSignal = input.read("Output", BlockPos.CODEC);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        this.inputSignal.ifPresent(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetOutput output) {
                output.disconnectOutput(pos);
            }
        });
        this.outputSignal.ifPresent(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetInput input) {
                input.disconnectInput(pos);
            }
        });
}

    public static void tick(Level level, BlockPos from, BlockState state, TransmitterBlockEntity entity) {
        if (level.isClientSide()) {
            entity.outputSignal.ifPresent(to -> entity.sendParticles(level, state, from, to));
        }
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
    public boolean connectOutput(BlockPos pos) {
        if (this.outputSignal.isEmpty() && this.getBlockPos().distChessboard(pos) < this.getRange()) {
            if (this.getLevel().getBlockState(pos).getBlock() instanceof Magnetic) {
                this.outputSignal = Optional.of(pos);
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
            this.outputSignal.ifPresent(p -> {
                if (this.getLevel().getBlockEntity(p) instanceof MagnetInput input) {
                    input.receiveSignalState(false);
                }
            });
        }
        this.sendUpdate();
    }

    @Override
    public void disconnectOutput(BlockPos pos) {
        this.outputSignal = Optional.empty();
        this.sendUpdate();
    }

    @Override
    public void clearConnections() {
        this.preRemoveSideEffects(this.getBlockPos(), this.getBlockState());
        this.inputSignal = Optional.empty();
        this.outputSignal = Optional.empty();
        if (this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, false), 3);
        }
        this.sendUpdate();
    }

    @Override
    public void recheckConnections() {
        if (this.outputSignal.isPresent() && !(this.level.getBlockState(this.outputSignal.get()).getBlock() instanceof Magnetic)) {
            //there's something here, but why isn't it magnetic?
            this.disconnectOutput(this.outputSignal.get());
        }
        if (this.inputSignal.isPresent() && !(this.level.getBlockState(this.inputSignal.get()).getBlock() instanceof Magnetic)) {
            //not a magnet
            this.disconnectInput(this.inputSignal.get());
        }
    }

    @Override
    public void notifySignalState(boolean powered) {
        this.recheckConnections();
        if (this.outputSignal.isPresent() && this.getLevel().getBlockEntity(this.outputSignal.get()) instanceof MagnetInput magnet) {
            magnet.receiveSignalState(powered);
        }
    }

    @Override
    public void receiveSignalState(boolean powered) {
        if (this.getBlockState().getBlock() instanceof Magnetic && this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, powered), 3);
            this.outputSignal.ifPresent(pos -> {
                if (this.getLevel().getBlockEntity(pos) instanceof MagnetInput magnet) {
                    magnet.receiveSignalState(powered);
                }
            });
        }
    }
}
