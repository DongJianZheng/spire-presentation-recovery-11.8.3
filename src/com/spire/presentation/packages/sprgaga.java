package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Arrays;

public abstract class sprgaga extends spridga {
   public sproxfa spr_u00B6__uFEFF__u2014_;
   public int spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u2525__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u2525__uFEFF__u2014_);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 24 + this.spr_u00B6__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      int l1 = i + 4;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l1);
      i = l1 + 4;
      int i2 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i2 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i2);
      int j2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j2);
      i = j2 + 4;
      this.spr_u00B6__uFEFF__u2014_ = new sproxfa();
      this.spr_u00B6__uFEFF__u2014_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, k + l, i1, k + j1, k1);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprndga sprndga = new sprndga(this.spr_u00B6__uFEFF__u2014_.spr_u2021_);
      sprocga.spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u2525__uFEFF__u2014_, sprndga);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      i = j1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j1, this.spr_u252E__uFEFF__u2014_);
      if (this.spr_u00B6__uFEFF__u2014_ == null) {
         int i2 = i + 16;
         Arrays.fill(abyte, i, i + 16, (byte)0);
         return i2;
      } else {
         byte b0 = 32;
         int k = this.spr_u00B6__uFEFF__u2014_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         int l = b0 + k;
         int i1 = this.spr_u00B6__uFEFF__u2014_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
         int k1 = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, b0 - j);
         i = k1 + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k1, k);
         int l1 = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l - j);
         i = l1 + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l1, i1);
         return this.spr_u00B6__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      }
   }
}
