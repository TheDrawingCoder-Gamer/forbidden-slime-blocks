package net.fettlol.coloredslime.blocks


import net.minecraft.world.level.block.SlimeBlock
import net.minecraft.world.item.DyeColor
import net.minecraft.world.level.block.state.BlockBehaviour

import net.minecraft.world.level.block.Blocks
import net.minecraft.resources.Identifier
import groovy.transform.CompileStatic 

@CompileStatic
class ColoredSlimeBlock extends SlimeBlock {
	@CompileStatic 
	ColoredSlimeBlock(BlockBehaviour.Properties props) {
		super(props)
	}
}
