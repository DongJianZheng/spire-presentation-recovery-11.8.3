package com.spire.presentation.packages;

import java.awt.Point;
import java.io.IOException;

public final class sprkufa extends sprpofa {
   public sprkqfa spr_u2031_;

   public sprkufa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 6 + (this.spr_u2031_.spr_u2026_.length + 1) / 2 * 2;
   }

   public sprkufa(sprkqfa sprkqfa) {
      this.spr_u2031_ = sprkqfa;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.spr_u2026_.length);
      System.arraycopy(this.spr_u2031_.spr_u2026_, 0, abyte, j, this.spr_u2031_.spr_u2026_.length);
      if (((i = j + this.spr_u2031_.spr_u2026_.length) & 1) != 0) {
         i++;
      }

      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, i, this.spr_u2031_.spr_u201D_);
      return i + 4;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2159__u2021__uFEFF__u2014_/* $VF was: spr⅙‡﻿— */(sprgsfa, this.spr_u2031_, 2, 0.0F, 0.0F);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int l = i + 2;
      int k = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i);
      this.spr_u2031_ = new sprrlfa();
      this.spr_u2031_.spr_u2026_ = sprkqfa.spr_u2546__u2020__uFEFF__u2014_/* $VF was: spr╆†﻿— */(abyte, l, k);
      i = l + (k + 1) / 2 * 2;
      this.spr_u2031_.spr_u201D_ = new Point(sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2), sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1313;
   }
}
