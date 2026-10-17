package com.spire.presentation.packages;

public final class sprpaba {
   public static void spr_u25A9__u322F__u20E0_/* $VF was: spr▩㈯⃠ */(sprgeja[] asprgeja, sprsuja sprsuja) {
      spr_u25A5__u322F__u20E0_/* $VF was: spr▥㈯⃠ */(asprgeja, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      spr_u2023__u322B__u20E1_/* $VF was: spr‣㈫⃡ */(asprgeja, sprsuja.spr_u3181_());
   }

   public static void spr_u25A5__u322F__u20E0_/* $VF was: spr▥㈯⃠ */(sprgeja[] asprgeja, float f) {
      if (f < asprgeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
         asprgeja[0].spr_u2339__u00AC_/* $VF was: spr⌹¬ */(asprgeja[0].spr_u2109__u2513_/* $VF was: spr℉┓ */() - f);
         asprgeja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(f);
      } else {
         if (f > asprgeja[0].spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
            asprgeja[0].spr_u2339__u00AC_/* $VF was: spr⌹¬ */(f - asprgeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         }
      }
   }

   public static void spr_u2023__u322B__u20E1_/* $VF was: spr‣㈫⃡ */(sprgeja[] asprgeja, float f) {
      if (f < asprgeja[0].spr_u3181_()) {
         asprgeja[0].spr_u2581__u2539_/* $VF was: spr▁┹ */(asprgeja[0].spr_u2518__u250A_/* $VF was: spr┘┊ */() - f);
         asprgeja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(f);
      } else {
         if (f > asprgeja[0].spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
            asprgeja[0].spr_u2581__u2539_/* $VF was: spr▁┹ */(f - asprgeja[0].spr_u3181_());
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = 5 << 3 ^ 4;
      int i2 = 1 << 3 ^ 3;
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
