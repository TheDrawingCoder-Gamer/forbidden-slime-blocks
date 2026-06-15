(ns net.fettlol.coloredslime.util
  "Colored slime helpers"
  (:import 
    [net.fettlol.coloredslime.blocks ColoredHoneyBlock ColoredSlimeBlock]
    [net.minecraft.world.level.block Block Blocks]
    [net.minecraft.world.item DyeColor]
    [net.minecraft.world.level.block.state BlockBehaviour$Properties]
    [net.minecraft.resources Identifier ResourceKey]
    [net.minecraft.core.registries Registries]
    [java.util Collections EnumMap Map] 
   )
   (
   :require [clojure.string :as str]
   )
   (:gen-class
    :methods [^:static [generateSlimeBlocks [] java.util.EnumMap], ^:static [generateHoneyBlocks [] java.util.EnumMap]]
    :prefix "impl-"
    :name net.fettlol.coloredslime.util.BlockGenerators
    )
)



(defn isColoredSlime [block] (instance? ColoredSlimeBlock block)) 
(defn isColoredHoney [block] (instance? ColoredHoneyBlock block))
(defn impl-generateSlimeBlocks [] (do 
    (let [slimeBlocks (new EnumMap DyeColor)
          ]
      (doseq [color (DyeColor/values)] (let [
                                            id (str (str/lower-case (.name color)) "_slime_block")
                                            id2 (Identifier/fromNamespaceAndPath "coloredslime" id)
                                            daKey (ResourceKey/create Registries/BLOCK id2)
                                             props (.setId (.mapColor (BlockBehaviour$Properties/ofFullCopy Blocks/SLIME_BLOCK) color) daKey)
                                             ]
                                            (.put slimeBlocks color (new ColoredSlimeBlock props))
                                        ))
      slimeBlocks
    )))
(defn impl-generateHoneyBlocks [] (do 
    (let [honeyBlocks (new EnumMap DyeColor)
          ]
      (doseq [color (DyeColor/values)] (let [
                                            id (str (str/lower-case (.name color)) "_honey_block")
                                            id2 (Identifier/fromNamespaceAndPath "coloredslime" id)
                                            daKey (ResourceKey/create Registries/BLOCK id2)
                                             props (.setId (.mapColor (BlockBehaviour$Properties/ofFullCopy Blocks/HONEY_BLOCK) color) daKey)
                                             ]
                                            (.put honeyBlocks color (new ColoredHoneyBlock props))
                                        ))
      honeyBlocks
    )))
