package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Paint;
import java.awt.PaintContext;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;

public final class sprtxfa implements Paint {
   public int spr_u00B6_;
   private static final Color spr_u201C_ = new Color(0.0F, 0.0F, 0.0F, 0.0F);
   public Color spr_u2018_;
   public Color spr_u2020_;
   public static final ColorModel spr_u2026_ = ColorModel.getRGBdefault();
   public boolean spr_u203C_;
   public float spr_u201D_;
   public static final ColorModel spr_u2031_ = new DirectColorModel(24, 16711680, 65280, 255);

   public sprtxfa(int i, float f, Color color) {
      this(i, f, color, null);
   }

   @Override
   public PaintContext createContext(
      ColorModel colormodel, Rectangle rectangle, Rectangle2D rectangle2d, AffineTransform affinetransform, RenderingHints renderinghints
   ) {
      boolean flag = renderinghints.get(RenderingHints.KEY_INTERPOLATION) != RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
      if (colormodel == null || this.spr_u203C_ && !colormodel.hasAlpha()) {
         colormodel = this.spr_u203C_ ? spr_u2026_ : spr_u2031_;
      }

      AffineTransform affinetransform1 = AffineTransform.getScaleInstance(this.spr_u201D_, this.spr_u201D_);
      if (affinetransform != null) {
         affinetransform1.preConcatenate(affinetransform);
      }

      return new sprazfa(this.spr_u00B6_, this.spr_u2018_, this.spr_u2020_, colormodel, flag, affinetransform1);
   }

   public sprtxfa(int i, float f, Color color, Color color1) {
      if (color1 == null) {
         color1 = spr_u201C_;
      }

      if (color == null) {
         color = spr_u201C_;
      }

      if (color.getAlpha() < 255 || color1.getAlpha() < 255) {
         this.spr_u203C_ = true;
      }

      this.spr_u00B6_ = i;
      this.spr_u201D_ = f;
      this.spr_u2018_ = color;
      this.spr_u2020_ = color1;
   }

   @Override
   public int getTransparency() {
      return this.spr_u203C_ ? 3 : 1;
   }
}
