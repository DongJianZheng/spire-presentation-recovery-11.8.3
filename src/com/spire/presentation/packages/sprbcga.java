package com.spire.presentation.packages;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.geom.RoundRectangle2D.Float;
import java.io.IOException;

public final class sprbcga extends spridga {
   public Rectangle spr_u201D_;
   public Dimension spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);
      i = j + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, j, this.spr_u2031_);
      return i;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k + 8;
      this.spr_u2031_ = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, k);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 44;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Float f = new Float(this.spr_u201D_.x, this.spr_u201D_.y, this.spr_u201D_.width, this.spr_u201D_.height, this.spr_u2031_.width, this.spr_u2031_.height);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(f);
      if (sprocga.spr_u252F__u2020__uFEFF__u2014_/* $VF was: spr┯†﻿— */()) {
         sprocga.spr_u251E__u2021__uFEFF__u2014_/* $VF was: spr┞‡﻿— */(f);
      }

      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 24;
   }
}
