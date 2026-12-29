package com.gamunhagol.genesismod.datagen.tags;

import com.gamunhagol.genesismod.main.GenesisMod;
import com.gamunhagol.genesismod.util.GenesisTags;
import com.gamunhagol.genesismod.world.item.GenesisItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {

    public static final TagKey<Item> SPIRIT_STONES = TagKey.create(
            Registries.ITEM, new ResourceLocation(GenesisMod.MODID, "spirit_stone")
    );
    public static final TagKey<Item> MAGIC_DEFENSE_ARMOR = TagKey.create(
            Registries.ITEM, new ResourceLocation(GenesisMod.MODID, "magic_defense_armor")
    );


    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, GenesisMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        tag(SPIRIT_STONES).add(
                GenesisItems.RED_CRYSTAL_SHARD.get(),
                GenesisItems.CITRINE_SHARD.get(),
                GenesisItems.BLUE_CRYSTAL_SHARD.get(),
                GenesisItems.WIND_STONE.get(),
                GenesisItems.LIGHTNING_CRYSTAL_SHARD.get(),
                GenesisItems.GREEN_AMBER.get(),
                GenesisItems.ICE_FLOWER_SHARD.get()
        );



        tag(net.minecraft.tags.ItemTags.TRIMMABLE_ARMOR).add(
                GenesisItems.PADDED_CHAIN_HELMET.get(),
                GenesisItems.PADDED_CHAIN_CHESTPLATE.get(),
                GenesisItems.PADDED_CHAIN_LEGGINGS.get(),
                GenesisItems.PADDED_CHAIN_BOOTS.get(),
                GenesisItems.SCORPION_HELMET.get(),
                GenesisItems.SCORPION_CHESTPLATE.get(),
                GenesisItems.SCORPION_LEGGINGS.get(),
                GenesisItems.SCORPION_BOOTS.get(),
                GenesisItems.ELVENIREN_HELMET.get(),
                GenesisItems.ELVENIREN_CHESTPLATE.get(),
                GenesisItems.ELVENIREN_LEGGINGS.get(),
                GenesisItems.ELVENIREN_BOOTS.get(),
                GenesisItems.AMETHYST_HELMET.get(),
                GenesisItems.AMETHYST_CHESTPLATE.get(),
                GenesisItems.AMETHYST_LEGGINGS.get(),
                GenesisItems.AMETHYST_BOOTS.get()
        );

        tag(GenesisTags.Items.MAGIC_SPELLS).add(
                GenesisItems.AMETHYST_WAND.get(),
                GenesisItems.CITRINE_WAND.get(),
                GenesisItems.RED_CRYSTAL_WAND.get(),
                GenesisItems.BLUE_CRYSTAL_WAND.get(),
                GenesisItems.WIND_STONE_WAND.get(),
                GenesisItems.LIGHTNING_CRYSTAL_WAND.get(),
                GenesisItems.GREEN_AMBER_WAND.get(),
                GenesisItems.ICE_CRYSTAL_WAND.get(),
                GenesisItems.GLASS_WAND.get(),
                GenesisItems.WHITE_BRANCH_WAND.get(),
                GenesisItems.PEWRIESE_WAND.get(),
                GenesisItems.STAR_BYPRODUCT_WAND.get(),
                GenesisItems.EARTH_CRYSTAL_WAND.get()
        );

        tag(GenesisTags.Items.MIRACLE_SPELLS).add(
                GenesisItems.GREEN_STAR_SEAL.get(),
                GenesisItems.CITRINE_SEAL.get(),
                GenesisItems.RED_CRYSTAL_SEAL.get(),
                GenesisItems.BLUE_CRYSTAL_SEAL.get(),
                GenesisItems.WIND_STONE_SEAL.get(),
                GenesisItems.LIGHTNING_CRYSTAL_SEAL.get(),
                GenesisItems.GREEN_AMBER_SEAL.get(),
                GenesisItems.ICE_CRYSTAL_SEAL.get(),
                GenesisItems.EARTH_SYMBOL_SEAL.get(),
                GenesisItems.FIRE_SYMBOL_SEAL.get(),
                GenesisItems.WATER_SYMBOL_SEAL.get(),
                GenesisItems.WIND_SYMBOL_SEAL.get(),
                GenesisItems.LIGHTNING_SYMBOL_SEAL.get(),
                GenesisItems.FOREST_SYMBOL_SEAL.get(),
                GenesisItems.COLD_SYMBOL_SEAL.get(),
                GenesisItems.EARTHEN_SEAL.get(),
                GenesisItems.EARTH_GLYPH_SEAL.get(),
                GenesisItems.WHITE_SEAL.get(),
                GenesisItems.PURE_SEAL.get()
        );




    }

    @Override
    public String getName() {
        return "GenesisMod Item Tags";
    }
}
