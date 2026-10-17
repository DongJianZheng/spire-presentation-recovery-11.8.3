package com.spire.presentation.packages;

import java.io.IOException;

public final class sprsyfa extends spridga {
   public sprdega spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2031_.length);
      System.arraycopy(this.spr_u2031_, 0, abyte, j, this.spr_u2031_.length);
      return j + this.spr_u2031_.length;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
      }

      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u2031_.length + 4;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      if (k > j - 4) {
         throw new IOException(
            sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0002h\u001fhPh\u0015{\u0014s\u001e}P]4SPY\u001fw\u001d\u007f\u001enPh\u0015y\u001fh\u0014")
         );
      }

      byte[] abyte1 = new byte[k];
      boolean flag = true;
      this.spr_u2031_ = abyte1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         int i1 = l;
         byte b0 = abyte[i + l];
         l++;
         this.spr_u2031_[i1] = b0;
      }

      if (i + 4 == abyte.length) {
         this.spr_u201D_ = null;
      } else {
         this.spr_u201D_ = sprdega.spr_u2339__u2020__uFEFF__u2014_/* $VF was: spr⌹†﻿— */(abyte, i + 4, abyte.length - i - 4);
      }
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 70;
   }
}
