package com.stt1xx.glowblock;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.ToolType;

public class GlowingBlock extends Block {
    
    public GlowingBlock() {
        super(Properties.create(Material.ROCK)
            .hardnessAndResistance(1.5f, 6.0f)
            .sound(SoundType.STONE)
            .harvestLevel(1)
            .harvestTool(ToolType.PICKAXE)
            .lightValue(15)
        );
    }
}