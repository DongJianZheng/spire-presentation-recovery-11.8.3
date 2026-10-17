package com.spire.presentation.packages;

public class sprfef {
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public static sprfef spr_u222E__u2020_/* $VF was: spr∮† */(int i, int j) {
      int k = 0;
      int l = 1;
      int i1 = 1;
      int j1 = 0;

      for (int i2 = j; i2 != 0; i2 = j) {
         int k1 = i / j;
         int l1 = i;
         i = j;
         j = l1 % j;
         l1 = k;
         k = l - k1 * k;
         l = l1;
         l1 = i1;
         i1 = j1 - k1 * i1;
         j1 = l1;
      }

      sprfef sprfef = new sprfef();
      sprfef.spr_u201D_ = l;
      sprfef.spr_u2031_ = j1;
      sprfef.spr_u203C_ = i;
      return sprfef;
   }
}
