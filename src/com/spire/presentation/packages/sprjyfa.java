package com.spire.presentation.packages;

import java.awt.Color;
import java.io.IOException;

public final class sprjyfa extends spridga {
   public Color[] spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k;
      if ((k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + j - 4)) != 0) {
         if (k - 8 != j) {
            throw new IOException(sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u000bQ\u0016QYJ\u0017\u0003<n+f6eYQ\u001c@\u0016Q\u001d"));
         }

         int l = i - 8;
         int l1 = i + 4;
         int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         int k2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l1);
         i = l1 + 4;
         int j1 = k2 + l;
         if (i1 > 0) {
            if (j1 < i || j1 + i1 * 4 > i + j - 4) {
               throw new IOException(
                  sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001a\u000b\u0007\u000bH\u000b\r\u0018\f\u0010\u0006\u001eH\t\t\u0015\r\r\u001c\u001c")
               );
            }

            Color[] acolor1 = new Color[i1];
            boolean flag = true;
            this.spr_u2031_ = acolor1;

            int k1;
            for (int i2 = k1 = 0; i2 < i1; i2 = k1) {
               Color[] acolor = this.spr_u2031_;
               int j2 = k1;
               Color color = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j1);
               k1++;
               acolor[j2] = color;
               j1 += 4;
            }
         }
      }
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u2031_ != null ? this.spr_u2031_.length : 0;
      return (3 + i) * 4;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 14;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int k = this.spr_u2031_ != null ? this.spr_u2031_.length : 0;
      int i1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, k);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i1, k > 0 ? i1 - j + 4 : 0);
      int l;
      int l1 = l = 0;
      i = i1 + 4;

      while (l1 < k) {
         int i2 = i;
         i += 4;
         sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i2, this.spr_u2031_[l]);
         l1 = ++l;
      }

      int k1 = i - j;
      int j1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, k1 + 4);
      return j1;
   }
}
