package net.tlotd.the_wonder_of_ponder.ponder;

import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.tlotd.the_wonder_of_ponder.compat.CompatModsCheck;

public class AllTLOTDPonderTags {

    public static ResourceLocation tlotd(String id) {
        return new ResourceLocation("tlotd", id);
    }
    public static ResourceLocation rnv(String id) {
        return new ResourceLocation("roads-n-vehicles", id);
    }
    public static ResourceLocation zl(String id) {
        return new ResourceLocation("zorro-luciernaga", id);
    }

    public static final ResourceLocation PROGRESS = tlotd("progress");
    public static final ResourceLocation TECHNOLOGY = tlotd("technology");
    public static final ResourceLocation MAGIC = tlotd("magic");

    public static final ResourceLocation TRAFFIC_SIGNALS = rnv("traffic_signals");

    public static final ResourceLocation FOX_EARS = zl("traffic_signals");

    public static void register(PonderTagRegistrationHelper<ResourceLocation> helper) {

        if (CompatModsCheck.TLOTD) {
            helper.registerTag(PROGRESS)
                    .addToIndex()
                    .item(BuiltInRegistries.ITEM.get(tlotd("dwarven_forge")), true, false)
                    .title("Progress")
                    .description("To achieve the hardest goals and the best gear.")
                    .register();
            helper.addToTag(PROGRESS)
                    .add(tlotd("dwarven_forge"))
            ;
            helper.registerTag(TECHNOLOGY)
                    .addToIndex()
                    .item(BuiltInRegistries.ITEM.get(tlotd("circuit_board")), true, false)
                    .title("Technology")
                    .description("Devices, Machines and more...")
                    .register();
            helper.addToTag(TECHNOLOGY)
                    .add(tlotd("circuit_board"))
                    .add(tlotd("advanced_circuit_board"))
                    .add(tlotd("transcendent_circuit_board"))
                    .add(tlotd("futuristic_circuit_board"))
                    .add(tlotd("flash_drive"))
                    .add(tlotd("signal_transmitter"))
                    .add(tlotd("signal_transmitter_antenna"))
                    .add(tlotd("vhs_cassette"))
                    .add(tlotd("videocassette_recorder"))
                    .add(tlotd("game_cartridge"))
                    .add(tlotd("game_console"))
                    .add(tlotd("interdimensional_receiver"))
                    .add(tlotd("television"))
                    .add(tlotd("radio"))
                    .add(tlotd("computer"))
                    .add(tlotd("keycard"))
                    .add(tlotd("keycard_reader"))
                    .add(tlotd("keycard_programmer"))
                    .add(tlotd("incubator"))
                    .add(tlotd("space_suit_chestplate"))
                    .add(tlotd("oxygen_tank"))
                    .add(tlotd("oxygen_collector"))
                    .add(tlotd("hev_charger"))
                    .add(tlotd("wooden_elevator_controller"))
                    .add(tlotd("wooden_elevator_base"))
            ;
            helper.registerTag(MAGIC)
                    .addToIndex()
                    .item(BuiltInRegistries.ITEM.get(tlotd("tome_of_enlightenment")), true, false)
                    .title("Magic")
                    .description("To revel in the dark arts requires a strong mind.")
                    .register();
            helper.addToTag(MAGIC)
                    .add(tlotd("tome_of_enlightenment"))
                    .add(tlotd("artifact_of_enlightenment"))
                    .add(tlotd("eye_of_enlightenment"))
                    .add(tlotd("blood_bottle"))
                    .add(tlotd("blood_bucket"))
                    .add(tlotd("effigies"))
                    .add(tlotd("soul_flask"))
                    .add(tlotd("cursed_soul_flask"))
                    .add(tlotd("soul_flask_of_the_abyss"))
                    .add(tlotd("witching_table"))
                    .add(tlotd("ouija_board"))
                    .add(tlotd("goat_head"))
            ;
        }

        if (CompatModsCheck.ROADSNVEHICLES) {
            helper.registerTag(TRAFFIC_SIGNALS)
                    .addToIndex()
                    .item(BuiltInRegistries.ITEM.get(rnv("traffic_light")), true, false)
                    .title("Traffic Signals")
                    .description("Guiding vehicles safely through complex road networks.")
                    .register();
            helper.addToTag(TRAFFIC_SIGNALS)
                    .add(rnv("traffic_light"))
                    .add(rnv("yellow_traffic_light"))
                    .add(rnv("traffic_light_controller"))
            ;
        }
    }
}