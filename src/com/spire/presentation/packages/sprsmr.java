package com.spire.presentation.packages;

public final class sprsmr {
   public short spr_u201D_;
   public int spr_u2031_;

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u201D_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4;
      int l1 = 2 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 3 ^ 5;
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

   public sprsmr(int i, short j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = (short)j;
   }

   public sprsmr() {
   }
}
