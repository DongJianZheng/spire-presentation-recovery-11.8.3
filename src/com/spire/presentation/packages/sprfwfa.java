package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Point;
import java.io.IOException;

public final class sprfwfa extends spridga {
   public Color spr_u201D_;
   public Point spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 15;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 12;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 8;
      this.spr_u2031_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      this.spr_u201D_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, k);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2031_);
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, j, this.spr_u201D_);
      return j + 4;
   }
}
