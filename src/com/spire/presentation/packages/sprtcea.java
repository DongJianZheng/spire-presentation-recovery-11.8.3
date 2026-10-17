package com.spire.presentation.packages;

public abstract class sprtcea {
   public int spr_u201D_;
   public long spr_u2031_;

   public abstract void spr_u2555__u00A9__uFEFF__u2014_/* $VF was: spr╕©﻿— */(sprywea sprywea);

   public abstract void spr_u322F__u20E0__u00A9__uFEFF__u2014_/* $VF was: spr㈯⃠©﻿— */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag1 = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      boolean flag = true;
      int j1 = l;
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

   public static sprtcea spr_u25D0__u203C_/* $VF was: spr◐‼ */(int i) {
      return sprpqea.spr_u25D0__u00AE__uFEFF__u2014_/* $VF was: spr◐®﻿— */(i);
   }
}
