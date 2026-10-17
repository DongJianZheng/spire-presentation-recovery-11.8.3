package com.spire.presentation.packages;

public final class sprqks {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 3 ^ 3 ^ 5;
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

   public static boolean spr_u224C__u2547_/* $VF was: spr≌╇ */(sprqhs sprqhs, sprqhs sprqhs2) {
      return Math.abs(sprqhs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprqhs2.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) <= 1.0E-7
         && Math.abs(sprqhs.spr_u3181_() - sprqhs2.spr_u3181_()) <= 1.0E-7;
   }
}
