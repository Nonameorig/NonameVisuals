package dev.noname.gui.screen;

import dev.noname.module.impl.ScreensModule;
import dev.noname.render.Theme;
import dev.noname.render.font.BitmapText;
import dev.noname.render.font.Fonts;
import dev.noname.render.font.SdfFont;
import net.minecraft.client.gui.GuiGraphics;


public final class nonameSplash {
   public static final int BACKGROUND = -15987696;
   private static final BitmapText WORDMARK = new BitmapText("unbounded-bold", "splash");
   private static boolean failed;

   private nonameSplash() {
   }

   public static boolean active() {
      return !failed && ScreensModule.loadingScreen();
   }

   public static void draw(GuiGraphics g, float alpha, float progress) {
      try {
         int width = g.guiWidth();
         int height = g.guiHeight();
         float logoW = Math.clamp(Math.min(width * 0.1F, height * 0.16F), 22.0F, 84.0F);
         float logoH = logoW * 1.34F;
         float textSize = logoW * 0.3F;
         float blockH = logoH + logoW * 0.34F + textSize;
         float top = height * 0.47F - blockH / 2.0F;
         SdfFont icons = Fonts.icons();
         if (icons != null) {
            icons.drawIcon(g, 57922, width / 2.0F, top + logoH / 2.0F, logoW * 0.8F, Theme.accent());
         }
         WORDMARK.drawCentered(g, "NonameVisuals", width / 2.0F, top + logoH + logoW * 0.34F, textSize, 0.3F, -855307, alpha);
      } catch (RuntimeException e) {
         failed = true;
         ScreensModule.crashed(e);
      }
   }
}
