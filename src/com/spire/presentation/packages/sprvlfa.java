package com.spire.presentation.packages;

import java.awt.Point;
import java.io.IOException;

public abstract class sprvlfa extends sprpofa {
   public Point[] spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i);
      Point[] apoint1 = new Point[k];
      i += 2;
      boolean flag = true;
      this.spr_u2031_ = apoint1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         Point[] apoint = this.spr_u2031_;
         int i1 = l;
         Point point = sprjsfa.spr_u2513__u2020__uFEFF__u2014_/* $VF was: spr┓†﻿— */(abyte, i);
         l++;
         apoint[i1] = point;
         i += 4;
      }
   }

   public sprvlfa(Point[] apoint) {
      this.spr_u2031_ = apoint;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 2 + this.spr_u2031_.length * 4;
   }

   public sprvlfa() {
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.length);

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2031_.length; i1 = ++j) {
         int l = k;
         k += 4;
         sprjsfa.spr_u2530__u2021__uFEFF__u2014_/* $VF was: spr┰‡﻿— */(abyte, l, this.spr_u2031_[j]);
      }

      return k;
   }
}
