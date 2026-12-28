package com.gamunhagol.genesismod.world.block;

import com.gamunhagol.genesismod.main.GenesisMod;


import com.gamunhagol.genesismod.world.block.custom.*;
import com.gamunhagol.genesismod.world.block.custom.statue.GodStatueGenericBlock;
import com.gamunhagol.genesismod.world.block.fluid.BloodFluidBlock;
import com.gamunhagol.genesismod.world.block.nature.*;
import com.gamunhagol.genesismod.world.fluid.GenesisFluids;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;



@Mod.EventBusSubscriber(modid = GenesisMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GenesisBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, GenesisMod.MODID);

    //natural acquisition

    public static final RegistryObject<Block> ELVENIA_BLOCK = register("elvenia_block",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).requiresCorrectToolForDrops().strength(4.5F, 8.0F).sound(SoundType.METAL)));


    public static final RegistryObject<Block> PEWRIESE_ORE = register("pewriese_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(60.0F, 1200.0F).requiresCorrectToolForDrops(), UniformInt.of(3, 7)));
    public static final RegistryObject<Block> PEWRIESE_CRYSTAL_BLOCK = register("pewriese_crystal_block",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(180.0F, 1200.0F).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final RegistryObject<Block> PYULITELA_ORE = register("pyulitela_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(120.0F, 2400.0F).requiresCorrectToolForDrops(), UniformInt.of(4, 9)));
    public static final RegistryObject<Block> PYULITELA_BLOCK = register("pyulitela_block",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(360.0F, 2400.0F).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));


    public static final RegistryObject<Block> FUSION_STONE_BLOCK = register("fusion_stone_block",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(15.0F, 1500.0F)
                    .lightLevel(state -> 5)));
    public static final RegistryObject<Block> ABYSSAL_BUBBLE = register("abyssal_bubble",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SEA_LANTERN)
                    .strength(3.0F, 400.0F).sound(SoundType.SLIME_BLOCK).lightLevel(state -> 7).noOcclusion()));

    public static final RegistryObject<Block> GIANT_STONE = register("giant_stone",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(15.0F, 15000.0F)));
    public static final RegistryObject<Block> ACTIVATED_GIANT_STONE = register("activated_giant_stone",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(60.0F, 15000.0F)
                    .lightLevel(state -> 6)));

    public static final RegistryObject<Block> AMETHYST_APPLE_BLOCK = register("amethyst_apple_block",
            () -> new AmethystAppleBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).noOcclusion().lightLevel(state -> 5)));


    public static final RegistryObject<Block> BLUE_CRYSTAL_BLOCK = register("blue_crystal_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> BLUE_CRYSTAL_CLUSTER = register("blue_crystal_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> CITRINE_BLOCK = register("citrine_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> CITRINE_CLUSTER = register("citrine_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> RED_CRYSTAL_BLOCK = register("red_crystal_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> RED_CRYSTAL_CLUSTER = register("red_crystal_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> GREEN_AMBER_BLOCK = register("green_amber_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> GREEN_AMBER_CLUSTER = register("green_amber_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> ICE_FLOWER_BLOCK = register("ice_flower_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> ICE_FLOWER_CLUSTER = register("ice_flower_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> LIGHTNING_CRYSTAL_BLOCK = register("lightning_crystal_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> LIGHTNING_CRYSTAL_CLUSTER = register("lightning_crystal_cluster",
            () -> new LightingCrystalClusterBlock(7, 3,
                    BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)
                            .sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion().lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)
                            .randomTicks()));

    public static final RegistryObject<Block> WIND_STONE_BLOCK = register("wind_stone_block",
            () -> new AmethystBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)));
    public static final RegistryObject<Block> WIND_STONE_CLUSTER = register("wind_stone_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER).sound(SoundType.AMETHYST_CLUSTER).forceSolidOn().noOcclusion()
                    .lightLevel(state -> 5).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> AMETHYST_STATUE = register("amethyst_statue",
            () -> new AmethystStatueBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).requiresCorrectToolForDrops()
                    .strength(4.0F, 8.0F).noOcclusion().lightLevel(state -> 3)));

    public static final RegistryObject<Block> AMETHYST_HEART = register("amethyst_heart",
            () -> new AmethystHeartBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).requiresCorrectToolForDrops()
                    .strength(4.0F, 800.0F).noOcclusion().lightLevel(state -> 8)));

    public static final RegistryObject<Block> WEATHERED_ANCIENT_DRAGON_ROCK = register("weathered_ancient_dragon_rock",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.STONE).requiresCorrectToolForDrops().strength(60.0F, 1800.0F)));
    public static final RegistryObject<Block> ANCIENT_DRAGON_ROCK = register("ancient_dragon_rock",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.STONE).requiresCorrectToolForDrops().strength(180.0F, 1800.0F)));

    public static final RegistryObject<Block> OBLIVION_CANDLE = register("oblivion_candle",
            () -> new OblivionCandleBlock(BlockBehaviour.Properties.copy(Blocks.CANDLE).noOcclusion()));

    //plant
    public static final RegistryObject<Block> AMETHYST_SAPLING = register("amethyst_sapling",
            () -> new AmethystSaplingBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)
                    .sound(SoundType.AMETHYST_CLUSTER).lightLevel(state -> 5).noOcclusion().pushReaction(PushReaction.DESTROY)));

    //liquid
    public static final RegistryObject<Block> QUICKSAND_BLOCK =
            BLOCKS.register("quicksand_block",
                    () -> new QuicksandBlock(BlockBehaviour.Properties.copy(Blocks.SAND)
                            .noOcclusion()));

    public static final RegistryObject<LiquidBlock> BLOOD_BLOCK =
            BLOCKS.register("blood_block",
                    () -> new BloodFluidBlock(GenesisFluids.BLOOD,
                            BlockBehaviour.Properties.copy(Blocks.WATER)
                                    .noLootTable().noCollission().liquid()));






    //crafting
    public static final RegistryObject<Block> AMETHYST_APPLE_PUDDING_BLOCK = register("amethyst_apple_pudding_block",
            () -> new AmethystApplePuddingBlock(BlockBehaviour.Properties.copy(Blocks.MAGENTA_WOOL).sound(SoundType.SLIME_BLOCK).noOcclusion().lightLevel(state -> 5)));


    public static final RegistryObject<Block> COPPER_COIN_PILE = register("copper_coin_pile", () -> new CoinPileBlock
            (BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.2f).sound(SoundType.CHAIN).noOcclusion()));
    public static final RegistryObject<Block> SILVER_COIN_PILE = register("silver_coin_pile", () -> new CoinPileBlock
            (BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.2f).sound(SoundType.CHAIN).noOcclusion()));
    public static final RegistryObject<Block> GOLD_COIN_PILE = register("gold_coin_pile", () -> new CoinPileBlock
            (BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.2f).sound(SoundType.CHAIN).noOcclusion()));
    public static final RegistryObject<Block> PLATINUM_COIN_PILE = register("platinum_coin_pile", () -> new CoinPileBlock
            (BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.2f).sound(SoundType.CHAIN).noOcclusion()));



    //Get mob
    public static final RegistryObject<Block> HARDENED_GLASS = register("hardened_glass",
            () -> new GlassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).requiresCorrectToolForDrops().strength(3.7F, 10.0F)
                    .sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> HARDENED_RED_GLASS = register("hardened_red_glass",
            () -> new GlassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).requiresCorrectToolForDrops().strength(5.0F, 12.0F)
                    .sound(SoundType.GLASS).noOcclusion()));

    public static final RegistryObject<Block> RED_EYE_SMALL = register("red_eye_small",
            () -> new RedEyeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(1.0F, 2.0F)
                    .sound(SoundType.STONE).noOcclusion().noCollission(), RedEyeBlock.SHAPE_SMALL));
    public static final RegistryObject<Block> RED_EYE_MEDIUM = register("red_eye_medium",
            () -> new RedEyeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(2.0F, 4.0F)
                    .sound(SoundType.STONE).noOcclusion().noCollission(), RedEyeBlock.SHAPE_MEDIUM));
    public static final RegistryObject<Block> RED_EYE_LARGE = register("red_eye_large",
            () -> new RedEyeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(4.5F, 10.0F)
                    .sound(SoundType.STONE).noOcclusion().noCollission(), RedEyeBlock.SHAPE_LARGE));
    public static final RegistryObject<Block> RED_PEARL_OF_THE_DESERT = register("red_pearl_of_the_desert",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().strength(8.0F, 20.0F)
                    .sound(SoundType.STONE).noOcclusion()));

    public static final RegistryObject<Block> EYE_OF_THE_EARTH = register("eye_of_the_earth",
            () -> new LandEyeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).requiresCorrectToolForDrops().strength(3.0F, 1000.0F)
                    .sound(SoundType.AMETHYST).noCollission().noOcclusion()));

    //misc
    public static final RegistryObject<Block> PRECIPITATE = register("precipitate",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.SAND).strength(0.1f,0.1f).noLootTable()));

    public static final RegistryObject<Block> UNDEAD_SHARD = register("undead_shard",
            () -> new UndeadBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).sound(SoundType.BONE_BLOCK).strength(4.5f,12.0f)));

    public static final RegistryObject<Block> LIGHT_STONE = register("light_stone",
            () -> new LightStoneBlock(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)
                    .strength(6.0F, 18.0F).noLootTable().lightLevel(state -> 15)));

    //Unobtainable
    public static final RegistryObject<Block> FADED_STONE = register("faded_stone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_BRICK = register("faded_brick",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> CHISELED_FADED_BRICK = register("chiseled_faded_brick",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_PILLAR = register("faded_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_GATEWAY = register("faded_gateway",
            () -> new FadedGatewayBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable().lightLevel(state -> 15)));

    public static final RegistryObject<Block> FADED_STONE_STAIRS = register("faded_stone_stairs",
            () -> new StairBlock(() -> GenesisBlocks.FADED_STONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_BRICK_STAIRS = register("faded_brick_stairs",
            () -> new StairBlock(() -> GenesisBlocks.FADED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_STONE_SLAB = register("faded_stone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_BRICK_SLAB = register("faded_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));
    public static final RegistryObject<Block> FADED_BRICK_WALL = register("faded_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable()));


    public static final RegistryObject<Block> FADED_CHEST = register("faded_chest",
            () -> new FadedChestBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW).noLootTable().lightLevel(state -> 6)));


    public static final RegistryObject<Block> STATUE_OF_SENTINEL_OF_OBLIVION = register("statue_of_sentinel_of_oblivion",
            () -> new StatueBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW)
                    .noLootTable().noOcclusion(), GenesisBlockEntities.SENTINEL_STATUE_BE));
    public static final RegistryObject<Block> STATUE_OF_HERALD_OF_OBLIVION = register("statue_of_herald_of_oblivion",
            () -> new StatueBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW)
                    .noLootTable().noOcclusion(), GenesisBlockEntities.HERALD_STATUE_BE));
    public static final RegistryObject<Block> STATUE_OF_GUIDE_TO_OBLIVION = register("statue_of_guide_to_oblivion",
            () -> new StatueBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F).sound(SoundType.POWDER_SNOW)
                    .noLootTable().noOcclusion(), GenesisBlockEntities.GUIDE_STATUE_BE));

    public static final RegistryObject<Block> AEK_STATUE = register("ancient_elf_knight_statue",
            () -> new AEKStatueBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(30.0F, 1200.0F).sound(SoundType.METAL).lightLevel(state -> 3)
                    .noOcclusion()));

    public static final RegistryObject<Block> MIST_VAULT_1 = register("mist_vault_1",
            () -> new MistVault1Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(-1.0F, 3600000.0F)
                    .sound(SoundType.POWDER_SNOW).noLootTable().noOcclusion().lightLevel(state -> 6)));


    //god statue
    public static final RegistryObject<Block> GOD_STATUE_A = register("god_statue_a",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_A_BE));
    public static final RegistryObject<Block> GOD_STATUE_B = register("god_statue_b",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_B_BE));
    public static final RegistryObject<Block> GOD_STATUE_C = register("god_statue_c",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_C_BE));
    public static final RegistryObject<Block> GOD_STATUE_D = register("god_statue_d",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_D_BE));
    public static final RegistryObject<Block> GOD_STATUE_E = register("god_statue_e",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_E_BE));
    public static final RegistryObject<Block> GOD_STATUE_F = register("god_statue_f",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_F_BE));
    public static final RegistryObject<Block> GOD_STATUE_G = register("god_statue_g",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_G_BE));
    public static final RegistryObject<Block> GOD_STATUE_H = register("god_statue_h",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_H_BE));

    public static final RegistryObject<Block> GOD_STATUE_Q = register("god_statue_q",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_Q_BE));
    public static final RegistryObject<Block> GOD_STATUE_R = register("god_statue_r",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_R_BE));
    public static final RegistryObject<Block> GOD_STATUE_S = register("god_statue_s",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_S_BE));
    public static final RegistryObject<Block> GOD_STATUE_T = register("god_statue_t",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_T_BE));
    public static final RegistryObject<Block> GOD_STATUE_U = register("god_statue_u",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_U_BE));
    public static final RegistryObject<Block> GOD_STATUE_V = register("god_statue_v",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_V_BE));
    public static final RegistryObject<Block> GOD_STATUE_W = register("god_statue_w",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_W_BE));
    public static final RegistryObject<Block> GOD_STATUE_X = register("god_statue_x",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_X_BE));
    public static final RegistryObject<Block> GOD_STATUE_Y = register("god_statue_y",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_Y_BE));
    public static final RegistryObject<Block> GOD_STATUE_Z = register("god_statue_z",
            () -> new GodStatueGenericBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 6.0F).sound(SoundType.STONE).noOcclusion(),
                    GenesisBlockEntities.GOD_STATUE_Z_BE));



    private static <T extends Block> RegistryObject<T> register(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);

        return toReturn;
    }



}
