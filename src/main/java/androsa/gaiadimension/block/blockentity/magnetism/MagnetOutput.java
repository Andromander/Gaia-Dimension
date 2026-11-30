package androsa.gaiadimension.block.blockentity.magnetism;

import net.minecraft.core.BlockPos;

/*
 * Interface for magnetic blocks that send outputs
 */
public interface MagnetOutput {

    /*
     * How the block should react when attempting to connect an output. Adds a block to send power to.
     */
    boolean connectOutput(BlockPos pos);

    /*
     * How the block should react when told to remove an output. Removes a block to send power to.
     */
    void disconnectOutput(BlockPos pos);

    /*
     * Tells other blocks that are connected this block's ability to send a signal. Should call receiveSignalState of other blocks.
     * Ideally, it should be called when the block is changed. If responding to a chain, it should be in receiveSignalState.
     * I designed it like this...somehow.
     */
    void notifySignalState(boolean powered);
}
