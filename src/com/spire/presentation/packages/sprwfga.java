package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Stroke;
import java.io.IOException;

public final class sprwfga extends spridga {
   public int spr_u215F_;
   public Color spr_u00B6__uFEFF__u2014_;
   public int spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u252E__uFEFF__u2014_);
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u215F_);
      i = k + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k, 0);
      int l = i + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u00B6__uFEFF__u2014_);
      return l;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 38;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Stroke stroke = sprxyfa.spr_u2539__u2020__uFEFF__u2014_/* $VF was: spr┹†﻿— */(this.spr_u252E__uFEFF__u2014_, this.spr_u215F_);
      sprxyfa sprxyfa = new sprxyfa(stroke, this.spr_u00B6__uFEFF__u2014_);
      sprocga.spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u2525__uFEFF__u2014_, sprxyfa);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 20;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u2525__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u2525__uFEFF__u2014_);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 4;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
      int l = i + 8;
      this.spr_u215F_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = l + 4;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, l);
   }
}
