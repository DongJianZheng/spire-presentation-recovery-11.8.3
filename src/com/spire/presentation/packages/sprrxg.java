package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrxg {
   public static sprirk spr_u222F__u232B_/* $VF was: spr∯⌫ */(boolean i, sprmr sprmr, byte[] abyte, byte[] abyte1) {
      sprirk sprirk = new sprirk(new spretk(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8));
      sprirk.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, new sprkpk(new sprtpk(abyte), abyte1));
      return sprirk;
   }

   public static sprhfm spr_u2328__u2326_/* $VF was: spr⌨⌦ */(sprlem sprlem) {
      sprhfm sprhfm;
      if ((sprhfm = sprchl.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem)) == null) {
         sprhfm = sprnhm.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem);
      }

      return sprhfm;
   }

   public static sprirk spr_u2026__u232B_/* $VF was: spr…⌫ */(boolean i, sprmr sprmr, boolean j, byte[] abyte) {
      sprirk sprirk;
      if (j) {
         sprirk = new sprirk(new spretk(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8));
      } else {
         sprirk = new sprirk(new sprxal(sprmr));
      }

      sprtpk sprtpk = new sprtpk(abyte);
      if (j) {
         byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag = true;
         sprirk.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, new sprkpk(sprtpk, abyte1));
         return sprirk;
      } else {
         sprirk.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprtpk);
         return sprirk;
      }
   }

   public static spreuh spr_u2557__u2326_/* $VF was: spr╗⌦ */(BigInteger biginteger, sprgxh sprgxh) {
      return sprgxh.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public static sprbg spr_u253A__u232B_/* $VF was: spr┺⌫ */(boolean i, sprmr sprmr, byte[] abyte) {
      sprirk sprirk = spr_u2026__u232B_/* $VF was: spr…⌫ */(false, sprmr, (boolean)i, abyte);
      return new spritg(sprirk);
   }
}
