package com.spire.presentation.packages;

public class sprdqz {
   public boolean spr_u203C_ = false;
   private sprhdn spr_u201D_;
   public spralq spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = 5 << 4 ^ 3 << 2 ^ 1;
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

   public sprdqz(sprhdn sprhdn) {
      this.spr_u201D_ = sprhdn;
      this.spr_u2031_ = new spralq();
   }

   public sprhdn spr_u2019__u2591_/* $VF was: spr’░ */() {
      return this.spr_u201D_;
   }
}
