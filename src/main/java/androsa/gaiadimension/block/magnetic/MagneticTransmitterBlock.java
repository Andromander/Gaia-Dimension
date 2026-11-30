package androsa.gaiadimension.block.magnetic;

import androsa.gaiadimension.block.blockentity.magnetism.TransmitterBlockEntity;
import androsa.gaiadimension.registry.helpers.PropertiesHandler;
import androsa.gaiadimension.registry.registration.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;


public class MagneticTransmitterBlock extends Block implements EntityBlock, Magnetic {

    private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateAll(Block.boxZ(2.0F, 8.0F, 16.0));
    private static final Map<Direction, VoxelShape> SHAPES_HEAD_X = Shapes.rotateAll(Block.box(7.0D, 5.0D, 3.0D, 9.0D, 11.0D, 8.0D));
    private static final Map<Direction, VoxelShape> SHAPES_HEAD_Z = Shapes.rotateAll(Block.box(5.0D, 7.0D, 3.0D, 11.0D, 9.0D, 8.0D));
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
    public static final EnumProperty<Direction.Axis> HORIZONTAL_AXIS = BlockStateProperties.HORIZONTAL_AXIS;

    public MagneticTransmitterBlock(Properties props) {
        super(props);

        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(Magnetic.POWERED, false)
                .setValue(FACING, Direction.NORTH)
                .setValue(HORIZONTAL_AXIS, Direction.Axis.X));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = this.defaultBlockState();
        Direction facing = context.getClickedFace();

        //Regardless of which axis we will be, the facing will always be the same
        state = state.setValue(FACING, facing);

        //The axis, however...
        if (facing.getAxis().isVertical()) {
            //easy determination
            return state.setValue(HORIZONTAL_AXIS, context.getHorizontalDirection().getClockWise().getAxis());
        } else {
            //a little tricky
            Direction[] directions = context.getNearestLookingDirections();
            return state.setValue(HORIZONTAL_AXIS, directions[1].getAxis().isVertical() ? Direction.Axis.Z : Direction.Axis.X);
        }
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
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        return directionToNeighbour.getOpposite() == state.getValue(FACING) && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos relativePos = pos.relative(state.getValue(FACING).getOpposite());
        BlockState relativeState = level.getBlockState(relativePos);
        return relativeState.isFaceSturdy(level, relativePos, state.getValue(FACING));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TransmitterBlockEntity(pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> entity) {
        if (level.isClientSide()) {
            return ModBlockEntities.MAGNETIC_TRANSMITTER.get() == entity ? PropertiesHandler.getTicker(TransmitterBlockEntity::tick) : null;
        }
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, FACING, HORIZONTAL_AXIS);
    }
}
