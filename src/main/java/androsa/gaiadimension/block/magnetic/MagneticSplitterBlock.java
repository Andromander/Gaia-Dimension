package androsa.gaiadimension.block.magnetic;

import androsa.gaiadimension.block.blockentity.magnetism.SplitterBlockEntity;
import androsa.gaiadimension.registry.helpers.PropertiesHandler;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class MagneticSplitterBlock extends MagneticTransmitterBlock {

    private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateAll(Block.boxZ(2.0F, 12.0F, 16.0));
    private static final Map<Direction, VoxelShape> SHAPES_HEAD_X = Shapes.rotateAll(Block.box(7.0D, 4.0D, 6.0D, 9.0D, 12.0D, 12.0D));
    private static final Map<Direction, VoxelShape> SHAPES_HEAD_Z = Shapes.rotateAll(Block.box(4.0D, 7.0D, 6.0D, 12.0D, 9.0D, 12.0D));

    public MagneticSplitterBlock(Properties props) {
        super(props);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape head;
        Direction facing = state.getValue(FACING);
        Direction.Axis axis = state.getValue(HORIZONTAL_AXIS);

        if (facing.getAxis().isVertical()) {
            head = axis == Direction.Axis.X ? SHAPES_HEAD_Z.get(facing) : SHAPES_HEAD_X.get(facing);
        } else {
            head = axis == Direction.Axis.X ? SHAPES_HEAD_X.get(facing) : SHAPES_HEAD_Z.get(facing);
        }

        return Shapes.or(SHAPES.get(state.getValue(FACING)), head);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SplitterBlockEntity(pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> entity) {
        if (level.isClientSide()) {
            return ModBlockEntities.MAGNETIC_SPLITTER.get() == entity ? PropertiesHandler.getTicker(SplitterBlockEntity::tick) : null;
        }
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, FACING, HORIZONTAL_AXIS);
    }
}
