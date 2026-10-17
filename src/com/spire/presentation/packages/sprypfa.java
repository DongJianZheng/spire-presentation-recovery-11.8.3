package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public final class sprypfa extends sprpofa {
   public Rectangle spr_u2026_;
   public Rectangle spr_u203C_;
   public int spr_u201D_;
   public sproxfa spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 2851;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u201D_);
      i = j + 8;
      sprjsfa.spr_u322F__u20E0__u2021__uFEFF__u2014_/* $VF was: spr㈯⃠‡﻿— */(abyte, j, this.spr_u2026_);
      int k = i + 8;
      sprjsfa.spr_u322F__u20E0__u2021__uFEFF__u2014_/* $VF was: spr㈯⃠‡﻿— */(abyte, i, this.spr_u203C_);
      return this.spr_u2031_.spr_u257F__u2046__uFEFF__u2014_/* $VF was: spr╿⁆﻿— */(abyte, k);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u201D_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 4);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int k = i + 8;
      this.spr_u2026_ = new Rectangle(short2, short3, short4, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 6);
      short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 4);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 2);
      i = k + 8;
      this.spr_u203C_ = new Rectangle(short1, short2, short3, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k));
      this.spr_u2031_ = new sproxfa();
      this.spr_u2031_.spr_u257A__u2046__uFEFF__u2014_/* $VF was: spr╺⁆﻿— */(abyte, i, j);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 20 + this.spr_u2031_.spr_u257D__u2020__uFEFF__u2014_/* $VF was: spr╽†﻿— */();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u201D_, this.spr_u2031_.spr_u2021_, this.spr_u203C_, this.spr_u2026_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }
}
