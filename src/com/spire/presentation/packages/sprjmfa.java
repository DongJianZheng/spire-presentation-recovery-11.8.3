package com.spire.presentation.packages;

import java.awt.Color;

public final class sprjmfa {
   public int spr_u201D_;
   public Color[] spr_u2031_;

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u201D_);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u2031_.length);

      int j;
      for (int l = j = 0; l < this.spr_u2031_.length; l = j) {
         sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u2031_[j++]);
         i += 4;
      }

      return i;
   }

   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) {
      int j = i;
      int l = i + 2;
      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l);
      Color[] acolor1 = new Color[short1];
      i = l + 2;
      boolean flag = true;
      this.spr_u2031_ = acolor1;

      int k;
      for (int j1 = k = 0; j1 < short1; j1 = k) {
         Color[] acolor = this.spr_u2031_;
         int i1 = k;
         Color color = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, i);
         k++;
         acolor[i1] = color;
         i += 4;
      }

      return i - j;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      int i = this.spr_u2031_ != null ? this.spr_u2031_.length : 0;
      return 4 + i * 4;
   }
}
