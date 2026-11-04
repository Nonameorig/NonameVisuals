package dev.noname.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.noname.hud.GameStats;
import dev.noname.module.Modules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
   @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
   private void noname$zoomWheel(long window, double horizontal, double vertical, CallbackInfo ci) {
      Minecraft mc = Minecraft.getInstance();
      if (window == mc.getWindow().handle() && mc.screen == null && Modules.zoom() != null && Modules.zoom().scroll(vertical)) {
         ci.cancel();
      }
   }

   @ModifyExpressionValue(
      method = "turnPlayer",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0)
   )
   private Object noname$zoomSensitivity(Object sensitivity) {
      return sensitivity instanceof Double value && Modules.zoom() != null ? Modules.zoom().sensitivity(value) : sensitivity;
   }

   @Inject(method = "onButton", at = @At("HEAD"))
   private void noname$countClick(long window, MouseButtonInfo info, int action, CallbackInfo ci) {
      Minecraft mc = Minecraft.getInstance();
      if (action == 1 && window == mc.getWindow().handle() && mc.screen == null) {
         GameStats.mousePressed(info.button());
      }
   }
}
