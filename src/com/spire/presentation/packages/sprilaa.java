package com.spire.presentation.packages;

@sprtea
public class sprilaa {
   private int spr_u2031_;

   @sprtea
   public int spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2153__u2122_/* $VF was: spr⅓™ */() {
      return false;
   }

   @sprtea
   public void spr_u251F__u251B_/* $VF was: spr┟┛ */(int i) {
      this.spr_u2031_ = i > 255 ? 255 : (i < 0 ? 0 : i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 1 << 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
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

   @sprtea
   public boolean spr_u2504__u25A8_/* $VF was: spr┄▨ */() {
      return this.spr_u2031_ == 0;
   }
}
