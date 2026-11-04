package dev.noname.module.impl.visual;

import dev.noname.module.Category;
import dev.noname.module.Module;
import dev.noname.render.Backdrop;
import dev.noname.render.LiquidGlass;
import dev.noname.render.Surfaces;
import dev.noname.render.Theme;
import dev.noname.render.style.Corners;
import dev.noname.render.style.Glass;
import dev.noname.render.style.Paint;
import dev.noname.render.style.Shadow;
import dev.noname.setting.BoolSetting;
import dev.noname.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphics;


public final class GlassTooltipsModule extends Module {
   private final BoolSetting accentLine = this.add(new BoolSetting("accent_line", true));

   public GlassTooltipsModule() {
      super("glass_tooltips", Category.VISUALS, false);
   }

   @Override
   public int icon() {
      return 58741;
   }

   public void renderBackground(GuiGraphics g, int x, int y, int w, int h, int z) {
      Backdrop.capture();
      g.pose().pushMatrix();
      g.pose().translate(0.0F, 0.0F);
      float px = x - 4;
      float py = y - 4;
      float pw = w + 8;
      float ph = h + 8;
      Corners corners = Corners.themed(7.0F);
      Glass glass = Theme.glass().copy();
      glass.tint = Paint.solid(-938471402);
      glass.refraction = 4.0F;
      glass.bevel = 5.0F;
      Surfaces.shadow(g, px, py + 2.0F, pw, ph, corners, new Shadow(1610612736, 8.0F, 0.0F, 0.0F, 3.0F), 1.0F);
      LiquidGlass.draw(g, px, py, pw, ph, corners, glass, 1.0F);
      if (this.accentLine.isOn()) {
         int accent = Theme.accent();
         Surfaces.border(
            g, px, py, pw, ph, corners, 0.8F, Paint.linear(90.0F, ColorUtil.withAlpha(accent, 192), ColorUtil.withAlpha(Theme.accent2(), 64)), 1.0F
         );
      }

      g.pose().popMatrix();
   }
}
