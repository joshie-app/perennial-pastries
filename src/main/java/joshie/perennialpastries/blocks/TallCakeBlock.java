package joshie.perennialpastries.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.Block.box;


public class TallCakeBlock extends CakeBlock {
    public static final IntegerProperty BITES = CakeBlock.BITES;

    private static final VoxelShape[] OUTLINE = new VoxelShape[] {
            box( 2, 0, 2, 14, 10, 14), // 0
            box( 3, 0, 2, 14, 10, 14), // 1
            box( 4, 0, 2, 14, 10, 14), // 2
            box( 6, 0, 2, 14, 10, 14), // 3
            box(8, 0, 2, 14, 10, 14), // 4
            box(10, 0, 2, 14, 10, 14), // 5
            box(12, 0, 2, 14, 10, 14)  // 6
    };

    private static final VoxelShape[] COLLISION = OUTLINE;

    public TallCakeBlock(BlockBehaviour.Properties props) { super(props); }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return OUTLINE[state.getValue(BITES)];
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return COLLISION[state.getValue(BITES)];
    }

    @Override
    protected InteractionResult useItemOn(ItemStack arg, BlockState arg2, Level arg3, BlockPos arg4, Player arg5, InteractionHand arg6, BlockHitResult arg7) {
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }
}
