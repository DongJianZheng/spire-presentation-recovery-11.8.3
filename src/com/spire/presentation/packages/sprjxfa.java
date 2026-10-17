package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public final class sprjxfa extends spridga {
   public Rectangle spr_u2506__uFEFF__u2014_;
   public sproxfa spr_u215F_;
   public int spr_u00B6__uFEFF__u2014_;
   public Rectangle spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u2031_;

   public sprjxfa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 72 + (this.spr_u215F_ != null ? this.spr_u215F_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j1 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      i = j1 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, j1, this.spr_u2031_.getLocation());
      int k1 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2506__uFEFF__u2014_.getLocation());
      i = k1 + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, k1, this.spr_u2506__uFEFF__u2014_.getSize());
      byte b0 = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      if (this.spr_u215F_ != null) {
         b0 = 80;
         k = this.spr_u215F_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         l = b0 + k;
         i1 = this.spr_u215F_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int l1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, b0);
      i = l1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l1, k);
      int i2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l);
      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, i1);
      int j2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u00B6__uFEFF__u2014_);
      i = j2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, this.spr_u252E__uFEFF__u2014_);
      int k2 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2031_.getSize());
      return this.spr_u215F_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, k2);
   }

   public sprjxfa(sproxfa sproxfa, Rectangle rectangle, Rectangle rectangle1) {
      this.spr_u215F_ = sproxfa;
      this.spr_u2525__uFEFF__u2014_ = rectangle1;
      this.spr_u252E__uFEFF__u2014_ = 13369376;
      this.spr_u2506__uFEFF__u2014_ = rectangle;
      this.spr_u2031_ = rectangle1;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 81;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      int l1 = i + 16;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, l1);
      i = l1 + 8;
      Point point1 = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      int i3 = i + 8;
      i += 16;
      this.spr_u2506__uFEFF__u2014_ = new Rectangle(point1, sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i3));
      int i2 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i2 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i2);
      int j2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j2 + 4;
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j2);
      int k2 = i + 4;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      i = k2 + 4;
      int l2 = i + 8;
      this.spr_u2031_ = new Rectangle(point, sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i));
      i = k + l;
      this.spr_u215F_ = new sproxfa();
      this.spr_u215F_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u252E__uFEFF__u2014_, this.spr_u215F_.spr_u2021_, this.spr_u2031_, this.spr_u2506__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }
}
