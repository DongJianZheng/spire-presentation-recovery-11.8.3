package com.spire.presentation.packages;

@sprtea
public class sprpio {
   private int spr_u2019_;
   private sprfzo spr_u00B6_;
   private String spr_u201C_;
   private boolean spr_u2018_;
   private float spr_u2020_;
   private sprggo spr_u2026_;
   private int spr_u203C_;
   private sprhhp spr_u201D_;
   private float spr_u2031_;

   public boolean spr_u2242__u00A9_/* $VF was: spr≂© */() {
      return this.spr_u2018_;
   }

   public sprpio(float f, int i, int j, String s, sprggo sprggo) {
      this.spr_u2031_ = f;
      this.spr_u2019_ = i;
      this.spr_u201C_ = s;
      this.spr_u2026_ = sprggo;
      this.spr_u2018_ = (j & 4) != 0;
      this.spr_u203C_ = j & -5;
   }

   public sprhhp spr_u258A__u2514_/* $VF was: spr▊└ */(sprggo sprggo) {
      float f = sprggo.spr_u25A0__u2514_/* $VF was: spr■└ */().spr_u2243__u2518_/* $VF was: spr≃┘ */().spr_u215B__u2514_/* $VF was: spr⅛└ */();
      if (this.spr_u201D_ != null && this.spr_u2121__u2513_/* $VF was: spr℡┓ */(f)) {
         return this.spr_u201D_;
      }

      float f1 = this.spr_u2510__u2514_/* $VF was: spr┐└ */(sprggo);
      this.spr_u201D_ = new sprhhp(f1, this.spr_u203C_, this.spr_u3180__u2514_/* $VF was: sprㆀ└ */());
      this.spr_u2020_ = f;
      return this.spr_u201D_;
   }

   private boolean spr_u2121__u2513_(float arg0) {
      int recoveredValue0 = this.spr_u2019_;
      if (recoveredValue0 != 2) {
         double recoveredValue1 = (double)(arg0);
         float recoveredValue2 = this.spr_u2020_;
         double recoveredValue3 = (double)(recoveredValue2);
         boolean recoveredValue4 = com.spire.presentation.packages.spryxp.spr_u201D__u252B_((double)(recoveredValue1), (double)(recoveredValue3));
         return recoveredValue4;
      } else {
         return ((1 & 1) != 0);
      }
   }

   private float spr_u2510__u2514_(com.spire.presentation.packages.sprggo arg0) {
      int recoveredValue0 = this.spr_u2019_;
      if (recoveredValue0 != 2) {
         com.spire.presentation.packages.sprpoo recoveredValue1 = ((com.spire.presentation.packages.sprggo)(arg0)).spr_u251C__u2514_();
         float recoveredValue2 = this.spr_u2031_;
         double recoveredValue3 = (double)(recoveredValue2);
         int recoveredValue4 = this.spr_u2019_;
         double recoveredValue5 = ((com.spire.presentation.packages.sprpoo)(recoveredValue1)).spr_u2526__u2514_((double)(recoveredValue3), (int)(recoveredValue4));
         float recoveredValue6 = (float)(recoveredValue5);
         com.spire.presentation.packages.sprkmo recoveredValue7 = ((com.spire.presentation.packages.sprggo)(arg0)).spr_u25A0__u2514_();
         com.spire.presentation.packages.sprlko recoveredValue8 = ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2243__u2518_();
         float recoveredValue9 = ((com.spire.presentation.packages.sprlko)(recoveredValue8)).spr_u215B__u2514_();
         float recoveredValue10 = (recoveredValue6 / recoveredValue9);
         return (float)(recoveredValue10);
      } else {
         float recoveredValue11 = this.spr_u2031_;
         return (float)(recoveredValue11);
      }
   }

   private com.spire.presentation.packages.sprfzo spr_u3180__u2514_() {
      com.spire.presentation.packages.sprfzo recoveredValue0 = this.spr_u00B6_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprfzo recoveredValue1 = this.spr_u00B6_;
         return (com.spire.presentation.packages.sprfzo)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprggo recoveredValue2 = this.spr_u2026_;
         com.spire.presentation.packages.spriy recoveredValue3 = ((com.spire.presentation.packages.sprggo)(recoveredValue2)).spr_u244A__u00A9_();
         java.lang.String recoveredValue4 = this.spr_u201C_;
         int recoveredValue5 = this.spr_u203C_;
         com.spire.presentation.packages.sprfzo recoveredValue6 = ((com.spire.presentation.packages.spriy)(recoveredValue3)).spr_u2153__u00AC_((java.lang.String)(recoveredValue4), (int)(recoveredValue5));
         this.spr_u00B6_ = recoveredValue6;
         com.spire.presentation.packages.sprfzo recoveredValue7 = this.spr_u00B6_;
         return (com.spire.presentation.packages.sprfzo)(recoveredValue7);
      }
   }
}
