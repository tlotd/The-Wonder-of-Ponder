package net.tlotd.the_wonder_of_ponder.ponder;

import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.foundation.PonderSceneBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.tlotd.the_wonder_of_ponder.compat.CompatModsCheck;

public class TLOTDScenes {

    private static BlockState tlotd(String id) {
        return BuiltInRegistries.BLOCK.get(new ResourceLocation("tlotd", id)).defaultBlockState();
    }
    private static ItemStack item(String mod, String item) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(mod, item)).getDefaultInstance();
    }

    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 1, 3);
    public static final IntegerProperty SCREEN = IntegerProperty.create("screen", 0, 127);
    public static final IntegerProperty CHANNEL = IntegerProperty.create("channel", 0, 127);
    public static final IntegerProperty FREQUENCY = IntegerProperty.create("frequency", 0, 4);
    public static final IntegerProperty WOOD_TYPE = IntegerProperty.create("wood_type", 0, 28);
    public static final BooleanProperty MODDED = BooleanProperty.create("modded");
    public static final BooleanProperty ON = BooleanProperty.create("on");

    public static final IntegerProperty SOUL_CHARGES = IntegerProperty.create("soul_charges", 0, 3);
    public static final IntegerProperty CURSED_SOUL_CHARGES = IntegerProperty.create("cursed_soul_charges", 0, 3);
    public static final IntegerProperty ABYSSAL_SOUL_CHARGES = IntegerProperty.create("abyssal_soul_charges", 0, 3);

    public static final BooleanProperty LIT = BooleanProperty.create("lit");
    public static final BooleanProperty OPEN = BooleanProperty.create("open");
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");
    public static final IntegerProperty POWER = IntegerProperty.create("power", 0, 15);
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 4);
    public static final BooleanProperty LINKED = BooleanProperty.create("linked");

    public static void dwarvenForging(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("dwarven_forging", "Using the Dwarven Forge");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.DOWN, 60).rightClick().withItem(Items.COAL.getDefaultInstance());
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void flashDrive(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("flash_drive", "Using the Flash Drive");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 1, 1), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(80);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 1, 1), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(3, 1, 1), state -> state.setValue(LINKED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 1), state -> state.setValue(LINKED, true), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 3), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(80);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 3), Direction.NORTH), Pointing.UP, 60).rightClick();
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 2, 3), state -> state.setValue(SCREEN, 0), false);
        scene.idle(80);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 3), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 2, 3), state -> state.setValue(SCREEN, 2), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 3), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void homeEntertainment(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("home_entertainment", "Home Entertainment System");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 1, 2), Direction.NORTH), Pointing.UP, 60).whileSneaking().rightClick().withItem(item("tlotd", "videocassette_recorder"));
        scene.idle(5);
        scene.world().setBlock(new BlockPos(1, 1, 2), tlotd("videocassette_recorder_bookshelf"), true);
        scene.idle(60);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 1, 2), Direction.NORTH), Pointing.DOWN, 60).whileSneaking().rightClick().withItem(item("tlotd", "game_console"));
        scene.idle(5);
        scene.world().setBlock(new BlockPos(3, 1, 2), tlotd("game_console_bookshelf"), true);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(1, 2, 2), tlotd("television_on").setValue(FACING, Direction.SOUTH), false);
        scene.idle(10);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 2, 2), Direction.NORTH), Pointing.DOWN, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(3, 2, 2), tlotd("television_on").setValue(FACING, Direction.SOUTH), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "vhs_cassette_1"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(CHANNEL, 1), false);
        scene.idle(60);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "game_cartridge_1"));
        scene.idle(5);
        scene.world().setBlock(new BlockPos(3, 2, 2), tlotd("television_game").setValue(FACING, Direction.SOUTH).setValue(CHANNEL, 1), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.world().showSection(util.select().layer(3), Direction.DOWN);
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(1, 2, 2), tlotd("television_on").setValue(FACING, Direction.SOUTH).setValue(CHANNEL, 2), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "vhs_cassette"));
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void changeRadioFrequency(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("change_radio_frequency", "Change Radio Frequency");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2).add(util.select().layer(3)), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().showSection(util.select().layer(4).add(util.select().layer(5)), Direction.DOWN);
        scene.idle(55);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(ON, true), false);
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(Items.MUSIC_DISC_PIGSTEP.getDefaultInstance());
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick();
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(FREQUENCY, 1), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(Items.CRIMSON_STEM.getDefaultInstance());
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(WOOD_TYPE, 12), true);
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(Items.BIRCH_LOG.getDefaultInstance());
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(WOOD_TYPE, 3), true);
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("tlotd", "ginkgo_log"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(WOOD_TYPE, 10), true);
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("tlotd", "megaregolith_tiles"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(WOOD_TYPE, 0), true);
        scene.idle(20);
        if (CompatModsCheck.AETHER || CompatModsCheck.ALEXSCAVES || CompatModsCheck.BIOMESOPLENTY || CompatModsCheck.TWILIGHTFOREST) {
            scene.addKeyframe();
            if (CompatModsCheck.AETHER) {
                scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("aether", "skyroot_log"));
                scene.idle(5);
                scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(MODDED, true).setValue(WOOD_TYPE, 1), true);
                scene.idle(20);
            }
            if (CompatModsCheck.ALEXSCAVES) {
                scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("alexscaves", "thornwood_log"));
                scene.idle(5);
                scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(MODDED, true).setValue(WOOD_TYPE, 15), true);
                scene.idle(20);
            }
            if (CompatModsCheck.BIOMESOPLENTY) {
                scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("biomesoplenty", "redwood_log"));
                scene.idle(5);
                scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(MODDED, true).setValue(WOOD_TYPE, 19), true);
                scene.idle(20);
            }
            if (CompatModsCheck.TWILIGHTFOREST) {
                scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.UP), Pointing.DOWN, 20).rightClick().withItem(item("twilightforest", "canopy_log"));
                scene.idle(5);
                scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(MODDED, true).setValue(WOOD_TYPE, 3), true);
                scene.idle(20);
            }
        }
        scene.markAsFinished();
    }

    public static void changeTelevisionChannel(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("change_television_channel", "Change Television Channel");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2).add(util.select().layer(3)), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.DOWN, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(1, 2, 2), tlotd("television_on").setValue(FACING, Direction.SOUTH), false);
        scene.idle(5);
        scene.world().showSection(util.select().layer(4).add(util.select().layer(5)), Direction.DOWN);
        scene.idle(60);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "vhs_cassette_1"));
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick();
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(CHANNEL, 1), false);
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void usingTheComputer(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("computer", "Using the Computer");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 2, 2), tlotd("computer_on").setValue(FACING, Direction.SOUTH), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "game_cartridge_1"));
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 2, 2), tlotd("computer_on").setValue(FACING, Direction.SOUTH).setValue(SCREEN, 1), false);
        scene.idle(80);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 2, 2), tlotd("computer").setValue(FACING, Direction.SOUTH), false);
        scene.idle(80);
        scene.addKeyframe();
        scene.world().setBlock(new BlockPos(1, 2, 2), tlotd("keycard_programmer").setValue(FACING, Direction.SOUTH), true);
        scene.idle(10);
        scene.world().setBlock(new BlockPos(3, 2, 2), tlotd("incubator").setValue(FACING, Direction.SOUTH), true);
        scene.idle(10);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.DOWN, 60).whileSneaking().rightClick();
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 2, 2), tlotd("computer_on").setValue(FACING, Direction.SOUTH), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(ON, true), false);
        scene.world().modifyBlock(new BlockPos(3, 2, 2), state -> state.setValue(ON, true), false);
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void oxygenCollection(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("oxygen_collection", "Utilizing the Oxygen Collection");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "gas_cylinder"));
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(3, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "space_suit_chestplate"));
        scene.idle(60);
        scene.markAsFinished();
    }

    public static void keycardReader(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("keycard_reader", "Using the Keycard Reader");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(10);
        scene.world().showSection(util.select().layer(1).add(util.select().layer(2)), Direction.DOWN);
        scene.idle(10);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "keycard"));
        scene.idle(20);
        scene.world().modifyBlock(new BlockPos(2, 2, 1), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(OPEN, true), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(OPEN, true), false);
        scene.world().modifyBlock(new BlockPos(3, 2, 2), state -> state.setValue(LIT, true), false);
        scene.idle(60);
        scene.world().modifyBlock(new BlockPos(2, 2, 1), state -> state.setValue(POWERED, false), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(POWERED, false), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(POWERED, false), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(OPEN, false), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(OPEN, false), false);
        scene.world().modifyBlock(new BlockPos(3, 2, 2), state -> state.setValue(LIT, false), false);
        scene.addKeyframe();
        scene.idle(20);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "flash_drive"));
        scene.idle(20);
        scene.world().modifyBlock(new BlockPos(2, 2, 1), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(OPEN, true), false);
        scene.world().modifyBlock(new BlockPos(1, 2, 2), state -> state.setValue(OPEN, true), false);
        scene.world().modifyBlock(new BlockPos(3, 2, 2), state -> state.setValue(LIT, true), false);
        scene.markAsFinished();
    }

    public static void hevCharger(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("hev_charger", "Using the HEV Charger");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(10);
        scene.world().showSection(util.select().layer(1).add(util.select().layer(2)), Direction.DOWN);
        scene.idle(10);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "hev_suit_chestplate"));
        scene.idle(80);
        scene.markAsFinished();
    }

    public static void elevator(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("elevator", "Operating the Elevator");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(10);
        scene.world().showSection(util.select().layer(1).add(util.select().layer(2)), Direction.DOWN);
        scene.idle(10);
        scene.world().showSection(util.select().layer(3), Direction.DOWN);
        scene.idle(10);
        scene.world().showSection(util.select().layer(4).add(util.select().layer(5)), Direction.DOWN);
        scene.idle(80);
        scene.markAsFinished();
    }

    //magic
    public static void bloodCollection(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("blood_collection", "Blood Collection");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(3), Direction.DOWN);
        scene.idle(60);
        scene.world().setBlock(new BlockPos(2, 1, 2), tlotd("blood_cauldron"), false);
        scene.idle(20);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(Items.GLASS_BOTTLE.getDefaultInstance());
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 1, 2), Blocks.CAULDRON.defaultBlockState(), false);
        scene.idle(60);
        scene.world().setBlock(new BlockPos(2, 1, 2), tlotd("blood_cauldron"), false);
        scene.idle(60);
        scene.world().modifyBlock(new BlockPos(2, 1, 2), state -> state.setValue(LEVEL, 2), false);
        scene.idle(60);
        scene.world().modifyBlock(new BlockPos(2, 1, 2), state -> state.setValue(LEVEL, 3), false);
        scene.idle(20);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(1, 2, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(Items.BUCKET.getDefaultInstance());
        scene.idle(5);
        scene.world().setBlock(new BlockPos(2, 1, 2), Blocks.CAULDRON.defaultBlockState(), false);
        scene.idle(60);
        scene.markAsFinished();
    }

    public static void witching(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("witching", "Witching");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "soul_flask"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 1, 2), state -> state.setValue(SOUL_CHARGES, 1), false);
        scene.idle(60);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "cursed_soul_flask"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 1, 2), state -> state.setValue(CURSED_SOUL_CHARGES, 1), false);
        scene.idle(60);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "soul_flask_of_the_abyss"));
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 1, 2), state -> state.setValue(ABYSSAL_SOUL_CHARGES, 1), false);
        scene.idle(60);
        scene.addKeyframe();
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "blood_bottle"));
        scene.idle(65);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(2, 1, 2), Direction.NORTH), Pointing.UP, 60).rightClick().withItem(item("tlotd", "blood_bucket"));
        scene.idle(65);
        scene.markAsFinished();
    }

    //Roads 'n' Vehicles
    public static void trafficLight(SceneBuilder builder, SceneBuildingUtil util) {
        PonderSceneBuilder scene = new PonderSceneBuilder(builder.getScene());
        scene.title("traffic_lights", "Traffic Lights");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(2).add(util.select().layer(3)), Direction.DOWN);
        scene.idle(5);
        scene.world().showSection(util.select().layer(4), Direction.DOWN);
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(new BlockPos(0, 1, 0), Direction.DOWN), Pointing.DOWN, 60).rightClick();
        scene.idle(20);
        scene.world().modifyBlock(new BlockPos(0, 1, 0), state -> state.setValue(POWERED, true), false);
        scene.idle(60);
        scene.world().modifyBlock(new BlockPos(1, 1, 0), state -> state.setValue(POWER, 15), false);
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(2, 1, 0), state -> state.setValue(POWER, 14), false);
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(3, 1, 0), state -> state.setValue(POWER, 13), false);
        scene.world().modifyBlock(new BlockPos(2, 1, 1), state -> state.setValue(POWER, 13), false);
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(3, 1, 1), state -> state.setValue(POWERED, true), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 1), state -> state.setValue(POWERED, true), false);
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(3, 1, 2), state -> state.setValue(STAGE, 4), false);
        scene.world().modifyBlock(new BlockPos(1, 1, 2), state -> state.setValue(STAGE, 1), false);
        scene.idle(5);
        scene.world().modifyBlock(new BlockPos(3, 4, 2), state -> state.setValue(STAGE, 4), false);
        scene.world().modifyBlock(new BlockPos(1, 4, 2), state -> state.setValue(STAGE, 1), false);
        scene.idle(60);
        scene.markAsFinished();
    }
}