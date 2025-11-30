package ru.riokartus.nighcurse.util;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import ru.riokartus.nighcurse.NighCurse;

public class ModTags {

    public static class Items {

        public static final TagKey<Item> DARKEAT = createTag("darkeat");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(NighCurse.MOD_ID, name));
        }
    }


        }


