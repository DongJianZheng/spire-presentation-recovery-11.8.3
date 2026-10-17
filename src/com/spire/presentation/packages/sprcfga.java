package com.spire.presentation.packages;

import java.io.IOException;

public final class sprcfga extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public sprkzfa spr_u201D_;
   public byte[] spr_u2031_;

   public sprcfga() {
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 82;
   }

   public sprcfga(sprzyfa sprzyfa, int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
      this.spr_u201D_ = new sprkzfa(sprzyfa);
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */() + 4 + this.spr_u2031_.length;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      i = this.spr_u201D_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, j);
      System.arraycopy(this.spr_u2031_, 0, abyte, i, this.spr_u2031_.length);
      return i + this.spr_u2031_.length;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprtcga sprtcga = new sprtcga(sprocga, this.spr_u201D_);
      sprocga.spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u252E__uFEFF__u2014_, sprtcga);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      this.spr_u201D_ = new sprkzfa();
      i += this.spr_u201D_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, i);
      byte[] abyte1 = new byte[j - i];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, j - i);
   }
}
