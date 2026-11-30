package androsa.gaiadimension.block.blockentity.magnetism;

import net.minecraft.core.BlockPos;

/*
 * Interface for magnetic blocks that accept inputs
 */
public interface MagnetInput {

    /*
     * How the block should react when told to connect an input. Adds a block that will provide power.
     */
    boolean connectInput(BlockPos pos);

    /*
     * How the block should react when told to remove an input. Removes a block that is providing it power.
     */
    void disconnectInput(BlockPos pos);

    /*
     * What the block should do when it is told about the input's signal state.
     */
    void receiveSignalState(boolean powered);
}
