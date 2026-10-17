package com.spire.presentation.packages;

import java.awt.Point;
import java.io.IOException;

public abstract class sprtofa extends sprpofa {
   public Point spr_u2031_;

   public sprtofa(int i, int j) {
      this.spr_u2031_ = new Point(i, j);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = new Point(sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2), sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4;
   }

   public sprtofa() {
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.y);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)this.spr_u2031_.x);
      return i;
   }
}
