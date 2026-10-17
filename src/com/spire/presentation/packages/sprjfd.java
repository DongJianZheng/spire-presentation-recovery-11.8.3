package com.spire.presentation.packages;

public class sprjfd {
   private int spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public sprjfd(long i, long j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }

   public int spr_u2500__uFE3C_/* $VF was: spr─︼ */() {
      return this.spr_u2026_;
   }

   public sprjfd(int i, int j) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_ ^ this.spr_u203C_ ^ (int)this.spr_u2031_ ^ (int)(this.spr_u2031_ >> 32) ^ (int)this.spr_u201D_ ^ (int)(this.spr_u201D_ >> 32);
   }

   public long spr_u257C__uFE3B_/* $VF was: spr╼︻ */() {
      return this.spr_u201D_;
   }

   public int spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
      int i2 = 4 << 4 ^ 5 << 1;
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

   public long spr_u215E__uFE3B_/* $VF was: spr⅞︻ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprjfd)) {
         return false;
      } else {
         sprjfd sprjfd;
         if ((sprjfd = (sprjfd)object).spr_u203C_ != this.spr_u203C_) {
            return false;
         } else if (sprjfd.spr_u2026_ != this.spr_u2026_) {
            return false;
         } else {
            return sprjfd.spr_u201D_ != this.spr_u201D_ ? false : sprjfd.spr_u2031_ == this.spr_u2031_;
         }
      }
   }
}
