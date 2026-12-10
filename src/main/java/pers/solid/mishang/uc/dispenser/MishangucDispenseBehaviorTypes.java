package pers.solid.mishang.uc.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import pers.solid.mishang.uc.Mishanguc;

public final class MishangucDispenseBehaviorTypes {
  private MishangucDispenseBehaviorTypes() {
  }

  private static <T extends DispenseBehavior> void register(String name, MapCodec<T> codec) {
    Registry.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, Mishanguc.id(name), codec);
  }

  public static void init() {
    register("explosion", ExplosionDispenseBehavior.CODEC);
    register("growth", GrowthDispenseBehavior.CODEC);
    register("ice_snow", IceSnowDispenseBehavior.CODEC);
  }
}
