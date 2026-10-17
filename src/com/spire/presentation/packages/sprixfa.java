package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprixfa extends sprggga {
   @Override
   public void compose(Raster raster, Raster raster1, WritableRaster writableraster) {
      Rectangle rectangle = raster.getBounds().intersection(raster1.getBounds());
      Object object = this.spr_u2020_.getDataElements(0, null);
      Object object1 = this.spr_u201D_.getDataElements(0, null);
      int i = rectangle.x + rectangle.width;
      int j = rectangle.y + rectangle.height;

      int k;
      int l;
      for (int l2 = k = rectangle.x; l2 < i; l2 = ++k) {
         for (int k2 = l = rectangle.y; k2 < j; k2 = ++l) {
            int i1;
            int j1;
            if ((j1 = (i1 = this.spr_u2020_.getRGB(raster.getDataElements(k, l, object))) >> 24 & 0xFF) != 0) {
               int k1 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l, object1));
               int l1 = ~i1;
               int i2 = k1 >> 24 & 0xFF;
               float f = j1 / 255.0F;
               float f1 = ((l1 & 0xFF0000) >> 16) / 255.0F * f;
               float f2 = ((l1 & 0xFF00) >> 8) / 255.0F * f;
               float f3 = (l1 & 0xFF) / 255.0F * f;
               float f4 = i2 / 255.0F;
               float f5 = ((k1 & 0xFF0000) >> 16) / 255.0F * f4;
               float f6 = ((k1 & 0xFF00) >> 8) / 255.0F * f4;
               float f7 = (k1 & 0xFF) / 255.0F * f4;
               float f8 = 1.0F - f;
               float f9 = f + f4 * f8;
               float f10 = (f1 + f5 * f8) / f9;
               float f11 = (f2 + f6 * f8) / f9;
               float f12 = (f3 + f7 * f8) / f9;
               int j2 = (Math.min(255, Math.round(f9 * 255.0F)) << 24)
                  + (Math.min(255, Math.round(f10 * 255.0F)) << 16)
                  + (Math.min(255, Math.round(f11 * 255.0F)) << 8)
                  + Math.min(255, Math.round(f12 * 255.0F));
               writableraster.setDataElements(k, l, this.spr_u201D_.getDataElements(j2, object1));
            }
         }
      }
   }

   public sprixfa(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      super(colormodel, colormodel1, renderinghints);
   }
}
