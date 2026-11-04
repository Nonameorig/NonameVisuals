package dev.noname.gui;

import com.mojang.blaze3d.platform.NativeImage;
import dev.noname.nonamevisuals;
import dev.noname.render.ImageFiles;
import dev.noname.render.gpu.nonameTexture;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;


public final class Thumbnails {
   private static final Map<Path, Thumbnails.Thumbnail> CACHE = new HashMap<>();
   private static final Thumbnails.Thumbnail BROKEN = new Thumbnails.Thumbnail(null, 1, 1);

   private Thumbnails() {
   }

   public static Thumbnails.Thumbnail get(Path file) {
      Thumbnails.Thumbnail thumbnail = CACHE.computeIfAbsent(file, Thumbnails::load);
      return thumbnail == BROKEN ? null : thumbnail;
   }

   private static Thumbnails.Thumbnail load(Path file) {
      try {
         NativeImage image = ImageFiles.toNative(ImageFiles.read(file, 256));
         nonameTexture texture = new nonameTexture("thumbnail", image).filter(true, false);
         return new Thumbnails.Thumbnail(texture, image.getWidth(), image.getHeight());
      } catch (IOException | RuntimeException e) {
         nonamevisuals.LOGGER.warn("[NonameVisuals] cannot read picture {}", file, e);
         return BROKEN;
      }
   }

   public record Thumbnail(nonameTexture texture, int width, int height) {
   }
}
