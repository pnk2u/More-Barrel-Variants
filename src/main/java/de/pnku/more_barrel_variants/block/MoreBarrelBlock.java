package de.pnku.more_barrel_variants.block;

import de.pnku.more_barrel_variants.MoreBarrelVariants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.material.MapColor;

public class MoreBarrelBlock extends BarrelBlock {
    public final String barrelWoodType;

    public MoreBarrelBlock(MapColor colour, String barrelWoodType) {
        super(Properties.ofFullCopy(Blocks.BARREL).mapColor(colour).setId(ResourceKey.create(Registries.BLOCK, MoreBarrelVariants.withModId(barrelWoodType + "_barrel"))));
        this.barrelWoodType = barrelWoodType;
    }

    public MoreBarrelBlock(MapColor colour, ResourceKey<BlockSoundSet> blockSoundSetKey, String barrelWoodType) {
        super(Properties.ofFullCopy(Blocks.BARREL).mapColor(colour).setId(ResourceKey.create(Registries.BLOCK, MoreBarrelVariants.withModId(barrelWoodType + "_barrel"))).sound(blockSoundSetKey));
        this.barrelWoodType = barrelWoodType;
    }

}