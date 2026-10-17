package com.spire.presentation.packages;

import java.io.IOException;

public final class sprawfa extends spridga {
   public int spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 4;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u252E__uFEFF__u2014_);
      return j + 4;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 51;
   }
}
