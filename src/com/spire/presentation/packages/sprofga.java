package com.spire.presentation.packages;

import java.io.IOException;

public final class sprofga extends spridga {
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u250E__u250C_/* $VF was: spr┎┌ */(this.spr_u252E__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprofga() {
   }

   public sprofga(int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 58;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      return i + 4;
   }
}
