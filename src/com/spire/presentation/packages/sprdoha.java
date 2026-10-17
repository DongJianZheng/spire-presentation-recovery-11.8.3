package com.spire.presentation.packages;

import java.util.TimeZone;

@sprila
public final class sprdoha {
   public static sprfoha spr_u3028__u21C7__uFEFF__u2014_/* $VF was: spr〨⇇﻿— */(TimeZone timezone, sprgtja sprgtja) {
      if (timezone == null) {
         throw new sprdmia();
      }

      int i = sprgtja.spr_u25A5__u2530_/* $VF was: spr▥┰ */() == 1L ? 0 : timezone.getOffset(sprgtja.spr_u2585__u2440__uFEFF__u2014_/* $VF was: spr▅⑀﻿— */());
      return sprfoha.spr_u252F__u21C7__uFEFF__u2014_/* $VF was: spr┯⇇﻿— */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4;
      int l1 = 5 << 4 ^ 3 << 1;
      int i2 = 4 << 3 ^ 2;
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
