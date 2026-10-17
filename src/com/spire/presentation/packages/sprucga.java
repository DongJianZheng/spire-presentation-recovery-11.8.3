package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprucga extends sprggga {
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
         for (int i5 = k = rectangle.x; i5 < i; i5 = ++k) {
            for (int j4 = l = rectangle.y; j4 < j; j4 = ++l) {
               int i1;
               if (((i1 = this.spr_u2020_.getRGB(raster.getDataElements(k, l, object))) >> 24 & 0xFF) >= 128) {
                  int k1;
                  int i2;
                  WritableRaster writableraster1;
                  if (((k1 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l, object1))) >> 24 & 0xFF) > 25) {
                     i2 = i1 | ~k1 | 0xFF000000;
                     writableraster1 = writableraster;
                  } else {
                     int j2 = (((i1 & 0xFF0000) >> 16) + ((i1 & 0xFF00) >> 8) + (i1 & 0xFF)) / 3;
                     i2 = 16777215 | j2 << 24;
                     writableraster1 = writableraster;
                  }

                  writableraster1.setDataElements(k, l, this.spr_u201D_.getDataElements(i2 | 0xFF000000, object1));
               }
            }
         }
      } else {
         int l2;
         for (int k4 = k = rectangle.x; k4 < i; k4 = ++k) {
            for (int l4 = l2 = rectangle.y; l4 < j; l4 = ++l2) {
               int j1;
               int i3;
               if ((j1 = (i3 = this.spr_u2020_.getRGB(raster.getDataElements(k, l2, object))) >> 24 & 0xFF) != 0) {
                  int l1;
                  int j3;
                  if ((l1 = (j3 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l2, object1))) >> 24 & 0xFF) > 25) {
                     int k3 = i3 | ~j3;
                     float f = j1 / 255.0F;
                     float f12 = ((k3 & 0xFF0000) >> 16) / 255.0F * f;
                     float f1 = ((k3 & 0xFF00) >> 8) / 255.0F * f;
                     float f2 = (k3 & 0xFF) / 255.0F * f;
                     float f3 = l1 / 255.0F;
                     float f4 = ((j3 & 0xFF0000) >> 16) / 255.0F * f3;
                     float f5 = ((j3 & 0xFF00) >> 8) / 255.0F * f3;
                     float f6 = (j3 & 0xFF) / 255.0F * f3;
                     float f7 = 1.0F - f;
                     float f8 = f + f3 * f7;
                     float f9 = (f12 + f4 * f7) / f8;
                     float f10 = (f1 + f5 * f7) / f8;
                     float f11 = (f2 + f6 * f7) / f8;
                     int k2 = (Math.min(255, Math.round(f8 * 255.0F)) << 24)
                        + (Math.min(255, Math.round(f9 * 255.0F)) << 16)
                        + (Math.min(255, Math.round(f10 * 255.0F)) << 8)
                        + Math.min(255, Math.round(f11 * 255.0F));
                     writableraster.setDataElements(k, l2, this.spr_u201D_.getDataElements(k2, object1));
                  } else {
                     int l3 = (((i3 & 0xFF0000) >> 16) + ((i3 & 0xFF00) >> 8) + (i3 & 0xFF)) / 3 * j1 / 255;
                     int i4 = 16777215 | l3 << 24;
                     writableraster.setDataElements(k, l2, this.spr_u201D_.getDataElements(i4, object1));
                  }
               }
            }
         }
      }
   }

   public sprucga(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      super(colormodel, colormodel1, renderinghints);
   }
}
