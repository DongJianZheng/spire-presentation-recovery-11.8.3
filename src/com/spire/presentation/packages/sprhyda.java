package com.spire.presentation.packages;

public final class sprhyda {
   private static sprhaia spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 5 << 4;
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

   public static sprhaia spr_u3028__u215E_/* $VF was: spr〨⅞ */() {
      if (spr_u2031_ == null) {
         spr_u2031_ = sprhaia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      }

      return spr_u2031_;
   }

   public static byte[] spr_u232B__u215F_/* $VF was: spr⌫⅟ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u3028__u215E_/* $VF was: spr〨⅞ */().spr_u2503__u222D__uFEFF__u2014_/* $VF was: spr┃∭﻿— */(abyte);
      return abyte;
   }

   public static byte[] spr_u244A__u215E_/* $VF was: spr⑊⅞ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u3028__u215E_/* $VF was: spr〨⅞ */().spr_u2503__u222D__uFEFF__u2014_/* $VF was: spr┃∭﻿— */(abyte);
      return abyte;
   }
}
