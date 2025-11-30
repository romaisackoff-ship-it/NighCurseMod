package ru.riokartus.nighcurse.effect.custom;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ru.riokartus.nighcurse.effect.ModEffects;
import ru.riokartus.nighcurse.event.SpawnDern;
import ru.riokartus.nighcurse.event.SpawnFireBool;
import ru.riokartus.nighcurse.event.WorldFire;


import java.util.Random;

public class SunLight extends StatusEffect {
    public SunLight(StatusEffectCategory category, int color) {
        super(category, color);
    }

    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {

        //Сам эффект на солнышке

        BlockPos pos = entity.getBlockPos();
        PlayerEntity player = (PlayerEntity) entity;


        if (world.isDay() && world.isSkyVisible(pos)) {;
            if (!player.hasStatusEffect(ModEffects.DARK)) {
                onHelmet(player, world);
                WorldFire.onWordFire(world, entity);
            }
        }
        return super.applyUpdateEffect(world, entity, amplifier);
    }


    public boolean onHelmet(PlayerEntity player, World world) {
        int level = new Random().nextInt(3);;
        StatusEffectInstance effect = player.getStatusEffect(ModEffects.SUN);
        if (effect != null) {
            level = effect.getAmplifier();
        }
        ItemStack helmetStack = player.getInventory().armor.get(3);

        if (helmetStack.isEmpty()) {
            if (level == 0) {
                player.setOnFireFor(5);
            } else if (level == 1) {
                player.setOnFireFor(8);
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 5,1));
                SpawnFireBool.spawnFireballs(world,1);
                SpawnDern.inDear(world,player);
            } else {
                player.setOnFireFor(10);
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 10,2));
                SpawnDern.inDear(world,player);
            }
            return false;
        }
        //Шлем ломается на солнышке
        int maxDamage = helmetStack.getMaxDamage();
        int currentDamage = helmetStack.getDamage();

        Random random = new Random();

        if (random.nextFloat() < 0.05F) {
            if (currentDamage < maxDamage - 1) {
                helmetStack.setDamage(currentDamage + 1);
                player.getInventory().armor.set(3, helmetStack);
            } else {
                player.getInventory().armor.set(3, ItemStack.EMPTY);
            }
            return true;
        }

        return false;
    }
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            Random random = new Random();

            float chance = random.nextFloat();
            if (chance < 0.33f) {
                player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 0, false, false));
            } else if (chance < 0.66f) {
                player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 1, false, false));
            } else {
                player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 2, false, false));
            }

        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            Random random = new Random();

            float chance = random.nextFloat();

            if (chance < 0.33f) {
                newPlayer.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 0, false, false));
            } else if (chance < 0.66f) {
                newPlayer.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 1, false, false));
            } else {
                newPlayer.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 2, false, false));
            }
        });

        UseItemCallback.EVENT.register((player, world, hand) -> {
            if (player.getStackInHand(hand).getItem() == Items.MILK_BUCKET) {
                Random random = new Random();

                float chance = random.nextFloat();

                if (chance < 0.33f) {
                    player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 0, false, false));
                } else if (chance < 0.66f) {
                    player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 1, false, false));
                } else {
                    player.addStatusEffect(new StatusEffectInstance(ModEffects.SUN, 99999999, 2, false, false));
                }

                return ActionResult.PASS;
            }
            return ActionResult.SUCCESS;
        });
    }
}