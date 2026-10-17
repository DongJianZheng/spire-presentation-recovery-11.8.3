package com.spire.presentation.packages;

import java.io.IOException;

public final class spruvfa extends sprpofa {
   public short spr_u246B_;
   public short spr_u232C_;

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprqlfa sprqlfa;
      if ((sprqlfa = sprocga.spr_u2515__u2020__uFEFF__u2014_/* $VF was: spr┕†﻿— */(this.spr_u232C_)) != null) {
         sprocga.spr_u2501__u2514_/* $VF was: spr━└ */();
         sprocga.spr_u2545__u2515_/* $VF was: spr╅┕ */(this.spr_u246B_);
         sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(sprqlfa);
         sprocga.spr_u252C__u2021__uFEFF__u2014_/* $VF was: spr┬‡﻿— */(-1);
         super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
      }
   }

   public spruvfa(int i, int j) {
      this.spr_u232C_ = (short)i;
      this.spr_u246B_ = (short)j;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 552;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u246B_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u232C_);
      return i;
   }

   public spruvfa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = k + 2;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
   }
}
