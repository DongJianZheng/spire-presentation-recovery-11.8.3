package com.spire.presentation.packages;

public class sprrhq {
   public int spr_u201D_;
   public sprqdr spr_u2031_;

   public int spr_uFE3C__u252F_/* $VF was: spr︼┯ */() {
      return this.spr_u201D_;
   }

   public long spr_u2554__u250C_/* $VF was: spr╔┌ */() {
      return this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 3 << 3 ^ 1;
      int i2 = 4 << 4 ^ 3 << 2 ^ 3;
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

   public sprrhq(sprqdr sprqdr) {
      this.spr_u2031_ = sprqdr;
      this.spr_u201D_ = -1;
   }

   public boolean spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u201D_ < this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */() - 1L) {
         this.spr_u201D_++;
         return true;
      } else {
         return false;
      }
   }

   public sprqdr spr_u21A1__u252F_/* $VF was: spr↡┯ */() {
      return this.spr_u2031_;
   }
}
