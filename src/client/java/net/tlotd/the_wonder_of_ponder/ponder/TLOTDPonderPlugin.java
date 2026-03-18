package net.tlotd.the_wonder_of_ponder.ponder;

import net.createmod.ponder.api.registration.*;
import net.minecraft.resources.ResourceLocation;
import net.tlotd.the_wonder_of_ponder.TLOTDTheWonderOfPonder;

public class TLOTDPonderPlugin implements PonderPlugin {

    @Override
    public String getModId() {
        return TLOTDTheWonderOfPonder.MOD_ID;
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        AllTLOTDPonderScenes.register(helper);
    }

    @Override
    public void registerTags(PonderTagRegistrationHelper<ResourceLocation> helper) {
        AllTLOTDPonderTags.register(helper);
    }

    @Override
    public void registerSharedText(SharedTextRegistrationHelper helper) {
        PonderPlugin.super.registerSharedText(helper);
    }
}