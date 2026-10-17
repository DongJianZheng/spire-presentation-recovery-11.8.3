package com.spire.presentation.packages;

public class sprxcja {
   public static void spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(Object object) {
   }

   public static void spr_u252B__u232C__uFEFF__u2014_/* $VF was: spr┫⌬﻿— */() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 3 << 3 ^ 1;
      int i1 = 4 << 4 ^ 5 << 1;
      int j1 = s.length();
      char[] achar1 = new char[j1];
      boolean flag = true;
      int j;
      j1 = j = j1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public static void spr_u252F__u232C__uFEFF__u2014_/* $VF was: spr┯⌬﻿— */() {
   }
}
