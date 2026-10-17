package com.spire.presentation.packages;

public class sprmqr {
   private sprrjr spr_u2020_;
   private double spr_u2026_;
   private double spr_u203C_ = Double.NaN;
   private sprhor spr_u201D_;
   private double spr_u2031_;

   public void spr_u258E__u250F_/* $VF was: spr▎┏ */(double d0) {
      if (this.spr_u252E__u253D_/* $VF was: spr┮┽ */() <= d0) {
         if (sprdqr.spr_u2528__u253E_/* $VF was: spr┨┾ */(this.spr_u2020_) || this.spr_u2020_ == sprrjr.spr_u2326_ || this.spr_u2020_ == sprrjr.spr_u2020_) {
            if (Math.abs(d0) <= Math.abs(this.spr_u25D0__u253E_/* $VF was: spr◐┾ */())) {
               this.spr_u2026_ = d0;
               return;
            }
         } else if (d0 <= this.spr_u25D0__u253E_/* $VF was: spr◐┾ */()) {
            this.spr_u2026_ = d0;
         }
      }
   }

   public sprhor spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3;
      int k1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = 4 << 4 ^ 3 << 1;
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

   public sprmqr(sprhor sprhor, sprrjr sprrjr, double d0, double d1) {
      this.spr_u2026_ = Double.NaN;
      this.spr_u2031_ = Double.NaN;
      this.spr_u201D_ = sprhor;
      this.spr_u2020_ = sprrjr;
      this.spr_u2031_ = d0;
      this.spr_u2026_ = d1;
   }

   public double spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public void spr_u322C__u20DD__u253D_/* $VF was: spr㈬⃝┽ */(double d0) {
      if (this.spr_u252E__u253D_/* $VF was: spr┮┽ */() < d0 && d0 < this.spr_u25D0__u253E_/* $VF was: spr◐┾ */()) {
         this.spr_u203C_ = d0;
         if (Double.isNaN(this.spr_u2026_) || this.spr_u2026_ < d0) {
            this.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
         }
      }
   }

   public void spr_u257F__u253E_/* $VF was: spr╿┾ */(double d0) {
      if (this.spr_u252E__u253D_/* $VF was: spr┮┽ */() < d0 && d0 < this.spr_u25D0__u253E_/* $VF was: spr◐┾ */()) {
         this.spr_u2031_ = d0;
         if (Double.isNaN(this.spr_u2026_) || Math.abs(this.spr_u2026_) > Math.abs(d0)) {
            this.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
         }
      }
   }

   public sprrjr spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2020_;
   }

   private double spr_u25D0__u253E_() {
      return !Double.isNaN(this.spr_u2031_) ? this.spr_u2031_ : Double.MAX_VALUE;
   }

   private double spr_u252E__u253D_() {
      return !Double.isNaN(this.spr_u203C_) ? this.spr_u203C_ : -Double.MAX_VALUE;
   }
}
