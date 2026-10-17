package com.spire.presentation.packages;

public class sprwsca implements sproja {
   private static char[] spr_u203C_;
   public static sprwsca spr_u201D_ = new sprwsca();
   private static char[] spr_u2031_;

   static {
      char[] achar = new char[10];
      boolean flag = true;
      achar[0] = 9675;
      achar[1] = 19968;
      achar[2] = 20108;
      achar[3] = 19977;
      achar[4] = 22235;
      achar[5] = 20116;
      achar[6] = 20845;
      achar[7] = 19971;
      achar[8] = 20843;
      achar[9] = 20061;
      spr_u203C_ = achar;
      achar = new char[3];
      flag = true;
      achar[0] = 21313;
      achar[1] = 30334;
      achar[2] = 21315;
      spr_u2031_ = achar;
   }

   @Override
   public String spr_u232B__u2026_/* $VF was: spr⌫… */(String s, int i) {
      StringBuilder stringbuilder = new StringBuilder();
      if (s != null && s.indexOf(101) >= 0) {
         for (int i1 = i; i1 > 0; i1 = i) {
            stringbuilder.append(spr_u203C_[i % 10]);
            i /= 10;
         }

         if (stringbuilder.length() > 0) {
            int j = stringbuilder.length() / 2;

            int a;
            for (int l = a = 0; l < j; l = a) {
               char ax = stringbuilder.charAt(a);
               stringbuilder.setCharAt(a, stringbuilder.charAt(stringbuilder.length() - 1 - a));
               stringbuilder.setCharAt(stringbuilder.length() - 1 - a++, ax);
            }
         } else {
            stringbuilder.append(spr_u203C_[0]);
         }

         return stringbuilder.toString();
      } else {
         if (i >= 100) {
            throw new NumberFormatException("");
         }

         if (i >= 20) {
            stringbuilder.append(spr_u203C_[i / 10]);
         }

         if (i >= 10) {
            stringbuilder.append(spr_u2031_[0]);
         }

         if ((i = i % 10) > 0) {
            stringbuilder.append(spr_u203C_[i]);
         }

         return stringbuilder.toString();
      }
   }
}
