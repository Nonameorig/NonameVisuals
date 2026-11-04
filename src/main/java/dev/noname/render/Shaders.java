package dev.noname.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.noname.render.gpu.nonameShader;


public final class Shaders {
   private static final VertexFormat.Mode QUADS = VertexFormat.Mode.QUADS;
   private static final nonameShader SURFACE = nonameShader.create("surface", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader LIQUID_GLASS = nonameShader.create("liquid_glass", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader TEXT = nonameShader.create("sdf_text", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader KAWASE_DOWN = nonameShader.create("kawase_down", DefaultVertexFormat.POSITION, QUADS);
   private static final nonameShader KAWASE_UP = nonameShader.create("kawase_up", DefaultVertexFormat.POSITION, QUADS);
   private static final nonameShader ROUNDED_IMAGE = nonameShader.create("rounded_image", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader CHARACTER = nonameShader.create("character", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader POST_GRADE = nonameShader.create("post_grade", DefaultVertexFormat.POSITION, QUADS);
   private static final nonameShader SOFT_SPRITE = nonameShader.create("soft_sprite", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader GLOW_COMPOSITE = nonameShader.create("glow_composite", DefaultVertexFormat.POSITION, QUADS);
   private static final nonameShader SILHOUETTE = nonameShader.create("silhouette", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader BLACK_HOLE = nonameShader.create("black_hole", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);
   private static final nonameShader NEBULA = nonameShader.create("nebula", DefaultVertexFormat.POSITION_TEX_COLOR, QUADS);

   private Shaders() {
   }

   public static void register() {
   }

   public static nonameShader softSprite() {
      return SOFT_SPRITE;
   }

   public static nonameShader silhouette() {
      return SILHOUETTE;
   }

   public static nonameShader glowComposite() {
      return GLOW_COMPOSITE;
   }

   public static nonameShader surface() {
      return SURFACE;
   }

   public static nonameShader liquidGlass() {
      return LIQUID_GLASS;
   }

   public static nonameShader text() {
      return TEXT;
   }

   public static nonameShader kawaseDown() {
      return KAWASE_DOWN;
   }

   public static nonameShader character() {
      return CHARACTER;
   }

   public static nonameShader roundedImage() {
      return ROUNDED_IMAGE;
   }

   public static nonameShader postGrade() {
      return POST_GRADE;
   }

   public static nonameShader kawaseUp() {
      return KAWASE_UP;
   }

   public static nonameShader blackHole() {
      return BLACK_HOLE;
   }

   public static nonameShader nebula() {
      return NEBULA;
   }
}
