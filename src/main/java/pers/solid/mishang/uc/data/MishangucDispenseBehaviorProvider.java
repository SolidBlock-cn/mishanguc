package pers.solid.mishang.uc.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import pers.solid.mishang.uc.dispenser.ExplosionDispenseBehavior;
import pers.solid.mishang.uc.dispenser.GrowthDispenseBehavior;
import pers.solid.mishang.uc.dispenser.IceSnowDispenseBehavior;
import pers.solid.mishang.uc.dispenser.MishangucDispenseBehaviorIds;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MishangucDispenseBehaviorProvider extends FabricDynamicRegistryProvider {
  public MishangucDispenseBehaviorProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void configure(HolderLookup.Provider registries, Entries entries) {
    entries.add(MishangucDispenseBehaviorIds.EXPLOSION, List.of(ExplosionDispenseBehavior.INSTANCE));
    entries.add(MishangucDispenseBehaviorIds.GROWTH, List.of(GrowthDispenseBehavior.INSTANCE));
    entries.add(MishangucDispenseBehaviorIds.ICE_SNOW, List.of(IceSnowDispenseBehavior.INSTANCE));
  }

  @Override
  public String getName() {
    return "Dispense Behaviors (Mishang Urban Construction)";
  }
}
