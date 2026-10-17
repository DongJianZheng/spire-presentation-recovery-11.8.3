package com.spire.presentation.packages;

import java.awt.Dimension;
import java.io.IOException;

public abstract class sprrzfa extends spridga {
   public Dimension spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2031_);
      return i + 8;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i);
   }
}
