package com.spire.presentation.packages;

import java.awt.Point;

public final class sprymfa extends sprtofa {
   public sprymfa() {
   }

   public sprymfa(int i, int j) {
      this.spr_u2031_ = new Point(i, j);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u25A0__u2046__uFEFF__u2014_/* $VF was: spr■⁆﻿— */(this.spr_u2031_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 525;
   }
}
