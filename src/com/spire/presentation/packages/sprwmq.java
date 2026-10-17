package com.spire.presentation.packages;

public class sprwmq {
   private sprbnq spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3;
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         j1 = i;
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

   public boolean spr_u253A__u252D_/* $VF was: spr┺┭ */() {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0;
   }

   public sprwmq(sprbnq sprbnq) {
      this.spr_u2031_ = sprbnq;
   }

   public boolean spr_u2507__u252C_/* $VF was: spr┇┬ */(int i) {
      return this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() >= i;
   }

   public boolean spr_u25A6__u252D_/* $VF was: spr▦┭ */() {
      return this.spr_u2507__u252C_/* $VF was: spr┇┬ */(2);
   }
}
