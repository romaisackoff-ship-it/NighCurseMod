package ru.riokartus.nighcurse.event;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

import java.util.Random;

public class SpawnDern {

    public static void inDear(World world, PlayerEntity player) {
        Random random = new Random();
        BlockPos pos = player.getBlockPos();
        int radius = 200;

        int offsetX = random.nextInt(radius * 2 + 1) - radius;
        int offsetZ = random.nextInt(radius * 2 + 1) - radius;
        int height = world.getHeight();

        BlockPos targetPos = new BlockPos(pos.getX() + offsetX, height - 1, pos.getZ() + offsetZ);
        BlockPos surfacePos = world.getTopPosition(Heightmap.Type.WORLD_SURFACE, targetPos);

        BlockState blockState = world.getBlockState(surfacePos.down());


        if (blockState.getBlock() == Blocks.DIRT || blockState.getBlock() == Blocks.GRASS_BLOCK) {
            world.setBlockState(surfacePos.down(), Blocks.DIRT.getDefaultState());

    }
    }
}

