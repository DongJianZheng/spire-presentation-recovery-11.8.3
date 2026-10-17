package com.spire.presentation.packages;

import java.awt.Point;
import java.io.IOException;

public final class sprsufa extends sprpofa {
   public Point[][] spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      Point[][] apoint2 = new Point[short1][];
      i += 2;
      boolean flag = true;
      this.spr_u2031_ = apoint2;
      short short2 = 0;

      int k;
      for (int l1 = k = 0; l1 < short1; l1 = k) {
         short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
         Point[][] apoint = this.spr_u2031_;
         i += 2;
         Point[] apoint3 = new Point[short3];
         boolean flag1 = true;
         apoint[k] = apoint3;
         k++;
         short2 += short3;
      }

      int l;
      for (int i1 = k = 0; i1 < this.spr_u2031_.length; i1 = ++k) {
         for (int j1 = l = 0; j1 < this.spr_u2031_[k].length; j1 = l) {
            Point[] apoint1 = this.spr_u2031_[k];
            int k1 = l;
            Point point = sprjsfa.spr_u2513__u2020__uFEFF__u2014_/* $VF was: spr┓†﻿— */(abyte, i);
            l++;
            apoint1[k1] = point;
            i += 4;
         }
      }
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.length);

      int j;
      for (int l1 = j = 0; l1 < this.spr_u2031_.length; l1 = ++j) {
         int k1 = l;
         Point[] apoint = this.spr_u2031_[j];
         l += 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k1, (short)apoint.length);
      }

      int k;
      for (int i1 = j = 0; i1 < this.spr_u2031_.length; i1 = ++j) {
         for (int j1 = k = 0; j1 < this.spr_u2031_[j].length; j1 = k) {
            sprjsfa.spr_u2530__u2021__uFEFF__u2014_/* $VF was: spr┰‡﻿— */(abyte, l, this.spr_u2031_[j][k++]);
            l += 4;
         }
      }

      return l;
   }

   public sprsufa(Point[][] apoint) {
      this.spr_u2031_ = apoint;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1336;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2520__u2020__uFEFF__u2014_/* $VF was: spr┠†﻿— */(this.spr_u2031_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprsufa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = j) {
         Point[] apoint = this.spr_u2031_[j];
         j++;
         i += apoint.length;
      }

      return 2 + this.spr_u2031_.length * 2 + i * 4;
   }
}
