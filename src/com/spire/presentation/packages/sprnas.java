package com.spire.presentation.packages;

public final class sprnas {
   private sprpjs spr_u2031_;

   public sprnas(sprpjs sprpjs) {
      this.spr_u2031_ = sprpjs;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = 4 << 3 ^ 5;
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

   public void spr_u250E__u2546_/* $VF was: spr┎╆ */() {
      sprfjs a;
      int i = (a = this.spr_u2031_.spr_u2541__u2545_/* $VF was: spr╁╅ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */();

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         a.spr_u2534_/* $VF was: spr┴ */(ax++).spr_uFEFF__u2014__u2547_/* $VF was: spr﻿—╇ */().spr_u250E__u2546_/* $VF was: spr┎╆ */();
      }
   }
}
