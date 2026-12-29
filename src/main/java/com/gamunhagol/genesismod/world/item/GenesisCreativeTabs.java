package com.gamunhagol.genesismod.world.item;

import com.gamunhagol.genesismod.main.GenesisMod;
import com.gamunhagol.genesismod.world.block.GenesisBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;


public class GenesisCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GenesisMod.MODID);

    public static final RegistryObject<CreativeModeTab> GENESIS_ITEMS_TAB = TABS.register("genesis", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(GenesisItems.BOOK_OF_CREATION.get()))
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .displayItems((params, output) -> {
                output.accept(GenesisItems.BOOK_OF_CREATION.get());


                output.accept(GenesisItems.LUMINOUS_INSECT_JUICE.get());

                output.accept(GenesisItems.SCORPION_MEAT.get());
                output.accept(GenesisItems.COOKED_SCORPION_MEAT.get());

                output.accept(GenesisItems.ENCHANTED_GLOWING_HEART.get());

                output.accept(GenesisItems.AMETHYST_APPLE.get());

                output.accept(GenesisItems.AMETHYST_APPLE_SLICES.get());
                output.accept(GenesisItems.AMETHYST_APPLE_PUDDING.get());

                output.accept(GenesisItems.OPAQUE_JELLY.get());

                output.accept(GenesisItems.SCATTERED_MEMORIES.get());
                output.accept(GenesisItems.DREAM_POWDER.get());
                output.accept(GenesisItems.DREAM_DANGO.get());
                output.accept(GenesisItems.REMNANTS_OF_A_DREAM.get());
                output.accept(GenesisItems.FRAGMENT_OF_MEMORY.get());

                output.accept(GenesisItems.AMETHYST_APPLE_PUDDING_BLOCK.get());

                output.accept(GenesisItems.BLOOD_BOTTLE.get());

                output.accept(GenesisItems.EXPERIENCE_POUCH.get());

                output.accept(GenesisItems.FADED_MEMORY.get());
                output.accept(GenesisItems.FORGOTTEN_MEMORY.get());
                output.accept(GenesisItems.UNRELATED_MEMORY.get());
                output.accept(GenesisItems.OBLIVION_SPHERE.get());




                output.accept(GenesisItems.DIVINE_GRAIL.get());

                output.accept(GenesisItems.SPIRIT_COMPASS.get());




                output.accept(GenesisItems.HARDENED_GLASS_SWORD.get());
                output.accept(GenesisItems.HARDENED_GLASS_GREATSWORD.get());
                output.accept(GenesisItems.HARDENED_GLASS_SPEAR.get());
                output.accept(GenesisItems.HARDENED_GLASS_TACHI.get());
                output.accept(GenesisItems.HARDENED_GLASS_LONGSWORD.get());
                output.accept(GenesisItems.HARDENED_GLASS_DAGGER.get());

                output.accept(GenesisItems.HARDENED_RED_GLASS_SWORD.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_GREATSWORD.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_SPEAR.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_TACHI.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_LONGSWORD.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_DAGGER.get());

                output.accept(GenesisItems.ELVENIA_SWORD.get());
                output.accept(GenesisItems.ELVENIA_SHOVEL.get());
                output.accept(GenesisItems.ELVENIA_PICKAXE.get());
                output.accept(GenesisItems.ELVENIA_AXE.get());
                output.accept(GenesisItems.ELVENIA_HOE.get());

                output.accept(GenesisItems.ELVENIA_GREATSWORD.get());
                output.accept(GenesisItems.ELVENIA_SPEAR.get());
                output.accept(GenesisItems.ELVENIA_TACHI.get());
                output.accept(GenesisItems.ELVENIA_LONGSWORD.get());
                output.accept(GenesisItems.ELVENIA_DAGGER.get());


                output.accept(GenesisItems.CARBONIZED_SWORD.get());
                output.accept(GenesisItems.CARBONIZED_SHOVEL.get());
                output.accept(GenesisItems.CARBONIZED_PICKAXE.get());
                output.accept(GenesisItems.CARBONIZED_AXE.get());
                output.accept(GenesisItems.CARBONIZED_HOE.get());

                output.accept(GenesisItems.CARBONIZED_GREATSWORD.get());
                output.accept(GenesisItems.CARBONIZED_SPEAR.get());
                output.accept(GenesisItems.CARBONIZED_TACHI.get());
                output.accept(GenesisItems.CARBONIZED_LONGSWORD.get());
                output.accept(GenesisItems.CARBONIZED_DAGGER.get());


                output.accept(GenesisItems.PEWRIESE_SWORD.get());
                output.accept(GenesisItems.PEWRIESE_SHOVEL.get());
                output.accept(GenesisItems.PEWRIESE_PICKAXE.get());
                output.accept(GenesisItems.PEWRIESE_AXE.get());
                output.accept(GenesisItems.PEWRIESE_HOE.get());

                output.accept(GenesisItems.PEWRIESE_GREATSWORD.get());
                output.accept(GenesisItems.PEWRIESE_SPEAR.get());
                output.accept(GenesisItems.PEWRIESE_TACHI.get());
                output.accept(GenesisItems.PEWRIESE_LONGSWORD.get());
                output.accept(GenesisItems.PEWRIESE_DAGGER.get());

                output.accept(GenesisItems.PEWRIESE_GAUNTLET.get());

                output.accept(GenesisItems.PURTRUCTION_SWORD.get());
                output.accept(GenesisItems.PURTRUCTION_SHOVEL.get());
                output.accept(GenesisItems.PURTRUCTION_PICKAXE.get());
                output.accept(GenesisItems.PURTRUCTION_AXE.get());
                output.accept(GenesisItems.PURTRUCTION_HOE.get());

                output.accept(GenesisItems.PURTRUCTION_GREATSWORD.get());
                output.accept(GenesisItems.PURTRUCTION_SPEAR.get());
                output.accept(GenesisItems.PURTRUCTION_TACHI.get());
                output.accept(GenesisItems.PURTRUCTION_LONGSWORD.get());
                output.accept(GenesisItems.PURTRUCTION_DAGGER.get());

                output.accept(GenesisItems.HOLY_KNIGHT_SWORD.get());

                output.accept(GenesisItems.HOLY_KNIGHT_GREATSWORD.get());
                output.accept(GenesisItems.HOLY_KNIGHT_SPEAR.get());
                output.accept(GenesisItems.HOLY_KNIGHT_TACHI.get());
                output.accept(GenesisItems.HOLY_KNIGHT_LONGSWORD.get());
                output.accept(GenesisItems.HOLY_KNIGHT_DAGGER.get());

                output.accept(GenesisItems.PYULITELA_SWORD.get());
                output.accept(GenesisItems.PYULITELA_SHOVEL.get());
                output.accept(GenesisItems.PYULITELA_PICKAXE.get());
                output.accept(GenesisItems.PYULITELA_AXE.get());
                output.accept(GenesisItems.PYULITELA_HOE.get());

                output.accept(GenesisItems.PYULITELA_GREATSWORD.get());
                output.accept(GenesisItems.PYULITELA_SPEAR.get());
                output.accept(GenesisItems.PYULITELA_TACHI.get());
                output.accept(GenesisItems.PYULITELA_LONGSWORD.get());
                output.accept(GenesisItems.PYULITELA_DAGGER.get());


                output.accept(GenesisItems.DEPTHS_SWORD.get());

                output.accept(GenesisItems.DEPTHS_GREATSWORD.get());
                output.accept(GenesisItems.DEPTHS_SPEAR.get());
                output.accept(GenesisItems.DEPTHS_TACHI.get());
                output.accept(GenesisItems.DEPTHS_LONGSWORD.get());
                output.accept(GenesisItems.DEPTHS_DAGGER.get());

                output.accept(GenesisItems.GIANT_STONE_GREATSWORD.get());
                output.accept(GenesisItems.ACTIVATED_GIANT_STONE_GREATSWORD.get());

                output.accept(GenesisItems.CRYSTAL_GROWN_LONGSWORD.get());

                output.accept(GenesisItems.OATH_IN_DEEP_DARK.get());

                output.accept(GenesisItems.BAILIFF_LONGSWORD.get());

                output.accept(GenesisItems.TAKRYU.get());




                output.accept(GenesisItems.AMETHYST_WAND.get());

                output.accept(GenesisItems.CITRINE_WAND.get());
                output.accept(GenesisItems.RED_CRYSTAL_WAND.get());
                output.accept(GenesisItems.BLUE_CRYSTAL_WAND.get());
                output.accept(GenesisItems.WIND_STONE_WAND.get());
                output.accept(GenesisItems.LIGHTNING_CRYSTAL_WAND.get());
                output.accept(GenesisItems.GREEN_AMBER_WAND.get());
                output.accept(GenesisItems.ICE_CRYSTAL_WAND.get());

                output.accept(GenesisItems.GLASS_WAND.get());

                output.accept(GenesisItems.WHITE_BRANCH_WAND.get());

                output.accept(GenesisItems.PEWRIESE_WAND.get());

                output.accept(GenesisItems.STAR_BYPRODUCT_WAND.get());

                output.accept(GenesisItems.EARTH_CRYSTAL_WAND.get());


                output.accept(GenesisItems.GREEN_STAR_SEAL.get());

                output.accept(GenesisItems.CITRINE_SEAL.get());
                output.accept(GenesisItems.RED_CRYSTAL_SEAL.get());
                output.accept(GenesisItems.BLUE_CRYSTAL_SEAL.get());
                output.accept(GenesisItems.WIND_STONE_SEAL.get());
                output.accept(GenesisItems.LIGHTNING_CRYSTAL_SEAL.get());
                output.accept(GenesisItems.GREEN_AMBER_SEAL.get());
                output.accept(GenesisItems.ICE_CRYSTAL_SEAL.get());

                output.accept(GenesisItems.EARTH_SYMBOL_SEAL.get());
                output.accept(GenesisItems.FIRE_SYMBOL_SEAL.get());
                output.accept(GenesisItems.WATER_SYMBOL_SEAL.get());
                output.accept(GenesisItems.WIND_SYMBOL_SEAL.get());
                output.accept(GenesisItems.LIGHTNING_SYMBOL_SEAL.get());
                output.accept(GenesisItems.FOREST_SYMBOL_SEAL.get());
                output.accept(GenesisItems.COLD_SYMBOL_SEAL.get());

                output.accept(GenesisItems.EARTHEN_SEAL.get());

                output.accept(GenesisItems.EARTH_GLYPH_SEAL.get());

                output.accept(GenesisItems.WHITE_SEAL.get());

                output.accept(GenesisItems.PURE_SEAL.get());




                output.accept(GenesisItems.PADDED_CHAIN_HELMET.get());
                output.accept(GenesisItems.PADDED_CHAIN_CHESTPLATE.get());
                output.accept(GenesisItems.PADDED_CHAIN_LEGGINGS.get());
                output.accept(GenesisItems.PADDED_CHAIN_BOOTS.get());

                output.accept(GenesisItems.SCORPION_HELMET.get());
                output.accept(GenesisItems.SCORPION_CHESTPLATE.get());
                output.accept(GenesisItems.SCORPION_LEGGINGS.get());
                output.accept(GenesisItems.SCORPION_BOOTS.get());

                output.accept(GenesisItems.ELVENIREN_HELMET.get());
                output.accept(GenesisItems.ELVENIREN_CHESTPLATE.get());
                output.accept(GenesisItems.ELVENIREN_LEGGINGS.get());
                output.accept(GenesisItems.ELVENIREN_BOOTS.get());

                output.accept(GenesisItems.ELVENIA_HELMET.get());
                output.accept(GenesisItems.ELVENIA_CHESTPLATE.get());
                output.accept(GenesisItems.ELVENIA_LEGGINGS.get());
                output.accept(GenesisItems.ELVENIA_BOOTS.get());


                output.accept(GenesisItems.CARBONIZED_HELMET.get());
                output.accept(GenesisItems.CARBONIZED_CHESTPLATE.get());
                output.accept(GenesisItems.CARBONIZED_LEGGINGS.get());
                output.accept(GenesisItems.CARBONIZED_BOOTS.get());

                output.accept(GenesisItems.AMETHYST_HELMET.get());
                output.accept(GenesisItems.AMETHYST_CHESTPLATE.get());
                output.accept(GenesisItems.AMETHYST_LEGGINGS.get());
                output.accept(GenesisItems.AMETHYST_BOOTS.get());

                output.accept(GenesisItems.PEWRIESE_HELMET.get());
                output.accept(GenesisItems.PEWRIESE_CHESTPLATE.get());
                output.accept(GenesisItems.PEWRIESE_LEGGINGS.get());
                output.accept(GenesisItems.PEWRIESE_BOOTS.get());

                output.accept(GenesisItems.PEWRIESE_PLATE_HELMET.get());
                output.accept(GenesisItems.PEWRIESE_PLATE_CHESTPLATE.get());
                output.accept(GenesisItems.PEWRIESE_PLATE_LEGGINGS.get());
                output.accept(GenesisItems.PEWRIESE_PLATE_BOOTS.get());

                output.accept(GenesisItems.HOLY_KNIGHT_HELMET.get());
                output.accept(GenesisItems.HOLY_KNIGHT_CHESTPLATE.get());
                output.accept(GenesisItems.HOLY_KNIGHT_LEGGINGS.get());
                output.accept(GenesisItems.HOLY_KNIGHT_BOOTS.get());

                output.accept(GenesisItems.BAILIFF_HELMET.get());
                output.accept(GenesisItems.BAILIFF_CHESTPLATE.get());
                output.accept(GenesisItems.BAILIFF_LEGGINGS.get());
                output.accept(GenesisItems.BAILIFF_BOOTS.get());


                output.accept(GenesisItems.CLOTH_BANDANA.get());
                output.accept(GenesisItems.CLOTH_ROBE.get());
                output.accept(GenesisItems.CLOTH_LEGGINGS.get());
                output.accept(GenesisItems.CLOTH_BOOTS.get());

                output.accept(GenesisItems.PILGRIM_BANDANA.get());
                output.accept(GenesisItems.PILGRIM_ROBE.get());
                output.accept(GenesisItems.PILGRIM_LEGGINGS.get());
                output.accept(GenesisItems.PILGRIM_BOOTS.get());

                output.accept(GenesisItems.ASTROLOGER_BANDANA.get());
                output.accept(GenesisItems.ASTROLOGER_ROBE.get());
                output.accept(GenesisItems.ASTROLOGER_LEGGINGS.get());
                output.accept(GenesisItems.ASTROLOGER_BOOTS.get());

                output.accept(GenesisItems.EMBROIDERED_VEIL.get());




                output.accept(GenesisItems.INTACT_AMETHYST_HEART.get());
                output.accept(GenesisItems.STAR_OF_DOMINATION.get());



                output.accept(GenesisItems.GREAT_BOW.get());
                output.accept(GenesisItems.ROOT_WOVEN_BOW.get());
                output.accept(GenesisItems.ELVENIA_GREAT_BOW.get());
                output.accept(GenesisItems.PEWRIESE_GREAT_BOW.get());

                output.accept(GenesisItems.LARGE_ARROW.get());






                output.accept(GenesisItems.MANA_IMBUED_AMETHYST_SHARD.get());
                output.accept(GenesisItems.STAR_FRAGMENT.get());

                output.accept(GenesisItems.AMETHYST_MAGIC_CORE.get());

                output.accept(GenesisItems.BLUE_CRYSTAL_SHARD.get());
                output.accept(GenesisItems.CITRINE_SHARD.get());
                output.accept(GenesisItems.RED_CRYSTAL_SHARD.get());
                output.accept(GenesisItems.WIND_STONE.get());
                output.accept(GenesisItems.LIGHTNING_CRYSTAL_SHARD.get());
                output.accept(GenesisItems.GREEN_AMBER.get());
                output.accept(GenesisItems.ICE_FLOWER_SHARD.get());



                output.accept(GenesisItems.PEWRIESE_ORE_PIECE.get());


                output.accept(GenesisItems.PEWRIESE_PIECE.get());

                output.accept(GenesisItems.ELVENIA_PIECE.get());
                output.accept(GenesisItems.ELVENIA_INGOT.get());




                output.accept(GenesisItems.GIANT_STONE_FRAGMENT.get());

                output.accept(GenesisItems.FUSION_STONE.get());

                output.accept(GenesisItems.CARBONIZED_INGOT.get());
                output.accept(GenesisItems.BASED_SCULPTURE.get());


                output.accept(GenesisItems.PEWRIESE_CRYSTAL.get());

                output.accept(GenesisItems.PYULITELA.get());

                output.accept(GenesisItems.FLASK_SHARD.get());

                output.accept(GenesisItems.BEAST_REMAINS.get());

                output.accept(GenesisItems.COPPER_COIN.get());
                output.accept(GenesisItems.SILVER_COIN.get());
                output.accept(GenesisItems.GOLD_COIN.get());
                output.accept(GenesisItems.PLATINUM_COIN.get());

                output.accept(GenesisItems.AMETHYST_HUMAN_STATUE.get());

                output.accept(GenesisItems.LAGER_DESERT_SCORPION_TAIL.get());
                output.accept(GenesisItems.LAGER_DESERT_SCORPION_PINCERS.get());

                output.accept(GenesisItems.SCORPION_CARAPACE.get());

                output.accept(GenesisItems.SACRED_STONE.get());

                output.accept(GenesisItems.CLOTH.get());
                output.accept(GenesisItems.ENCHANTED_CLOTH.get());
                output.accept(GenesisItems.BLESSED_CLOTH.get());
                output.accept(GenesisItems.ILLUSION_SILK.get());

                output.accept(GenesisItems.METAL_FIBER.get());


                output.accept(GenesisItems.HARDENED_GLASS_PIECES.get());
                output.accept(GenesisItems.HARDENED_RED_GLASS_PIECES.get());
                output.accept(GenesisItems.HARDENED_RED_MASS.get());

                output.accept(GenesisItems.ECHOING_SOUL.get());
                output.accept(GenesisItems.SOUL_PUS.get());

                output.accept(GenesisItems.AMETHYST_NEEDLE.get());
                output.accept(GenesisItems.CRYSTAL_BAT_HIDE.get());

                output.accept(GenesisItems.AMETHYST_BONE.get());
                output.accept(GenesisItems.AMETHYST_HEART_PIECE.get());
                output.accept(GenesisItems.AMETHYST_SHIELD_SHARD.get());

                output.accept(GenesisItems.SMALL_BELL_OF_OBLIVION.get());

                output.accept(GenesisItems.FOG_GUARDIAN_SHARD.get());

                output.accept(GenesisItems.UNDERGROUND_BONE.get());

                output.accept(GenesisItems.UNDEAD_REMNANT.get());

                output.accept(GenesisItems.UNFINISHED_SHIELD.get());

                output.accept(GenesisItems.SKULLK_SPROUT.get());

                output.accept(GenesisItems.CRYSTALS_OF_THE_LAND.get());

                output.accept(GenesisItems.ELVENIA_UPGRADE_SMITHING_TEMPLATE.get());
                output.accept(GenesisItems.PEWRIESE_UPGRADE_SMITHING_TEMPLATE.get());

                output.accept(GenesisItems.SCALE_FOSSIL_SHARD.get());
                output.accept(GenesisItems.SCALE_FOSSIL.get());
                output.accept(GenesisItems.SCALE_FOSSIL_CLUMP.get());
                output.accept(GenesisItems.WEATHERED_ANCIENT_DRAGON_ROCK.get());
                output.accept(GenesisItems.ANCIENT_DRAGON_ROCK.get());
                output.accept(GenesisItems.ANCIENT_DRAGON_SCALE.get());
                output.accept(GenesisItems.ENGRAVED_SCALE.get());

                output.accept(GenesisItems.SHARD_OF_THE_MOUNTAIN.get());
                output.accept(GenesisItems.FRAGMENT_OF_THE_MOUNTAIN.get());
                output.accept(GenesisItems.CLUMP_OF_THE_MOUNTAIN.get());
                output.accept(GenesisItems.TABLET_SHARD.get());
                output.accept(GenesisItems.TABLET_OF_THE_RADIANT_MOUNTAIN.get());

                output.accept(GenesisItems.BLADE_OF_DESTRUCTION_FRAGMENT.get());


                output.accept(GenesisItems.KEY_OF_OBLIVION.get());

                output.accept(GenesisItems.MISY_CORE_1.get());


                output.accept(GenesisItems.MEDALLION_OF_DOMINION.get());

                output.accept(GenesisItems.LITTLE_STAR_OF_CLARITY.get());

                output.accept(GenesisItems.FABRICATED_STAR.get());
                output.accept(GenesisItems.CELESTIAL_STAR.get());
                output.accept(GenesisItems.EPONYMOUS_STAR.get());

                output.accept(GenesisItems.QUICKSAND_BUCKET.get());
                output.accept(GenesisItems.BLOOD_BUCKET.get());

                output.accept(GenesisItems.HEAL_SCROLL_1.get());

                output.accept(GenesisItems.COLLECTOR_SPAWN_EGG.get());
                output.accept(GenesisItems.COLLECTOR_GUARD_SPAWN_EGG.get());

                output.accept(GenesisItems.CHARGE_STONE.get());

                output.accept(GenesisItems.EARTH_SYMBOL.get());
                output.accept(GenesisItems.FIRE_SYMBOL.get());
                output.accept(GenesisItems.WATER_SYMBOL.get());
                output.accept(GenesisItems.WIND_SYMBOL.get());
                output.accept(GenesisItems.LIGHTNING_SYMBOL.get());
                output.accept(GenesisItems.FOREST_SYMBOL.get());
                output.accept(GenesisItems.ICE_SYMBOL.get());
                output.accept(GenesisItems.COLD_SYMBOL.get());

                output.accept(GenesisItems.TRUTH_SYMBOL.get());
                output.accept(GenesisItems.DARKNESS_SYMBOL.get());
                output.accept(GenesisItems.LIGHT_SYMBOL.get());
                output.accept(GenesisItems.MOON_SYMBOL.get());
                output.accept(GenesisItems.SUN_SYMBOL.get());
                output.accept(GenesisItems.LIFE_SYMBOL.get());

                output.accept(GenesisItems.DREAM_SYMBOL.get());
                output.accept(GenesisItems.STAR_SYMBOL.get());
                output.accept(GenesisItems.CREATION_SYMBOL.get());
                output.accept(GenesisItems.DESTRUCTION_SYMBOL.get());

            })
            .title(Component.translatable("itemGroup.genesis.items"))
            .build()
    );

    public static final RegistryObject<CreativeModeTab> GENESIS_BLOCK_TAB = TABS.register("genesis_block", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(GenesisBlocks.PEWRIESE_CRYSTAL_BLOCK.get()))
            .withTabsBefore(GENESIS_ITEMS_TAB.getKey())
            .displayItems((params, output) -> {
                GenesisBlocks.BLOCKS.getEntries().forEach(item -> {
                    if (item.get() == GenesisBlocks.QUICKSAND_BLOCK.get()
                            ||item.get() == GenesisBlocks.AMETHYST_APPLE_BLOCK.get() ||item.get() == GenesisBlocks.AMETHYST_APPLE_PUDDING_BLOCK.get()
                            ||item.get() == GenesisBlocks.BLOOD_BLOCK.get()) {
                        return;
                    }
                    output.accept(item.get());
                });
            })
            .title(Component.translatable("itemGroup.genesis_block.blocks"))
            .build()
    );

    public static final RegistryObject<CreativeModeTab> GENESIS_SPELL_TAB = TABS.register("genesis_spell", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(GenesisItems.BASE_SPELL.get()))
            .withTabsBefore(GENESIS_BLOCK_TAB.getKey())
            .displayItems((params, output) -> {
                output.accept(GenesisItems.FIREBALL.get());
                output.accept(GenesisItems.LARGE_FIREBALL.get());
                output.accept(GenesisItems.EVOKER_FANGS_LINE.get());
                output.accept(GenesisItems.EVOKER_FANGS_CIRCLE.get());
                output.accept(GenesisItems.SHULKER_BULLET.get());
                output.accept(GenesisItems.GUARDIAN_BEAM.get());
                output.accept(GenesisItems.HEAVY_GUARDIAN_BEAM.get());
                output.accept(GenesisItems.DRAGON_BREATH.get());
                output.accept(GenesisItems.WHITHER_SKULL.get());
                output.accept(GenesisItems.WARDEN_SONIC_BOOM.get());

                output.accept(GenesisItems.BLINK.get());
                output.accept(GenesisItems.MINING.get());
                output.accept(GenesisItems.EXPLOSION.get());
                output.accept(GenesisItems.THROW_BOMB.get());
                output.accept(GenesisItems.PUSH_BLOCK.get());
                output.accept(GenesisItems.ARROW_RAIN.get());
                output.accept(GenesisItems.ARROW_BOMBARDMENT.get());
                output.accept(GenesisItems.SPATIAL_RUPTURE.get());

                output.accept(GenesisItems.MAGIC_GLINT.get());
                output.accept(GenesisItems.MAGIC_MIST.get());
                output.accept(GenesisItems.MAGIC_PEBBLE.get());
                output.accept(GenesisItems.GREAT_MAGIC_PEBBLE.get());
                output.accept(GenesisItems.MAGIC_COMET.get());
                output.accept(GenesisItems.SHOOTING_STAR.get());

                output.accept(GenesisItems.MAGIC_METEOR.get());
                output.accept(GenesisItems.CLUSTER_METEOR.get());
                output.accept(GenesisItems.METEOR_BARRAGE.get());

                output.accept(GenesisItems.FAINT_STAR.get());
                output.accept(GenesisItems.FAILED_STAR.get());
                output.accept(GenesisItems.DIMENSIONAL_STAR.get());

                output.accept(GenesisItems.SUMMON_MAGIC_SWORD.get());
                output.accept(GenesisItems.SUMMON_LINKED_MAGIC_SWORD.get());
                output.accept(GenesisItems.SUMMON_MAGIC_SWORD_PHALANX.get());

                output.accept(GenesisItems.MAGIC_DOMAIN.get());
                output.accept(GenesisItems.SEA_OF_STARS.get());

                output.accept(GenesisItems.FALLING_STAR_SEA.get());
                output.accept(GenesisItems.DIVIDED.get());
                output.accept(GenesisItems.STAR_GASP.get());
                output.accept(GenesisItems.SUPERNOVA.get());

                output.accept(GenesisItems.SUMMON_ZOMBIE.get());
                output.accept(GenesisItems.SUMMON_HUSK.get());
                output.accept(GenesisItems.SUMMON_DROWNED.get());
                output.accept(GenesisItems.SUMMON_ARMORED_ZOMBIE.get());
                output.accept(GenesisItems.SUMMON_SKELETON_SLAVE.get());
                output.accept(GenesisItems.SUMMON_SKELETON.get());
                output.accept(GenesisItems.SUMMON_WITHER_SKELETON.get());
                output.accept(GenesisItems.SUMMON_STRAY.get());
                output.accept(GenesisItems.SUMMON_GREAT_BOW_SKELETON.get());
                output.accept(GenesisItems.SUMMON_ARMORED_SKELETON.get());
                output.accept(GenesisItems.SUMMON_WARDEN.get());

                output.accept(GenesisItems.SUMMON_BLAZE.get());

                output.accept(GenesisItems.SUMMON_VEX.get());
                output.accept(GenesisItems.SUMMON_MASS_VEX.get());


                output.accept(GenesisItems.LITTLE_HEAL.get());
                output.accept(GenesisItems.AREA_HEAL.get());
                output.accept(GenesisItems.GREAT_HEAL.get());
                output.accept(GenesisItems.AREA_GREAT_HEAL.get());

                output.accept(GenesisItems.RESISTANCE_BLESSING.get());

                output.accept(GenesisItems.CONJURE_STONE.get());
                output.accept(GenesisItems.CONJURE_STONE_WALL.get());
                output.accept(GenesisItems.ROCK_SPHERE.get());

                output.accept(GenesisItems.THROW_STONE.get());
                output.accept(GenesisItems.PULL_ROCK.get());
                output.accept(GenesisItems.EARTH_EXTRACT.get());
                output.accept(GenesisItems.BURIAL.get());

                output.accept(GenesisItems.PATAMU_WRATH.get());
                output.accept(GenesisItems.PATAMU_ROAR.get());

                output.accept(GenesisItems.FLOOD.get());
                output.accept(GenesisItems.SEA_LUCK.get());
                output.accept(GenesisItems.SEA_SERPENT_FIN.get());

                output.accept(GenesisItems.WATER_SPRAY.get());
                output.accept(GenesisItems.SEA_SERPENT_BREATH.get());
                output.accept(GenesisItems.SEA_SERPENT_SCALE.get());
                output.accept(GenesisItems.SEA_CURSE.get());

                output.accept(GenesisItems.AGFLO_JAWS.get());
                output.accept(GenesisItems.WATERSPOUT.get());

                output.accept(GenesisItems.BIO_SMELTER.get());
                output.accept(GenesisItems.TINDER.get());
                output.accept(GenesisItems.FIRE_GAZE.get());
                output.accept(GenesisItems.FLAME_PROTECTION.get());

                output.accept(GenesisItems.EMBER.get());
                output.accept(GenesisItems.FLAME_GRASP.get());
                output.accept(GenesisItems.REALM_OF_FIRE.get());
                output.accept(GenesisItems.FLAME_HAMMER.get());

                output.accept(GenesisItems.KAELO_CREATION.get());
                output.accept(GenesisItems.FIRE_GOD_BLESSING.get());

                output.accept(GenesisItems.CLEAR_WEATHER.get());
                output.accept(GenesisItems.HOME_MEAL.get());
                output.accept(GenesisItems.STORM_PROTECTION.get());
                output.accept(GenesisItems.REFRESHING_BREEZE.get());
                output.accept(GenesisItems.UPDRAFT.get());

                output.accept(GenesisItems.WIND_FEATHER.get());
                output.accept(GenesisItems.REJECTION_STORM.get());
                output.accept(GenesisItems.STORM.get());
                output.accept(GenesisItems.BLADE_STORM.get());

                output.accept(GenesisItems.LIEN_PROTECTION.get());
                output.accept(GenesisItems.GALE.get());
                output.accept(GenesisItems.WIND_ANIMUS.get());

                output.accept(GenesisItems.PARALYSIS.get());
                output.accept(GenesisItems.BATTLE_STIMULATION.get());
                output.accept(GenesisItems.LIGHTNING_PROTECTION.get());
                output.accept(GenesisItems.CALL_STORM.get());
                output.accept(GenesisItems.HUNTERS_INSTINCT.get());

                output.accept(GenesisItems.LIGHTNING_ARROW.get());
                output.accept(GenesisItems.LIGHTNING_SPEAR.get());
                output.accept(GenesisItems.LIGHTNING_STAKE.get());
                output.accept(GenesisItems.LIGHTNING_STRIKE.get());

                output.accept(GenesisItems.VALA_ARROW.get());

                output.accept(GenesisItems.PLANT_BODY.get());
                output.accept(GenesisItems.BITTER_MEDICINE.get());
                output.accept(GenesisItems.POISON_IS_BITTER.get());

                output.accept(GenesisItems.ROOT_ENTANGLE.get());
                output.accept(GenesisItems.POISON_ROOT.get());
                output.accept(GenesisItems.ROOT_SPEAR.get());

                output.accept(GenesisItems.ROOT_STRIKE.get());
                output.accept(GenesisItems.ENTANGLING_FOREST.get());

                output.accept(GenesisItems.ICE_WALL.get());
                output.accept(GenesisItems.FROST_ARMOR.get());
                output.accept(GenesisItems.FROST_FIELD.get());
                output.accept(GenesisItems.STAND_ON_ICE.get());

                output.accept(GenesisItems.ICE_BLADE.get());
                output.accept(GenesisItems.ICE_SHIELD.get());
                output.accept(GenesisItems.ICE_SPEAR.get());

                output.accept(GenesisItems.FROZEN_STAR.get());
                output.accept(GenesisItems.ATONEMENT_FOR_SIN.get());

                output.accept(GenesisItems.COLD_HEAL.get());
                output.accept(GenesisItems.COLD_TOUCH.get());
                output.accept(GenesisItems.COLD_PROTECTION.get());
                output.accept(GenesisItems.FREEZING_WALKER.get());

                output.accept(GenesisItems.FROST_DOMAIN.get());
                output.accept(GenesisItems.BLIZZARD.get());

                output.accept(GenesisItems.STOP_THE_TEARS.get());
            })

            .title(Component.translatable("itemGroup.genesis_spell.spell"))
            .build()
    );
}
