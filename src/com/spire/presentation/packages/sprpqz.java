package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public final class sprpqz extends sprnpz {
   private double spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_ = Double.NaN;

   public void spr_u25CF__u2590_/* $VF was: spr●▐ */(sprgeja sprgeja) {
      this.spr_u201D_ = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = sprgeja.spr_u3181_();
      this.spr_u2020_ = sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2026_ = sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprgeja spr_u222C__u2591_/* $VF was: spr∬░ */() {
      return new sprgeja((float)this.spr_u201D_, (float)this.spr_u203C_, (float)this.spr_u2020_, (float)this.spr_u2026_);
   }

   public sprpqz(sprnpz sprnpz) {
      super(sprnpz);
      this.spr_u203C_ = Double.NaN;
      this.spr_u2020_ = Double.NaN;
      this.spr_u2026_ = Double.NaN;
      this.spr_u201D_ = sprnpz.spr_u252B__u2591_/* $VF was: spr┫░ */();
      this.spr_u203C_ = sprnpz.spr_u2584__u2591_/* $VF was: spr▄░ */();
      this.spr_u2020_ = sprnpz.spr_u25A5__u2591_/* $VF was: spr▥░ */();
      this.spr_u2026_ = sprnpz.spr_u00AC__u2591_/* $VF was: spr¬░ */();
   }

   public sprpqz(sprhfr sprhfr) {
      this.spr_u203C_ = Double.NaN;
      this.spr_u2020_ = Double.NaN;
      this.spr_u2026_ = Double.NaN;
      if (sprhfr != null) {
         this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      super.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      sprhfr ax;
      sprhfr sprhfrx;
      if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("chOff", a)) != null) {
         sprhfrx = sprhfr;
         this.spr_u201D_ = ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("x", "", Double.NaN);
         this.spr_u203C_ = ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("y", "", Double.NaN);
      } else {
         this.spr_u201D_ = this.spr_u203C_ = 0.0;
         sprhfrx = sprhfr;
      }

      sprpqz sprpqz;
      if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("chExt", a)) != null) {
         sprpqz = this;
         this.spr_u2020_ = ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("cx", "", Double.NaN);
         this.spr_u2026_ = ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("cy", "", Double.NaN);
      } else {
         this.spr_u2020_ = this.spr_u2026_ = 0.0;
         sprpqz = this;
      }

      sprpqz.spr_u25A0__u2591_/* $VF was: spr■░ */(this.spr_u201D_, this.spr_u203C_, this.spr_u2020_, this.spr_u2026_);
   }

   @Override
   public void spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s1 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if (Double.isNaN(this.spr_u2122_)
         && Double.isNaN(this.spr_u2031_)
         && Double.isNaN(this.spr_u2021_)
         && Double.isNaN(this.spr_u00A7_)
         && Double.isNaN(this.spr_u201D_)
         && Double.isNaN(this.spr_u203C_)
         && Double.isNaN(this.spr_u2020_)
         && Double.isNaN(this.spr_u2026_)) {
         sprhfrx = sprhfr;
         sprhfr.spr_u00AC__u253B_/* $VF was: spr¬┻ */(s, s1);
      } else {
         sprhfrx = sprhfr = sprhfr.spr_u232D__u253B_/* $VF was: spr⌭┻ */(s, s1);
      }

      sprhfrx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      if (!Double.isNaN(this.spr_u2122_) || !Double.isNaN(this.spr_u2031_)) {
         sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("off", s1);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("x", "", this.spr_u2122_, Double.NaN);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("y", "", this.spr_u2031_, Double.NaN);
      }

      if (!Double.isNaN(this.spr_u2021_) || !Double.isNaN(this.spr_u00A7_)) {
         sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("ext", s1);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cx", "", this.spr_u2021_, Double.NaN);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cy", "", this.spr_u00A7_, Double.NaN);
      }

      if (!Double.isNaN(this.spr_u201D_) || !Double.isNaN(this.spr_u203C_)) {
         sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("chOff", s1);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("x", "", this.spr_u201D_, Double.NaN);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("y", "", this.spr_u203C_, Double.NaN);
      }

      if (!Double.isNaN(this.spr_u2020_) || !Double.isNaN(this.spr_u2026_)) {
         sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("chExt", s1);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cx", "", this.spr_u2020_, Double.NaN);
         sprhfrxx.spr_u2550__u253B_/* $VF was: spr═┻ */("cy", "", this.spr_u2026_, Double.NaN);
      }

      if (!Double.isNaN(this.spr_u00B6_)) {
         sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("rot", "", this.spr_u00B6_, 0.0F);
      }

      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipH", "", this.spr_u00AE_, false);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipV", "", this.spr_u2019_, false);
   }

   public sprpqz(sprpoaa sprpoaa) {
      this.spr_u203C_ = Double.NaN;
      this.spr_u2020_ = Double.NaN;
      this.spr_u2026_ = Double.NaN;
      int a = 1;
      sprcfa ax;
      if ((ax = sprpoaa.spr_u2026__u258B_/* $VF was: spr…▋ */()) == null) {
         ax = sprpoaa.spr_u3028__u258A_/* $VF was: spr〨▊ */();
      }

      sprcfa sprvyaax;
      if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprvyaa.class).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() == 8) {
         a = 8;
         sprvyaax = ax;
      } else {
         a = 12700;
         sprvyaax = ax;
      }

      if (sprvyaax != null) {
         this.spr_u2122_ = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / a;
         this.spr_u2031_ = ax.spr_u3181_() / a;
         this.spr_u2021_ = ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / a;
         this.spr_u00A7_ = ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / a;
         int axx = 0;
         if (ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 0 && this.spr_u2122_ == 0.0) {
            axx++;
         }

         if (ax.spr_u3181_() > 0 && this.spr_u2031_ == 0.0) {
            axx++;
         }

         if (ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0 && this.spr_u2021_ == 0.0) {
            axx++;
         }

         if (ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0 && this.spr_u00A7_ == 0.0) {
            axx++;
         }

         if (axx > 1) {
            int b0 = 8;
            this.spr_u2122_ = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / b0;
            this.spr_u2031_ = ax.spr_u3181_() / b0;
            this.spr_u2021_ = ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / b0;
            this.spr_u00A7_ = ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / b0;
         }
      }

      if (sprpoaa.spr_u2582__u2520_/* $VF was: spr▂┠ */() != null) {
         this.spr_u00AE_ = sprpoaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u2542__u25A2_/* $VF was: spr╂▢ */();
         this.spr_u2019_ = sprpoaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u25A1__u25A4_/* $VF was: spr□▤ */();
      }

      if (sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */() != null) {
         a = 12700;
         this.spr_u201D_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / a;
         this.spr_u203C_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u3181_() / a;
         this.spr_u2020_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / a;
         this.spr_u2026_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / a;
         int k = 0;
         if (sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 0 && this.spr_u201D_ == 0.0) {
            k++;
         }

         if (sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u3181_() > 0 && this.spr_u203C_ == 0.0) {
            k++;
         }

         if (sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0 && this.spr_u2020_ == 0.0) {
            k++;
         }

         if (sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0 && this.spr_u2026_ == 0.0) {
            k++;
         }

         if (k > 0) {
            int b1 = 8;
            this.spr_u201D_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / b1;
            this.spr_u203C_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u3181_() / b1;
            this.spr_u2020_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / b1;
            this.spr_u2026_ = sprpoaa.spr_u2555__u201C_/* $VF was: spr╕“ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / b1;
         }
      }

      this.spr_u00B6_ = 0.0F;
      sprotaa sprotaa;
      if (sprpoaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null
         && (
               sprotaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprpoaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(4), sprotaa.class
               )
            )
            != null) {
         long axx;
         if (((axx = (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) >> 16) & 4294967295L & 32768L) != 0L) {
            axx = 360L - (65535L - (axx & 4294967295L) + 1L);
         }

         this.spr_u00B6_ = (int)(axx & 4294967295L);
         this.spr_u00B6_ %= 360.0F;
         if (this.spr_u00B6_ < 0.0F) {
            this.spr_u00B6_ += 360.0F;
         }

         if ((this.spr_u2019_ || this.spr_u00AE_) && (!this.spr_u2019_ || !this.spr_u00AE_)) {
            this.spr_u00B6_ = 360.0F - this.spr_u00B6_;
         }

         if (this.spr_u00B6_ >= 45.0F && this.spr_u00B6_ < 135.0F || this.spr_u00B6_ >= 225.0F && this.spr_u00B6_ < 315.0F) {
            this.spr_u2122_ = this.spr_u2122_ + (this.spr_u2021_ - this.spr_u00A7_) / 2.0;
            this.spr_u2031_ = this.spr_u2031_ + (this.spr_u00A7_ - this.spr_u2021_) / 2.0;
            double axxx = this.spr_u2021_;
            this.spr_u2021_ = this.spr_u00A7_;
            this.spr_u00A7_ = axxx;
         }
      }

      this.spr_u258B__u2591_/* $VF was: spr▋░ */(this.spr_u2122_, this.spr_u2031_, this.spr_u2021_, this.spr_u00A7_, this.spr_u00B6_, this.spr_u00AE_, this.spr_u2019_);
      this.spr_u25A0__u2591_/* $VF was: spr■░ */(this.spr_u201D_, this.spr_u203C_, this.spr_u2020_, this.spr_u2026_);
   }

   public sprpqz() {
      this.spr_u203C_ = Double.NaN;
      this.spr_u2020_ = Double.NaN;
      this.spr_u2026_ = Double.NaN;
   }
}
