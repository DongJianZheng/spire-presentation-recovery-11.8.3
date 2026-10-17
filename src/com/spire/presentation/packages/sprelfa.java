package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprelfa extends sprpofa {
   public short spr_u233E_;
   public short spr_u2447_;
   public short spr_u246B_;
   public short spr_u232C_;

   public sprelfa() {
   }

   public sprelfa(short i, short j, short k, short l) {
      this.spr_u2447_ = (short)i;
      this.spr_u232C_ = (short)j;
      this.spr_u246B_ = (short)k;
      this.spr_u233E_ = (short)l;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      this.spr_u233E_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = k + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      int l = i + 2;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = l + 2;
      this.spr_u2447_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u233E_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u246B_);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u232C_);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, this.spr_u2447_);
      return i;
   }
}
