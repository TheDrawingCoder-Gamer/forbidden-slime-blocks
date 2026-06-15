package net.fettlol.coloredslime.util;

import net.fettlol.coloredslime.ColoredSlime;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.fabricmc.fabric.api.creativetab.v1.*;

import frege.coloredSlime.RegistryHelperFR;
import frege.prelude.PreludeBase;


public class RegistryHelper {
    public static Item registerItem(String name, Block block) {
        /*
        var id = ColoredSlime.makeID(name);
        var key = ResourceKey.create(Registries.ITEM, id);
        Item item = Registry.register(BuiltInRegistries.ITEM, ColoredSlime.makeID(name), new BlockItem(block,
            new Item.Properties().stacksTo(64).setId(key).useBlockDescriptionPrefix()
        ));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register((creativeTab) -> creativeTab.accept(item));
        
        return item;

         */

        return PreludeBase.TST.performUnsafe(RegistryHelperFR.registerItem(name, block)).call();
    }

    public static Block registerBlock(String name, Block block) {
        // return Registry.register(BuiltInRegistries.BLOCK, ColoredSlime.makeID(name), block);
        return PreludeBase.TST.performUnsafe(RegistryHelperFR.registerBlock(name, block)).call();
    }
}
