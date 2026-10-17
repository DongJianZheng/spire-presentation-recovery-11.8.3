package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjsd {
   private sprsoe spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 5 << 4 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   public spruhe spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_.spr_u2553__u222B_/* $VF was: spr╓∫ */().spr_u2022_/* $VF was: spr• */();
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u2553__u222B_/* $VF was: spr╓∫ */().spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   public sprjsd(sprsoe sprsoe) {
      this.spr_u2031_ = sprsoe;
   }

   public sprsoe spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public spruhe spr_u2019__u203B_/* $VF was: spr’※ */() {
      return this.spr_u2031_.spr_u2553__u222B_/* $VF was: spr╓∫ */().spr_u2019__u203B_/* $VF was: spr’※ */();
   }
}
