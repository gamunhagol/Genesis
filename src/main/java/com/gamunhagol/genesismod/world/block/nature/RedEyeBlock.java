package com.gamunhagol.genesismod.world.block.nature;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RedEyeBlock extends Block {
    public static final VoxelShape SHAPE_SMALL = Block.box(7, 0, 7, 9, 2, 9);
    public static final VoxelShape SHAPE_MEDIUM = Block.box(6, 0, 6, 10, 4, 10);
    public static final VoxelShape SHAPE_LARGE = Block.box(4, 0, 4, 12, 8, 12);

    private final VoxelShape shape;

    public RedEyeBlock(Properties properties, VoxelShape shape) {
        super(properties);
        this.shape = shape;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shape;
    }
}
