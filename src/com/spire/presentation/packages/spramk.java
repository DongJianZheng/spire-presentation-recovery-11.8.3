package com.spire.presentation.packages;

import java.io.IOException;

public class spramk {
   private final sprcen spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3;
      int k1 = 5 << 3 ^ 5;
      int l1 = 5 << 3 ^ 1;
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

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   private spramk(com.spire.presentation.packages.sprcen arg0) {
      super();
      this.spr_u2031_ = arg0;
   }

   public spramk(com.spire.presentation.packages.sprcen arg0, com.spire.presentation.packages.sprbpk arg1) {
      this((com.spire.presentation.packages.sprcen)(arg0));
   }
}
