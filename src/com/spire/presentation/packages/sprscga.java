package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public abstract class sprscga extends spridga {
   public Point[][] spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k1 = i + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k1 + 4;
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k1);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      Point[][] apoint2 = new Point[k][];
      i += 4;
      boolean flag1 = true;
      this.spr_u2525__uFEFF__u2014_ = apoint2;
      int l = 0;

      int i1;
      for (int l2 = i1 = 0; l2 < k; l2 = i1) {
         int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         Point[][] apoint = this.spr_u2525__uFEFF__u2014_;
         i += 4;
         Point[] apoint3 = new Point[j1];
         boolean flag = true;
         apoint[i1] = apoint3;
         i1++;
         l += j1;
      }

      if (l != this.spr_u252E__uFEFF__u2014_) {
         throw new IOException(sprksb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u001d6[,\\*\u00199\u0018x,7\u0010!,7\u0010!"));
      }

      int l1;
      for (int i2 = i1 = 0; i2 < this.spr_u2525__uFEFF__u2014_.length; i2 = ++i1) {
         for (int j2 = l1 = 0; j2 < this.spr_u2525__uFEFF__u2014_[i1].length; j2 = l1) {
            Point[] apoint1 = this.spr_u2525__uFEFF__u2014_[i1];
            int k2 = l1;
            Point point = sprjsfa.spr_u2513__u2020__uFEFF__u2014_/* $VF was: spr┓†﻿— */(abyte, i);
            l1++;
            apoint1[k2] = point;
            i += 4;
         }
      }
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.length : 0;
      return 4 * (6 + i) + this.spr_u252E__uFEFF__u2014_ * 4;
   }

   public void spr_u2551__u2021__uFEFF__u2014_/* $VF was: spr║‡﻿— */() {
      int i;
      for (int j = i = this.spr_u252E__uFEFF__u2014_ = 0; j < this.spr_u2525__uFEFF__u2014_.length; j = i) {
         Point[] apoint = this.spr_u2525__uFEFF__u2014_[i];
         i++;
         this.spr_u252E__uFEFF__u2014_ += apoint.length;
      }
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int l = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2031_);
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u2525__uFEFF__u2014_.length);
      int i1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);

      int j;
      for (int i2 = j = 0; i2 < this.spr_u2525__uFEFF__u2014_.length; i2 = ++j) {
         int l1 = i1;
         i1 += 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l1, this.spr_u2525__uFEFF__u2014_[j].length);
      }

      int k;
      for (int j1 = j = 0; j1 < this.spr_u2525__uFEFF__u2014_.length; j1 = ++j) {
         for (int k1 = k = 0; k1 < this.spr_u2525__uFEFF__u2014_[j].length; k1 = k) {
            sprjsfa.spr_u2530__u2021__uFEFF__u2014_/* $VF was: spr┰‡﻿— */(abyte, i1, this.spr_u2525__uFEFF__u2014_[j][k++]);
            i1 += 4;
         }
      }

      return i1;
   }

   public sprscga(Point[][] apoint, Rectangle rectangle) {
      this.spr_u2525__uFEFF__u2014_ = apoint;
      this.spr_u2031_ = rectangle;
      this.spr_u2551__u2021__uFEFF__u2014_/* $VF was: spr║‡﻿— */();
   }

   public sprscga() {
   }
}
