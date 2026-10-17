package com.spire.presentation.packages;

public class sprczx {
   private sprcfba spr_u2031_;

   public sprczx(sprcfba sprcfba, boolean i) {
      if (i) {
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprcfba != null);
      }

      this.spr_u232B__u2588_/* $VF was: spr⌫█ */(sprcfba);
   }

   public sprcfba spr_u2523__u2587_/* $VF was: spr┣▇ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ 5 << 1;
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

   private void spr_u232B__u2588_(com.spire.presentation.packages.sprcfba arg0) {
      this.spr_u2031_ = arg0;
      return;
   }
}
