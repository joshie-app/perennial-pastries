package joshie.perennialpastries.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.Block.box;


public class ShortCakeBlock extends CakeBlock {
    public static final IntegerProperty BITES = CakeBlock.BITES;

    private static final VoxelShape[] OUTLINE = new VoxelShape[] {
            box( 1, 0, 1, 15, 6, 15), // 0
            box( 3, 0, 1, 15, 6, 15), // 1
            box( 5, 0, 1, 15, 6, 15), // 2
            box( 7, 0, 1, 15, 6, 15), // 3
            box( 9, 0, 1, 15, 6, 15), // 4
            box(11, 0, 1, 15, 6, 15), // 5
            box(13, 0, 1, 15, 6, 15)  // 6
    };

    private static final VoxelShape[] COLLISION = OUTLINE;

    public ShortCakeBlock(BlockBehaviour.Properties props) { super(props); }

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