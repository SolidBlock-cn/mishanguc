package pers.solid.mishang.uc.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import pers.solid.mishang.uc.item.IceSnowTool;

public class IceSnowDispenseBehavior implements DispenseBehavior {
  public static final IceSnowDispenseBehavior INSTANCE = new IceSnowDispenseBehavior();
  public static final MapCodec<IceSnowDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

  private IceSnowDispenseBehavior() {
  }

  @Override
  public DispenseResult execute(BlockSource source, ItemStack dispensed) {
    return DispenseResult.success(IceSnowTool.dispense(source, dispensed));
  }

  @Override
  public MapCodec<? extends DispenseBehavior> codec() {
    return CODEC;
  }
}
