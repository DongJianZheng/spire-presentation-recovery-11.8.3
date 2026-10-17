package com.spire.presentation.packages;

public class sprsgg implements sproh {
   private sprblg spr_u201D_;
   private sprdgg spr_u2031_;

   @Override
   public int spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */() {
      return this.spr_u201D_.spr_u2527__u2243_/* $VF was: spr┧≃ */();
   }

   public byte[] spr_u25A4__u2328_/* $VF was: spr▤⌨ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i / 8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201D_.spr_u2509__u2247_/* $VF was: spr┉≇ */(abyte1, abyte, ((sprfhg)this.spr_u2031_).spr_u25D1__u2042_/* $VF was: spr◑⁂ */());
      return abyte1;
   }

   public sprsgg(sprfhg sprfhg) {
      this.spr_u2031_ = sprfhg;
      this.spr_u250C__u2327_/* $VF was: spr┌⌧ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */());
   }

   @Override
   public byte[] spr_u00AC__u00AC_/* $VF was: spr¬¬ */(byte[] abyte) {
      return this.spr_u25A4__u2328_/* $VF was: spr▤⌨ */(abyte, this.spr_u201D_.spr_u2023__u2326_/* $VF was: spr‣⌦ */());
   }

   private void spr_u250C__u2327_(com.spire.presentation.packages.sprcqg arg0) {
      com.spire.presentation.packages.sprblg recoveredValue0 = ((com.spire.presentation.packages.sprcqg)(arg0)).spr_u2541__u201C_();
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprdgg recoveredValue1 = this.spr_u2031_;
      com.spire.presentation.packages.sprfhg recoveredValue2 = (com.spire.presentation.packages.sprfhg)(recoveredValue1);
      com.spire.presentation.packages.sprfhg recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprfhg)(recoveredValue2)).spr_u25D1__u2042_();
      int recoveredValue5 = recoveredValue4.length;
      com.spire.presentation.packages.sprblg recoveredValue6 = this.spr_u201D_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprblg)(recoveredValue6)).spr_u2339__u2242_();
      if (recoveredValue5 >= recoveredValue7) {
         return;
      } else {
         com.spire.presentation.packages.sprfhg recoveredValue13 = new com.spire.presentation.packages.sprfhg((com.spire.presentation.packages.sprcqg)((((com.spire.presentation.packages.sprfhg)(recoveredValue3)).spr_u25D1_())), (byte[])((((com.spire.presentation.packages.sprblg)((this.spr_u201D_))).spr_u2545__u2327_((byte[])((((com.spire.presentation.packages.sprfhg)(recoveredValue3)).spr_u25D1__u2042_()))))));
         this.spr_u2031_ = recoveredValue13;
         return;
      }
   }
}
