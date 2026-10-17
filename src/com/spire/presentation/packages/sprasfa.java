package com.spire.presentation.packages;

import java.awt.geom.RoundRectangle2D.Float;
import java.io.IOException;

public final class sprasfa extends sprssfa {
   public short spr_u246B_;
   public short spr_u232C_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u246B_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u232C_);
      return super.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = k + 2;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      super.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Float f = new Float(this.spr_u2031_.x, this.spr_u2031_.y, this.spr_u2031_.width, this.spr_u2031_.height, this.spr_u232C_, this.spr_u246B_);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(f);
      if (sprocga.spr_u252F__u2020__uFEFF__u2014_/* $VF was: spr┯†﻿— */()) {
         sprocga.spr_u251E__u2021__uFEFF__u2014_/* $VF was: spr┞‡﻿— */(f);
      }

      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1564;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return super.spr_u2528__u2018_/* $VF was: spr┨‘ */() + 4;
   }
}
