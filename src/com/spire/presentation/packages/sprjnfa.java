package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public final class sprjnfa extends sprpofa {
   public Rectangle spr_u224C_;
   public int spr_u232D_;
   public Rectangle spr_u222E_;
   public short spr_u232C_;
   public sproxfa spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u232D_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u232C_);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u224C_.height);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u224C_.width);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u224C_.y);
      i = l + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l, (short)this.spr_u224C_.x);
      int i1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u222E_.height);
      i = i1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i1, (short)this.spr_u222E_.width);
      int j1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u222E_.y);
      i = j1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j1, (short)this.spr_u222E_.x);
      return this.spr_u2031_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
   }

   public sprjnfa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 22 + this.spr_u2031_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
   }

   public sprjnfa(sproxfa sproxfa, Rectangle rectangle, Rectangle rectangle1) {
      this.spr_u232D_ = 13369376;
      this.spr_u2031_ = sproxfa;
      this.spr_u224C_ = rectangle;
      this.spr_u222E_ = rectangle1;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u232D_, this.spr_u2031_.spr_u2021_, this.spr_u222E_, this.spr_u224C_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 4;
      this.spr_u232D_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      i = k + 2;
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 4);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int l = i + 8;
      this.spr_u224C_ = new Rectangle(short3, short1, short4, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l + 6);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l + 4);
      short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l + 2);
      i = l + 8;
      this.spr_u222E_ = new Rectangle(short2, short3, short1, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l));
      this.spr_u2031_ = new sproxfa();
      this.spr_u2031_.spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(abyte, i, j - i, false);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 3907;
   }
}
