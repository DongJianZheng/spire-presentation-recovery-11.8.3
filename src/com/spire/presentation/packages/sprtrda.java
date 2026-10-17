package com.spire.presentation.packages;

public class sprtrda {
   private int spr_u2018_;
   private sprqqda spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprdrda spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = 4 << 4 ^ (2 ^ 5) << 1;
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

   public sprtrda(int i, int j, int k, int l, sprqqda sprqqda, sprdrda sprdrda) {
      this.spr_u2018_ = i;
      this.spr_u203C_ = j;
      this.spr_u2026_ = k;
      this.spr_u201D_ = l;
      this.spr_u2020_ = sprqqda;
      this.spr_u2031_ = sprdrda;
   }

   public void spr_u224B__u2120_/* $VF was: spr≋℠ */(spriaa spriaa) {
      int i;
      for (int l = i = 0; l < this.spr_u201D_; l = i) {
         int j;
         for (int k = j = 0; k < this.spr_u2026_; k = j) {
            j++;
            spriaa.spr_u2532__u2019_/* $VF was: spr┲’ */(this.spr_u2020_, this.spr_u2031_);
         }

         i++;
         this.spr_u2020_.spr_u244A__u2121_/* $VF was: spr⑊℡ */();
         this.spr_u2031_.spr_u244A__u2121_/* $VF was: spr⑊℡ */();
      }
   }
}
