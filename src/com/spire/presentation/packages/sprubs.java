package com.spire.presentation.packages;

public final class sprubs {
   private double spr_u201D_;
   private double spr_u2031_;

   public sprubs spr_u2502__u2544_/* $VF was: spr│╄ */() {
      sprubs sprubs = this.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return new sprubs(-sprubs.spr_u3180__u253D_/* $VF was: sprㆀ┽ */(), sprubs.spr_u2595__u253E_/* $VF was: spr▕┾ */());
   }

      public static com.spire.presentation.packages.sprubs spr_u232D__u2544_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      com.spire.presentation.packages.sprubs recoveredValue7 = new com.spire.presentation.packages.sprubs((double)((((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_())))));
      return (com.spire.presentation.packages.sprubs)(recoveredValue7);
   }


   public sprubs(double d0, double d1) {
      if (Double.isNaN(d0)) {
         throw new IllegalArgumentException(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002{ {?\u007f&\u007f :<{?\u007fh:6b"));
      }

      if (Double.isNaN(d1)) {
         throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("8=\u001a=\u00059\u001c9\u001a|\u0006=\u00059R|\f%"));
      }

      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
   }

      public static double spr_u2328__u2544_(com.spire.presentation.packages.sprubs arg0, com.spire.presentation.packages.sprubs arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprubs)(arg0)).spr_u201D_;
      double recoveredValue1 = ((com.spire.presentation.packages.sprubs)(arg1)).spr_u201D_;
      double recoveredValue2 = (recoveredValue0 * recoveredValue1);
      double recoveredValue3 = ((com.spire.presentation.packages.sprubs)(arg0)).spr_u2031_;
      double recoveredValue4 = ((com.spire.presentation.packages.sprubs)(arg1)).spr_u2031_;
      double recoveredValue5 = (recoveredValue3 * recoveredValue4);
      double recoveredValue6 = (recoveredValue2 + recoveredValue5);
      return (double)(recoveredValue6);
   }


   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 4;
      int l1 = 4 << 3 ^ 3 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 1 << 1;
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

   public static sprubs spr_u2583__u2543_/* $VF was: spr▃╃ */(sprubs sprubs, double d0) {
      return new sprubs(sprubs.spr_u201D_ * d0, sprubs.spr_u2031_ * d0);
   }

   public double spr_u3180__u253D_/* $VF was: sprㆀ┽ */() {
      return this.spr_u2031_;
   }

   public static sprubs spr_u21C6__u2543_/* $VF was: spr⇆╃ */(sprubs sprubs, double d0) {
      return new sprubs(sprubs.spr_u201D_ / d0, sprubs.spr_u2031_ / d0);
   }

   public double spr_u2553__u253E_/* $VF was: spr╓┾ */() {
      return Math.sqrt(this.spr_u201D_ * this.spr_u201D_ + this.spr_u2031_ * this.spr_u2031_);
   }

      public static com.spire.presentation.packages.sprubs spr_u2509__u2543_(com.spire.presentation.packages.sprubs arg0, com.spire.presentation.packages.sprubs arg1) {
      com.spire.presentation.packages.sprubs recoveredValue7 = new com.spire.presentation.packages.sprubs((double)((((((com.spire.presentation.packages.sprubs)(arg0)).spr_u201D_) - (((com.spire.presentation.packages.sprubs)(arg1)).spr_u201D_)))), (double)((((((com.spire.presentation.packages.sprubs)(arg0)).spr_u2031_) - (((com.spire.presentation.packages.sprubs)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprubs)(recoveredValue7);
   }


   public double spr_u2595__u253E_/* $VF was: spr▕┾ */() {
      return this.spr_u201D_;
   }

   public static sprfcs spr_u215C__u2543_/* $VF was: spr⅜╃ */(sprfcs sprfcs, sprubs sprubs) {
      return new sprfcs(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprubs.spr_u201D_, sprfcs.spr_u3181_() - sprubs.spr_u2031_);
   }

   public double spr_u2122__u2544_/* $VF was: spr™╄ */(sprubs sprubs) {
      if (!(this.spr_u2553__u253E_/* $VF was: spr╓┾ */() < 1.0E-6) && !(sprubs.spr_u2553__u253E_/* $VF was: spr╓┾ */() < 1.0E-6)) {
         return Math.acos(
            sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(
               (this.spr_u2595__u253E_/* $VF was: spr▕┾ */() * sprubs.spr_u2595__u253E_/* $VF was: spr▕┾ */() + this.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * sprubs.spr_u3180__u253D_/* $VF was: sprㆀ┽ */())
                  / (this.spr_u2553__u253E_/* $VF was: spr╓┾ */() * sprubs.spr_u2553__u253E_/* $VF was: spr╓┾ */()),
               3
            )
         );
      } else {
         throw new sprjrja();
      }
   }

   public static sprubs spr_u246B__u2544_/* $VF was: spr⑫╄ */() {
      return new sprubs(0.0, 0.0);
   }

      public static com.spire.presentation.packages.sprubs spr_u06E9__u2543_(com.spire.presentation.packages.sprubs arg0, com.spire.presentation.packages.sprubs arg1) {
      com.spire.presentation.packages.sprubs recoveredValue7 = new com.spire.presentation.packages.sprubs((double)((((((com.spire.presentation.packages.sprubs)(arg0)).spr_u201D_) + (((com.spire.presentation.packages.sprubs)(arg1)).spr_u201D_)))), (double)((((((com.spire.presentation.packages.sprubs)(arg0)).spr_u2031_) + (((com.spire.presentation.packages.sprubs)(arg1)).spr_u2031_)))));
      return (com.spire.presentation.packages.sprubs)(recoveredValue7);
   }


   public static sprfcs spr_u2595__u2543_/* $VF was: spr▕╃ */(sprfcs sprfcs, sprubs sprubs) {
      return new sprfcs(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprubs.spr_u201D_, sprfcs.spr_u3181_() + sprubs.spr_u2031_);
   }

   public static sprubs spr_u251B__u2544_/* $VF was: spr┛╄ */(sprubs sprubs) {
      return new sprubs(-sprubs.spr_u201D_, -sprubs.spr_u2031_);
   }

   public sprubs spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      if (this.spr_u2553__u253E_/* $VF was: spr╓┾ */() < 1.0E-6) {
         throw new sprjrja();
      } else {
         return spr_u21C6__u2543_/* $VF was: spr⇆╃ */(this, this.spr_u2553__u253E_/* $VF was: spr╓┾ */());
      }
   }

   public sprubs() {
   }
}
