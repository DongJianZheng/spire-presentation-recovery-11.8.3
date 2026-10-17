package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.io.IOException;

public final class sprfdga extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public AffineTransform spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, i, this.spr_u2031_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u252E__uFEFF__u2014_);
      return i;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 28;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 36;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 24;
      this.spr_u2031_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = k + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      if (!sprocga.spr_u201D_) {
         sprocga.spr_u2503__u2020__uFEFF__u2014_/* $VF was: spr┃†﻿— */(this.spr_u2031_, this.spr_u252E__uFEFF__u2014_);
         super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
      }
   }
}
