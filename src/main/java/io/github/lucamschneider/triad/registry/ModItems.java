package io.github.lucamschneider.triad.registry;

import io.github.lucamschneider.triad.TRIAD;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TRIAD.MODID);

  public static final DeferredItem<BlockItem> REINFORCED_CONCRETE = ITEMS.registerSimpleBlockItem("reinforced_concrete",
      ModBlocks.REINFORCED_CONCRETE);
}
