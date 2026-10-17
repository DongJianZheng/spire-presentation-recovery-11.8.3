package com.spire.presentation.packages;

import java.io.IOException;

public class spryzfa extends spridga {
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4;
   }

   public spryzfa() {
   }

   public spryzfa(int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      return j;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 40;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u257C__u2021__uFEFF__u2014_/* $VF was: spr╼‡﻿— */(this.spr_u252E__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }
}
