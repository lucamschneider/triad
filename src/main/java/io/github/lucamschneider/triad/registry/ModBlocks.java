package io.github.lucamschneider.triad.registry;

import io.github.lucamschneider.triad.TRIAD;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TRIAD.MODID);

  public static final DeferredBlock<Block> REINFORCED_CONCRETE = BLOCKS.registerSimpleBlock("reinforced_concrete",
      BlockBehaviour.Properties.of()
          .mapColor(MapColor.STONE)
          .strength(50.0f, 1200.0f)
          .requiresCorrectToolForDrops()
          .sound(SoundType.STONE));
}
