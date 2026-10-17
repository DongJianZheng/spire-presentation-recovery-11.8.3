package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartLegend;

@sprtea
public abstract class sprylaa {
   private int spr_u2026_;
   private sprdzz spr_u203C_;
   private sprbmaa spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   @Deprecated
   public abstract sprjlaa spr_u2501__u25A6_/* $VF was: spr━▦ */();

   @sprtea
   public void spr_u232B__u2542_/* $VF was: spr⌫╂ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 4;
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = 1 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public int spr_u2046__u25A5_/* $VF was: spr⁆▥ */() {
      return this.spr_u2026_;
   }

   public sprylaa(sprbmaa sprbmaa) {
      this.spr_u201D_ = sprbmaa;
      this.spr_u203C_ = sprbmaa;
   }

   @sprtea
   public void spr_u25CD__u25A7_/* $VF was: spr◍▧ */(sprdzz sprdzz) {
      this.spr_u203C_ = sprdzz;
   }

   @sprtea
   public sprdzz spr_u252D__u25A6_/* $VF was: spr┭▦ */() {
      return this.spr_u203C_;
   }

   @sprtea
   @Deprecated
   public sprbmaa spr_u232B__u2122_/* $VF was: spr⌫™ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u25CD__u25A6_/* $VF was: spr◍▦ */(sprdzz sprdzz) {
      this.spr_u203C_ = sprdzz;
   }

   @sprtea
   public void spr_u252B__u25A6_/* $VF was: spr┫▦ */(int i) {
      this.spr_u2026_ = i;
   }

   @sprtea
   public void spr_u258D__u25A7_/* $VF was: spr▍▧ */(int i) {
      if (this.spr_u203C_.spr_u00AC__u00A7_/* $VF was: spr¬§ */() != i) {
         String s = ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0013B\u001f\u0011\u0001\u0001\u0007\u0011\u0018D\u000e\u0011\u0001\u0000\u0007\u001f");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = i;
         aobject[1] = this.spr_u203C_.spr_u00AC__u00A7_/* $VF was: spr¬§ */();
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      this.spr_u203C_ = this.spr_u203C_.spr_u00AC__u25D1_/* $VF was: spr¬◑ */();
   }

   @sprtea
   public void spr_u2042__u25A5_/* $VF was: spr⁂▥ */(sprdzz sprdzz) {
      this.spr_u2514__u25A6_/* $VF was: spr└▦ */(this.spr_u203C_, sprdzz, this.spr_u203C_.spr_u215D__u253A_/* $VF was: spr⅝┺ */());
   }

      public void spr_u2514__u25A6_(com.spire.presentation.packages.sprdzz arg0, com.spire.presentation.packages.sprdzz arg1, com.spire.presentation.packages.sprdzz arg2) {
      this.spr_u2020__u25A5_((com.spire.presentation.packages.sprdzz)(arg0), (com.spire.presentation.packages.sprdzz)(arg1), (com.spire.presentation.packages.sprdzz)(arg2), (boolean)(((1 & 1) != 0)));
      return;
   }


   @sprtea
   public void spr_u2153__u25A7_/* $VF was: spr⅓▧ */(sprdzz sprdzz) {
      this.spr_u203C_ = sprdzz;
   }

   @sprtea
   public void spr_u2158__u25A6_/* $VF was: spr⅘▦ */(sprdzz sprdzz) {
      this.spr_u203C_.spr_u257D__u25D1_/* $VF was: spr╽◑ */(sprdzz);
      sprdzz.spr_u25A0__u25A1_/* $VF was: spr■□ */(this.spr_u203C_);
      this.spr_u203C_ = sprdzz;
   }

   @sprtea
   public boolean spr_u2502__u2542_/* $VF was: spr│╂ */() {
      return this.spr_u2031_;
   }

   private void spr_u2020__u25A5_(com.spire.presentation.packages.sprdzz arg0, com.spire.presentation.packages.sprdzz arg1, com.spire.presentation.packages.sprdzz arg2, boolean arg3) {
      if ((arg3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprdzz recoveredValue0 = ((com.spire.presentation.packages.sprdzz)(arg0)).spr_u00A9__u25D0_((com.spire.presentation.packages.sprdzz)(arg1), (com.spire.presentation.packages.sprdzz)(arg2));
         return;
      } else {
         com.spire.presentation.packages.sprdzz recoveredValue1 = ((com.spire.presentation.packages.sprdzz)(arg0)).spr_u215D__u253A_();
         if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue1))) {
            com.spire.presentation.packages.sprdzz recoveredValue2 = ((com.spire.presentation.packages.sprdzz)(arg0)).spr_u2121__u25D1_((com.spire.presentation.packages.sprdzz)(arg1), (com.spire.presentation.packages.sprdzz)(arg2));
            return;
         } else {
            int recoveredValue3 = ((com.spire.presentation.packages.sprdzz)(arg0)).spr_u257D__u25D1_((com.spire.presentation.packages.sprlfa)(arg1));
            return;
         }
      }
   }
}
