package com.spire.presentation.packages;

public class sprefg {
   public Object spr_u2031_;

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }

   public sprefg(Object object) {
      this.spr_u2031_ = object;
   }

   public Object spr_u253D__u2031_/* $VF was: spr┽‱ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 3 ^ 3;
      int k1 = 5 << 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
