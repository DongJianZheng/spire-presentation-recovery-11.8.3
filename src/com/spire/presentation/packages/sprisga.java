package com.spire.presentation.packages;

public abstract class sprisga {
   public spralq spr_u00AE__u2022__uFEFF__u2014_/* $VF was: spr®•﻿— */() {
      throw new sprmmia();
   }

   public sprbqga spr_u2447__u2514_/* $VF was: spr⑇└ */() {
      throw new sprmmia();
   }

   public sprumga spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      throw new sprmmia();
   }

   public spralq spr_u253A__u2022__uFEFF__u2014_/* $VF was: spr┺•﻿— */() {
      throw new sprmmia();
   }

   public boolean spr_u252E__u2031__uFEFF__u2014_/* $VF was: spr┮‱﻿— */(sprvfia sprvfia) {
      throw new sprmmia();
   }

   public sprdrga spr_u250D__u2031__uFEFF__u2014_/* $VF was: spr┍‱﻿— */(sprvfia sprvfia) {
      throw new sprmmia();
   }

   public spralq spr_u252F__u2031__uFEFF__u2014_/* $VF was: spr┯‱﻿— */() {
      throw new sprmmia();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = 5 << 4 ^ (3 ^ 5) << 1;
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
