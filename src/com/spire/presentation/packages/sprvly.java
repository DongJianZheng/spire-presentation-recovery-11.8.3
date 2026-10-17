package com.spire.presentation.packages;

@sprtea
public final class sprvly {
   public float spr_u201D_;
   public double spr_u2031_;

   public sprvly() {
   }

   public sprvly(double d0, float f) {
      this.spr_u2031_ = d0;
      this.spr_u201D_ = f;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ (2 ^ 5) << 1;
      int k1 = 4 << 4 ^ 1 << 1;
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
}
