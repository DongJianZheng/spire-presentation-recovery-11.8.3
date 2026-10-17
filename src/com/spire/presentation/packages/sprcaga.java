package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.PaintContext;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.image.Raster;
import java.lang.ref.WeakReference;

public class sprcaga implements PaintContext {
   public static ColorModel spr_u2022_ = new DirectColorModel(24, 16711680, 65280, 255);
   public static WeakReference spr_u00AE_;
   public double spr_u00A9_;
   public ColorModel spr_u2019_;
   public static ColorModel spr_u00B6_ = new DirectColorModel(24, 255, 65280, 16711680);
   public double spr_u201C_;
   public boolean spr_u2018_;
   public static ColorModel spr_u2020_;
   public double spr_u2026_;
   public double spr_u203C_;
   public Raster spr_u201D_;
   public int[] spr_u2031_;

   @Override
   public void dispose() {
      if (this.spr_u201D_ != null) {
         spr_u258D__u2046__uFEFF__u2014_/* $VF was: spr▍⁆﻿— */(this.spr_u2019_, this.spr_u201D_);
         this.spr_u201D_ = null;
      }
   }

   public static synchronized Raster spr_u2023__u2046__uFEFF__u2014_/* $VF was: spr‣⁆﻿— */(ColorModel colormodel, int i, int j) {
      Raster raster;
      if (colormodel == spr_u2020_ && spr_u00AE_ != null && (raster = (Raster)spr_u00AE_.get()) != null && raster.getWidth() >= i && raster.getHeight() >= j) {
         spr_u00AE_ = null;
         return raster;
      } else {
         return colormodel.createCompatibleWritableRaster(i, j);
      }
   }

   public void spr_u2509__u2046__uFEFF__u2014_/* $VF was: spr┉⁆﻿— */(int[] aint, int i, int j, int k, int l, double d0, double d1, double d2) {
      while (--l >= 0) {
         double d3 = d0;
         int i1 = k;
         if (d3 <= 0.0) {
            int j1 = this.spr_u2031_[0];

            do {
               aint[i++] = j1;
               i1--;
               d3 += d1;
            } while (i1 > 0 && d3 <= 0.0);
         }

         for (double d4 = d3; d4 < 1.0; d4 = d3 += d1) {
            if (--i1 < 0) {
               break;
            }

            aint[i++] = this.spr_u2031_[(int)(d3 * 256.0)];
         }

         if (i1 > 0) {
            int k1 = this.spr_u2031_[256];

            do {
               int l1 = i++;
               i1--;
               aint[l1] = k1;
            } while (i1 > 0);
         }

         i += j;
         d0 += d2;
      }
   }

   @Override
   public ColorModel getColorModel() {
      return this.spr_u2019_;
   }

   @Override
   public Raster getRaster(int i, int j, int k, int l) {
      double d0 = (i - this.spr_u2026_) * this.spr_u201C_ + (j - this.spr_u203C_) * this.spr_u00A9_;
      Raster raster = this.spr_u201D_;
      if (this.spr_u201D_ == null || raster.getWidth() < k || raster.getHeight() < l) {
         this.spr_u201D_ = raster = spr_u2023__u2046__uFEFF__u2014_/* $VF was: spr‣⁆﻿— */(this.spr_u2019_, k, l);
      }

      spragga spragga = new spragga(
         raster.getSampleModel(),
         raster.getDataBuffer(),
         new Rectangle(0, 0, raster.getSampleModel().getWidth(), raster.getSampleModel().getHeight()),
         new Point(0, 0),
         raster
      );
      int i1 = spragga.spr_u2556__u2046__uFEFF__u2014_/* $VF was: spr╖⁆﻿— */(0);
      int j1 = spragga.spr_u2584__u2020__uFEFF__u2014_/* $VF was: spr▄†﻿— */() - k;
      int[] aint = spragga.spr_u257E__u2540_/* $VF was: spr╾╀ */();
      if (this.spr_u2018_) {
         this.spr_u250B__u2046__uFEFF__u2014_/* $VF was: spr┋⁆﻿— */(aint, i1, j1, k, l, d0, this.spr_u201C_, this.spr_u00A9_);
         return raster;
      } else {
         this.spr_u2509__u2046__uFEFF__u2014_/* $VF was: spr┉⁆﻿— */(aint, i1, j1, k, l, d0, this.spr_u201C_, this.spr_u00A9_);
         return raster;
      }
   }

   public static synchronized void spr_u258D__u2046__uFEFF__u2014_/* $VF was: spr▍⁆﻿— */(ColorModel colormodel, Raster raster) {
      Raster raster1;
      if (spr_u00AE_ != null && (raster1 = (Raster)spr_u00AE_.get()) != null) {
         int i = raster1.getWidth();
         int j = raster1.getHeight();
         int k = raster.getWidth();
         int l = raster.getHeight();
         if (i >= k && j >= l) {
            return;
         }

         if (i * j >= k * l) {
            return;
         }
      }

      spr_u2020_ = colormodel;
      spr_u00AE_ = new WeakReference<>(raster);
   }

   public sprcaga(ColorModel colormodel, Point2D point2d, Point2D point2d1, AffineTransform affinetransform, Color color, Color color1, boolean i) {
      Double d0 = new Double(1.0, 0.0);
      Double d1 = new Double(0.0, 1.0);

      Point2D point2d3;
      label66: {
         try {
            AffineTransform affinetransform1 = affinetransform.createInverse();
            affinetransform1.deltaTransform(d0, d0);
            affinetransform1.deltaTransform(d1, d1);
         } catch (NoninvertibleTransformException noninvertibletransformexception) {
            point2d3 = point2d1;
            d0.setLocation(0.0, 0.0);
            d1.setLocation(0.0, 0.0);
            break label66;
         }

         point2d3 = point2d1;
      }

      double d4 = point2d3.getX() - point2d.getX();
      double d2 = point2d1.getY() - point2d.getY();
      double d3;
      AffineTransform affinetransform2;
      if ((d3 = d4 * d4 + d2 * d2) <= java.lang.Double.MIN_VALUE) {
         affinetransform2 = affinetransform;
         this.spr_u201C_ = 0.0;
         this.spr_u00A9_ = 0.0;
      } else {
         this.spr_u201C_ = (d0.getX() * d4 + d0.getY() * d2) / d3;
         this.spr_u00A9_ = (d1.getX() * d4 + d1.getY() * d2) / d3;
         if (i) {
            this.spr_u201C_ %= 1.0;
            affinetransform2 = affinetransform;
            this.spr_u00A9_ %= 1.0;
         } else {
            if (this.spr_u201C_ < 0.0) {
               point2d = point2d1;
               Color color2 = color;
               color = color1;
               color1 = color2;
               this.spr_u201C_ = -this.spr_u201C_;
               this.spr_u00A9_ = -this.spr_u00A9_;
            }

            affinetransform2 = affinetransform;
         }
      }

      Point2D point2d2 = affinetransform2.transform(point2d, null);
      this.spr_u2026_ = point2d2.getX();
      this.spr_u203C_ = point2d2.getY();
      this.spr_u2018_ = (boolean)i;
      int j = color.getRGB();
      int k = color1.getRGB();
      int l = j >> 24 & 0xFF;
      int i1 = j >> 16 & 0xFF;
      int j1 = j >> 8 & 0xFF;
      int k1 = j & 0xFF;
      int l1 = (k >> 24 & 0xFF) - l;
      int i2 = (k >> 16 & 0xFF) - i1;
      int j2 = (k >> 8 & 0xFF) - j1;
      int k2 = (k & 0xFF) - k1;
      if (l == 255 && l1 == 0) {
         this.spr_u2019_ = spr_u2022_;
         DirectColorModel directcolormodel;
         int l2;
         if (colormodel instanceof DirectColorModel
            && ((l2 = (directcolormodel = (DirectColorModel)colormodel).getAlphaMask()) == 0 || l2 == 255)
            && directcolormodel.getRedMask() == 255
            && directcolormodel.getGreenMask() == 65280
            && directcolormodel.getBlueMask() == 16711680) {
            int k3 = i1;
            this.spr_u2019_ = spr_u00B6_;
            i1 = k1;
            k1 = k3;
            int l3 = i2;
            i2 = k2;
            k2 = l3;
         }
      } else {
         this.spr_u2019_ = ColorModel.getRGBdefault();
      }

      int[] aint = new int[i ? 513 : 257];
      boolean flag = true;
      this.spr_u2031_ = aint;

      int j3;
      for (int i4 = j3 = 0; i4 <= 256; i4 = ++j3) {
         float f = j3 / 256.0F;
         int i3 = (int)(l + l1 * f) << 24 | (int)(i1 + i2 * f) << 16 | (int)(j1 + j2 * f) << 8 | (int)(k1 + k2 * f);
         this.spr_u2031_[j3] = i3;
         if (i) {
            this.spr_u2031_[512 - j3] = i3;
         }
      }
   }

   public void spr_u250B__u2046__uFEFF__u2014_/* $VF was: spr┋⁆﻿— */(int[] aint, int i, int j, int k, int l, double d0, double d1, double d2) {
      double d3;
      int i1 = (int)((d3 = d0 % 2.0) * 1.0737418E9F) << 1;
      int j1 = (int)(-d1 * -2.1474836E9F);

      for (int k1 = (int)(-d2 * -2.1474836E9F); --l >= 0; i1 += k1) {
         int l1 = i1;

         int i2;
         for (int j2 = i2 = k; j2 > 0; j2 = i2) {
            aint[i++] = this.spr_u2031_[l1 >>> 23];
            i2--;
            l1 += j1;
         }

         i += j;
      }
   }
}
