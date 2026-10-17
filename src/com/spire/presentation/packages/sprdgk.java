package com.spire.presentation.packages;

public class sprdgk {
   private final sprdim spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprdim spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return object instanceof sprdgk ? this.spr_u2031_.equals(((sprdgk)object).spr_u2031_) : false;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int i2 = 2 << 3;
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

   public sprdgk(sprdim sprdim) {
      this.spr_u2031_ = sprdim;
   }
}
