package com.spire.presentation.packages;

import java.io.IOException;

public final class sprxcga extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public sprqlfa spr_u2031_;

   public sprxcga() {
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2031_ != null ? this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
      i += 4;
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      if (this.spr_u2031_ != null) {
         j = this.spr_u2031_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, j);
      }

      return j;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8 + (this.spr_u2031_ != null ? this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      i += 4;
      int k = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      if (k < j) {
         this.spr_u2031_ = new sprqlfa();
         i = k + this.spr_u2031_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, k);
      } else {
         this.spr_u2031_ = null;
      }
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2121__u2021__uFEFF__u2014_/* $VF was: spr℡‡﻿— */(this.spr_u2031_, this.spr_u252E__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprxcga(sprqlfa sprqlfa) {
      this.spr_u2031_ = sprqlfa;
      this.spr_u252E__uFEFF__u2014_ = 5;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 75;
   }
}
