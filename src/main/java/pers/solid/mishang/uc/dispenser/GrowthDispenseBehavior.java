package pers.solid.mishang.uc.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import pers.solid.mishang.uc.item.GrowthToolItem;

public class GrowthDispenseBehavior implements DispenseBehavior {
  public static final GrowthDispenseBehavior INSTANCE = new GrowthDispenseBehavior();
  public static final MapCodec<GrowthDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

  private GrowthDispenseBehavior() {
  }

  @Override
  public DispenseResult execute(BlockSource source, ItemStack dispensed) {
    return DispenseResult.success(GrowthToolItem.dispense(source, dispensed));
  }

  @Override
  public MapCodec<? extends DispenseBehavior> codec() {
    return CODEC;
  }
}
