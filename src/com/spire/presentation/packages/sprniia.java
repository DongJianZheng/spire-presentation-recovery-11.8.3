package com.spire.presentation.packages;

public class sprniia {
   private sprllia spr_u201D_;
   private String spr_u2031_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public sprllia spr_u2447__u222F__uFEFF__u2014_/* $VF was: spr⑇∯﻿— */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 1;
      int k1 = 4 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public sprniia(String s) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = sprllia.spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */();
   }

   public sprniia(String s, sprllia sprllia) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = sprllia;
   }
}
