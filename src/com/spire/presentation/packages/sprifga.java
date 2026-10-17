package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprifga extends sprggga {
   public sprifga(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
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
         for (int i5 = k = rectangle.x; i5 < i; i5 = ++k) {
            for (int j4 = l = rectangle.y; j4 < j; j4 = l) {
               int i1 = this.spr_u2020_.getRGB(raster.getDataElements(k, l, object));
               int j1;
               int k1;
               WritableRaster writableraster1;
               if ((j1 = this.spr_u201D_.getRGB(raster1.getDataElements(k, l, object1))) == 0) {
                  k1 = i1;
                  writableraster1 = writableraster;
               } else {
                  k1 = j1 & i1;
                  writableraster1 = writableraster;
               }

               int j5 = l;
               int k5 = k1 | 0xFF000000;
               l++;
               writableraster1.setDataElements(k, j5, this.spr_u201D_.getDataElements(k5, object1));
            }
         }
      } else {
         int k2;
         for (int k4 = k = rectangle.x; k4 < i; k4 = ++k) {
            for (int l4 = k2 = rectangle.y; l4 < j; l4 = ++k2) {
               int l2;
               int i3;
               if ((i3 = (l2 = this.spr_u2020_.getRGB(raster.getDataElements(k, k2, object))) >> 24 & 0xFF) != 0) {
                  int l1;
                  int j3;
                  if ((l1 = (j3 = this.spr_u201D_.getRGB(raster1.getDataElements(k, k2, object1))) >> 24 & 0xFF) > 25) {
                     int i2 = l2 & j3;
                     float f = i3 / 255.0F;
                     float f1 = ((i2 & 0xFF0000) >> 16) / 255.0F * f;
                     float f2 = ((i2 & 0xFF00) >> 8) / 255.0F * f;
                     float f3 = (i2 & 0xFF) / 255.0F * f;
                     float f4 = l1 / 255.0F;
                     float f5 = ((j3 & 0xFF0000) >> 16) / 255.0F * f4;
                     float f6 = ((j3 & 0xFF00) >> 8) / 255.0F * f4;
                     float f7 = (j3 & 0xFF) / 255.0F * f4;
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
                  } else {
                     int k3 = (((l2 & 0xFF0000) >> 16) + ((l2 & 0xFF00) >> 8) + (l2 & 0xFF)) / 3;
                     int l3 = (255 - k3) * i3 / 255;
                     int i4 = 0 | l3 << 24;
                     writableraster.setDataElements(k, k2, this.spr_u201D_.getDataElements(i4, object1));
                  }
               }
            }
         }
      }
   }
}
