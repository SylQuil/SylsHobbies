package net.syl.sylshobbies.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.syl.sylshobbies.SylsHobbies;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;

public class ModTags {

           private static TagKey<Block> tag(String name) {
            return BlockTags.create(new ResourceLocation(SylsHobbies.MOD_ID, name));

        }
    }




