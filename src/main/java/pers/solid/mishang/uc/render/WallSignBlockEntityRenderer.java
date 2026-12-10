package pers.solid.mishang.uc.render;

import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.joml.Matrix4f;
import pers.solid.mishang.uc.block.WallSignBlock;
import pers.solid.mishang.uc.blockentity.WallSignBlockEntity;
import pers.solid.mishang.uc.blocks.WallSignBlocks;
import pers.solid.mishang.uc.text.TextContext;

import java.util.Collection;

@Environment(EnvType.CLIENT)
public class WallSignBlockEntityRenderer<T extends WallSignBlockEntity> implements BlockEntityRenderer<T, WallSignBlockEntityRenderState> {

  /**
   * 这个集合中的方块，在渲染时是视为没有厚度的，直接渲染在靠墙的位置，而不是离墙 1 格的位置。
   */
  private static final @Unmodifiable Collection<Block> INVISIBLE_BLOCKS =
      ImmutableSet.of(WallSignBlocks.INVISIBLE_WALL_SIGN, WallSignBlocks.INVISIBLE_GLOWING_WALL_SIGN);
  private static final int OUTLINE_COLOR_GLOWING = ARGB.colorFromFloat(0.9f, 0.9f, 0.8f, 0.3f);
  private static final int OUTLINE_COLOR_ORDINAL = ARGB.colorFromFloat(0.9f, 0.3f, 0.8f, 0.9f);

  private final BlockEntityRendererProvider.Context ctx;

  public WallSignBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {
    this.ctx = ctx;
  }

  @Override
  public WallSignBlockEntityRenderState createRenderState() {
    return new WallSignBlockEntityRenderState();
  }

  @Override
  public void extractRenderState(T blockEntity, WallSignBlockEntityRenderState state, float tickProgress, Vec3 cameraPos, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
    BlockEntityRenderer.super.extractRenderState(blockEntity, state, tickProgress, cameraPos, crumblingOverlay);
    state.textContexts = blockEntity.textContexts;
    state.glowing = blockEntity.glowing;
    state.height = blockEntity.getHeight();
    final BlockState blockState = blockEntity.getBlockState();
    state.voxelShape = blockState.getShape(blockEntity.getLevel(), state.blockPos, CollisionContext.of(Minecraft.getInstance().player));
    state.face = blockState.getValue(WallSignBlock.FACE);
    state.facing = blockState.getValue(WallSignBlock.FACING);
    state.invisible = INVISIBLE_BLOCKS.contains(blockState.getBlock());
    state.isGlowingBlock = blockState.is(WallSignBlocks.INVISIBLE_GLOWING_WALL_SIGN);
  }

  @Override
  public void submit(WallSignBlockEntityRenderState state, PoseStack matrices, SubmitNodeCollector queue, CameraRenderState cameraState) {
    final BlockPos pos = state.blockPos;
    // 若方块为隐形方块，且玩家手中拿着该方块，则显示该方块轮廓。
    final LocalPlayer player = Minecraft.getInstance().player;
    if (state.invisible && player != null) {
      final Item mainHandStackItem = player.getMainHandItem().getItem();
      if (mainHandStackItem instanceof final BlockItem blockItem
          && INVISIBLE_BLOCKS.contains(blockItem.getBlock())) {
        boolean glowing = state.isGlowingBlock;
        final RenderType outlineRenderType = Minecraft.getInstance().gameRenderer.useImprovedTransparency() ? RenderTypes.linesTranslucentNoDepthWrite() : RenderTypes.linesTranslucent();
        queue.submitShapeOutline(
            matrices,
            state.voxelShape,
            outlineRenderType,
            glowing ? OUTLINE_COLOR_GLOWING : OUTLINE_COLOR_ORDINAL,
            Minecraft.getInstance().getWindow().getAppropriateLineWidth(),
            true
        );
      }
    }

    matrices.translate(0.5, 0.5, 0.5);
    final Direction facing = state.facing;
    final AttachFace face = state.face;
    matrices.mulPose(new Matrix4f()
        .rotateY(Mth.DEG_TO_RAD * -facing.toYRot())
        .rotateX(
            face == AttachFace.CEILING ? Mth.HALF_PI : face == AttachFace.FLOOR ? -Mth.HALF_PI : 0));
    if (face != AttachFace.WALL) {
      matrices.mulPose(new Matrix4f().rotateZ(Mth.PI));
    }
    matrices.scale(1 / 16f, -1 / 16f, 1 / 16f);
    matrices.translate(0, 0, (state.invisible ? -8 : -7) + .0125);
    for (TextContext textContext : state.textContexts) {
      textContext.draw(
          ctx.font(), matrices, queue, state.glowing ? 15728880 : state.lightCoords, 16, state.height);
    }
  }
}
