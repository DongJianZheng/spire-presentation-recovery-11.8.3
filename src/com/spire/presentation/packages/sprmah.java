package com.spire.presentation.packages;

public class sprmah {
   private sprar spr_u203C_;
   private sprifm spr_u201D_;
   private long spr_u2031_;

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 5 << 4 ^ 1;
      int i2 = 4 << 4 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 1;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         k1 = s.charAt(j);
         j--;
         achar[i1] = (char)(k1 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprmah(long i, sprifm sprifm, sprar sprar) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprifm;
      this.spr_u203C_ = sprar;
   }

   public sprar spr_u2586__u2326_/* $VF was: spr▆⌦ */() {
      return this.spr_u203C_;
   }

   public sprifm spr_u2504__u2326_/* $VF was: spr┄⌦ */() {
      return this.spr_u201D_;
   }
}
