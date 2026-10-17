package com.spire.presentation.packages;

public class sprhml {
   private sprsil spr_u201D_;
   private sprpu spr_u2031_;

   public sprhml(sprsil sprsil, sprpu sprpu) {
      this.spr_u201D_ = sprsil;
      this.spr_u2031_ = sprpu;
   }

   public byte[] spr_u3020__u21A1_/* $VF was: spr〠↡ */() {
      return this.spr_u2031_.spr_u2594__u2013_/* $VF was: spr▔– */(this.spr_u201D_.spr_u2155_/* $VF was: spr⅕ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 1 << 3 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ 4 << 1;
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

   public sprsil spr_u2542__u21A1_/* $VF was: spr╂↡ */() {
      return this.spr_u201D_;
   }
}
