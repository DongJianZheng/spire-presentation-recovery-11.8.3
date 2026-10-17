package com.spire.presentation.packages;

public class sprfwea extends sprckea {
   @Override
   public float spr_u25D0__u00A9__uFEFF__u2014_/* $VF was: spr◐©﻿— */(float f) {
      if (f < 0.0) {
         f = 0.0F;
      }

      if (f > 1.0) {
         f = 1.0F;
      }

      if (this.spr_u2031_.length == 0) {
         return f;
      }

      if (this.spr_u2031_.length == 1) {
         return (float)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(f, (float)(this.spr_u2031_[0] * 65535.0 / 256.0));
      }

      int i = this.spr_u2031_.length - 1;
      int j;
      if ((j = (int)(f * i)) != i) {
         float f1 = f * i - j;
         float f2 = this.spr_u2031_[j];
         float f3;
         if ((f3 = f2 + (this.spr_u2031_[j + 1] - f2) * f1) > 1.0F) {
            f3 = 1.0F;
         }

         return f3;
      } else {
         return this.spr_u2031_[j];
      }
   }

   @Override
   public void spr_u2555__u00A9__uFEFF__u2014_(com.spire.presentation.packages.sprywea arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprywea)(arg0)).spr_u2519__u00AE__uFEFF__u2014_();
      long recoveredValue1 = (recoveredValue0 & 4294967295L);
      int recoveredValue2 = (int)(recoveredValue1);
      ((com.spire.presentation.packages.sprtcea)(this)).spr_u201D_ = recoveredValue2;
      ((com.spire.presentation.packages.sprfwea)(this)).spr_u322F__u20E0__u00A9__uFEFF__u2014_();
      long recoveredValue3 = ((com.spire.presentation.packages.sprywea)(arg0)).spr_u2519__u00AE__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprtcea)(this)).spr_u2031_ = recoveredValue3;
      long recoveredValue4 = ((com.spire.presentation.packages.sprywea)(arg0)).spr_u2519__u00AE__uFEFF__u2014_();
      long recoveredValue5 = (recoveredValue4 & 4294967295L);
      int recoveredValue6 = (int)(recoveredValue5);
      float[] recoveredValue7 = ((com.spire.presentation.packages.sprywea)(arg0)).spr_u2553__u00AE__uFEFF__u2014_((int)(recoveredValue6));
      ((com.spire.presentation.packages.sprckea)(this)).spr_u2031_ = recoveredValue7;
      return;
   }

   @Override
   public void spr_u322F__u20E0__u00A9__uFEFF__u2014_/* $VF was: spr㈯⃠©﻿— */() {
      if (this.spr_u201D_ != 1668641398) {
         throw new sprjwea();
      }
   }

   @Override
   public boolean spr_u2555__u2527_/* $VF was: spr╕┧ */() {
      if (this.spr_u2534__u00AE_/* $VF was: spr┴® */().length == 0) {
         return true;
      }

      if (this.spr_u2534__u00AE_/* $VF was: spr┴® */().length == 1) {
         return sprzeea.spr_u2031__u00AE__uFEFF__u2014_/* $VF was: spr‱®﻿— */(this.spr_u2031_[0] * 65535.0F / 256.0F);
      }

      int i = this.spr_u2031_.length - 1;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         if (sprrgga.spr_u21A0__u203B__uFEFF__u2014_/* $VF was: spr↠※﻿— */(this.spr_u2031_[j] - (float)j / i) > 1.0E-7F) {
            return false;
         }
      }

      return true;
   }
}
