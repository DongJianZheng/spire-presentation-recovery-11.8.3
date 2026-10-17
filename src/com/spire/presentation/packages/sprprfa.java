package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprprfa extends sprpofa {
   public short spr_u232C_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 2;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 0;
   }

   public sprprfa(int i) {
      this.spr_u232C_ = (short)i;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u232C_);
      return i + 2;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u232C_ = this.spr_u2507__u201D__uFEFF__u2014_/* $VF was: spr┇”﻿— */(aint, this.spr_u232C_);
   }

   public sprprfa() {
   }
}
