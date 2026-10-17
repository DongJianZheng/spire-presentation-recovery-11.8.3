package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

public final class sprzvfa extends sprpofa {
   public Point spr_u2026_;
   public Rectangle spr_u203C_;
   public int spr_u201D_;
   public sproxfa spr_u2031_;

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u201D_, this.spr_u2031_.spr_u2021_, new Rectangle(this.spr_u2026_.x, this.spr_u2026_.y, this.spr_u203C_.width, this.spr_u203C_.height), this.spr_u203C_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 14 + this.spr_u2031_.spr_u257D__u2020__uFEFF__u2014_/* $VF was: spr╽†﻿— */();
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u201D_);
      i = j + 4;
      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, j, this.spr_u203C_.getLocation());
      int k = i + 8;
      sprjsfa.spr_u2536__u2021__uFEFF__u2014_/* $VF was: spr┶‡﻿— */(abyte, i, this.spr_u203C_.getSize());
      i = k + 4;
      sprjsfa.spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(abyte, k, this.spr_u2026_);
      return this.spr_u2031_.spr_u257F__u2046__uFEFF__u2014_/* $VF was: spr╿⁆﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 2338;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      int l = i + 4;
      i += 8;
      this.spr_u203C_ = new Rectangle(short2, short3, short4, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l));
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int k = i + 4;
      this.spr_u2026_ = new Point(short1, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      this.spr_u2031_ = new sproxfa();
      this.spr_u2031_.spr_u257A__u2046__uFEFF__u2014_/* $VF was: spr╺⁆﻿— */(abyte, k, j);
   }
}
