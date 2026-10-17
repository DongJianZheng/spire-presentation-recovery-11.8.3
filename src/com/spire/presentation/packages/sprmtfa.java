package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public final class sprmtfa extends sprpofa {
   public Point spr_u2026_;
   public int spr_u203C_;
   public Rectangle spr_u201D_;
   public sproxfa spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 2368;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Rectangle rectangle;
      if ((rectangle = new Rectangle(this.spr_u2026_, this.spr_u201D_.getSize())).height < 0) {
         rectangle.height = -rectangle.height;
         rectangle.y = rectangle.y - rectangle.height;
      }

      if (rectangle.width < 0) {
         rectangle.width = -rectangle.width;
         rectangle.x = rectangle.x - rectangle.width;
      }

      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u203C_, this.spr_u2031_.spr_u2021_, rectangle, this.spr_u201D_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i;
      return (i = this.spr_u2031_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */()) == 0 ? 18 : 16 + i;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = this.spr_u2031_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u203C_);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u201D_.y);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u201D_.x);
      if (j == 0) {
         int k1 = l;
         l += 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k1, (short)0);
      }

      i = l + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l, (short)this.spr_u201D_.height);
      int i1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u201D_.width);
      i = i1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i1, (short)this.spr_u2026_.y);
      int j1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2026_.x);
      return this.spr_u2031_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, j1);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 4;
      this.spr_u203C_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k + 2;
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      int l = i + 2;
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      if (j == 18) {
         l += 2;
      }

      i = l + 2;
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l);
      int i1 = i + 2;
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = i1 + 2;
      short short5 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i1);
      short short6 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      this.spr_u201D_ = new Rectangle(short2, short1, short4, short3);
      this.spr_u2026_ = new Point(short6, short5);
      this.spr_u2031_ = new sproxfa();
      this.spr_u2031_.spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(abyte, i, j - i, false);
   }
}
