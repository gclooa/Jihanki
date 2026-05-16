package looa.jihanki.block;

import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;

public class VendingMachine extends Block {

    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
    public static final EnumProperty<VendingMachinePart> PART = EnumProperty.of("part", VendingMachinePart.class);

    public VendingMachine(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(PART, VendingMachinePart.BOTTOM_LEFT));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART);
    }

    // All parts collide
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world,
                                        BlockPos pos, ShapeContext context) {
        return VoxelShapes.fullCube();
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world,
                                      BlockPos pos, ShapeContext context) {
        return VoxelShapes.fullCube();
    }

    @Override
    public boolean isTransparent(BlockState state, BlockView world, BlockPos pos) {
        return state.get(PART) != VendingMachinePart.MIDDLE_LEFT;
    }

    @Override
    public int getOpacity(BlockState state, BlockView world, BlockPos pos) {

        // Main block behaves normally
        if (state.get(PART) == VendingMachinePart.MIDDLE_LEFT) {
            return world.getMaxLightLevel();
        }

        // Helper blocks obstruct no light
        return 0;
    }

    // Break entire structure
    private static boolean breakingStructure = false;

    @Override
    public void onBreak(World world, BlockPos pos,
                        BlockState state, PlayerEntity player) {

        if (world.isClient) {
            super.onBreak(world, pos, state, player);
            return;
        }

        if (breakingStructure) {
            super.onBreak(world, pos, state, player);
            return;
        }
        breakingStructure = true;

        BlockPos origin = getOrigin(pos, state);
        Direction facing = state.get(FACING);
        Direction right = facing.rotateYCounterclockwise();

        for (VendingMachinePart part : VendingMachinePart.values()) {
            BlockPos target = origin
                    .offset(right, part.x)
                    .up(part.y);

            if (!target.equals(pos) && world.getBlockState(target).isOf(this)) {
                world.breakBlock(target, false);
            }
        }
        breakingStructure = false;
        super.onBreak(world, pos, state, player);
    }

    private BlockPos getOrigin(BlockPos pos, BlockState state) {
        VendingMachinePart part = state.get(PART);
        Direction facing = state.get(FACING);
        Direction right = facing.rotateYCounterclockwise();

        return pos
                .offset(right, -part.x)
                .down(part.y);
    }
}
