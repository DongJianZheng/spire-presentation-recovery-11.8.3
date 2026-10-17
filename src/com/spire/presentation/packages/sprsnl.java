package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsnl {
   private sprtsm spr_u2031_ = new sprtsm();

   public sprsnl spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm sprnbm) {
      if (sprnbm != null) {
         this.spr_u2031_.spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm);
      }

      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 4;
      int k1 = 4 << 3 ^ 4;
      int l1 = 5 << 4 ^ 2 << 2 ^ 1;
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

   public sprcul spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprcul(new sprcnm(this.spr_u2031_.spr_u2535__u2013_/* $VF was: spr┵– */()));
   }

   public sprsnl spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      if (biginteger != null) {
         this.spr_u2031_.spr_u2546__u2501_/* $VF was: spr╆━ */(new sprktm(biginteger));
      }

      return this;
   }

   public sprsnl spr_u2578__u2476_/* $VF was: spr╸⑶ */(sprnbm sprnbm) {
      if (sprnbm != null) {
         this.spr_u2031_.spr_u2578__u2476_/* $VF was: spr╸⑶ */(sprnbm);
      }

      return this;
   }

   public sprsnl spr_u2525__u2476_/* $VF was: spr┥⑶ */(sprvhm sprvhm) {
      if (sprvhm != null) {
         this.spr_u2031_.spr_u2525__u2476_/* $VF was: spr┥⑶ */(sprvhm);
      }

      return this;
   }
}
