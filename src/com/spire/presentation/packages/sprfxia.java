package com.spire.presentation.packages;

@Deprecated
public class sprfxia {
   public static sprusa spr_u2542__u2327__uFEFF__u2014_/* $VF was: spr╂⌧﻿— */() {
      return new sprjvia();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 3 << 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public static sprusa spr_u2242__u203C__uFEFF__u2014_/* $VF was: spr≂‼﻿— */() {
      return sprrqia.spr_u2538__u2328__uFEFF__u2014_/* $VF was: spr┸⌨﻿— */();
   }

   public static void spr_u00AE__u2327__uFEFF__u2014_/* $VF was: spr®⌧﻿— */(sprusa sprusa) {
      sprrqia.spr_u252B__u2328__uFEFF__u2014_/* $VF was: spr┫⌨﻿— */(sprusa);
   }
}
