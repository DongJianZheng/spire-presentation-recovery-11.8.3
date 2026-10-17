package com.spire.presentation.packages;

public class sprmbba {
   private sprbjba spr_u2031_;

   public int spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.spr_u201D_[i];
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.spr_u201D_ != null ? this.spr_u2031_.spr_u201D_.length : 0;
   }

   public sprmbba(sprbjba sprbjba) {
      this.spr_u2031_ = sprbjba;
   }

   public void spr_u21C7__u2522_/* $VF was: spr⇇┢ */(int i, int j) {
      this.spr_u2031_.spr_u201D_[i] = j;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4;
      int k1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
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
}
