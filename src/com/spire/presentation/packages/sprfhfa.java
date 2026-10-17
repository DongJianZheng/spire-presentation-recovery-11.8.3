package com.spire.presentation.packages;

public class sprfhfa {
   private sprvna spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = 1;

   public int spr_u2551__u2446_/* $VF was: spr║⑆ */() {
      return this.spr_u201D_;
   }

   public sprvna spr_u2502__u2018__uFEFF__u2014_/* $VF was: spr│‘﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u25CF__u203B_/* $VF was: spr●※ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 5;
      int k1 = 5 << 4 ^ 3 << 1;
      int l1 = 5 << 3 ^ 3;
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

   public void spr_u2030__u2019__uFEFF__u2014_/* $VF was: spr‰’﻿— */(sprvna sprvna) {
      this.spr_u203C_ = sprvna;
   }

   public void spr_u222D__u2019__uFEFF__u2014_/* $VF was: spr∭’﻿— */(int i) {
      if (i != 1 && i != 4 && i != 8) {
         throw new sprmmia();
      }

      this.spr_u2031_ = i;
   }

   public void spr_u21C7__u2018__uFEFF__u2014_/* $VF was: spr⇇‘﻿— */(int i) {
      this.spr_u201D_ = i;
   }
}
