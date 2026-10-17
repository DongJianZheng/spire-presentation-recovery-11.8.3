package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.geom.Ellipse2D.Float;

public final class sprspfa extends sprssfa {
   public sprspfa(Rectangle rectangle) {
      super(rectangle);
   }

   public sprspfa() {
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1048;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Float f = new Float(this.spr_u2031_.x, this.spr_u2031_.y, this.spr_u2031_.width, this.spr_u2031_.height);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(f);
      if (sprocga.spr_u252F__u2020__uFEFF__u2014_/* $VF was: spr┯†﻿— */()) {
         sprocga.spr_u251E__u2021__uFEFF__u2014_/* $VF was: spr┞‡﻿— */(f);
      }

      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public void spr_u2586__u00AC_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprrofa, java.io.IOException {
      super.spr_u2586__u00AC_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }

   public int spr_u2528__u2018_() {
      int recoveredValue0 = super.spr_u2528__u2018_();
      return (int)(recoveredValue0);
   }

   public int spr_u2545__u2018_(byte[] arg0, int arg1) {
      int recoveredValue0 = super.spr_u2545__u2018_((byte[])(arg0), (int)(arg1));
      return (int)(recoveredValue0);
   }

}
