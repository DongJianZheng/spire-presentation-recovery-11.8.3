package com.spire.presentation.packages;

public class sprtar {
   public double spr_u2026_;
   public double spr_u203C_;
   public double spr_u201D_;
   public double spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3;
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = 4 << 3;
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

   public sprtar(double d0, double d1, double d2, double d3) {
      this.spr_u2026_ = d0;
      this.spr_u203C_ = d1;
      this.spr_u201D_ = d2;
      this.spr_u2031_ = d3;
   }

   public sprtar() {
      this.spr_u2026_ = 0.0;
      this.spr_u203C_ = 0.0;
      this.spr_u201D_ = 0.0;
      this.spr_u2031_ = 0.0;
   }
}
