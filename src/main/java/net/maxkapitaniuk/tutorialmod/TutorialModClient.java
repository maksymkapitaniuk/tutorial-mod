package net.maxkapitaniuk.tutorialmod;

import net.fabricmc.api.ClientModInitializer;
import net.maxkapitaniuk.tutorialmod.block.ModBlocks;
import net.maxkapitaniuk.tutorialmod.item.ModItems;

public class TutorialModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
    }
}
