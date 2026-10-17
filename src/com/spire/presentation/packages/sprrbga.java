package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprrbga extends sprggga {
   public sprrbga(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      super(colormodel, colormodel1, renderinghints);
   }

   @Override
   public void compose(Raster raster, Raster raster1, WritableRaster writableraster) {
      Rectangle rectangle = raster.getBounds().intersection(raster1.getBounds());
      Object object = this.spr_u2020_.getDataElements(0, null);
      Object object1 = this.spr_u201D_.getDataElements(0, null);
      int i = rectangle.x + rectangle.width;
      int j = rectangle.y + rectangle.height;
      int k;
      if (this.spr_u203C_) {
         int l;
         for (int i4 = k = rectangle.x; i4 < i; i4 = ++k) {
            for (int j3 = l = rectangle.y; j3 < j; j3 = l) {
               int i1 = this.spr_u2020_.getRGB(raster.getDataElements(k, l, object));
               int k1;
               if ((k1 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l, object1)) ^ i1) != 0) {
                  k1 |= -16777216;
               }

               writableraster.setDataElements(k, l++, this.spr_u201D_.getDataElements(k1, object1));
            }
         }
      } else {
         int k2;
         for (int k3 = k = rectangle.x; k3 < i; k3 = ++k) {
            for (int l3 = k2 = rectangle.y; l3 < j; l3 = ++k2) {
               int j1;
               int l2;
               if ((j1 = (l2 = this.spr_u2020_.getRGB(raster.getDataElements(k, k2, object))) >> 24 & 0xFF) >= 128 && (l2 & 16777215) != 0) {
                  int i3 = this.spr_u201D_.getRGB(raster1.getDataElements(k, k2, object1));
                  int l1 = l2 ^ i3;
                  int i2 = i3 >> 24 & 0xFF;
                  float f = j1 / 255.0F;
                  float f1 = ((l1 & 0xFF0000) >> 16) / 255.0F * f;
                  float f2 = ((l1 & 0xFF00) >> 8) / 255.0F * f;
                  float f3 = (l1 & 0xFF) / 255.0F * f;
                  float f4 = i2 / 255.0F;
                  float f5 = ((i3 & 0xFF0000) >> 16) / 255.0F * f4;
                  float f6 = ((i3 & 0xFF00) >> 8) / 255.0F * f4;
                  float f7 = (i3 & 0xFF) / 255.0F * f4;
                  float f8 = 1.0F - f;
                  float f9 = f + f4 * f8;
                  float f10 = (f1 + f5 * f8) / f9;
                  float f11 = (f2 + f6 * f8) / f9;
                  float f12 = (f3 + f7 * f8) / f9;
                  int j2 = (Math.min(255, Math.round(f9 * 255.0F)) << 24)
                     + (Math.min(255, Math.round(f10 * 255.0F)) << 16)
                     + (Math.min(255, Math.round(f11 * 255.0F)) << 8)
                     + Math.min(255, Math.round(f12 * 255.0F));
                  writableraster.setDataElements(k, k2, this.spr_u201D_.getDataElements(j2, object1));
               }
            }
         }
      }
   }
}
