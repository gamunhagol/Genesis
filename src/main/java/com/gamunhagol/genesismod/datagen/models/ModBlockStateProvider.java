package com.gamunhagol.genesismod.datagen.models;

import com.gamunhagol.genesismod.main.GenesisMod;
import com.gamunhagol.genesismod.world.block.*;
import com.gamunhagol.genesismod.world.block.custom.FadedChestBlock;
import com.gamunhagol.genesismod.world.block.custom.FadedGatewayBlock;
import com.gamunhagol.genesismod.world.block.nature.AmethystAppleBlock;
import com.gamunhagol.genesismod.world.block.nature.AmethystApplePuddingBlock;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, GenesisMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {


        blockWithItem(GenesisBlocks.ELVENIA_BLOCK);


        blockWithItem(GenesisBlocks.PEWRIESE_ORE);
        blockWithItem(GenesisBlocks.PEWRIESE_CRYSTAL_BLOCK);

        blockWithItem(GenesisBlocks.PYULITELA_ORE);
        blockWithItem(GenesisBlocks.PYULITELA_BLOCK);
        blockWithItem(GenesisBlocks.FUSION_STONE_BLOCK);

        blockWithItem(GenesisBlocks.GIANT_STONE);
        blockWithItem(GenesisBlocks.ACTIVATED_GIANT_STONE);

        blockWithItem(GenesisBlocks.BLUE_CRYSTAL_BLOCK);
        blockWithItem(GenesisBlocks.CITRINE_BLOCK);
        blockWithItem(GenesisBlocks.RED_CRYSTAL_BLOCK);
        blockWithItem(GenesisBlocks.GREEN_AMBER_BLOCK);
        blockWithItem(GenesisBlocks.ICE_FLOWER_BLOCK);
        blockWithItem(GenesisBlocks.LIGHTNING_CRYSTAL_BLOCK);
        blockWithItem(GenesisBlocks.WIND_STONE_BLOCK);

        snowLayerBlock(GenesisBlocks.COPPER_COIN_PILE);
        snowLayerBlock(GenesisBlocks.SILVER_COIN_PILE);
        snowLayerBlock(GenesisBlocks.GOLD_COIN_PILE);
        snowLayerBlock(GenesisBlocks.PLATINUM_COIN_PILE);

        blockWithItem(GenesisBlocks.WEATHERED_ANCIENT_DRAGON_ROCK);
        blockWithItem(GenesisBlocks.ANCIENT_DRAGON_ROCK);

        blockWithItem(GenesisBlocks.UNDEAD_SHARD);
        blockWithItem(GenesisBlocks.LIGHT_STONE);

        simpleBlock(GenesisBlocks.HARDENED_GLASS.get(),
                models().cubeAll("hardened_glass", modLoc("block/hardened_glass"))
                        .renderType("translucent")
        );
        simpleBlock(GenesisBlocks.HARDENED_RED_GLASS.get(),
                models().cubeAll("hardened_red_glass", modLoc("block/hardened_red_glass"))
                        .renderType("translucent")
        );
        simpleBlock(GenesisBlocks.RED_EYE_SMALL.get(),
                models().getExistingFile(modLoc("block/red_eye_small")));
        simpleBlock(GenesisBlocks.RED_EYE_MEDIUM.get(),
                models().getExistingFile(modLoc("block/red_eye_medium")));
        simpleBlock(GenesisBlocks.RED_EYE_LARGE.get(),
                models().getExistingFile(modLoc("block/red_eye_large")));
        simpleBlock(GenesisBlocks.RED_PEARL_OF_THE_DESERT.get(),
                models().getExistingFile(modLoc("block/red_pearl_of_the_desert")));

        blockWithItem(GenesisBlocks.PRECIPITATE);

        horizontalBlock(GenesisBlocks.EYE_OF_THE_EARTH.get(),
                models().getExistingFile(modLoc("block/eye_of_the_earth")));
        simpleBlock(GenesisBlocks.ABYSSAL_BUBBLE.get(),
                models().getExistingFile(modLoc("block/abyssal_bubble")));

        blockWithItem(GenesisBlocks.FADED_STONE);
        blockWithItem(GenesisBlocks.FADED_BRICK);

        simpleBlock(GenesisBlocks.MIST_VAULT_1.get(),
                models().cubeAll("mist_vault_1", modLoc("block/mist_vault_1"))
                        .renderType("translucent")
        );
        simpleBlock(GenesisBlocks.QUICKSAND_BLOCK.get(), cubeAll(GenesisBlocks.QUICKSAND_BLOCK.get()));

        getVariantBuilder(GenesisBlocks.FADED_GATEWAY.get())
                .forAllStates(state -> {
                    int light = state.getValue(FadedGatewayBlock.LIGHT_LEVEL);
                    String modelName = (light <= 5) ? "faded_gateway" : "enable_faded_gateway";
                    return ConfiguredModel.builder()
                            .modelFile(models().cubeAll(modelName, modLoc("block/" + modelName)))
                            .build();
                });
        simpleBlockItem(GenesisBlocks.FADED_GATEWAY.get(),
                models().cubeAll("faded_gateway", modLoc("block/faded_gateway")));

        getVariantBuilder(GenesisBlocks.FADED_CHEST.get())
                .forAllStates(state -> {
                    boolean isOpen = state.getValue(FadedChestBlock.OPEN);
                    String topTexture = isOpen ? "faded_chest_top_open" : "faded_chest_top";

                    return ConfiguredModel.builder()
                            .modelFile(models().cube("faded_chest_" + (isOpen ? "opened" : "closed"),
                                    modLoc("block/faded_stone"),
                                    modLoc("block/" + topTexture),
                                    modLoc("block/faded_chest_side"),
                                    modLoc("block/faded_chest_side"),
                                    modLoc("block/faded_chest_side"),
                                    modLoc("block/faded_chest_side")
                            ).texture("particle", modLoc("block/faded_chest_side")))
                            .build();
                });

        horizontalBlock(GenesisBlocks.AMETHYST_STATUE.get(),
                models().getExistingFile(modLoc("block/amethyst_statue")));

        simpleBlock(GenesisBlocks.AMETHYST_HEART.get(),
                models().getBuilder("amethyst_heart")
                        .parent(new ModelFile.UncheckedModelFile(mcLoc("builtin/entity")))
                        .texture("particle", modLoc("block/amethyst_heart")));

        simpleBlock(GenesisBlocks.STATUE_OF_SENTINEL_OF_OBLIVION.get(),
                models().cubeAll("statue_of_sentinel_of_oblivion", modLoc("block/statue_of_sentinel_of_oblivion")));
        simpleBlock(GenesisBlocks.STATUE_OF_HERALD_OF_OBLIVION.get(),
                models().cubeAll("statue_of_herald_of_oblivion", modLoc("block/statue_of_herald_of_oblivion")));
        simpleBlock(GenesisBlocks.STATUE_OF_GUIDE_TO_OBLIVION.get(),
                models().cubeAll("statue_of_guide_to_oblivion", modLoc("block/statue_of_guide_to_oblivion")));

        simpleBlock(GenesisBlocks.AEK_STATUE.get(),
                models().cubeAll("ancient_elf_knight_statue", modLoc("block/ancient_elf_knight_statue")));

        statueBlock(GenesisBlocks.GOD_STATUE_A, "god_statue_a", "statue_of_god_a");
        statueBlock(GenesisBlocks.GOD_STATUE_B, "god_statue_b", "statue_of_god_b");
        statueBlock(GenesisBlocks.GOD_STATUE_C, "god_statue_c", "statue_of_god_c");
        statueBlock(GenesisBlocks.GOD_STATUE_D, "god_statue_d", "statue_of_god_d");
        statueBlock(GenesisBlocks.GOD_STATUE_E, "god_statue_e", "statue_of_god_e");
        statueBlock(GenesisBlocks.GOD_STATUE_F, "god_statue_f", "statue_of_god_f");
        statueBlock(GenesisBlocks.GOD_STATUE_G, "god_statue_g", "statue_of_god_g");
        statueBlock(GenesisBlocks.GOD_STATUE_H, "god_statue_h", "statue_of_god_h");

        statueBlock(GenesisBlocks.GOD_STATUE_Q, "god_statue_q", "statue_of_god_q");
        statueBlock(GenesisBlocks.GOD_STATUE_R, "god_statue_r", "statue_of_god_r");
        statueBlock(GenesisBlocks.GOD_STATUE_S, "god_statue_s", "statue_of_god_s");
        statueBlock(GenesisBlocks.GOD_STATUE_T, "god_statue_t", "statue_of_god_t");
        statueBlock(GenesisBlocks.GOD_STATUE_U, "god_statue_u", "statue_of_god_u");
        statueBlock(GenesisBlocks.GOD_STATUE_V, "god_statue_v", "statue_of_god_v");
        statueBlock(GenesisBlocks.GOD_STATUE_W, "god_statue_w", "statue_of_god_w");
        statueBlock(GenesisBlocks.GOD_STATUE_X, "god_statue_x", "statue_of_god_x");
        statueBlock(GenesisBlocks.GOD_STATUE_Y, "god_statue_y", "statue_of_god_y");
        statueBlock(GenesisBlocks.GOD_STATUE_Z, "god_statue_z", "statue_of_god_z");

        getVariantBuilder(GenesisBlocks.AMETHYST_APPLE_BLOCK.get())
                .partialState().with(AmethystAppleBlock.HANGING, false)
                .modelForState().modelFile(models().getExistingFile(modLoc("block/amethyst_apple_ground"))).addModel()
                .partialState().with(AmethystAppleBlock.HANGING, true)
                .modelForState().modelFile(models().getExistingFile(modLoc("block/amethyst_apple_hanging"))).addModel();

        getVariantBuilder(GenesisBlocks.AMETHYST_APPLE_PUDDING_BLOCK.get())
                .forAllStates(state -> {
                    int portions = state.getValue(AmethystApplePuddingBlock.PORTIONS);
                    String modelName;

                    switch (portions) {
                        case 0 -> modelName = "pudding_full";
                        case 1 -> modelName = "pudding_stage1";
                        case 2 -> modelName = "pudding_stage2";
                        case 3 -> modelName = "pudding_stage3";
                        case 4 -> modelName = "pudding_empty";
                        default -> modelName = "pudding_full";
                    }

                    return ConfiguredModel.builder()
                            .modelFile(models().getExistingFile(modLoc("block/" + modelName)))
                            .rotationY((int) state.getValue(AmethystApplePuddingBlock.FACING).toYRot())
                            .build();
                });




        simpleBlock(GenesisBlocks.CHISELED_FADED_BRICK.get(),
                models().cubeColumn(
                        "chiseled_faded_brick",
                        blockTexture(GenesisBlocks.CHISELED_FADED_BRICK.get()),
                        new ResourceLocation(GenesisMod.MODID, "block/chiseled_faded_brick_top")
                )
        );

        stairsBlock(((StairBlock) GenesisBlocks.FADED_STONE_STAIRS.get()), blockTexture(GenesisBlocks.FADED_STONE.get()));
        stairsBlock(((StairBlock) GenesisBlocks.FADED_BRICK_STAIRS.get()), blockTexture(GenesisBlocks.FADED_BRICK.get()));

        slabBlock(((SlabBlock) GenesisBlocks.FADED_STONE_SLAB.get()), blockTexture(GenesisBlocks.FADED_STONE.get()), blockTexture(GenesisBlocks.FADED_STONE.get()));
        slabBlock(((SlabBlock) GenesisBlocks.FADED_BRICK_SLAB.get()), blockTexture(GenesisBlocks.FADED_BRICK.get()), blockTexture(GenesisBlocks.FADED_BRICK.get()));

        wallBlock(((WallBlock) GenesisBlocks.FADED_BRICK_WALL.get()), blockTexture(GenesisBlocks.FADED_BRICK.get()));

        axisBlock(((RotatedPillarBlock) GenesisBlocks.FADED_PILLAR.get()), blockTexture(GenesisBlocks.FADED_PILLAR.get()),
                new ResourceLocation(GenesisMod.MODID, "block/faded_pillar_top"));


        clusterBlock(GenesisBlocks.BLUE_CRYSTAL_CLUSTER);
        clusterBlock(GenesisBlocks.CITRINE_CLUSTER);
        clusterBlock(GenesisBlocks.RED_CRYSTAL_CLUSTER);
        clusterBlock(GenesisBlocks.GREEN_AMBER_CLUSTER);
        clusterBlock(GenesisBlocks.ICE_FLOWER_CLUSTER);
        clusterBlock(GenesisBlocks.LIGHTNING_CRYSTAL_CLUSTER);
        clusterBlock(GenesisBlocks.WIND_STONE_CLUSTER);

        saplingBlock(GenesisBlocks.AMETHYST_SAPLING);

        customCandleBlock(GenesisBlocks.OBLIVION_CANDLE);






    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void saplingBlock(RegistryObject<Block> block) {
        String name = ForgeRegistries.BLOCKS.getKey(block.get()).getPath();

        var model = models().cross(name, modLoc("block/" + name))
                .renderType("cutout");

        simpleBlock(block.get(), model);
    }

    private void clusterBlock(RegistryObject<Block> block) {
        String name = ForgeRegistries.BLOCKS.getKey(block.get()).getPath();

        var model = models().cross(name, modLoc("block/" + name))
                .renderType("cutout");

        getVariantBuilder(block.get()).forAllStates(state -> {
            Direction dir = state.getValue(BlockStateProperties.FACING);

            int xRot = switch (dir) {
                case DOWN -> 180;
                case UP -> 0;
                default -> 90;
            };

            int yRot = switch (dir) {
                case NORTH -> 0;
                case SOUTH -> 180;
                case WEST -> 270;
                case EAST -> 90;
                default -> 0;
            };

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationX(xRot)
                    .rotationY(yRot)
                    .build();
        });
    }

    private void clusterBlockSet(
            RegistryObject<Block> small,
            RegistryObject<Block> medium,
            RegistryObject<Block> large,
            RegistryObject<Block> cluster
    )
    {
        clusterBlock(small);
        clusterBlock(medium);
        clusterBlock(large);
        clusterBlock(cluster);
    }

    private void snowLayerBlock(RegistryObject<Block> block) {
        String blockName = ForgeRegistries.BLOCKS.getKey(block.get()).getPath();

        String particleItemName = blockName.replace("_pile", "");

        getVariantBuilder(block.get()).forAllStates(state -> {
            int layers = state.getValue(BlockStateProperties.LAYERS);

            if (layers == 8) {
                return ConfiguredModel.builder()
                        .modelFile(models().withExistingParent(blockName + "_all", mcLoc("block/cube_all"))
                                .texture("all", modLoc("block/" + blockName))
                                .texture("particle", modLoc("item/" + particleItemName))) // 아이템 파티클 적용
                        .build();
            } else {
                return ConfiguredModel.builder()
                        .modelFile(models().withExistingParent(blockName + "_height" + layers, mcLoc("block/snow_height" + (layers * 2)))
                                .texture("texture", modLoc("block/" + blockName))
                                .texture("particle", modLoc("item/" + particleItemName))) // 아이템 파티클 적용
                        .build();
            }
        });
        this.itemModels().withExistingParent(blockName, new ResourceLocation("item/generated"))
                .texture("layer0", modLoc("item/" + blockName));
    }

    private void statueBlock(RegistryObject<Block> block, String modelName, String textureName) {
        simpleBlock(block.get(),
                models().withExistingParent(modelName, mcLoc("block/cube_all"))
                        .texture("all", modLoc("block/" + textureName))
                        .texture("particle", mcLoc("block/stone"))
        );
    }

    private void customCandleBlock(RegistryObject<Block> block) {
        String name = ForgeRegistries.BLOCKS.getKey(block.get()).getPath();

        ResourceLocation candleTexture = modLoc("block/oblivion_candle_lit");

        var candle1 = models().withExistingParent(name + "_one", mcLoc("block/template_candle"))
                .texture("all", candleTexture)
                .texture("particle", candleTexture)
                .renderType("cutout");

        var candle2 = models().withExistingParent(name + "_two", mcLoc("block/template_two_candles"))
                .texture("all", candleTexture)
                .texture("particle", candleTexture)
                .renderType("cutout");

        var candle3 = models().withExistingParent(name + "_three", mcLoc("block/template_three_candles"))
                .texture("all", candleTexture)
                .texture("particle", candleTexture)
                .renderType("cutout");

        var candle4 = models().withExistingParent(name + "_four", mcLoc("block/template_four_candles"))
                .texture("all", candleTexture)
                .texture("particle", candleTexture)
                .renderType("cutout");

        getVariantBuilder(block.get()).forAllStates(state -> {
            int candles = state.getValue(CandleBlock.CANDLES);
            return ConfiguredModel.builder()
                    .modelFile(candles == 1 ? candle1 : candles == 2 ? candle2 : candles == 3 ? candle3 : candle4)
                    .build();
        });
    }
}
