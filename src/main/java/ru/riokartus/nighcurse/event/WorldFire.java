package ru.riokartus.nighcurse.event;

import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import ru.riokartus.nighcurse.effect.ModEffects;

import java.util.Random;


public class WorldFire {

    public static void onWordFire(ServerWorld serverWorld, LivingEntity entity) {
        PlayerEntity player = (PlayerEntity) entity;

        if (player.hasStatusEffect(ModEffects.SUN)) {

            Random random = new Random();
            BlockPos playerPos = player.getBlockPos();


            int offsetX = random.nextInt(202) - 100;
            int offsetY = random.nextInt(3) - 1;
            int offsetZ = random.nextInt(101) - 50;

            BlockPos spawnPos = playerPos.add(offsetX, offsetY, offsetZ);

            if (serverWorld.isAir(spawnPos)) {
                serverWorld.setBlockState(spawnPos, Blocks.FIRE.getDefaultState());
            }

        }

    }
}

