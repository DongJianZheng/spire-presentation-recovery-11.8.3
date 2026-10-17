package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public abstract class sprpgga extends spridga {
   public sprqlfa spr_u201D_;
   public Rectangle spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k + 4;
      this.spr_u201D_ = new sprqlfa();
      this.spr_u201D_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 20 + this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2031_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */());
      return this.spr_u201D_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }
}
