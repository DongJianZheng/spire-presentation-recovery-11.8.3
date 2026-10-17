package com.spire.presentation.packages;

public class sprjgka {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() {
      return this.spr_u201D_;
   }

   public int spr_u2582__u2449__uFEFF__u2014_/* $VF was: spr▂⑉﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2550__u2449__uFEFF__u2014_/* $VF was: spr═⑉﻿— */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u25A7__u2449__uFEFF__u2014_/* $VF was: spr▧⑉﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u2446__u244A__uFEFF__u2014_/* $VF was: spr⑆⑊﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3;
      int l1 = (2 ^ 5) << 3 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
