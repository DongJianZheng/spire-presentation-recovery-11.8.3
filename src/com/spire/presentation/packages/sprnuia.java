package com.spire.presentation.packages;

public abstract class sprnuia {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 2 ^ 5;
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

   public abstract int spr_u252C__u224C__uFEFF__u2014_/* $VF was: spr┬≌﻿— */();

   public abstract int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
}
