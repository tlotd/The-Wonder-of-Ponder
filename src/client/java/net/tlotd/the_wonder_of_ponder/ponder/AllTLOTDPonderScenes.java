package net.tlotd.the_wonder_of_ponder.ponder;

import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.tlotd.the_wonder_of_ponder.compat.CompatModsCheck;

public class AllTLOTDPonderScenes {

    private static Item tlotd(String id) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation("tlotd", id));
    }
    private static Item rnv(String id) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation("roads-n-vehicles", id));
    }
    public static Item zl(String id) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation("zorro-luciernaga", id));
    }

    public static void register(PonderSceneRegistrationHelper<ResourceLocation> helper) {

        var HELPER = helper.withKeyFunction(BuiltInRegistries.ITEM::getKey);

        if (CompatModsCheck.TLOTD) {

            HELPER.forComponents(
                    tlotd("dwarven_forge")
            ).addStoryBoard(
                    "tlotd/progress/dwarven_forging",
                    TLOTDScenes::dwarvenForging
            );

            HELPER.forComponents(
                    tlotd("flash_drive")
            ).addStoryBoard(
                    "tlotd/tech/flash_drive",
                    TLOTDScenes::flashDrive
            );

            HELPER.forComponents(
                    Items.CHISELED_BOOKSHELF,
                    tlotd("videocassette_recorder"),
                    tlotd("game_console"),
                    tlotd("interdimensional_receiver"),
                    tlotd("vhs_cassette"),
                    tlotd("game_cartridge")
            ).addStoryBoard(
                    "tlotd/tech/home_entertainment",
                    TLOTDScenes::homeEntertainment
            );

            HELPER.forComponents(tlotd("television"))
                    .addStoryBoard(
                            "tlotd/tech/home_entertainment",
                            TLOTDScenes::homeEntertainment
                    )
                    .addStoryBoard(
                            "tlotd/tech/change_television_channel",
                            TLOTDScenes::changeTelevisionChannel
                    );

            HELPER.forComponents(tlotd("radio"))
                    .addStoryBoard(
                            "tlotd/tech/change_radio_frequency",
                            TLOTDScenes::changeRadioFrequency
                    );

            HELPER.forComponents(
                    tlotd("computer"),
                    tlotd("keycard_programmer"),
                    tlotd("incubator"),
                    tlotd("keycard")
            ).addStoryBoard(
                    "tlotd/tech/using_the_computer",
                    TLOTDScenes::usingTheComputer
            );

            HELPER.forComponents(
                            tlotd("signal_transmitter"),
                            tlotd("signal_transmitter_antenna"),
                            Items.LIGHTNING_ROD
                    )
                    .addStoryBoard(
                            "tlotd/tech/change_radio_frequency",
                            TLOTDScenes::changeRadioFrequency
                    )
                    .addStoryBoard(
                            "tlotd/tech/change_television_channel",
                            TLOTDScenes::changeTelevisionChannel
                    );

            HELPER.forComponents(
                    tlotd("oxygen_collector"),
                    tlotd("gas_cylinder"),
                    tlotd("space_suit_chestplate")
            ).addStoryBoard(
                    "tlotd/tech/oxygen_collection",
                    TLOTDScenes::oxygenCollection
            );

            HELPER.forComponents(
                    tlotd("keycard"),
                    tlotd("keycard_reader"),
                    tlotd("flash_drive")
            ).addStoryBoard(
                    "tlotd/tech/keycard_reader",
                    TLOTDScenes::keycardReader
            );

            HELPER.forComponents(tlotd("hev_charger"))
                    .addStoryBoard(
                            "tlotd/tech/hev_charger",
                            TLOTDScenes::hevCharger
                    );

            HELPER.forComponents(tlotd("mining_elevator_controller"),tlotd("mining_elevator_base"),tlotd("wooden_elevator_controller"),tlotd("wooden_elevator_base"),tlotd("quartz_elevator_controller"),tlotd("quartz_elevator_base"),tlotd("glass_elevator_controller"),tlotd("glass_elevator_base"))
                    .addStoryBoard(
                            "tlotd/tech/elevator",
                            TLOTDScenes::elevator
                    );

            HELPER.forComponents(
                    tlotd("effigies"),
                    Items.CAULDRON,
                    tlotd("blood_bottle"),
                    tlotd("blood_bucket")
            ).addStoryBoard(
                    "tlotd/magic/blood_collection",
                    TLOTDScenes::bloodCollection
            );
            HELPER.forComponents(
                    tlotd("soul_flask"),
                    tlotd("cursed_soul_flask"),
                    tlotd("soul_flask_of_the_abyss"),
                    tlotd("witching_table"),
                    tlotd("blood_bottle"),
                    tlotd("blood_bucket")
            ).addStoryBoard(
                    "tlotd/magic/witching",
                    TLOTDScenes::witching
            );
        }
        if (CompatModsCheck.ROADSNVEHICLES) {
            HELPER.forComponents(
                    rnv("traffic_light_controller"),
                    rnv("traffic_light"),
                    rnv("yellow_traffic_light")
            ).addStoryBoard(
                    "roads-n-vehicles/traffic_lights",
                    TLOTDScenes::trafficLight
            );
        }
    }
}