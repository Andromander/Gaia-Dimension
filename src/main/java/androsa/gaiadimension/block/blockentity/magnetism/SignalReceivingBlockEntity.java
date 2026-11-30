package androsa.gaiadimension.block.blockentity.magnetism;

import androsa.gaiadimension.block.magnetic.Magnetic;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class SignalReceivingBlockEntity extends MagneticBlockEntity implements MagnetInput {

    private Optional<BlockPos> inputSignal = Optional.empty();

    public SignalReceivingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static SignalReceivingBlockEntity lamp(BlockPos pos, BlockState state) {
        return new SignalReceivingBlockEntity(ModBlockEntities.MAGNETIC_LAMP.get(), pos, state);
    }

    @Override
    public int getRange() {
        return 6;
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        this.inputSignal.ifPresent(pos -> output.store("Input", BlockPos.CODEC, pos));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.inputSignal = input.read("Input", BlockPos.CODEC);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        this.inputSignal.ifPresent(p -> {
            if (this.getLevel().getBlockEntity(p) instanceof MagnetOutput output) {
                output.disconnectOutput(pos);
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

        //We can safely assume that any magnetic receiver will have a powered state. If not, we still have a check here.
        if (this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, false), 3);
        }
        this.sendUpdate();
    }

    @Override
    public void receiveSignalState(boolean powered) {
        if (this.getBlockState().getBlock() instanceof Magnetic && this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, powered), 3);
        }
    }

    @Override
    public void clearConnections() {
        this.preRemoveSideEffects(this.getBlockPos(), this.getBlockState());
        this.inputSignal = Optional.empty();
        if (this.getBlockState().hasProperty(Magnetic.POWERED)) {
            this.getLevel().setBlock(this.getBlockPos(), this.getBlockState().setValue(Magnetic.POWERED, false), 3);
        }
        this.sendUpdate();
    }

    @Override
    public void recheckConnections() {
        if (this.inputSignal.isPresent() && !(this.level.getBlockState(this.inputSignal.get()).getBlock() instanceof Magnetic)) {
            //not a magnet
            this.inputSignal = Optional.empty();
        }
    }
}
