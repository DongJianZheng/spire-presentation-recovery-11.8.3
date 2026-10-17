package com.spire.presentation.packages;

import java.io.IOException;

public final class sprlofa extends sprpofa {
   public sprrlfa spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 2610;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      return this.spr_u2031_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2159__u2021__uFEFF__u2014_/* $VF was: spr⅙‡﻿— */(sprgsfa, this.spr_u2031_, 2, 0.0F, 0.0F);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = new sprrlfa();
      this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }
}
