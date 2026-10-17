package com.spire.presentation.packages;

import java.awt.Color;
import java.io.IOException;

public final class sprszfa extends spridga {
   public int spr_u00B6__uFEFF__u2014_;
   public Color[] spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      i = k + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k, this.spr_u00B6__uFEFF__u2014_);
      int l = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_.length);

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2525__uFEFF__u2014_.length; i1 = j) {
         sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, l, this.spr_u2525__uFEFF__u2014_[j++]);
         l += 4;
      }

      return l;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 50;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.length : 0;
      return 12 + i * 4;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int i1 = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i1 + 4;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      Color[] acolor1 = new Color[k];
      i += 4;
      boolean flag = true;
      this.spr_u2525__uFEFF__u2014_ = acolor1;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = l) {
         Color[] acolor = this.spr_u2525__uFEFF__u2014_;
         int j1 = l;
         Color color = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, i);
         l++;
         acolor[j1] = color;
         i += 4;
      }
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }
}
