package pers.solid.mishang.uc.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import pers.solid.mishang.uc.item.ExplosionToolItem;

public class ExplosionDispenseBehavior implements DispenseBehavior {
  public static final ExplosionDispenseBehavior INSTANCE = new ExplosionDispenseBehavior();
  public static final MapCodec<ExplosionDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

  private ExplosionDispenseBehavior() {
  }

  @Override
  public DispenseResult execute(BlockSource source, ItemStack dispensed) {
    return DispenseResult.success(ExplosionToolItem.dispense(source, dispensed));
  }

  @Override
  public MapCodec<? extends DispenseBehavior> codec() {
    return CODEC;
  }
}
