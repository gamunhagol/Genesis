package com.gamunhagol.genesismod.datagen.tags;

import com.gamunhagol.genesismod.main.GenesisMod;
import com.gamunhagol.genesismod.world.block.GenesisBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, GenesisMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(GenesisBlocks.PEWRIESE_ORE.get()
                ,GenesisBlocks.PEWRIESE_CRYSTAL_BLOCK.get()
                ,GenesisBlocks.PYULITELA_ORE.get()
                ,GenesisBlocks.PYULITELA_BLOCK.get()
                ,GenesisBlocks.FUSION_STONE_BLOCK.get()
                ,GenesisBlocks.ABYSSAL_BUBBLE.get()
                        ,GenesisBlocks.ELVENIA_BLOCK.get()
                        ,GenesisBlocks.AMETHYST_APPLE_BLOCK.get()
                        ,GenesisBlocks.GIANT_STONE.get()
                        ,GenesisBlocks.ACTIVATED_GIANT_STONE.get()
                ,GenesisBlocks.RED_CRYSTAL_BLOCK.get()
                        ,GenesisBlocks.CITRINE_BLOCK.get()
                        ,GenesisBlocks.BLUE_CRYSTAL_BLOCK.get()
                        ,GenesisBlocks.GREEN_AMBER_BLOCK.get()
                        ,GenesisBlocks.ICE_FLOWER_BLOCK.get()
                        ,GenesisBlocks.LIGHTNING_CRYSTAL_BLOCK.get()
                        ,GenesisBlocks.WIND_STONE_BLOCK.get()
                        ,GenesisBlocks.RED_CRYSTAL_CLUSTER.get()
                        ,GenesisBlocks.CITRINE_CLUSTER.get()
                        ,GenesisBlocks.BLUE_CRYSTAL_CLUSTER.get()
                        ,GenesisBlocks.GREEN_AMBER_CLUSTER.get()
                        ,GenesisBlocks.ICE_FLOWER_CLUSTER.get()
                        ,GenesisBlocks.LIGHTNING_CRYSTAL_CLUSTER.get()
                        ,GenesisBlocks.WIND_STONE_CLUSTER.get()
                        ,GenesisBlocks.WEATHERED_ANCIENT_DRAGON_ROCK.get()
                        ,GenesisBlocks.ANCIENT_DRAGON_ROCK.get()
                        ,GenesisBlocks.AMETHYST_SAPLING.get()
                        ,GenesisBlocks.AEK_STATUE.get()
                        ,GenesisBlocks.GOD_STATUE_A.get()
                        ,GenesisBlocks.GOD_STATUE_B.get()
                        ,GenesisBlocks.GOD_STATUE_C.get()
                        ,GenesisBlocks.GOD_STATUE_D.get()
                        ,GenesisBlocks.GOD_STATUE_E.get()
                        ,GenesisBlocks.GOD_STATUE_F.get()
                        ,GenesisBlocks.GOD_STATUE_G.get()
                        ,GenesisBlocks.GOD_STATUE_H.get()

                        ,GenesisBlocks.GOD_STATUE_Q.get()
                        ,GenesisBlocks.GOD_STATUE_R.get()
                        ,GenesisBlocks.GOD_STATUE_S.get()
                        ,GenesisBlocks.GOD_STATUE_T.get()
                        ,GenesisBlocks.GOD_STATUE_U.get()
                        ,GenesisBlocks.GOD_STATUE_V.get()
                        ,GenesisBlocks.GOD_STATUE_W.get()
                        ,GenesisBlocks.GOD_STATUE_X.get()
                        ,GenesisBlocks.GOD_STATUE_Y.get()
                        ,GenesisBlocks.GOD_STATUE_Z.get()
                    ,GenesisBlocks.COPPER_COIN_PILE.get()
                    ,GenesisBlocks.SILVER_COIN_PILE.get()
                    ,GenesisBlocks.GOLD_COIN_PILE.get()
                    ,GenesisBlocks.LIGHT_STONE.get()
                    ,GenesisBlocks.PLATINUM_COIN_PILE.get()
                        ,GenesisBlocks.RED_EYE_SMALL.get()
                        ,GenesisBlocks.RED_EYE_MEDIUM.get()
                        ,GenesisBlocks.RED_EYE_LARGE.get()
                    ,GenesisBlocks.RED_PEARL_OF_THE_DESERT.get()
                    ,GenesisBlocks.EYE_OF_THE_EARTH.get()
                    ,GenesisBlocks.AMETHYST_STATUE.get()
                    ,GenesisBlocks.AMETHYST_HEART.get()
                    ,GenesisBlocks.HARDENED_RED_GLASS.get()
                    ,GenesisBlocks.HARDENED_GLASS.get());


        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(GenesisBlocks.PEWRIESE_ORE.get()
                ,GenesisBlocks.PEWRIESE_CRYSTAL_BLOCK.get()
                ,GenesisBlocks.PYULITELA_ORE.get()
                ,GenesisBlocks.PYULITELA_BLOCK.get()
                        ,GenesisBlocks.AEK_STATUE.get()
                        ,GenesisBlocks.WEATHERED_ANCIENT_DRAGON_ROCK.get()
                        ,GenesisBlocks.ANCIENT_DRAGON_ROCK.get()
                        ,GenesisBlocks.ACTIVATED_GIANT_STONE.get()
                        ,GenesisBlocks.FUSION_STONE_BLOCK.get()
                        ,GenesisBlocks.ABYSSAL_BUBBLE.get()
                        ,GenesisBlocks.EYE_OF_THE_EARTH.get());

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(GenesisBlocks.ELVENIA_BLOCK.get()
                ,GenesisBlocks.RED_PEARL_OF_THE_DESERT.get()
                ,GenesisBlocks.AMETHYST_STATUE.get()
                ,GenesisBlocks.AMETHYST_HEART.get()
                ,GenesisBlocks.LIGHT_STONE.get()
                ,GenesisBlocks.HARDENED_GLASS.get()
                ,GenesisBlocks.HARDENED_RED_GLASS.get());

        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(GenesisBlocks.GIANT_STONE.get()
                        ,GenesisBlocks.RED_EYE_SMALL.get()
                        ,GenesisBlocks.RED_EYE_MEDIUM.get()
                        ,GenesisBlocks.RED_EYE_LARGE.get()
                ,GenesisBlocks.GOD_STATUE_A.get()
                ,GenesisBlocks.GOD_STATUE_B.get()
                ,GenesisBlocks.GOD_STATUE_C.get()
                ,GenesisBlocks.GOD_STATUE_D.get()
                ,GenesisBlocks.GOD_STATUE_E.get()
                ,GenesisBlocks.GOD_STATUE_F.get()
                ,GenesisBlocks.GOD_STATUE_G.get()
                ,GenesisBlocks.GOD_STATUE_H.get()

                ,GenesisBlocks.GOD_STATUE_Q.get()
                ,GenesisBlocks.GOD_STATUE_R.get()
                ,GenesisBlocks.GOD_STATUE_S.get()
                ,GenesisBlocks.GOD_STATUE_T.get()
                ,GenesisBlocks.GOD_STATUE_U.get()
                ,GenesisBlocks.GOD_STATUE_V.get()
                ,GenesisBlocks.GOD_STATUE_W.get()
                ,GenesisBlocks.GOD_STATUE_X.get()
                ,GenesisBlocks.GOD_STATUE_Y.get()
                ,GenesisBlocks.GOD_STATUE_Z.get());

        this.tag(BlockTags.WALLS)
                .add(GenesisBlocks.FADED_BRICK_WALL.get());

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL);

        this.tag(BlockTags.MINEABLE_WITH_AXE);



    }
}
