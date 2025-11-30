package ru.riokartus.nighcurse.event;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

import java.util.Random;

public class SpawnFireBool {
    //Спавнит фаер болы
    public static void spawnFireballs(World world, int count) {
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int x = random.nextInt(200) - 50;
            int z = random.nextInt(200) - 50;
            int y = random.nextInt(200) -10;

            BlockPos pos = new BlockPos(x, y + 50, z);
            Vec3d spawnPos = new Vec3d(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);

            FireballEntity fireball = new FireballEntity(EntityType.FIREBALL, world);
            fireball.refreshPositionAndAngles(spawnPos.x, spawnPos.y, spawnPos.z, 0, 0);
            fireball.setVelocity(
                    random.nextInt(2) - 1,
                    -1,
                    random.nextInt(2)-1);

            world.spawnEntity(fireball);

        }
    }
}


