package com.spire.presentation.packages;

@sprtea
public class sprhmp {
   private double spr_u2018_;
   private static final int spr_u2020_ = 255;
   private static final int spr_u2026_ = 240;
   private double spr_u203C_;
   private static final int spr_u201D_ = 160;
   private double spr_u2031_;

   public sprwbp spr_u252F__u2527_/* $VF was: spr┯┧ */() {
      int i = (int)(this.spr_u2502__u2520_/* $VF was: spr│┠ */() * 240.0);
      int j = (int)(this.spr_u253A__u2527_/* $VF was: spr┺┧ */() * 240.0);
      int k;
      int l;
      int i1;
      int j1;
      if ((k = (int)(this.spr_u3181__u2527_/* $VF was: sprㆁ┧ */() * 240.0)) == 0) {
         l = i1 = j1 = j * 255 / 240;
         if (i != 160) {
            return sprwbp.spr_u2581__u2528_/* $VF was: spr▁┨ */(l, i1, j1);
         }
      } else {
         int k1;
         if (j <= 120) {
            k1 = (j * (240 + k) + 120) / 240;
         } else {
            k1 = j + k - (j * k + 120) / 240;
         }

         int l1;
         l = (spr_u251F__u2527_/* $VF was: spr┟┧ */(l1 = 2 * j - k1, k1, i + 80) * 255 + 120) / 240;
         i1 = (spr_u251F__u2527_/* $VF was: spr┟┧ */(l1, k1, i) * 255 + 120) / 240;
         j1 = (spr_u251F__u2527_/* $VF was: spr┟┧ */(l1, k1, i - 80) * 255 + 120) / 240;
      }

      return sprwbp.spr_u2581__u2528_/* $VF was: spr▁┨ */(l, i1, j1);
   }

   public void spr_u3180__u2527_/* $VF was: sprㆀ┧ */(double d0) {
      this.spr_u203C_ = spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d0, 0.0, 1.0);
   }

   public static sprhmp spr_u2515__u2520_/* $VF was: spr┕┠ */(sprwbp sprwbp) {
      int l = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
      int i1 = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */();
      int j1 = sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
      int k1 = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(l, i1), j1);
      int l1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(l, i1), j1);
      int k = ((k1 + l1) * 240 + 255) / 510;
      int i;
      int j;
      if (k1 == l1) {
         j = 0;
         i = 160;
      } else {
         int l2;
         if (k <= 120) {
            j = ((k1 - l1) * 240 + (k1 + l1) / 2) / (k1 + l1);
            l2 = k1;
         } else {
            j = ((k1 - l1) * 240 + (510 - k1 - l1) / 2) / (510 - k1 - l1);
            l2 = k1;
         }

         int i2 = ((l2 - l) * 40 + (k1 - l1) / 2) / (k1 - l1);
         int j2 = ((k1 - i1) * 40 + (k1 - l1) / 2) / (k1 - l1);
         int k2 = ((k1 - j1) * 40 + (k1 - l1) / 2) / (k1 - l1);
         if ((l == k1 ? (i = k2 - j2) : (i1 == k1 ? (i = 80 + i2 - k2) : (i = 160 + j2 - i2))) < 0) {
            i += 240;
         }

         if (i > 240) {
            i -= 240;
         }
      }

      return new sprhmp(i / 240.0, j / 240.0, k / 240.0);
   }

   public sprmqja spr_u2031__u2520_/* $VF was: spr‱┠ */() {
      return this.spr_u2153__u2527_/* $VF was: spr⅓┧ */().spr_u2031__u2520_/* $VF was: spr‱┠ */();
   }

   public sprhmp(sprwbp sprwbp) {
      double d0 = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() / 255.0;
      double d1 = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */() / 255.0;
      double d2 = sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */() / 255.0;
      double d3 = sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(d0, d1), d2);
      double d4 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(d0, d1), d2);
      double d5;
      this.spr_u2031_ = d5 = (d3 + d4) / 2.0;
      this.spr_u2018_ = d5;
      this.spr_u203C_ = d5;
      sprhmp sprhmp;
      if (d3 == d4) {
         sprhmp = this;
         this.spr_u2018_ = 0.0;
         this.spr_u203C_ = 0.0;
      } else {
         double d6 = d3 - d4;
         this.spr_u203C_ = this.spr_u2031_ > 0.5 ? d6 / (2.0 - d3 - d4) : d6 / (d3 + d4);
         if (d0 == d3) {
            this.spr_u2018_ = (d1 - d2) / d6 + (d1 < d2 ? 6 : 0);
            sprhmp = this;
         } else if (d1 == d3) {
            sprhmp = this;
            this.spr_u2018_ = (d2 - d0) / d6 + 2.0;
         } else {
            if (d2 == d3) {
               this.spr_u2018_ = (d0 - d1) / d6 + 4.0;
            }

            sprhmp = this;
         }
      }

      sprhmp.spr_u2018_ /= 6.0;
   }

   public double spr_u253A__u2527_/* $VF was: spr┺┧ */() {
      return this.spr_u2031_;
   }

   public sprhmp(double d0, double d1, double d2) {
      this.spr_u3027__u2527_/* $VF was: spr〧┧ */(d0);
      this.spr_u3180__u2527_/* $VF was: sprㆀ┧ */(d1);
      this.spr_u2527__u2520_/* $VF was: spr┧┠ */(d2);
   }

   public double spr_u2502__u2520_/* $VF was: spr│┠ */() {
      return this.spr_u2018_;
   }

   public void spr_u2527__u2520_/* $VF was: spr┧┠ */(double d0) {
      this.spr_u2031_ = spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d0, 0.0, 1.0);
   }

   public sprwbp spr_u2153__u2527_/* $VF was: spr⅓┧ */() {
      double d0;
      double d1;
      double d2;
      if (this.spr_u2031_ == 0.0) {
         d0 = 0.0;
         d1 = 0.0;
         d2 = 0.0;
      } else if (this.spr_u203C_ == 0.0) {
         d0 = this.spr_u2031_;
         d1 = this.spr_u2031_;
         d2 = this.spr_u2031_;
      } else {
         double d3 = this.spr_u2031_ < 0.5 ? this.spr_u2031_ * (1.0 + this.spr_u203C_) : this.spr_u2031_ + this.spr_u203C_ - this.spr_u2031_ * this.spr_u203C_;
         double d4;
         d0 = spr_u2553__u2520_/* $VF was: spr╓┠ */(d4 = 2.0 * this.spr_u2031_ - d3, d3, this.spr_u2018_ + 0.3333333333333333);
         d1 = spr_u2553__u2520_/* $VF was: spr╓┠ */(d4, d3, this.spr_u2018_);
         d2 = spr_u2553__u2520_/* $VF was: spr╓┠ */(d4, d3, this.spr_u2018_ - 0.3333333333333333);
      }

      return sprwbp.spr_u2581__u2528_/* $VF was: spr▁┨ */((int)(255.0 * d0), (int)(255.0 * d1), (int)(255.0 * d2));
   }

   public double spr_u3181__u2527_/* $VF was: sprㆁ┧ */() {
      return this.spr_u203C_;
   }

   public void spr_u3027__u2527_/* $VF was: spr〧┧ */(double d0) {
      this.spr_u2018_ = spryxp.spr_u2447__u252B_/* $VF was: spr⑇┫ */(d0, 0.0, 1.0);
   }

   private static int spr_u251F__u2527_(int arg0, int arg1, int arg2) {
      if (arg2 < 0) {
         arg2 += 240;
      }

      if (arg2 > 240) {
         arg2 -= 240;
      }

      if (arg2 < 40) {
         return arg0 + ((arg1 - arg0) * arg2 + 20) / 40;
      } else if (arg2 < 120) {
         return arg1;
      } else {
         return arg2 < 160 ? arg0 + ((arg1 - arg0) * (160 - arg2) + 20) / 40 : arg0;
      }
   }

   private static double spr_u2553__u2520_(double arg0, double arg1, double arg2) {
      if (arg2 < (double)0.0F) {
         ++arg2;
      }

      if (arg2 > (double)1.0F) {
         --arg2;
      }

      if (arg2 < 0.16666666666666666) {
         return arg0 + (arg1 - arg0) * (double)6.0F * arg2;
      } else if (arg2 < (double)0.5F) {
         return arg1;
      } else {
         return arg2 < 0.6666666666666666 ? arg0 + (arg1 - arg0) * (0.6666666666666666 - arg2) * (double)6.0F : arg0;
      }
   }
}
