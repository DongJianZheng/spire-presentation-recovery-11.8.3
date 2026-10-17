package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public final class spravfa extends sprpofa {
   public short spr_u246B_;
   public short spr_u232C_;
   public Rectangle spr_u2026_;
   public sproxfa spr_u203C_;
   public boolean spr_u201D_;
   public Point spr_u2031_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 18 + this.spr_u203C_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(13369376, this.spr_u203C_.spr_u2021_, new Rectangle(this.spr_u2031_, this.spr_u2026_.getSize()), this.spr_u2026_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)(this.spr_u201D_ ? 1 : 0));
      i += 2;
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u246B_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u232C_);
      int k = i + 8;
      sprjsfa.spr_u322F__u20E0__u2021__uFEFF__u2014_/* $VF was: spr㈯⃠‡﻿— */(abyte, i, this.spr_u2026_);
      i = k + 4;
      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, k, this.spr_u2031_);
      return this.spr_u203C_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 3379;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i) != 0;
      i += 2;
      int k = i + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      i = k + 2;
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      int i1 = i + 4;
      i += 8;
      this.spr_u2026_ = new Rectangle(short3, short1, short4, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i1));
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int l = i + 4;
      this.spr_u2031_ = new Point(short2, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      this.spr_u203C_ = new sproxfa();
      this.spr_u203C_.spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(abyte, l, j - l, this.spr_u201D_);
   }
}
