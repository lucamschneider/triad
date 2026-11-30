package io.github.lucamschneider.triad.registry;

import io.github.lucamschneider.triad.TRIAD;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
  public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister
      .create(Registries.CREATIVE_MODE_TAB, TRIAD.MODID);

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TRIAD_TAB = CREATIVE_TABS.register("triad",
      () -> CreativeModeTab.builder()
          .title(Component.translatable("itemGroup.triad"))
          .icon(() -> ModItems.REINFORCED_CONCRETE.get().getDefaultInstance())
          .displayItems((params, output) -> {
            output.accept(ModItems.REINFORCED_CONCRETE.get());
          })
          .build());
}
