package com.spire.presentation.packages;

import java.io.IOException;

public final class sprlwfa extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public sprzwfa spr_u2031_;

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4 + this.spr_u2031_.spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */();
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      return this.spr_u2031_.spr_u2526__u2021__uFEFF__u2014_/* $VF was: spr┦‡﻿— */(abyte, j);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u252E__uFEFF__u2014_, this.spr_u2031_.spr_u2503__u2046__uFEFF__u2014_/* $VF was: spr┃⁆﻿— */());
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      this.spr_u2031_ = new sprzwfa();
      i += this.spr_u2031_.spr_u2505__u2021__uFEFF__u2014_/* $VF was: spr┅‡﻿— */(abyte, i);
   }

   public sprlwfa() {
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 39;
   }

   public sprlwfa(sprzwfa sprzwfa, int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
      this.spr_u2031_ = sprzwfa;
   }
}
