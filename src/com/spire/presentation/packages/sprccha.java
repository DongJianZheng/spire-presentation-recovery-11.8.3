package com.spire.presentation.packages;

public abstract class sprccha {
   public abstract Object spr_u2243__uFE3C__uFEFF__u2014_/* $VF was: spr≃︼﻿— */();

   public abstract sprzqga spr_u232E__u2023__uFEFF__u2014_/* $VF was: spr⌮‣﻿— */();

   public abstract boolean spr_u2518__uFE3C__uFEFF__u2014_/* $VF was: spr┘︼﻿— */();

   public abstract boolean spr_u2109__u2019__uFEFF__u2014_/* $VF was: spr℉’﻿— */();

   public abstract sprvfia spr_u2594__u21AE_/* $VF was: spr▔↮ */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3;
      int k1 = 5 << 4 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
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

   public abstract long spr_u2153__uFE3B__uFEFF__u2014_/* $VF was: spr⅓︻﻿— */();

   public abstract sprgtja spr_u2157__uFE3B__uFEFF__u2014_/* $VF was: spr⅗︻﻿— */();

   public abstract String spr_u2540_/* $VF was: spr╀ */();

   public abstract double spr_u2513__u2542_/* $VF was: spr┓╂ */();

   public abstract int spr_u254B__u2542_/* $VF was: spr╋╂ */();
}
