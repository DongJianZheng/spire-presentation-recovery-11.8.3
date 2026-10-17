package com.spire.presentation.packages;

public class sprokk {
   public Object spr_u2031_;

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 2 ^ 5;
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

   public sprokk(Object object) {
      this.spr_u2031_ = object;
   }

   public Object spr_u253D__u2031_/* $VF was: spr┽‱ */() {
      return this.spr_u2031_;
   }
}
