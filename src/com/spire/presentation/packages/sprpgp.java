package com.spire.presentation.packages;

@sprtea
public class sprpgp {
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_ ;

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2593__u2528_/* $VF was: spr▓┨ */(sprxcp sprxcp) {
      sprukp sprukpxx = sprxcp.spr_u2154__u2520_/* $VF was: spr⅔┠ */(new sprukp());
      sprukp sprukpx;
      sprukp sprukpxx__local17_14 = sprukpx = sprxcp.spr_u2154__u2520_/* $VF was: spr⅔┠ */(new sprukp(this.spr_u2026_, this.spr_u201D_, this.spr_u203C_));
      this.spr_u2026_ = sprukpx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprukpxx__local17_14.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = sprukpx.spr_u3181_() - sprukpxx__local17_14.spr_u3181_();
      this.spr_u203C_ = sprukpxx__local17_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */() - sprukpxx__local17_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      this.spr_u2580__u2520_/* $VF was: spr▀┠ */();
   }

   public double spr_u3181_() {
      return this.spr_u201D_;
   }

   public sprpgp spr_u2449__u2528_/* $VF was: spr⑉┨ */(sprpgp sprpgp) {
      double d0 = this.spr_u201D_ * sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */() - this.spr_u203C_ * sprpgp.spr_u3181_();
      double d1 = this.spr_u203C_ * sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2026_ * sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      double d2 = this.spr_u2026_ * sprpgp.spr_u3181_() - this.spr_u201D_ * sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      return new sprpgp(d0, d1, d2);
   }

   public void spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      double d0;
      if ((d0 = this.spr_u06E9__u2528_/* $VF was: spr۩┨ */()) != 1.0) {
         sprpgp sprpgp;
         if (d0 == 0.0) {
            this.spr_u2026_ = this.spr_u201D_ = this.spr_u203C_ = 0.0;
            sprpgp = this;
         } else {
            sprpgp = this;
            this.spr_u2026_ /= d0;
            this.spr_u201D_ /= d0;
            this.spr_u203C_ /= d0;
         }

         sprpgp.spr_u2580__u2520_/* $VF was: spr▀┠ */();
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (2 ^ 5) << 1;
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 2;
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

   public float spr_u3020__u2528_/* $VF was: spr〠┨ */(sprpgp sprpgp) {
      return (float)(
         (sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2026_ + sprpgp.spr_u3181_() * this.spr_u201D_ + sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */() * this.spr_u203C_)
            / (sprpgp.spr_u06E9__u2528_/* $VF was: spr۩┨ */() * this.spr_u06E9__u2528_/* $VF was: spr۩┨ */())
      );
   }

      public sprpgp() {
      super();
      this.spr_u2031_ = -1.0D;
      return;
   }


   public boolean spr_u2507__u2528_/* $VF was: spr┇┨ */(sprpgp sprpgp) {
      return sprrgga.spr_uFE3B__u2042__uFEFF__u2014_/* $VF was: spr︻⁂﻿— */(
            sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2026_ + sprpgp.spr_u3181_() * this.spr_u201D_ + sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */() * this.spr_u203C_
         )
         > 0;
   }

   public double spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u203C_;
   }

   public sprpgp spr_u2328__u2528_/* $VF was: spr⌨┨ */(sprpgp sprpgp) {
      return new sprpgp(this.spr_u2026_ + sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u201D_ + sprpgp.spr_u3181_(), this.spr_u203C_ + sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
   }

      public sprpgp(double arg0, double arg1, double arg2) {
      super();
      this.spr_u2031_ = -1.0D;
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }


   public sprpgp spr_u2589__u2528_/* $VF was: spr▉┨ */(sprpgp sprpgp) {
      return new sprpgp(this.spr_u2026_ - sprpgp.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u201D_ - sprpgp.spr_u3181_(), this.spr_u203C_ - sprpgp.spr_u253E__uFE3C_/* $VF was: spr┾︼ */());
   }

   public double spr_u06E9__u2528_/* $VF was: spr۩┨ */() {
      if (this.spr_u2031_ < 0.0) {
         this.spr_u2031_ = sprrgga.spr_u3004__u252D_/* $VF was: spr〄┭ */(this.spr_u2026_ * this.spr_u2026_ + this.spr_u201D_ * this.spr_u201D_ + this.spr_u203C_ * this.spr_u203C_);
      }

      return this.spr_u2031_;
   }

      public sprpgp(com.spire.presentation.packages.sprukp arg0, com.spire.presentation.packages.sprukp arg1) {
      super();
      this.spr_u2031_ = -1.0D;
      double recoveredValue0 = ((com.spire.presentation.packages.sprukp)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprukp)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (recoveredValue0 - recoveredValue1);
      this.spr_u2026_ = recoveredValue2;
      double recoveredValue3 = ((com.spire.presentation.packages.sprukp)(arg1)).spr_u3181_();
      double recoveredValue4 = ((com.spire.presentation.packages.sprukp)(arg0)).spr_u3181_();
      double recoveredValue5 = (recoveredValue3 - recoveredValue4);
      this.spr_u201D_ = recoveredValue5;
      double recoveredValue6 = ((com.spire.presentation.packages.sprukp)(arg1)).spr_u253E__uFE3C_();
      double recoveredValue7 = ((com.spire.presentation.packages.sprukp)(arg0)).spr_u253E__uFE3C_();
      double recoveredValue8 = (recoveredValue6 - recoveredValue7);
      this.spr_u203C_ = recoveredValue8;
      return;
   }


   private void spr_u2580__u2520_() {
      this.spr_u2031_ = -1.0D;
      return;
   }
}
