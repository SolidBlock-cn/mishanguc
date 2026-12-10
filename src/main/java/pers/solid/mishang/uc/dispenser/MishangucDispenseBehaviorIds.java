package pers.solid.mishang.uc.dispenser;

import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import pers.solid.mishang.uc.Mishanguc;

import java.util.List;

/**
 * @see DispenseBehaviorIds
 */
public interface MishangucDispenseBehaviorIds {
  ResourceKey<List<DispenseBehavior>> EXPLOSION = key("explosions");
  ResourceKey<List<DispenseBehavior>> GROWTH = key("growth");
  ResourceKey<List<DispenseBehavior>> ICE_SNOW = key("ice_snow");

  private static ResourceKey<List<DispenseBehavior>> key(final String id) {
    return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Mishanguc.id(id));
  }
}
