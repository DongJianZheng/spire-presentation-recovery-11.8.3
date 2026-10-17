package com.spire.presentation.packages;

public class sprkgba {
   public static sprphja spr_u2585__u322B__u20E1_/* $VF was: spr▅㈫⃡ */(sprphja sprphja) {
      return new sprphja(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static sprphja spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(sprlfja sprlfja) {
      return spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(sprlfja);
   }

   public static sprpeja spr_u232E__u322B__u20E1_/* $VF was: spr⌮㈫⃡ */(sprpeja sprpeja) {
      return sprpeja;
   }

   public static sprgeja spr_u2156__u322F__u20E0_/* $VF was: spr⅖㈯⃠ */(sprgeja sprgeja) {
      return new sprgeja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static sprpeja spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(sprpeja sprpeja) {
      return new sprpeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 4 ^ 1;
      int i2 = 2 << 3 ^ 3 ^ 5;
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

   public static sprlfja spr_u2533__u322F__u20E0_/* $VF was: spr┳㈯⃠ */(sprlfja sprlfja) {
      return new sprlfja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public static sprgeja spr_u2153__u322F__u20E0_/* $VF was: spr⅓㈯⃠ */(sprdrja sprdrja) {
      return sprgeja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(sprpeja.spr_u2581__u232E__uFEFF__u2014_/* $VF was: spr▁⌮﻿— */(sprdrja.getBounds()));
   }

   public static float[] spr_u252D__u322B__u20E1_/* $VF was: spr┭㈫⃡ */(sprfqja sprfqja) {
      return sprfqja.spr_u2247__u00A9_/* $VF was: spr≇© */();
   }
}
