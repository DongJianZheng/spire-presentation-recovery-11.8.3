package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhrda;
import com.spire.presentation.packages.sprjea;
import com.spire.presentation.packages.sprlea;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprudga;
import com.spire.presentation.packages.spruuda;
import com.spire.presentation.packages.sprxqda;
import java.util.Iterator;

public final class sprorda implements sprjea {
   private static final int spr_u2328_ = 11;
   private float spr_u232E_;
   private static final float spr_u222B_ = 0.015258789F;
   private float spr_u21C6_;
   private final float[] spr_u06E9_;
   public static final int spr_u233A_ = 3;
   private float spr_u222C_;
   private final float[] spr_u2326_;
   private static final int spr_u2243_ = 1;
   private float spr_u2327_;
   private final sprlea spr_u232B_;
   private final float spr_u2339_;
   private float spr_u21A0_;
   private float spr_u233B_;
   private final float[][] spr_u224C_ = new float[3][2];
   private final float[] spr_u232D_;
   public static final int spr_u222E_ = 0;
   private float spr_u232C_;
   private sprsuja spr_u224B_;
   private final float spr_uFE34_;
   private sprsuja spr_u2042_;
   public static final int spr_u2030_ = 1;
   private final int spr_uFE3C_;
   private float spr_u2023_;
   private float spr_u2013_;
   private static final int spr_uFEFF__u2014_ = 0;
   private final sprjea spr_u00AC_;
   private sprsuja spr_uFE3B_;
   private sprsuja spr_u203B_;
   public static final int spr_u00A7_ = 2;
   private int spr_u2046_;
   private int spr_u2122_;
   private final float[] spr_u2021_;
   public static final int spr_u2022_ = 0;
   public static final int spr_u00AE_ = 2;
   private final float[] spr_u00A9_;
   private float spr_u2019_;
   private sprsuja spr_u00B6_;
   private float spr_u201C_;
   private static final int spr_u2018_ = 2;
   private int spr_u2020_;
   private sprsuja spr_u2026_;
   private static sprhrda spr_u203C_ = new sprhrda();
   private float spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2509__u2018_/* $VF was: spr┉‘ */() {
      this.spr_u232B_.spr_u2503__u2019_/* $VF was: spr┃’ */(this.spr_u00B6_, this.spr_u2026_, this.spr_u2042_, this.spr_u224B_, this.spr_u203B_, this.spr_uFE3B_);
      this.spr_u00B6_ = this.spr_u2026_ = null;
      this.spr_u2042_ = this.spr_u224B_ = null;
      this.spr_u203B_ = this.spr_uFE3B_ = null;
      this.spr_u00AC_.spr_u2509__u2018_/* $VF was: spr┉‘ */();
      this.spr_u2122_ = 2;
   }

   @Override
   public void spr_u257D__u2018_/* $VF was: spr╽‘ */(float f, float f1, float f2, float f3) {
      this.spr_u2326_[0] = this.spr_u222C_;
      this.spr_u2326_[1] = this.spr_u21C6_;
      this.spr_u2326_[2] = f;
      this.spr_u2326_[3] = f1;
      this.spr_u2326_[4] = f2;
      this.spr_u2326_[5] = f3;
      float f4 = this.spr_u2326_[4];
      float f5 = this.spr_u2326_[5];
      float f6 = this.spr_u2326_[2] - this.spr_u2326_[0];
      float f7 = this.spr_u2326_[3] - this.spr_u2326_[1];
      float f8 = this.spr_u2326_[4] - this.spr_u2326_[2];
      float f9 = this.spr_u2326_[5] - this.spr_u2326_[3];
      if (f6 == 0.0F && f7 == 0.0F || f8 == 0.0F && f9 == 0.0F) {
         f6 = f8 = this.spr_u2326_[4] - this.spr_u2326_[0];
         f7 = f9 = this.spr_u2326_[5] - this.spr_u2326_[1];
      }

      if (f6 == 0.0F && f7 == 0.0F) {
         this.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u2326_[0], this.spr_u2326_[1]);
      } else {
         if (Math.abs(f6) < 0.1F && Math.abs(f7) < 0.1F) {
            float f10 = (float)Math.sqrt(f6 * f6 + f7 * f7);
            f6 /= f10;
            f7 /= f10;
         }

         if (Math.abs(f8) < 0.1F && Math.abs(f9) < 0.1F) {
            float f12 = (float)Math.sqrt(f8 * f8 + f9 * f9);
            f8 /= f12;
            f9 /= f12;
         }

         spr_u215F__u2122_/* $VF was: spr⅟™ */(f6, f7, this.spr_u2339_, this.spr_u224C_[0]);
         float f13 = this.spr_u224C_[0][0];
         float f11 = this.spr_u224C_[0][1];
         this.spr_u201C__u2120_/* $VF was: spr“℠ */(this.spr_u201D_, this.spr_u2013_, this.spr_u222C_, this.spr_u21C6_, f6, f7, this.spr_u233B_, this.spr_u232E_, f13, f11);
         int i = spr_u322F__u20E0__u2122_/* $VF was: spr㈯⃠™ */(this.spr_u2326_, this.spr_u06E9_, 6, this.spr_u2339_);
         int j = 0;

         Iterator iterator;
         for (Iterator iterator1 = iterator = sprhrda.spr_u222B__u2120_/* $VF was: spr∫℠ */(this.spr_u2326_, 6, this.spr_u06E9_, i); iterator1.hasNext(); iterator1 = iterator) {
            int k = (Integer)iterator.next();
            j = this.spr_u25A5__u2121_/* $VF was: spr▥℡ */(this.spr_u2326_, k, this.spr_u2021_, this.spr_u00A9_);
            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(this.spr_u2021_[0], this.spr_u2021_[1]);
            sprorda sprorda;
            switch (j) {
               case 4:

                  this.spr_u258D__u2121_/* $VF was: spr▍℡ */(this.spr_u2021_[2], this.spr_u2021_[3]);
                  this.spr_u250C__u2121_/* $VF was: spr┌℡ */(this.spr_u00A9_[0], this.spr_u00A9_[1], true);
               default:
                  sprorda = this;
                  break;
               case 6:
                  sprorda = this;
                  this.spr_u2444__u2121_/* $VF was: spr⑄℡ */(this.spr_u2021_[0], this.spr_u2021_[1], this.spr_u2021_[2], this.spr_u2021_[3], this.spr_u2021_[4], this.spr_u2021_[5], false);
                  this.spr_u2444__u2121_/* $VF was: spr⑄℡ */(this.spr_u00A9_[0], this.spr_u00A9_[1], this.spr_u00A9_[2], this.spr_u00A9_[3], this.spr_u00A9_[4], this.spr_u00A9_[5], true);
            }

            sprorda.spr_u250C__u2121_/* $VF was: spr┌℡ */(this.spr_u00A9_[j - 2], this.spr_u00A9_[j - 1], true);
         }

         this.spr_u00A7__u2121_/* $VF was: spr§℡ */((this.spr_u2021_[j - 2] - this.spr_u00A9_[j - 2]) / 2.0F, (this.spr_u2021_[j - 1] - this.spr_u00A9_[j - 1]) / 2.0F);
         this.spr_u201D_ = f8;
         this.spr_u2013_ = f9;
         this.spr_u250F__u2121_/* $VF was: spr┏℡ */(f4, f5);
         this.spr_u2122_ = 1;
      }
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u2122_ != 2) {
         sprorda sprorda;
         if (this.spr_u2122_ == 0) {
            sprorda = this;
            this.spr_u2547__u2121_/* $VF was: spr╇℡ */();
         } else {
            sprorda = this;
            this.spr_u2581__u2121_/* $VF was: spr▁℡ */();
         }

         sprorda.spr_u222B__u2121_/* $VF was: spr∫℡ */();
         this.spr_u2122_ = 2;
      }
   }

   @Override
   public void spr_u250F__u2013_/* $VF was: spr┏– */(float f, float f1) {
      if (this.spr_u2122_ == 1) {
         this.spr_u222B__u2121_/* $VF was: spr∫℡ */();
      }

      this.spr_u253E__u2121_/* $VF was: spr┾℡ */(f, f1);
      this.spr_u201D_ = this.spr_u201C_ = 1.0F;
      this.spr_u2013_ = this.spr_u232C_ = 0.0F;
      this.spr_u2122_ = 0;
   }

   @Override
   public void spr_u2243__u00A9_/* $VF was: spr≃© */(float f, float f1) {
      float f2 = f;
      float f3 = f1;
      float f4 = f - this.spr_u222C_;
      float f5 = f1 - this.spr_u21C6_;
      if (f4 == 0.0F && f5 == 0.0F) {
         f4 = 1.0F;
      }

      spr_u215F__u2122_/* $VF was: spr⅟™ */(f4, f5, this.spr_u2339_, this.spr_u224C_[0]);
      float f6 = this.spr_u224C_[0][0];
      float f7 = this.spr_u224C_[0][1];
      this.spr_u201C__u2120_/* $VF was: spr“℠ */(this.spr_u201D_, this.spr_u2013_, this.spr_u222C_, this.spr_u21C6_, f4, f5, this.spr_u233B_, this.spr_u232E_, f6, f7);
      float f8 = this.spr_u222C_;
      float f9 = this.spr_u21C6_;
      float f10 = f8 - f6;
      float f11 = f8 + f6;
      float f12 = f - f6;
      float f13 = f + f6;
      float f14 = f9 - f7;
      float f15 = f9 + f7;
      float f16 = f1 - f7;
      float f17 = f1 + f7;
      sprorda sprorda;
      if (this.spr_u2031_ == 0) {
         sprorda = this;
         this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f11, f15);
         this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f13, f17);
         this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f10, f14, true);
         this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f12, f16, true);
      } else if (this.spr_u2031_ == 2) {
         double d0 = sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(new sprsuja(f8, f9), new sprsuja(f, f1));
         double d2;
         float f19 = (float)((d2 = Math.pow(f7 * f7 + f6 * f6, 0.5)) * Math.cos(d0));
         float f20 = (float)(d2 * Math.sin(d0));
         float f21 = f11;
         float f22 = f15;
         sprsuja sprsuja = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(new sprsuja(f8, f9), d0 + Math.PI, this.spr_u2339_ * 1.5F);
         float f23 = sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f24 = sprsuja.spr_u3181_();
         sprsuja sprsujax = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(new sprsuja(f8, f9), d0 + (Math.PI / 2), this.spr_u2339_);
         float f25 = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f26 = sprsujax.spr_u3181_();
         byte b0 = 1;
         float f27;
         if (Math.abs(f27 = sprudga.spr_u2585__u2046__uFEFF__u2014_/* $VF was: spr▅⁆﻿— */(f8, f9, f, f1)) < d2 * b0) {
            f = (float)(f + f4 * d2 * b0 / Math.abs(f27));
            f1 = (float)(f1 + f5 * d2 * b0 / Math.abs(f27));
            f12 = f - f6;
            f13 = f + f6;
            f16 = f1 - f7;
            f17 = f1 + f7;
         }

         sprorda = this;
         this.spr_u2444__u2121_/* $VF was: spr⑄℡ */(f21, f22, f23, f24, f25, f26, false);
         this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f11, f15);
         this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f13 - f19 * b0, f17 - f20 * b0);
         this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f10, f14, true);
         this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f12 - f19 * b0, f16 - f20 * b0, true);
         f21 = f12 - f19 * b0;
         f22 = f16 - f20 * b0;
         sprsuja sprsujaxx = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(new sprsuja(f - f19 * b0, f1 - f20 * b0), d0, this.spr_u2339_ * 1.5F);
         f23 = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         f24 = sprsujaxx.spr_u3181_();
         sprsujaxx = sprudga.spr_u2591__u2020__uFEFF__u2014_/* $VF was: spr░†﻿— */(new sprsuja(f - f19 * b0, f1 - f20 * b0), d0 - (Math.PI / 2), this.spr_u2339_);
         f25 = sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         f26 = sprsujaxx.spr_u3181_();
         this.spr_u2444__u2121_/* $VF was: spr⑄℡ */(f21, f22, f23, f24, f25, f26, true);
      } else {
         if (this.spr_u2031_ == 3) {
            double d3 = sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(new sprsuja(f8, f9), new sprsuja(f, f1));
            double d1;
            float f28 = (float)((d1 = Math.pow(f7 * f7 + f6 * f6, 0.5)) * Math.cos(d3));
            float f18 = (float)(d1 * Math.sin(d3));
            byte b1 = 2;
            float f29;
            if (Math.abs(f29 = sprudga.spr_u2585__u2046__uFEFF__u2014_/* $VF was: spr▅⁆﻿— */(f8, f9, f, f1)) < d1 * b1) {
               f = (float)(f + f4 * d1 * b1 / Math.abs(f29));
               f1 = (float)(f1 + f5 * d1 * b1 / Math.abs(f29));
               f12 = f - f6;
               f13 = f + f6;
               f16 = f1 - f7;
               f17 = f1 + f7;
            }

            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f8 - f28, f9 - f18);
            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f11, f15);
            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f13 - f28 * b1, f17 - f18 * b1);
            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(f - f28 * b1 / 2.0F, f1 - f18 * b1 / 2.0F);
            this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f8 - f28, f9 - f18, true);
            this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f10, f14, true);
            this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f12 - f28 * b1, f16 - f18 * b1, true);
            this.spr_u250C__u2121_/* $VF was: spr┌℡ */(f - f28 * b1 / 2.0F, f1 - f18 * b1 / 2.0F, true);
         }

         sprorda = this;
      }

      sprorda.spr_u00A7__u2121_/* $VF was: spr§℡ */(f6, f7);
      this.spr_u201D_ = f4;
      this.spr_u2013_ = f5;
      this.spr_u250F__u2121_/* $VF was: spr┏℡ */(f2, f3);
      this.spr_u2122_ = 1;
   }

   public sprorda(sprjea sprjea, float f, int i, int j, int k, float f1, int l) {
      float[] afloat4 = new float[2];
      boolean flag4 = true;
      this.spr_u232D_ = afloat4;
      float[] afloat3 = new float[16];
      boolean flag3 = true;
      this.spr_u2326_ = afloat3;
      float[] afloat2 = new float[8];
      boolean flag2 = true;
      this.spr_u2021_ = afloat2;
      float[] afloat1 = new float[8];
      boolean flag1 = true;
      this.spr_u00A9_ = afloat1;
      float[] afloat = new float[10];
      boolean flag = true;
      this.spr_u06E9_ = afloat;
      this.spr_u00AC_ = sprjea;
      this.spr_u232B_ = spruuda.spr_u2154__u2121_/* $VF was: spr⅔℡ */(f, sprjea, i, j, l);
      this.spr_u2339_ = f / 2.0F;
      this.spr_uFE3C_ = k;
      this.spr_u2031_ = l;
      this.spr_u2046_ = i;
      this.spr_u2020_ = j;
      this.spr_uFE34_ = f1 * this.spr_u2339_ * (f1 * this.spr_u2339_);
      this.spr_u2122_ = 2;
   }

   @Override
   public void spr_u21C6__u2019_/* $VF was: spr⇆’ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u2326_[0] = this.spr_u222C_;
      this.spr_u2326_[1] = this.spr_u21C6_;
      this.spr_u2326_[2] = f;
      this.spr_u2326_[3] = f1;
      this.spr_u2326_[4] = f2;
      this.spr_u2326_[5] = f3;
      this.spr_u2326_[6] = f4;
      this.spr_u2326_[7] = f5;
      float f6 = this.spr_u2326_[6];
      float f7 = this.spr_u2326_[7];
      float f8 = this.spr_u2326_[2] - this.spr_u2326_[0];
      float f9 = this.spr_u2326_[3] - this.spr_u2326_[1];
      float f10 = this.spr_u2326_[6] - this.spr_u2326_[4];
      float f11 = this.spr_u2326_[7] - this.spr_u2326_[5];
      boolean flag = f8 == 0.0F && f9 == 0.0F;
      boolean flag1 = f10 == 0.0F && f11 == 0.0F;
      if (flag) {
         f8 = this.spr_u2326_[4] - this.spr_u2326_[0];
         f9 = this.spr_u2326_[5] - this.spr_u2326_[1];
         if (f8 == 0.0F && f9 == 0.0F) {
            f8 = this.spr_u2326_[6] - this.spr_u2326_[0];
            f9 = this.spr_u2326_[7] - this.spr_u2326_[1];
         }
      }

      if (flag1) {
         f10 = this.spr_u2326_[6] - this.spr_u2326_[2];
         f11 = this.spr_u2326_[7] - this.spr_u2326_[3];
         if (f10 == 0.0F && f11 == 0.0F) {
            f10 = this.spr_u2326_[6] - this.spr_u2326_[0];
            f11 = this.spr_u2326_[7] - this.spr_u2326_[1];
         }
      }

      if (f8 == 0.0F && f9 == 0.0F) {
         this.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u2326_[0], this.spr_u2326_[1]);
      } else {
         if (Math.abs(f8) < 0.1F && Math.abs(f9) < 0.1F) {
            float f12 = (float)Math.sqrt(f8 * f8 + f9 * f9);
            f8 /= f12;
            f9 /= f12;
         }

         if (Math.abs(f10) < 0.1F && Math.abs(f11) < 0.1F) {
            float f14 = (float)Math.sqrt(f10 * f10 + f11 * f11);
            f10 /= f14;
            f11 /= f14;
         }

         spr_u215F__u2122_/* $VF was: spr⅟™ */(f8, f9, this.spr_u2339_, this.spr_u224C_[0]);
         float f15 = this.spr_u224C_[0][0];
         float f13 = this.spr_u224C_[0][1];
         this.spr_u201C__u2120_/* $VF was: spr“℠ */(this.spr_u201D_, this.spr_u2013_, this.spr_u222C_, this.spr_u21C6_, f8, f9, this.spr_u233B_, this.spr_u232E_, f15, f13);
         int i = spr_u322F__u20E0__u2122_/* $VF was: spr㈯⃠™ */(this.spr_u2326_, this.spr_u06E9_, 8, this.spr_u2339_);
         int j = 0;

         Iterator iterator;
         for (Iterator iterator1 = iterator = sprhrda.spr_u222B__u2120_/* $VF was: spr∫℠ */(this.spr_u2326_, 8, this.spr_u06E9_, i); iterator1.hasNext(); iterator1 = iterator) {
            int k = (Integer)iterator.next();
            j = this.spr_u252B__u2121_/* $VF was: spr┫℡ */(this.spr_u2326_, k, this.spr_u2021_, this.spr_u00A9_);
            this.spr_u258D__u2121_/* $VF was: spr▍℡ */(this.spr_u2021_[0], this.spr_u2021_[1]);
            sprorda sprorda;
            switch (j) {
               case 4:

                  this.spr_u258D__u2121_/* $VF was: spr▍℡ */(this.spr_u2021_[2], this.spr_u2021_[3]);
                  this.spr_u250C__u2121_/* $VF was: spr┌℡ */(this.spr_u00A9_[0], this.spr_u00A9_[1], true);
               default:
                  sprorda = this;
                  break;
               case 8:
                  sprorda = this;
                  this.spr_u00AE__u2120_/* $VF was: spr®℠ */(
                     this.spr_u2021_[0], this.spr_u2021_[1], this.spr_u2021_[2], this.spr_u2021_[3], this.spr_u2021_[4], this.spr_u2021_[5], this.spr_u2021_[6], this.spr_u2021_[7], false
                  );
                  this.spr_u00AE__u2120_/* $VF was: spr®℠ */(
                     this.spr_u00A9_[0], this.spr_u00A9_[1], this.spr_u00A9_[2], this.spr_u00A9_[3], this.spr_u00A9_[4], this.spr_u00A9_[5], this.spr_u00A9_[6], this.spr_u00A9_[7], true
                  );
            }

            sprorda.spr_u250C__u2121_/* $VF was: spr┌℡ */(this.spr_u00A9_[j - 2], this.spr_u00A9_[j - 1], true);
         }

         this.spr_u00A7__u2121_/* $VF was: spr§℡ */((this.spr_u2021_[j - 2] - this.spr_u00A9_[j - 2]) / 2.0F, (this.spr_u2021_[j - 1] - this.spr_u00A9_[j - 1]) / 2.0F);
         this.spr_u201D_ = f10;
         this.spr_u2013_ = f11;
         this.spr_u250F__u2121_/* $VF was: spr┏℡ */(f6, f7);
         this.spr_u2122_ = 1;
      }
   }

   private static void spr_u215F__u2122_(float arg0, float arg1, float arg2, float[] arg3) {
      float var4;
      if ((var4 = (float)Math.sqrt((double)(arg0 * arg0 + arg1 * arg1))) == 0.0F) {
         arg3[0] = arg3[1] = 0.0F;
      } else {
         arg3[0] = arg1 * arg2 / var4;
         arg3[1] = -(arg0 * arg2) / var4;
      }
   }

   private void spr_u258D__u2121_(float arg0, float arg1) {
      this.spr_u232B_.spr_u322D__u20DF__u2018_(arg0, arg1);
   }

   private void spr_u250C__u2121_(float arg0, float arg1, boolean arg2) {
      if (arg2) {
         this.spr_u232B_.spr_u2514__u2019_(arg0, arg1);
      } else {
         this.spr_u232B_.spr_u322D__u20DF__u2018_(arg0, arg1);
      }
   }

   private void spr_u2444__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, boolean arg6) {
      if (arg6) {
         this.spr_u232B_.spr_u2109__u2018_(arg0, arg1, arg2, arg3, arg4, arg5);
      } else {
         this.spr_u232B_.spr_u2543__u2019_(arg0, arg1, arg2, arg3, arg4, arg5);
      }
   }

   private void spr_u201C__u2120_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) {
      sprorda var10000;
      if (this.spr_u2122_ != 1) {
         var10000 = this;
         this.spr_u2242__u2120_(arg2 + arg8, arg3 + arg9);
         this.spr_u201C_ = arg4;
         this.spr_u232C_ = arg5;
         this.spr_u203B__u2120_(arg8, arg9);
      } else {
         boolean var11 = arg0 * arg5 <= arg1 * arg4;
         if (this.spr_uFE3C_ == 0) {
            this.spr_u233B__u2121_(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, var11);
            var10000 = this;
         } else {
            if (this.spr_uFE3C_ == 1) {
               this.spr_u2155__u2121_(arg2, arg3, arg6, arg7, arg8, arg9, var11, 0.015258789F);
            }

            var10000 = this;
         }
      }

      var10000.spr_u2122_ = 1;
   }

   private void spr_u250F__u2121_(float arg0, float arg1) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprsuja(arg0, arg1);
      }

      this.spr_u2042_ = new sprsuja(arg0, arg1);
      this.spr_u224B_ = new sprsuja(this.spr_u222C_, this.spr_u21C6_);
      this.spr_u222C_ = arg0;
      this.spr_u21C6_ = arg1;
   }



    private /* synthetic */ void spr_u222B__u2121_() {
        this.spr_u232B_.spr_u2594__u2018_();
    }

    private /* synthetic */ void spr_u2581__u2121_() {
        block3: {
            block2: {
                sprorda sprorda2 = this;
                if (sprorda2.spr_u222C_ != sprorda2.spr_u2019_) break block2;
                sprorda sprorda3 = this;
                if (sprorda3.spr_u21C6_ == sprorda3.spr_u2327_) break block3;
            }
            sprorda sprorda4 = this;
            sprorda4.spr_u2243__u00A9_(sprorda4.spr_u2019_, sprorda4.spr_u2327_);
        }
        sprorda sprorda5 = this;
        sprorda sprorda6 = this;
        sprorda sprorda7 = this;
        sprorda sprorda8 = this;
        sprorda sprorda9 = this;
        sprorda sprorda10 = this;
        sprorda5.spr_u201C__u2120_(sprorda5.spr_u201D_, sprorda6.spr_u2013_, sprorda7.spr_u222C_, sprorda7.spr_u21C6_, sprorda8.spr_u201C_, sprorda8.spr_u232C_, sprorda9.spr_u233B_, sprorda9.spr_u232E_, sprorda10.spr_u2023_, sprorda10.spr_u21A0_);
        sprorda sprorda11 = this;
        sprorda5.spr_u258D__u2121_(sprorda6.spr_u2019_ + this.spr_u2023_, sprorda11.spr_u2327_ + sprorda11.spr_u21A0_);
        sprorda sprorda12 = this;
        sprorda5.spr_u2242__u2120_(sprorda5.spr_u2019_ - this.spr_u2023_, sprorda12.spr_u2327_ - sprorda12.spr_u21A0_);
    }

    private /* synthetic */ void spr_u2031__u2120_(float arg0, float arg1, float arg2, float arg3, float[] arg4, float[] arg5) {
        sprorda sprorda2 = this;
        sprorda.spr_u215F__u2122_(arg2 - arg0, arg3 - arg1, sprorda2.spr_u2339_, sprorda2.spr_u224C_[0]);
        arg4[0] = arg0 + this.spr_u224C_[0][0];
        arg4[1] = arg1 + this.spr_u224C_[0][1];
        arg4[2] = arg2 + this.spr_u224C_[0][0];
        arg4[3] = arg3 + this.spr_u224C_[0][1];
        arg5[0] = arg0 - this.spr_u224C_[0][0];
        arg5[1] = arg1 - this.spr_u224C_[0][1];
        arg5[2] = arg2 - this.spr_u224C_[0][0];
        arg5[3] = arg3 - this.spr_u224C_[0][1];
    }
    private static /* synthetic */ int spr_u322F__u20E0__u2122_(float[] fArray, float[] fArray2, int n, float f) {
        int n2;
        float f2 = fArray[2] - fArray[0];
        float f3 = fArray[3] - fArray[1];
        if (f3 != 0.0f && f2 != 0.0f) {
            float f4 = f2;
            float f5 = f3;
            float f6 = (float)Math.sqrt(f4 * f4 + f5 * f5);
            float f7 = f2 / f6;
            float f8 = f3 / f6;
            float f9 = f7 * fArray[0] + f8 * fArray[1];
            float f10 = f7 * fArray[1] - f8 * fArray[0];
            float f11 = f7 * fArray[2] + f8 * fArray[3];
            float f12 = f7 * fArray[3] - f8 * fArray[2];
            float f13 = f7 * fArray[4] + f8 * fArray[5];
            float f14 = f7 * fArray[5] - f8 * fArray[4];
            switch (n) {
                case 8: {
                    float f15 = f7 * fArray[6] + f8 * fArray[7];
                    float f16 = f7 * fArray[7] - f8 * fArray[6];
                    spr_u203C_.spr_u2023__u2121_(f9, f10, f11, f12, f13, f14, f15, f16);
                    break;
                }
                case 6: {
                    spr_u203C_.spr_u251B__u2121_(f9, f10, f11, f12, f13, f14);
                }
            }
        } else {
            spr_u203C_.spr_u2242__u2121_(fArray, (int)n);
        }
        int n3 = n2 = 0;
        int n4 = n2 = n3 + spr_u203C_.spr_u2545__u2121_((float[])fArray2, n3);
        n2 = n4 + spr_u203C_.spr_u2018__u2121_((float[])fArray2, n4);
        if (n == 8) {
            int n5 = n2;
            n2 = n5 + spr_u203C_.spr_u2247__u2120_((float[])fArray2, n5);
        }
        n2 += spr_u203C_.spr_u2019__u2121_((float[])fArray2, n2, (float)f, 1.0E-4f);
        float[] v5 = fArray2;
        n2 = sprxqda.spr_u322E__u20DE__u2121_((float[])v5, (int)0, (int)n2, (float)1.0E-4f, (float)0.9999f);
        sprxqda.spr_u2524__u2121_((float[])v5, (int)0, (int)n2);
        return n2;
    }
    private /* synthetic */ void spr_u25A4__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, boolean arg6) {
        int n = (double)(arg2 * arg4 + arg3 * arg5) >= 0.0 ? 1 : 2;
        switch (n) {
            case 1: {
                this.spr_u2121__u2121_(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
                return;
            }
            case 2: {
                float f = arg5 - arg3;
                float f2 = arg2 - arg4;
                float f3 = f;
                float f4 = f2;
                float f5 = (float)Math.sqrt(f3 * f3 + f4 * f4);
                float f6 = this.spr_u2339_ / f5;
                float f7 = f * f6;
                float f8 = f2 * f6;
                if (arg6) {
                    f7 = -f7;
                    f8 = -f8;
                }
                sprorda sprorda2 = this;
                float f9 = arg0;
                sprorda2.spr_u2121__u2121_(f9, arg1, arg2, arg3, f7, f8, arg6);
                sprorda2.spr_u2121__u2121_(f9, arg1, f7, f8, arg4, arg5, arg6);
                return;
            }
        }
    }

    private /* synthetic */ void spr_u233B__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, boolean arg10) {
        if (arg8 == arg6 && arg9 == arg7 || arg0 == 0.0f && arg1 == 0.0f || arg4 == 0.0f && arg5 == 0.0f) {
            return;
        }
        if (arg10) {
            arg6 = -arg6;
            arg7 = -arg7;
            arg8 = -arg8;
            arg9 = -arg9;
        }
        sprorda sprorda2 = this;
        sprorda2.spr_u2019__u2120_(arg2 - arg0 + arg6, arg3 - arg1 + arg7, arg2 + arg6, arg3 + arg7, arg4 + arg2 + arg8, arg5 + arg3 + arg9, arg2 + arg8, arg3 + arg9, this.spr_u232D_, 0);
        if ((sprorda2.spr_u232D_[0] - arg2) * (this.spr_u232D_[0] - arg2) + (this.spr_u232D_[1] - arg3) * (this.spr_u232D_[1] - arg3) < this.spr_uFE34_) {
            sprorda sprorda3 = this;
            sprorda3.spr_u250C__u2121_(this.spr_u232D_[0], sprorda3.spr_u232D_[1], arg10);
        }
    }

    private /* synthetic */ int spr_u252B__u2121_(float[] arg0, int arg1, float[] arg2, float[] arg3) {
        float f;
        float f2 = arg0[arg1 + 0];
        float f3 = arg0[arg1 + 1];
        float f4 = arg0[arg1 + 2];
        float f5 = arg0[arg1 + 3];
        float f6 = arg0[arg1 + 4];
        float f7 = arg0[arg1 + 5];
        float f8 = arg0[arg1 + 6];
        float f9 = arg0[arg1 + 7];
        float f10 = f8 - f6;
        float f11 = f9 - f7;
        float f12 = f4 - f2;
        float f13 = f5 - f3;
        boolean bl = sprorda.spr_u252C__u2121_(f2, f3, f4, f5, 0.0f);
        boolean bl2 = sprorda.spr_u252C__u2121_(f6, f7, f8, f9, 0.0f);
        if (bl && bl2) {
            this.spr_u2031__u2120_(f2, f3, f8, f9, arg2, arg3);
            return 4;
        }
        if (bl) {
            f12 = f6 - f2;
            f13 = f7 - f3;
            f = f12;
        } else {
            if (bl2) {
                f10 = f8 - f4;
                f11 = f9 - f5;
            }
            f = f12;
        }
        float f14 = f * f10 + f13 * f11;
        f14 *= f14;
        float f15 = f12;
        float f16 = f13;
        float f17 = f15 * f15 + f16 * f16;
        float f18 = f10;
        float f19 = f11;
        float f20 = f18 * f18 + f19 * f19;
        float f21 = f14;
        if (sprxqda.spr_u322C__u20DD__u2121_((float)f21, (float)(f17 * f20), (float)(4.0f * sprxqda.spr_u2153__u2121_((float)f21)))) {
            this.spr_u2031__u2120_(f2, f3, f8, f9, arg2, arg3);
            return 4;
        }
        float f22 = 0.125f * (f2 + 3.0f * (f4 + f6) + f8);
        float f23 = 0.125f * (f3 + 3.0f * (f5 + f7) + f9);
        float f24 = f6 + f8 - f2 - f4;
        float f25 = f7 + f9 - f3 - f5;
        sprorda sprorda2 = this;
        sprorda.spr_u215F__u2122_(f12, f13, sprorda2.spr_u2339_, sprorda2.spr_u224C_[0]);
        sprorda sprorda3 = this;
        sprorda.spr_u215F__u2122_(f24, f25, sprorda3.spr_u2339_, sprorda3.spr_u224C_[1]);
        sprorda sprorda4 = this;
        sprorda.spr_u215F__u2122_(f10, f11, sprorda4.spr_u2339_, sprorda4.spr_u224C_[2]);
        float f26 = f2 + this.spr_u224C_[0][0];
        float f27 = f3 + this.spr_u224C_[0][1];
        float f28 = f22 + this.spr_u224C_[1][0];
        float f29 = f23 + this.spr_u224C_[1][1];
        float f30 = f8 + this.spr_u224C_[2][0];
        float f31 = f9 + this.spr_u224C_[2][1];
        float f32 = 4.0f / (3.0f * (f12 * f11 - f13 * f10));
        float f33 = 2.0f * f28 - f26 - f30;
        float f34 = 2.0f * f29 - f27 - f31;
        float f35 = f32 * (f11 * f33 - f10 * f34);
        float f36 = f32 * (f12 * f34 - f13 * f33);
        float f37 = f26 + f35 * f12;
        float f38 = f27 + f35 * f13;
        float f39 = f30 + f36 * f10;
        float f40 = f31 + f36 * f11;
        arg2[0] = f26;
        arg2[1] = f27;
        arg2[2] = f37;
        arg2[3] = f38;
        arg2[4] = f39;
        arg2[5] = f40;
        arg2[6] = f30;
        arg2[7] = f31;
        f26 = f2 - this.spr_u224C_[0][0];
        f27 = f3 - this.spr_u224C_[0][1];
        f30 = f8 - this.spr_u224C_[2][0];
        f31 = f9 - this.spr_u224C_[2][1];
        f33 = 2.0f * (f28 -= 2.0f * this.spr_u224C_[1][0]) - f26 - f30;
        f34 = 2.0f * (f29 -= 2.0f * this.spr_u224C_[1][1]) - f27 - f31;
        f35 = f32 * (f11 * f33 - f10 * f34);
        f36 = f32 * (f12 * f34 - f13 * f33);
        f37 = f26 + f35 * f12;
        f38 = f27 + f35 * f13;
        f39 = f30 + f36 * f10;
        f40 = f31 + f36 * f11;
        arg3[0] = f26;
        arg3[1] = f27;
        arg3[2] = f37;
        arg3[3] = f38;
        arg3[4] = f39;
        arg3[5] = f40;
        arg3[6] = f30;
        arg3[7] = f31;
        return 8;
    }

    private /* synthetic */ void spr_u2547__u2121_() {
        sprorda sprorda2 = this;
        sprorda sprorda3 = this;
        sprorda2.spr_u2242__u2120_(sprorda2.spr_u222C_, sprorda3.spr_u21C6_ - sprorda3.spr_u2339_);
        sprorda2.spr_u203B__u2120_(0.0f, -this.spr_u2339_);
        this.spr_u00A7__u2121_(0.0f, -this.spr_u2339_);
        this.spr_u201C_ = 1.0f;
        this.spr_u201D_ = 1.0f;
        sprorda sprorda4 = this;
        sprorda4.spr_u232C_ = 0.0f;
        sprorda4.spr_u2013_ = 0.0f;
    }

    private static /* synthetic */ boolean spr_u252C__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4) {
        return sprxqda.spr_u322C__u20DD__u2121_((float)arg0, (float)arg2, (float)arg4) && sprxqda.spr_u322C__u20DD__u2121_((float)arg1, (float)arg3, (float)arg4);
    }
    private /* synthetic */ void spr_u203B__u2120_(float f, float f2) {
        this.spr_u2023_ = f;
        this.spr_u21A0_ = f2;
        if (this.spr_u203B_ == null) {
            this.spr_u203B_ = new sprsuja(f, f2);
        }
    }
    private /* synthetic */ void spr_u00A7__u2121_(float f, float f2) {
        this.spr_u233B_ = f;
        this.spr_u232E_ = f2;
        this.spr_uFE3B_ = new sprsuja(f, f2);
    }

    private /* synthetic */ void spr_u2019__u2120_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float[] arg8, int arg9) {
        float f = arg2 - arg0;
        float f2 = arg3 - arg1;
        float f3 = arg6 - arg4;
        float f4 = arg7 - arg5;
        float f5 = f * f4 - f3 * f2;
        float f6 = f3 * (arg1 - arg5) - f4 * (arg0 - arg4);
        arg8[arg9++] = arg0 + (f6 /= f5) * f;
        arg8[arg9] = arg1 + f6 * f2;
    }

    private /* synthetic */ void spr_u2121__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, boolean arg6) {
        float f = (arg2 * arg4 + arg3 * arg5) / (2.0f * this.spr_u2339_ * this.spr_u2339_);
        float f2 = (float)(1.3333333333333333 * Math.sqrt(0.5 - (double)f) / (1.0 + Math.sqrt((double)f + 0.5)));
        if (arg6) {
            f2 = -f2;
        }
        float f3 = arg0 + arg2;
        float f4 = arg1 + arg3;
        float f5 = f3 - f2 * arg3;
        float f6 = f4 + f2 * arg2;
        float f7 = arg0 + arg4;
        float f8 = arg1 + arg5;
        float f9 = f7 + f2 * arg5;
        float f10 = f8 - f2 * arg4;
        this.spr_u00AE__u2120_(f3, f4, f5, f6, f9, f10, f7, f8, arg6);
    }

    private /* synthetic */ int spr_u25A5__u2121_(float[] arg0, int arg1, float[] arg2, float[] arg3) {
        float f = arg0[arg1 + 0];
        float f2 = arg0[arg1 + 1];
        float f3 = arg0[arg1 + 2];
        float f4 = arg0[arg1 + 3];
        float f5 = arg0[arg1 + 4];
        float f6 = arg0[arg1 + 5];
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = f3 - f;
        float f10 = f4 - f2;
        sprorda sprorda2 = this;
        sprorda.spr_u215F__u2122_(f9, f10, sprorda2.spr_u2339_, sprorda2.spr_u224C_[0]);
        sprorda sprorda3 = this;
        sprorda.spr_u215F__u2122_(f7, f8, sprorda3.spr_u2339_, sprorda3.spr_u224C_[1]);
        arg2[0] = f + this.spr_u224C_[0][0];
        arg2[1] = f2 + this.spr_u224C_[0][1];
        arg2[4] = f5 + this.spr_u224C_[1][0];
        arg2[5] = f6 + this.spr_u224C_[1][1];
        arg3[0] = f - this.spr_u224C_[0][0];
        arg3[1] = f2 - this.spr_u224C_[0][1];
        arg3[4] = f5 - this.spr_u224C_[1][0];
        arg3[5] = f6 - this.spr_u224C_[1][1];
        float f11 = arg2[0];
        float f12 = arg2[1];
        float f13 = arg2[4];
        float f14 = arg2[5];
        float f15 = f11;
        float f16 = f13;
        this.spr_u2019__u2120_(f15, f12, f15 + f9, f12 + f10, f16, f14, f16 - f7, f14 - f8, arg2, 2);
        float f17 = arg2[2];
        float f18 = arg2[3];
        if (!sprorda.spr_u251E__u2121_(f17) || !sprorda.spr_u251E__u2121_(f18)) {
            f11 = arg3[0];
            f12 = arg3[1];
            f13 = arg3[4];
            f14 = arg3[5];
            float f19 = f11;
            float f20 = f13;
            this.spr_u2019__u2120_(f19, f12, f19 + f9, f12 + f10, f20, f14, f20 - f7, f14 - f8, arg3, 2);
            f17 = arg3[2];
            f18 = arg3[3];
            if (!sprorda.spr_u251E__u2121_(f17) || !sprorda.spr_u251E__u2121_(f18)) {
                this.spr_u2031__u2120_(f, f2, f5, f6, arg2, arg3);
                return 4;
            }
            arg2[2] = 2.0f * f3 - f17;
            arg2[3] = 2.0f * f4 - f18;
            return 6;
        }
        arg3[2] = 2.0f * f3 - f17;
        arg3[3] = 2.0f * f4 - f18;
        return 6;
    }

    private static /* synthetic */ boolean spr_u251E__u2121_(float arg0) {
        return Float.NEGATIVE_INFINITY < arg0 && arg0 < Float.POSITIVE_INFINITY;
    }

    private /* synthetic */ void spr_u00AE__u2120_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, boolean arg8) {
        if (arg8) {
            this.spr_u232B_.spr_u250E__u2018_(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7);
            return;
        }
        this.spr_u232B_.spr_u250B__u2019_(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7);
    }

    private /* synthetic */ void spr_u2155__u2121_(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, boolean arg6, float arg7) {
        if (arg2 == 0.0f && arg3 == 0.0f || arg4 == 0.0f && arg5 == 0.0f) {
            return;
        }
        float f = arg2 - arg4;
        float f2 = arg3 - arg5;
        float f3 = f;
        float f4 = f2;
        if (f3 * f3 + f4 * f4 < arg7) {
            return;
        }
        if (arg6) {
            arg2 = -arg2;
            arg3 = -arg3;
            arg4 = -arg4;
            arg5 = -arg5;
        }
        this.spr_u25A4__u2121_(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
    }

    private /* synthetic */ void spr_u2242__u2120_(float arg0, float arg1) {
        this.spr_u232B_.spr_u2584__u2018_(arg0, arg1);
    }
    private /* synthetic */ void spr_u253E__u2121_(float f, float f2) {
        this.spr_u2019_ = f;
        this.spr_u2327_ = f2;
        this.spr_u222C_ = f;
        this.spr_u21C6_ = f2;
        if (this.spr_u00B6_ == null) {
            this.spr_u00B6_ = new sprsuja(f, f2);
            this.spr_u2042_ = new sprsuja(f, f2);
        }
    }
}
