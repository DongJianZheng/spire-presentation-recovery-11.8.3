package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprwyfa extends sprggga {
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
         for (int k5 = k = rectangle.x; k5 < i; k5 = ++k) {
            for (int l4 = l = rectangle.y; l4 < j; l4 = ++l) {
               int i1;
               if (((i1 = this.spr_u2020_.getRGB(raster.getDataElements(k, l, object))) >> 24 & 0xFF) >= 128) {
                  int k1;
                  int i2;
                  WritableRaster writableraster1;
                  if (((k1 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l, object1))) >> 24 & 0xFF) > 25) {
                     i2 = ~i1 & k1 | 0xFF000000;
                     writableraster1 = writableraster;
                  } else {
                     int j2 = (((i1 & 0xFF0000) >> 16) + ((i1 & 0xFF00) >> 8) + (i1 & 0xFF)) / 3;
                     int k2 = 255 - (0xFF & ~j2);
                     i2 = 0 | k2 << 24;
                     writableraster1 = writableraster;
                  }

                  writableraster1.setDataElements(k, l, this.spr_u201D_.getDataElements(i2, object1));
               }
            }
         }
      } else {
         int i3;
         for (int i5 = k = rectangle.x; i5 < i; i5 = ++k) {
            for (int j5 = i3 = rectangle.y; j5 < j; j5 = ++i3) {
               int j1;
               int j3;
               if ((j1 = (j3 = this.spr_u2020_.getRGB(raster.getDataElements(k, i3, object))) >> 24 & 0xFF) != 0) {
                  int l1;
                  int k3;
                  if ((l1 = (k3 = this.spr_u201D_.getRGB(raster1.getDataElements(k, i3, object1))) >> 24 & 0xFF) > 25) {
                     int l3 = ~j3 & k3;
                     float f11 = j1 / 255.0F;
                     float f12 = ((l3 & 0xFF0000) >> 16) / 255.0F * f11;
                     float f = ((l3 & 0xFF00) >> 8) / 255.0F * f11;
                     float f1 = (l3 & 0xFF) / 255.0F * f11;
                     float f2 = l1 / 255.0F;
                     float f3 = ((k3 & 0xFF0000) >> 16) / 255.0F * f2;
                     float f4 = ((k3 & 0xFF00) >> 8) / 255.0F * f2;
                     float f5 = (k3 & 0xFF) / 255.0F * f2;
                     float f6 = 1.0F - f11;
                     float f7 = f11 + f2 * f6;
                     float f8 = (f12 + f3 * f6) / f7;
                     float f9 = (f + f4 * f6) / f7;
                     float f10 = (f1 + f5 * f6) / f7;
                     int l2 = (Math.min(255, Math.round(f7 * 255.0F)) << 24)
                        + (Math.min(255, Math.round(f8 * 255.0F)) << 16)
                        + (Math.min(255, Math.round(f9 * 255.0F)) << 8)
                        + Math.min(255, Math.round(f10 * 255.0F));
                     writableraster.setDataElements(k, i3, this.spr_u201D_.getDataElements(l2, object1));
                  } else {
                     int i4 = (((j3 & 0xFF0000) >> 16) + ((j3 & 0xFF00) >> 8) + (j3 & 0xFF)) / 3;
                     int j4 = (255 - (0xFF & ~i4)) * j1 / 255;
                     int k4 = 0 | j4 << 24;
                     writableraster.setDataElements(k, i3, this.spr_u201D_.getDataElements(k4, object1));
                  }
               }
            }
         }
      }
   }

   public sprwyfa(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      super(colormodel, colormodel1, renderinghints);
   }
}
