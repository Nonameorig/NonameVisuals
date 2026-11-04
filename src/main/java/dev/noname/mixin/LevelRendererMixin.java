package dev.noname.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import dev.noname.compat.Compat;
import dev.noname.module.Modules;
import dev.noname.module.impl.visual.SelfViewModule;
import dev.noname.module.impl.world.ChunkFadeModule;
import dev.noname.module.impl.world.SkyModule;
import dev.noname.render.world.WorldProjection;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
   @Inject(method = "renderLevel", at = @At("HEAD"))
   private void noname$rememberProjection(
      GraphicsResourceAllocator allocator,
      DeltaTracker deltaTracker,
      boolean renderOutline,
      Camera camera,
      Matrix4f view,
      Matrix4f projection,
      Matrix4f cullProjection,
      GpuBufferSlice fog,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      WorldProjection.set(projection, view);
   }

   @ModifyExpressionValue(method = "extractVisibleEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;isDetached()Z"))
   private boolean noname$renderSelf(boolean detached) {
      SelfViewModule self = Modules.selfView();
      return detached || self != null && self.showsSelf();
   }

   @ModifyExpressionValue(
      method = "compileSections",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0)
   )
   private Object noname$fadeDuration(Object seconds) {
      ChunkFadeModule fade = Modules.chunkFade();
      return fade != null && fade.active() && !Compat.shaderPackActive() ? fade.totalSeconds() : seconds;
   }

   @ModifyExpressionValue(method = "prepareChunkRenders", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher$RenderSection;getVisibility(J)F"))
   private float noname$fadeStyle(float visibility) {
      ChunkFadeModule fade = Modules.chunkFade();
      return fade != null && fade.active() && !Compat.shaderPackActive() ? fade.encode(visibility) : visibility;
   }

   @Inject(method = "addCloudsPass", at = @At("HEAD"), cancellable = true)
   private void noname$clouds(CallbackInfo ci) {
      SkyModule sky = Modules.sky();
      if (sky != null && sky.hideClouds()) {
         ci.cancel();
      }
   }

   @ModifyArg(
      method = "renderLevel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;addCloudsPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/CloudStatus;Lnet/minecraft/world/phys/Vec3;JFIF)V"
      ),
      index = 5
   )
   private int noname$cloudColor(int color) {
      SkyModule sky = Modules.sky();
      return sky != null && !Compat.shaderPackActive() ? sky.cloudColor(color) : color;
   }
}
