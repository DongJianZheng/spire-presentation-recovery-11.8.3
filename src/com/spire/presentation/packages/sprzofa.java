package com.spire.presentation.packages;

import java.util.Collection;
import javax.print.attribute.standard.Sides;

public class sprzofa {
   public static boolean spr_u2102__u201D__uFEFF__u2014_/* $VF was: sprℂ”﻿— */(Collection collection) {
      return collection == null || collection.size() < 1;
   }

   public static boolean spr_u25A8__u201D__uFEFF__u2014_/* $VF was: spr▨”﻿— */(sprww sprww) {
      return sprww != null && sprww.size() > 0;
   }

   public static boolean spr_u215B__u201C__uFEFF__u2014_/* $VF was: spr⅛“﻿— */(sprww sprww) {
      return sprww == null || sprww.size() < 1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = 2 << 3 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 1 << 1;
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

   public static boolean spr_u2242__u2021__uFEFF__u2014_/* $VF was: spr≂‡﻿— */(Sides[] asides) {
      return asides == null || asides.length < 1;
   }
}
