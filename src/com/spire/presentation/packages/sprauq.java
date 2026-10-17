package com.spire.presentation.packages;

public class sprauq {
   private sprkkq spr_u2031_;

   public void spr_u2586__u252D_/* $VF was: spr▆┭ */(sprkkq sprkkq) {
      this.spr_u2031_ = sprkkq;
   }

   public sprauq() {
      this.spr_u2586__u252D_/* $VF was: spr▆┭ */(new sprkkq());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3;
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = 3 << 3 ^ 3;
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

   public sprkkq spr_u2526__u252C_/* $VF was: spr┦┬ */() {
      return this.spr_u2031_;
   }
}
