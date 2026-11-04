package dev.noname.render.gpu;

import dev.noname.nonamevisuals;
import java.util.ArrayList;
import java.util.List;


public final class GpuFrame {
   private static final List<Runnable> listeners = new ArrayList<>();
   private static long frame;

   private GpuFrame() {
   }

   public static long frame() {
      return frame;
   }

   public static void onEnd(Runnable action) {
      listeners.add(action);
   }

   public static void end() {
      frame++;

      try {
         nonameShader.endFrame();
         GuiDraw.endFrame();

         for (Runnable listener : listeners) {
            listener.run();
         }
      } catch (RuntimeException e) {
         nonamevisuals.LOGGER.error("[NonameVisuals] frame end failed", e);
      }
   }
}
