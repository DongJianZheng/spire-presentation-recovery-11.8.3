package com.spire.presentation.packages;

import java.io.IOException;

public final class sprpnfa extends sprpofa {
   public static final short spr_u246B_ = 15;
   public short spr_u232C_;
   public byte[] spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u232C_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)this.spr_u2031_.length);
      System.arraycopy(this.spr_u2031_, 0, abyte, i, this.spr_u2031_.length);
      return sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(i + this.spr_u2031_.length);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int i1 = i + 2;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      int k = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i1);
      byte[] abyte1 = new byte[k];
      i = i1 + 2;
      boolean flag = true;
      this.spr_u2031_ = abyte1;

      int l;
      for (int k1 = l = 0; k1 < this.spr_u2031_.length; k1 = l) {
         int j1 = l;
         byte b0 = abyte[i];
         l++;
         this.spr_u2031_[j1] = b0;
         i++;
      }
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1574;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(this.spr_u2031_.length + 4);
   }
}
