package com.spire.presentation.packages;

import java.awt.Point;
import java.io.IOException;

public final class sprkfga extends sprfaga {
   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 56;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u201C_ != null ? this.spr_u201C_.length : 0;
      return 20 + i * 9;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int l = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2018_);
      int j = this.spr_u201C_ != null ? this.spr_u201C_.length : 0;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, j);
      int k;
      int j1 = k = 0;
      i = l + 4;

      while (j1 < j) {
         sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u201C_[k++]);
         i += 8;
         j1 = k;
      }

      for (int i1 = k = 0; i1 < j; i1 = k) {
         byte b0 = this.spr_u2031_[k];
         k++;
         abyte[i] = b0;
         i++;
      }

      return i;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int i1 = i + 16;
      this.spr_u2018_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      byte[] abyte1 = new byte[k];
      i = i1 + 4;
      boolean flag1 = true;
      this.spr_u2031_ = abyte1;
      Point[] apoint1 = new Point[k];
      boolean flag = true;
      this.spr_u201C_ = apoint1;

      int l;
      for (int i2 = l = 0; i2 < k; i2 = l) {
         Point[] apoint = this.spr_u201C_;
         int k1 = l;
         Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
         l++;
         apoint[k1] = point;
         i += 8;
      }

      for (int j1 = l = 0; j1 < k; j1 = l) {
         int l1 = l;
         byte b0 = abyte[i];
         l++;
         this.spr_u2031_[l1] = b0;
         i++;
      }
   }
}
