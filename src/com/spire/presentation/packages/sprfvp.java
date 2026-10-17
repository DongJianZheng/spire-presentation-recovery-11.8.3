package com.spire.presentation.packages;


import com.spire.presentation.packages.sprnyn;
import com.spire.presentation.packages.sprpop;
import com.spire.presentation.packages.sprsvy;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvvja;
@sprtea
public class sprfvp {
   private static final int spr_u2020_ = 4;
   private int spr_u2026_;
   private static double spr_u203C_;
   private double[] spr_u201D_;
   private static double[] spr_u2031_;

   static {
      double[] adouble = new double[0];
      boolean flag = true;
      spr_u2031_ = adouble;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_;
   }

   public double spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      double d0 = this.spr_u201D_[--this.spr_u2026_];
      this.spr_u201D_[this.spr_u2026_] = spr_u203C_;
      return d0;
   }

   public sprfvp(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017]\u0004]\u0017U\u0000E"));
      double[] adouble = new double[i];
      boolean flag = true;
      this.spr_u201D_ = adouble;
   }

   public void spr_u2510__u2521_/* $VF was: spr┐┡ */() {
      int i = (int)(this.spr_u201D_.length * 0.9);
      if (this.spr_u2026_ < i) {
         double[] adouble1 = new double[this.spr_u2026_];
         boolean flag = true;
         double[] adouble = adouble1;
         System.arraycopy(this.spr_u201D_, 0, adouble, 0, this.spr_u2026_);
         this.spr_u201D_ = adouble;
      }
   }

   public sprfvp(sprfvp sprfvp) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(sprfvp, sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001am\rg"));
      this.spr_u2026_ = sprfvp.spr_u2026_;
      double[] adouble = new double[this.spr_u2026_];
      boolean flag = true;
      this.spr_u201D_ = adouble;
      System.arraycopy(sprfvp.spr_u201D_, 0, this.spr_u201D_, 0, this.spr_u2026_);
   }

   public double[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      double[] adouble1 = new double[this.spr_u2026_];
      boolean flag = true;
      double[] adouble = adouble1;
      this.spr_u2581__u2529_/* $VF was: spr▁┩ */(adouble1, 0);
      return adouble;
   }

   public boolean spr_u2589__u2522_/* $VF was: spr▉┢ */(double d0) {
      return this.spr_u2026_ == 0 ? false : sprvvja.spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), d0, this.spr_u2026_ - 1, this.spr_u2026_) >= 0;
   }

   public sprfvp(double[] adouble) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(adouble, "array");
      this.spr_u2026_ = adouble.length;
      double[] adouble1 = new double[this.spr_u2026_];
      boolean flag = true;
      this.spr_u201D_ = adouble1;
      System.arraycopy(adouble, 0, this.spr_u201D_, 0, adouble.length);
   }

   public double spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      this.spr_u06E9__u2522_/* $VF was: spr۩┢ */();
      return this.spr_u201D_[this.spr_u2026_ - 1];
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, this.spr_u2026_);
      this.spr_u2026_ = 0;
   }

   public sprfvp() {
      this.spr_u201D_ = spr_u2031_;
   }

   public void spr_u252F__u2522_/* $VF was: spr┯┢ */(double d0) {
      if (this.spr_u2026_ == this.spr_u201D_.length) {
         int i = this.spr_u201D_.length == 0 ? 4 : this.spr_u201D_.length * 2;
         double[] adouble1 = new double[i];
         boolean flag = true;
         double[] adouble = adouble1;
         System.arraycopy(this.spr_u201D_, 0, adouble, 0, this.spr_u2026_);
         this.spr_u201D_ = adouble1;
      }

      this.spr_u201D_[this.spr_u2026_++] = d0;
   }

   public void spr_u2581__u2529_/* $VF was: spr▁┩ */(double[] adouble, int i) {
      sprpop.spr_u21AE__u252B_/* $VF was: spr↮┫ */(adouble, "array");
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015N\u0006]\ru\u001aX\u0011D"));
      if (i + this.spr_u2026_ > adouble.length) {
         throw new IllegalArgumentException(
            sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "X\u0006iNk\u0007z\u000bbNm\u001c~\u000fuNe\u0000h\u000btN\u007f\u001ei\re\be\u000b\u007fNm\u0000,\u0007b\u0018m\u0002e\n,\u0001j\b\u007f\u000bxN`\u000bb\tx\u0006\""
            )
         );
      }

      int j;
      for (int k = j = 0; k < this.spr_u2026_; k = j) {
         int l = j + i;
         double d0 = this.spr_u201D_[this.spr_u2026_ - j - 1];
         j++;
         adouble[l] = d0;
      }
   }

   private /* synthetic */ void spr_u06E9__u2522_() {
        if (this.spr_u2026_ == 0) {
            throw new IllegalStateException(sprnyn.spr_u2156__u201C_((String)"X\u0006iN\u007f\u001am\rgNe\u001d,\u000ba\u001ex\u0017\""));
        }
    }
}
