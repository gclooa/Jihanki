package looa.jihanki.item;

import looa.jihanki.block.ModBlocks;
import looa.jihanki.block.VendingMachine;
import looa.jihanki.block.VendingMachinePart;
import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class VendingMachineWhite extends BlockItem {

    public VendingMachineWhite(Settings settings) {
        super(ModBlocks.VENDING_MACHINE_PART_WHITE, settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();

        if (world.isClient) return ActionResult.SUCCESS;

        BlockPos origin = context.getBlockPos().up();
        Direction facing = context.getHorizontalPlayerFacing();
        Direction right = facing.rotateYClockwise();

        // Check space
        ItemPlacementContext placementContext =
                new ItemPlacementContext(context);

        for (VendingMachinePart part : VendingMachinePart.values()) {
            BlockPos pos = origin
                    .offset(right, part.x)
                    .up(part.y);

            if (!world.getBlockState(pos).canReplace(placementContext)) {
                return ActionResult.FAIL;
            }
        }

        // Place all parts
        for (VendingMachinePart part : VendingMachinePart.values()) {
            BlockPos pos = origin
                    .offset(right, part.x)
                    .up(part.y);

            BlockState state = ModBlocks.VENDING_MACHINE_PART_WHITE.getDefaultState()
                    .with(VendingMachine.FACING, facing.getOpposite())
                    .with(VendingMachine.PART, part);

            world.setBlockState(pos, state);
        }

        // Play placement sound
        world.playSound(
                null,
                origin,
                ModBlocks.VENDING_MACHINE_PART_WHITE.getDefaultState()
                        .getSoundGroup()
                        .getPlaceSound(),
                SoundCategory.BLOCKS,
                1.0F,
                1.0F
        );

        return ActionResult.SUCCESS;
    }
}