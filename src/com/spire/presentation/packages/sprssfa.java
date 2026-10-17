package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public abstract class sprssfa extends sprpofa {
   public Rectangle spr_u2031_;

   public sprssfa() {
   }

   public sprssfa(Rectangle rectangle) {
      this.spr_u2031_ = rectangle;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 4);
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      Rectangle rectangle = new Rectangle();
      short short5;
      short short6;
      if (short2 < short4) {
         short5 = short2;
         short6 = short3;
      } else {
         short5 = short4;
         short6 = short3;
      }

      rectangle = new Rectangle(short1, short5, short6 - short1, short2 < short4 ? short4 - short2 : short2 - short4);
      this.spr_u2031_ = rectangle;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u322F__u20E0__u2021__uFEFF__u2014_/* $VF was: spr㈯⃠‡﻿— */(abyte, i, this.spr_u2031_);
      return i + 8;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8;
   }
}
