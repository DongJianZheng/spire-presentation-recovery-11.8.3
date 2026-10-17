package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public class sprhmfa extends sprpofa {
   public int spr_u2026_;
   public Rectangle spr_u203C_;
   public sproxfa spr_u201D_;
   public Rectangle spr_u2031_;

   public sprhmfa() {
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u2026_, this.spr_u201D_.spr_u2021_, this.spr_u2031_, this.spr_u203C_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2026_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 4);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int k = i + 8;
      this.spr_u203C_ = new Rectangle(short2, short3, short4, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 6);
      short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 4);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k + 2);
      i = k + 8;
      this.spr_u2031_ = new Rectangle(short1, short2, short3, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k));
      this.spr_u201D_ = new sproxfa();
      this.spr_u201D_.spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(abyte, i, j - i, false);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 2881;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2026_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)this.spr_u203C_.height);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u203C_.width);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u203C_.y);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u203C_.x);
      i = l + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l, (short)this.spr_u2031_.height);
      int i1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.width);
      i = i1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i1, (short)this.spr_u2031_.y);
      int j1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2031_.x);
      return this.spr_u201D_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, j1);
   }

   public sprhmfa(sproxfa sproxfa, Rectangle rectangle, Rectangle rectangle1) {
      this.spr_u2026_ = 13369376;
      this.spr_u201D_ = sproxfa;
      this.spr_u203C_ = rectangle;
      this.spr_u2031_ = rectangle1;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 20 + this.spr_u201D_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
   }
}
