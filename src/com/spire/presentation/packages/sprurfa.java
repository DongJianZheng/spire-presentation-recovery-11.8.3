package com.spire.presentation.packages;

import java.awt.Color;
import java.io.IOException;

public abstract class sprurfa extends sprpofa {
   public Color spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u2031_);
      return i + 4;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4;
   }

   public sprurfa(Color color) {
      this.spr_u2031_ = color;
   }

   public sprurfa() {
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, i);
   }
}
