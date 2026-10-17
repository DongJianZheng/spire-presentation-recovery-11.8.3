package com.spire.presentation.packages;

import java.io.IOException;

public final class sprrwfa extends spridga {
   public sprjmfa spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4 + (this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      return this.spr_u2525__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, j);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      this.spr_u2525__uFEFF__u2014_ = new sprjmfa();
      i += this.spr_u2525__uFEFF__u2014_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 49;
   }
}
