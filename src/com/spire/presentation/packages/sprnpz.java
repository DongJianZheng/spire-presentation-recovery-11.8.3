package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprnpz {
   private double spr_u203B_;
   public double spr_u00A7_;
   private double spr_u2046_;
   public double spr_u2122_ = Double.NaN;
   public double spr_u2021_;
   private double spr_u2022_;
   public boolean spr_u00AE_;
   private double spr_u00A9_;
   public boolean spr_u2019_;
   public float spr_u00B6_;
   private double spr_u201C_;
   private double spr_u2018_;
   private double spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   public double spr_u2031_ = Double.NaN;

   public sprnpz() {
      this.spr_u2021_ = Double.NaN;
      this.spr_u00A7_ = Double.NaN;
      this.spr_u00B6_ = Float.NaN;
      this.spr_u00AE_ = false;
      this.spr_u2019_ = false;
      this.spr_u201C_ = 1.0;
      this.spr_u2026_ = 1.0;
      this.spr_u00A9_ = Double.NaN;
      this.spr_u2022_ = Double.NaN;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return (float)this.spr_u2021_;
   }

   public void spr_u00B6__u2591_/* $VF was: spr¶░ */(double d0, double d1, double d2, double d3) {
      this.spr_u2122_ = d0;
      this.spr_u2031_ = d1;
      this.spr_u2021_ = d2;
      this.spr_u00A7_ = d3;
      this.spr_u00A9_ = d0 + d2 / 2.0;
      this.spr_u2022_ = d1 + d3 / 2.0;
   }

   public double spr_u2589__u00A7_/* $VF was: spr▉§ */() {
      return this.spr_u201C_;
   }

   public void spr_u250D__u2591_/* $VF was: spr┍░ */(sprhfr sprhfr, String s, String s1, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      if (i
         || !Double.isNaN(this.spr_u2122_)
         || !Double.isNaN(this.spr_u2031_)
         || !Double.isNaN(this.spr_u2021_)
         || !Double.isNaN(this.spr_u00A7_)
         || !Float.isNaN(this.spr_u00B6_) && this.spr_u00B6_ != 0.0F) {
         sprhfr sprhfrx;
         sprhfr sprhfrxx;
         ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null ? (sprhfrxx = sprhfrx) : (sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1)))
            .spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         if (!Double.isNaN(this.spr_u2122_) || !Double.isNaN(this.spr_u2031_)) {
            sprhfrx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("off", s2);
            sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("x", "", this.spr_u2122_, Double.NaN);
            sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("y", "", this.spr_u2031_, Double.NaN);
         }

         if (!Double.isNaN(this.spr_u2021_) || !Double.isNaN(this.spr_u00A7_)) {
            sprhfrx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("ext", s2);
            sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("cx", "", this.spr_u2021_, Double.NaN);
            sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("cy", "", this.spr_u00A7_, Double.NaN);
         }

         if (!Float.isNaN(this.spr_u00B6_)) {
            sprhfrxx.spr_u257A__u253B_/* $VF was: spr╺┻ */("rot", "", this.spr_u00B6_, 0.0F);
         }

         sprhfrxx.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipH", "", this.spr_u00AE_, false);
         sprhfrxx.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipV", "", this.spr_u2019_, false);
      } else {
         sprhfr.spr_u00AC__u253B_/* $VF was: spr¬┻ */(s, s1);
      }
   }

   public void spr_u2514__u253F_/* $VF was: spr└┿ */(float f) {
      this.spr_u2031_ = f;
   }

   public void spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      this.spr_u250D__u2591_/* $VF was: spr┍░ */(sprhfr, s, "http://schemas.openxmlformats.org/drawingml/2006/main", false);
   }

   public void spr_u25A0__u2591_/* $VF was: spr■░ */(double d0, double d1, double d2, double d3) {
      this.spr_u2018_ = d0;
      this.spr_u2020_ = d1;
      this.spr_u2046_ = d2;
      this.spr_u201D_ = d3;
      this.spr_u203C_ = this.spr_u2018_ + this.spr_u2046_ / 2.0;
      this.spr_u203B_ = this.spr_u2020_ + this.spr_u201D_ / 2.0;
      this.spr_u253E__u2591_/* $VF was: spr┾░ */();
   }

   public double spr_u252B__u2591_/* $VF was: spr┫░ */() {
      return this.spr_u2018_;
   }

   public double spr_uFE34__u2591_/* $VF was: spr︴░ */() {
      return this.spr_u203B_;
   }

   public double spr_u257D__u00A7_/* $VF was: spr╽§ */() {
      return this.spr_u2026_;
   }

   public sprgeja spr_u25A1__u2590_/* $VF was: spr□▐ */() {
      return new sprgeja((float)this.spr_u2018_, (float)this.spr_u2020_, (float)this.spr_u2046_, (float)this.spr_u201D_);
   }

   public sprnpz(sprnpz sprnpz) {
      this.spr_u2021_ = Double.NaN;
      this.spr_u00A7_ = Double.NaN;
      this.spr_u00B6_ = Float.NaN;
      this.spr_u00AE_ = false;
      this.spr_u2019_ = false;
      this.spr_u201C_ = 1.0;
      this.spr_u2026_ = 1.0;
      this.spr_u00A9_ = Double.NaN;
      this.spr_u2022_ = Double.NaN;
      this.spr_u2122_ = sprnpz.spr_u2122_;
      this.spr_u2031_ = sprnpz.spr_u2031_;
      this.spr_u2021_ = sprnpz.spr_u2021_;
      this.spr_u00A7_ = sprnpz.spr_u00A7_;
      this.spr_u00B6_ = sprnpz.spr_u00B6_;
      this.spr_u00AE_ = sprnpz.spr_u00AE_;
      this.spr_u2019_ = sprnpz.spr_u2019_;
      this.spr_u2018_ = sprnpz.spr_u2018_;
      this.spr_u2020_ = sprnpz.spr_u2020_;
      this.spr_u2046_ = sprnpz.spr_u2046_;
      this.spr_u201D_ = sprnpz.spr_u201D_;
      this.spr_u201C_ = sprnpz.spr_u201C_;
      this.spr_u2026_ = sprnpz.spr_u2026_;
      this.spr_u203C_ = sprnpz.spr_u203C_;
      this.spr_u203B_ = sprnpz.spr_u203B_;
      this.spr_u00A9_ = sprnpz.spr_u00A9_;
      this.spr_u2022_ = sprnpz.spr_u2022_;
   }

   public void spr_u250A__u2578_/* $VF was: spr┊╸ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public boolean spr_u2534__u2578_/* $VF was: spr┴╸ */() {
      return this.spr_u2019_;
   }

   public float spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return (float)this.spr_u2122_;
   }

   public void spr_u253E__u2591_/* $VF was: spr┾░ */() {
      this.spr_u201C_ = !(Math.abs(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - this.spr_u2046_) < 0.001) && this.spr_u2046_ != 0.0 && this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0.0F
         ? this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / this.spr_u2046_
         : 1.0;
      this.spr_u2026_ = !(Math.abs(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u201D_) < 0.001) && this.spr_u201D_ != 0.0 && this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0.0F
         ? this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / this.spr_u201D_
         : 1.0;
   }

   public void spr_u258B__u2591_/* $VF was: spr▋░ */(double d0, double d1, double d2, double d3, float f, boolean i, boolean j) {
      this.spr_u06E9__u2591_/* $VF was: spr۩░ */(d0, d1, d2, d3, f);
      this.spr_u00AE_ = (boolean)i;
      this.spr_u2019_ = (boolean)j;
   }

   public void spr_u2159__u254B_/* $VF was: spr⅙╋ */(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }

   public sprnpz(sprhfr sprhfr) {
      this.spr_u2021_ = Double.NaN;
      this.spr_u00A7_ = Double.NaN;
      this.spr_u00B6_ = Float.NaN;
      this.spr_u00AE_ = false;
      this.spr_u2019_ = false;
      this.spr_u201C_ = 1.0;
      this.spr_u2026_ = 1.0;
      this.spr_u00A9_ = Double.NaN;
      this.spr_u2022_ = Double.NaN;
      if (sprhfr != null) {
         this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrxx;
      sprhfr sprhfrx;
      if ((sprhfrxx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("off", s)) != null) {
         sprhfrx = sprhfr;
         this.spr_u2122_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("x", "", Double.NaN);
         this.spr_u2031_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("y", "", Double.NaN);
      } else {
         this.spr_u2122_ = this.spr_u2031_ = Double.NaN;
         sprhfrx = sprhfr;
      }

      sprnpz sprnpz;
      if ((sprhfrxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("ext", s)) != null) {
         sprnpz = this;
         this.spr_u2021_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("cx", "", Double.NaN);
         this.spr_u00A7_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("cy", "", Double.NaN);
      } else {
         this.spr_u2021_ = this.spr_u00A7_ = Double.NaN;
         sprnpz = this;
      }

      sprnpz.spr_u00B6_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("rot", "", 0.0F);
      this.spr_u00AE_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("flipH", "", false);
      this.spr_u2019_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("flipV", "", false);
      this.spr_u258B__u2591_/* $VF was: spr▋░ */(this.spr_u2122_, this.spr_u2031_, this.spr_u2021_, this.spr_u00A7_, this.spr_u00B6_, this.spr_u00AE_, this.spr_u2019_);
   }

   public float spr_u3181_() {
      return (float)this.spr_u2031_;
   }

   public void spr_u25A0__u253F_/* $VF was: spr■┿ */(float f) {
      this.spr_u2122_ = f;
   }

   public float spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u00B6_;
   }

   public double spr_u2327__u2591_/* $VF was: spr⌧░ */() {
      return this.spr_u203C_;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u2021_ = f;
   }

   public boolean spr_u2590__u2578_/* $VF was: spr▐╸ */() {
      return this.spr_u00AE_;
   }

   public double spr_u2584__u2591_/* $VF was: spr▄░ */() {
      return this.spr_u2020_;
   }

   public double spr_u253B__u253E_/* $VF was: spr┻┾ */() {
      return this.spr_u2022_;
   }

   public double spr_u00AC__u2591_/* $VF was: spr¬░ */() {
      return this.spr_u201D_;
   }

   public void spr_u257B__u2540_/* $VF was: spr╻╀ */(float f) {
      this.spr_u00B6_ = f;
   }

   public void spr_u2476__u2591_/* $VF was: spr⑶░ */(sprhfr sprhfr, String s, String s1, float f, float f1, float f2, float f3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr = sprhfr.spr_u232D__u253B_/* $VF was: spr⌭┻ */(s, s1);
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      sprhfr sprhfrx;
      (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("off", s2)).spr_u2550__u253B_/* $VF was: spr═┻ */("x", "", Double.isNaN(this.spr_u2122_) ? f : this.spr_u2122_, Double.NaN);
      sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("y", "", Double.isNaN(this.spr_u2031_) ? f1 : this.spr_u2031_, Double.NaN);
      (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("ext", s2)).spr_u2550__u253B_/* $VF was: spr═┻ */("cx", "", Double.isNaN(this.spr_u2021_) ? f2 : this.spr_u2021_, Double.NaN);
      sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("cy", "", Double.isNaN(this.spr_u00A7_) ? f3 : this.spr_u00A7_, Double.NaN);
      if (!Float.isNaN(this.spr_u00B6_)) {
         sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("rot", "", this.spr_u00B6_, 0.0F);
      }

      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipH", "", this.spr_u00AE_, false);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("flipV", "", this.spr_u2019_, false);
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      this.spr_u00A7_ = f;
   }

   public void spr_u2557__u2591_/* $VF was: spr╗░ */(sprgeja sprgeja) {
      this.spr_u25A0__u2591_/* $VF was: spr■░ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u06E9__u2591_/* $VF was: spr۩░ */(double d0, double d1, double d2, double d3, float f) {
      this.spr_u00B6__u2591_/* $VF was: spr¶░ */(d0, d1, d2, d3);
      this.spr_u00B6_ = f;
   }

   public double spr_u2447__u253E_/* $VF was: spr⑇┾ */() {
      return this.spr_u00A9_;
   }

   public sprnpz(sprksaa sprksaa) {
      this.spr_u2021_ = Double.NaN;
      this.spr_u00A7_ = Double.NaN;
      this.spr_u00B6_ = Float.NaN;
      this.spr_u00AE_ = false;
      this.spr_u2019_ = false;
      this.spr_u201C_ = 1.0;
      this.spr_u2026_ = 1.0;
      this.spr_u00A9_ = Double.NaN;
      this.spr_u2022_ = Double.NaN;
      int a = 12700;
      sprcfa ax;
      if ((ax = sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */()) == null) {
         ax = sprksaa.spr_u3028__u258A_/* $VF was: spr〨▊ */();
      }

      if (ax != null) {
         this.spr_u2122_ = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / a;
         this.spr_u2031_ = ax.spr_u3181_() / a;
         this.spr_u2021_ = ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / a;
         this.spr_u00A7_ = ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / a;
         int i = 0;
         int axx = 0;
         if (ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != 0 && this.spr_u2122_ == 0.0) {
            i++;
         }

         if (ax.spr_u3181_() != 0 && this.spr_u2031_ == 0.0) {
            i++;
         }

         if (ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0 && this.spr_u2021_ == 0.0) {
            i++;
         }

         if (ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0 && this.spr_u00A7_ == 0.0) {
            i++;
         }

         if (Math.abs(this.spr_u2122_) > 10.0) {
            axx++;
         }

         if (Math.abs(this.spr_u2031_) > 10.0) {
            axx++;
         }

         if (Math.abs(this.spr_u2021_) > 10.0) {
            axx++;
         }

         if (Math.abs(this.spr_u00A7_) > 10.0) {
            axx++;
         }

         if (i >= 1 && axx == 0) {
            float axxx = 8.0F;
            this.spr_u2122_ = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / axxx;
            this.spr_u2031_ = ax.spr_u3181_() / axxx;
            this.spr_u2021_ = ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axxx;
            this.spr_u00A7_ = ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / axxx;
         }
      }

      this.spr_u00B6_ = 0.0F;
      if (sprksaa.spr_u2582__u2520_/* $VF was: spr▂┠ */() != null) {
         this.spr_u00AE_ = sprksaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u2542__u25A2_/* $VF was: spr╂▢ */();
         this.spr_u2019_ = sprksaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u25A1__u25A4_/* $VF was: spr□▤ */();
      }

      sprotaa sprotaa;
      if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null
         && (
               sprotaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(4), sprotaa.class
               )
            )
            != null) {
         long k;
         if (((k = (sprotaa.spr_u2540_/* $VF was: spr╀ */() & 4294967295L) >> 16) & 4294967295L & 32768L) != 0L) {
            k = 360L - (65535L - (k & 4294967295L) + 1L);
         }

         this.spr_u00B6_ = (int)(k & 4294967295L);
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
            double axx = this.spr_u2021_;
            this.spr_u2021_ = this.spr_u00A7_;
            this.spr_u00A7_ = axx;
         }
      }

      this.spr_u00B6__u2591_/* $VF was: spr¶░ */(this.spr_u2122_, this.spr_u2031_, this.spr_u2021_, this.spr_u00A7_);
   }

   public double spr_u25A5__u2591_/* $VF was: spr▥░ */() {
      return this.spr_u2046_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return (float)this.spr_u00A7_;
   }
}
