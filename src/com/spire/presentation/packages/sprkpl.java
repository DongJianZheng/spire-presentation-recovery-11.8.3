package com.spire.presentation.packages;

public class sprkpl {
   private sprpsm spr_u2031_;

   public spriol spr_u258E__u21A1_/* $VF was: spr▎↡ */() {
      return new spriol(this.spr_u2031_.spr_u2592__u21C7_/* $VF was: spr▒⇇ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 3;
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = 4 << 4;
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

   public sprkpl(sprpsm sprpsm) {
      this.spr_u2031_ = sprpsm;
   }

   public sprhgm spr_u2103__u21AE_/* $VF was: spr℃↮ */() {
      return this.spr_u2031_.spr_u2103__u21AE_/* $VF was: spr℃↮ */();
   }
}
