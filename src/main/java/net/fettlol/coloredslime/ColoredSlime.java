package net.fettlol.coloredslime;

import net.fabricmc.api.ModInitializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.DyeColor;
import net.minecraft.resources.Identifier;

import java.util.Map;

import static net.fettlol.coloredslime.util.RegistryHelper.registerBlock;
import static net.fettlol.coloredslime.util.RegistryHelper.registerItem;

import clojure.java.api.Clojure; 
import clojure.lang.IFn; 

public class ColoredSlime implements ModInitializer {

    public static final String MOD_ID = "coloredslime";

    public static Identifier makeID(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }


    public static final IFn require = Clojure.var("clojure.core", "require");
    static {
        require.invoke(Clojure.read("net.fettlol.coloredslime.util"));
    }

    public static final Map<DyeColor, Block> slimeBlocks = (Map<DyeColor, Block>) Clojure.var("net.fettlol.coloredslime.util", "generateSlimeBlocks").invoke();
    public static final Map<DyeColor, Block> honeyBlocks = (Map<DyeColor, Block>) Clojure.var("net.fettlol.coloredslime.util", "generateHoneyBlocks").invoke();

    @Override
    public void onInitialize() {
        for (DyeColor color : DyeColor.values()) {
            // Register this color's slime block and item.
            String slimeName = color.name().toLowerCase() + "_slime_block";
            Block slimeBlock = slimeBlocks.get(color);
            registerBlock(slimeName, slimeBlock);
            registerItem(slimeName, slimeBlock);

            // Register this color's honey block and item.
            String honeyName = color.name().toLowerCase() + "_honey_block";
            Block honeyBlock = honeyBlocks.get(color);
            registerBlock(honeyName, honeyBlock);
            registerItem(honeyName, honeyBlock);
        }
    }
}
