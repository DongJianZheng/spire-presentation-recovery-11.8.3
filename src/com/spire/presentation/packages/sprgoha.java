package com.spire.presentation.packages;

public abstract class sprgoha {
   public abstract int spr_u257A__u21C6_/* $VF was: spr╺⇆ */();

   public abstract boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */();

   public abstract boolean spr_u2243__u21C7__uFEFF__u2014_/* $VF was: spr≃⇇﻿— */(byte[] abyte, int i);

   public abstract char spr_u00B6__u2516_/* $VF was: spr¶┖ */();

   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 5 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
