package dev.noname.mixin;

import dev.noname.module.Modules;
import dev.noname.module.impl.hud.GlassBossbarModule;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(BossHealthOverlay.class)
public abstract class BossHealthOverlayMixin {
   @Shadow
   @Final
   Map<UUID, LerpingBossEvent> events;
   @Unique
   private float noname$shift;

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void noname$glassBossbar(GuiGraphics guiGraphics, CallbackInfo ci) {
      GlassBossbarModule bossbar = Modules.glassBossbar();
      if (bossbar != null && bossbar.isEnabled()) {
         bossbar.render(guiGraphics, this.events.values());
         ci.cancel();
      } else {
         this.noname$shift = Modules.island() != null && !this.events.isEmpty()
            ? Math.max(0.0F, Modules.island().reservedTop(guiGraphics.guiWidth()) - 7.0F)
            : 0.0F;
         if (this.noname$shift > 0.0F) {
            guiGraphics.pose().pushMatrix();
            guiGraphics.pose().translate(0.0F, this.noname$shift);
         }
      }
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void noname$restoreBossbar(GuiGraphics guiGraphics, CallbackInfo ci) {
      if (this.noname$shift > 0.0F) {
         guiGraphics.pose().popMatrix();
         this.noname$shift = 0.0F;
      }
   }
}
