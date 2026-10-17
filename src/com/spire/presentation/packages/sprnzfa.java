package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public final class sprnzfa extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u201D_;
   public sprqlfa spr_u2031_;

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   public sprnzfa(sprqlfa sprqlfa, int i) {
      this.spr_u2031_ = sprqlfa;
      this.spr_u252E__uFEFF__u2014_ = i;
      this.spr_u201D_ = sprqlfa.getBounds();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2501__u2514_/* $VF was: spr━└ */();
      sprocga.spr_u2545__u2515_/* $VF was: spr╅┕ */(this.spr_u252E__uFEFF__u2014_);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(this.spr_u2031_);
      sprocga.spr_u252C__u2021__uFEFF__u2014_/* $VF was: spr┬‡﻿— */(-1);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      this.spr_u2031_ = new sprqlfa();
      i += this.spr_u2031_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 24 + this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u2031_.spr_u252F__u2013_/* $VF was: spr┯– */());
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      return this.spr_u2031_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, k);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 71;
   }

   public sprnzfa() {
   }
}
