package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public abstract class sprzega extends spridga {
   public Rectangle spr_u201D_;
   public Point[] spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int i1 = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      int l1 = k * 8;
      i = i1 + 4;
      if (l1 > j - 20) {
         throw new IOException(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("<-\u000b0\u000b\u007f\u000b:\u0018;\u00101\u001e\u007f\t0\u00101\r,"));
      }

      Point[] apoint1 = new Point[k];
      boolean flag = true;
      this.spr_u2031_ = apoint1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         Point[] apoint = this.spr_u2031_;
         int k1 = l;
         Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
         l++;
         apoint[k1] = point;
         i += 8;
      }
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = this.spr_u2031_ != null ? this.spr_u2031_.length : 0;
      int l = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, j);
      int k;
      int i1 = k = 0;
      i = l + 4;

      while (i1 < j) {
         sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2031_[k++]);
         i += 8;
         i1 = k;
      }

      return i;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u2031_ != null ? this.spr_u2031_.length : 0;
      return i * 8 + 20;
   }
}
