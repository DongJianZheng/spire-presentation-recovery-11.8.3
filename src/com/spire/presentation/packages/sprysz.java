package com.spire.presentation.packages;

@sprtea
public class sprysz extends sprsmn {
   private float spr_u201D_;
   private sprqgp spr_u2031_;

   public static void spr_u21A1__u25D1_(com.spire.presentation.packages.sprxln arg0, float arg1) {
      com.spire.presentation.packages.sprepn recoveredValue1 = new com.spire.presentation.packages.sprepn();
      com.spire.presentation.packages.sprgeja recoveredValue2 = ((com.spire.presentation.packages.sprepn)(recoveredValue1)).spr_u322F__u20E0__u2508_((com.spire.presentation.packages.sprvjn)(arg0));
      com.spire.presentation.packages.sprgeja recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(recoveredValue2)).spr_u222B__u00AC_();
      int recoveredValue5 = (recoveredValue4 > arg1 ? 1 : recoveredValue4 == arg1 ? 0 : -1);
      if (recoveredValue5 < 0) {
         com.spire.presentation.packages.sprysz recoveredValue7 = new com.spire.presentation.packages.sprysz((float)(arg1), (com.spire.presentation.packages.sprgeja)(recoveredValue3));
         com.spire.presentation.packages.sprysz recoveredValue8 = recoveredValue7;
         ((com.spire.presentation.packages.sprxln)(arg0)).spr_u2591__u2509_((com.spire.presentation.packages.sprsmn)(recoveredValue8));
         return;
      } else {
         return;
      }
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      int a;
      for (int j = a = 0; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprktp sprktpx = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */();
         sprktp sprktpx__local21_17 = sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */();
         int k = a;
         sprktpx__local21_17.spr_u2513__u2521_/* $VF was: spr┓┡ */(a++, this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprktpx__local21_17.spr_u2534_/* $VF was: spr┴ */(k)));
      }
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      sprxnn.spr_u222D__u250A_/* $VF was: spr∭┊ */(
         this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */()),
         this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprxnn.spr_u215C__u250A_/* $VF was: spr⅜┊ */()),
         this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprxnn.spr_u00B6__u250B_/* $VF was: spr¶┋ */()),
         this.spr_u2513__u2518_/* $VF was: spr┓┘ */(sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */())
      );
   }

   private sprsuja spr_u2513__u2518_(sprsuja src) {
      return src.spr_u2546__uFEFF__u2014_() > this.spr_u201D_ ? this.spr_u2031_.spr_u2513__u2518_(src) : src;
   }


   private sprysz(float arg0, com.spire.presentation.packages.sprgeja arg1) {
      super();
      float recoveredValue0 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
      float recoveredValue2 = (recoveredValue1 / 2.0F);
      float recoveredValue3 = (recoveredValue0 + recoveredValue2);
      this.spr_u201D_ = recoveredValue3;
      com.spire.presentation.packages.sprqgp recoveredValue5 = new com.spire.presentation.packages.sprqgp();
      this.spr_u2031_ = recoveredValue5;
      com.spire.presentation.packages.sprqgp recoveredValue6 = ((com.spire.presentation.packages.sprysz)(this)).spr_u2031_;
      float recoveredValue7 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
      float recoveredValue8 = (arg0 - recoveredValue7);
      ((com.spire.presentation.packages.sprqgp)(recoveredValue6)).spr_u252F__u00A9_((float)(recoveredValue8), (float)(0.0F));
      return;
   }
}
