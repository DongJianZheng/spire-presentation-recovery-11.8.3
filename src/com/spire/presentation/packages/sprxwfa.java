package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.io.IOException;

public final class sprxwfa extends spridga {
   public AffineTransform spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 35;
   }

   public sprxwfa(AffineTransform affinetransform) {
      this.spr_u2031_ = affinetransform;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      if (!sprocga.spr_u201D_) {
         sprocga.spr_u2529__u2020__uFEFF__u2014_/* $VF was: spr┩†﻿— */(this.spr_u2031_);
         super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
      }
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 24;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, i, this.spr_u2031_);
      return i + 24;
   }

   public sprxwfa() {
   }
}
