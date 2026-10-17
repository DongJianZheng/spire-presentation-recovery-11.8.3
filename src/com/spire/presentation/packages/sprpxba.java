package com.spire.presentation.packages;

public class sprpxba implements sproja {
   public static sprpxba spr_u201D_ = new sprpxba();
   private static char[] spr_u2031_;

   @Override
   public String spr_u232B__u2026_/* $VF was: spr⌫… */(String s, int i) {
      StringBuilder stringbuilder = new StringBuilder();

      for (int l1 = i; l1 > 0; l1 = i) {
         stringbuilder.append(spr_u2031_[i % 10]);
         i /= 10;
      }

      if (stringbuilder.length() > 0) {
         int j = stringbuilder.length() / 2;

         int a;
         for (int j1 = a = 0; j1 < j; j1 = a) {
            char ax = stringbuilder.charAt(a);
            stringbuilder.setCharAt(a, stringbuilder.charAt(stringbuilder.length() - 1 - a));
            stringbuilder.setCharAt(stringbuilder.length() - 1 - a++, ax);
         }
      }

      int l = 1;
      if (s != null) {
         int i1;
         int k1 = i1 = 0;

         while (k1 < s.length() && s.charAt(i1) >= '0' && s.charAt(i1) <= '9') {
            k1 = ++i1;
         }

         if (i1 > 0) {
            l = Integer.parseInt(i1 == s.length() ? s : s.substring(0, 0 + i1));
         }
      }

      if (l > stringbuilder.length()) {
         stringbuilder.insert(0, sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */(spr_u2031_[0], l - stringbuilder.length()));
      }

      return stringbuilder.toString();
   }

   static {
      char[] achar = new char[10];
      boolean flag = true;
      achar[0] = 3664;
      achar[1] = 3665;
      achar[2] = 3666;
      achar[3] = 3667;
      achar[4] = 3668;
      achar[5] = 3669;
      achar[6] = 3670;
      achar[7] = 3671;
      achar[8] = 3672;
      achar[9] = 3673;
      spr_u2031_ = achar;
   }
}
