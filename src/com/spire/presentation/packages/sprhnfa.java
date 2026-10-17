package com.spire.presentation.packages;

public abstract class sprhnfa extends spropea implements sprfwa {
   private final int spr_u2019_;
   private final sprfwa spr_u00B6_;
   private final int spr_u201C_;
   private final double spr_u2018_;
   private final double spr_u2020_;
   private final int spr_u2026_;
   private final double spr_u203C_;
   private final int spr_u201D_;
   private final double spr_u2031_;

   public double spr_u2589__u00A7_/* $VF was: spr▉§ */() {
      return this.spr_u203C_;
   }

   public double spr_u257D__u00A7_/* $VF was: spr╽§ */() {
      return this.spr_u2020_;
   }

   public double spr_u2528__u201C__uFEFF__u2014_/* $VF was: spr┨“﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_;
   }

   public double spr_u00A9__u201C__uFEFF__u2014_/* $VF was: spr©“﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public abstract void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2);

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_;
   }

   public sprfwa spr_u2031__u00B6__uFEFF__u2014_/* $VF was: spr‱¶﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */() {
      return this.spr_u2019_;
   }

   public sprcrfa spr_uFE3B__u201C__uFEFF__u2014_/* $VF was: spr︻“﻿— */(sprcrfa sprcrfa) {
      int i = (int)(sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */() * this.spr_u203C_ + 0.5);
      int j;
      if ((int)(((j = (int)(sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() * this.spr_u203C_ + 0.5)) + 0.5) * this.spr_u2018_) < sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {
         j++;
      }

      if (j > 0 && (int)((j - 0.5) * this.spr_u2018_) == sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {
         j--;
      }

      if ((int)((i - 0.5) * this.spr_u2018_) >= sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
         i--;
      }

      if (i < this.spr_u201C_ && (int)((i + 0.5) * this.spr_u2018_) < sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
         i++;
      }

      int k = (int)(sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */() * this.spr_u2020_ + 0.5);
      int l;
      if ((int)(((l = (int)(sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() * this.spr_u2020_ + 0.5)) + 0.5) * this.spr_u2031_) < sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()) {
         l++;
      }

      if (l > 0 && (int)((l - 0.5) * this.spr_u2031_) == sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()) {
         l--;
      }

      if ((int)((k - 0.5) * this.spr_u2031_) >= sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
         k--;
      }

      if (k < this.spr_u2019_ && (int)((k + 0.5) * this.spr_u2031_) < sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
         k++;
      }

      return new sprcrfa(j, l, i - j, k - l);
   }

   public sprhnfa(int i, int j, int k, int l, sprfwa sprfwa) {
      this.spr_u00B6_ = sprfwa;
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u201C_ = k;
      this.spr_u2019_ = l;
      this.spr_u203C_ = (double)k / i;
      this.spr_u2020_ = (double)l / j;
      this.spr_u2018_ = 1.0 / this.spr_u203C_;
      this.spr_u2031_ = 1.0 / this.spr_u2020_;
   }

   public static sprhnfa spr_u2515__u201C__uFEFF__u2014_/* $VF was: spr┕“﻿— */(int i, int j, int k, int l, int i1, sprfwa sprfwa) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
            return new sprxsfa(i, j, k, l, i1, sprfwa);
         case 6:
            return new sprumfa(j, k, l, i1, sprfwa);
         case 7:
            return new sprvvfa(j, k, l, i1, sprfwa);
         default:
            throw new sprawja(
               sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0004h\ba\u0004O\u0018k\u0004"),
               spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001frWe\u0012d\u001em\u00127\u0003n\u0007rW~\u00047\u0019x\u00037\u0004b\u0007g\u0018e\u0003r\u00139")
            );
      }
   }

   public int spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */() {
      return this.spr_u201C_;
   }
}
