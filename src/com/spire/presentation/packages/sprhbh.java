package com.spire.presentation.packages;

import java.util.List;

public class sprhbh {
   private final List<Object> spr_u2031_;

   public List<Object> spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return this.spr_u2031_;
   }

   public static sprvxg spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprvxg();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 1 << 3 ^ 4;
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

   public sprhbh(java.util.List arg0, com.spire.presentation.packages.sprkyg arg1) {
      this((java.util.List)(arg0));
   }

   private sprhbh(java.util.List arg0) {
      super();
      this.spr_u2031_ = arg0;
   }
}
