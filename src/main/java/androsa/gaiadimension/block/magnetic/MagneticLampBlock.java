package androsa.gaiadimension.block.magnetic;

import androsa.gaiadimension.block.blockentity.magnetism.SignalReceivingBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jspecify.annotations.Nullable;

public class MagneticLampBlock extends Block implements EntityBlock, Magnetic {

    public MagneticLampBlock(Properties props, int light) {
        super(props.lightLevel(state -> state.getValue(Magnetic.POWERED) ? light : 0));

        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(Magnetic.POWERED, false));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return SignalReceivingBlockEntity.lamp(pos, state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }
}
