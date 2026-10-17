package com.spire.presentation.packages;

public final class sprgpr {
   private double spr_u201D_;
   private double spr_u2031_;

   public sprgpr(double d0, double d1) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
   }

   public double spr_u3180__u253D_/* $VF was: sprㆀ┽ */() {
      return this.spr_u2031_;
   }

   public sprgpr spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      if (this.spr_u2031__u2013_/* $VF was: spr‱– */() < 1.0E-6) {
         throw new sprjrja();
      } else {
         return spr_u2546__u253D_/* $VF was: spr╆┽ */(this, this.spr_u2031__u2013_/* $VF was: spr‱– */());
      }
   }

   public sprgpr() {
   }

   public static sprgpr spr_u3020__u253D_/* $VF was: spr〠┽ */(sprgpr sprgpr) {
      return new sprgpr(-sprgpr.spr_u201D_, -sprgpr.spr_u2031_);
   }

   public double spr_u2595__u253E_/* $VF was: spr▕┾ */() {
      return this.spr_u201D_;
   }

   public sprgpr spr_u2553__u253E_/* $VF was: spr╓┾ */() {
      return new sprgpr(-this.spr_u2031_, this.spr_u201D_);
   }

      public static com.spire.presentation.packages.sprgpr spr_u252A__u253D_(com.spire.presentation.packages.sprgpr arg0, com.spire.presentation.packages.sprgpr arg1) {
      com.spire.presentation.packages.sprgpr recoveredValue7 = new com.spire.presentation.packages.sprgpr((double)((((((com.spire.presentation.packages.sprgpr)(arg0)).spr_u201D_) + (((com.spire.presentation.packages.sprgpr)(arg1)).spr_u201D_)))), (double)((((((com.spire.presentation.packages.sprgpr)(arg0)).spr_u2031_) + (((com.spire.presentation.packages.sprgpr)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprgpr)(recoveredValue7);
   }


   public static sprgpr spr_u25CD__u253E_/* $VF was: spr◍┾ */(sprgpr sprgpr, double d0) {
      return new sprgpr(sprgpr.spr_u201D_ * d0, sprgpr.spr_u2031_ * d0);
   }

   public double spr_u2031__u2013_/* $VF was: spr‱– */() {
      return Math.sqrt(this.spr_u2031_ * this.spr_u2031_ + this.spr_u201D_ * this.spr_u201D_);
   }

   public static sprgpr spr_u2546__u253D_/* $VF was: spr╆┽ */(sprgpr sprgpr, double d0) {
      return new sprgpr(sprgpr.spr_u201D_ / d0, sprgpr.spr_u2031_ / d0);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 4 << 3 ^ 3 ^ 5;
      int i2 = 1 << 3 ^ 4;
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

      public static com.spire.presentation.packages.sprgpr spr_u257B__u253D_(com.spire.presentation.packages.sprgpr arg0, com.spire.presentation.packages.sprgpr arg1) {
      com.spire.presentation.packages.sprgpr recoveredValue7 = new com.spire.presentation.packages.sprgpr((double)((((((com.spire.presentation.packages.sprgpr)(arg0)).spr_u201D_) - (((com.spire.presentation.packages.sprgpr)(arg1)).spr_u201D_)))), (double)((((((com.spire.presentation.packages.sprgpr)(arg0)).spr_u2031_) - (((com.spire.presentation.packages.sprgpr)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprgpr)(recoveredValue7);
   }

}
