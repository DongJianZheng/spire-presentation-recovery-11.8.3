package com.spire.presentation.packages;

public class sprmuea {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 3;
      int l1 = 2 << 3 ^ 3 ^ 5;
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

   public static sprbsea spr_u203B__u2122__uFEFF__u2014_/* $VF was: spr※™﻿— */(spreen spreen, int i) {
      return i == 19789 ? new sprzqea(spreen) : new sprbsea(spreen);
   }
}
