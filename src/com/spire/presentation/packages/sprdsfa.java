package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;

public final class sprdsfa extends sprkqfa {
   public int spr_u252A__u2021__uFEFF__u2014_/* $VF was: spr┪‡﻿— */(byte[] abyte, int i, int j, boolean k) throws sprrofa {
      int l;
      int i1;
      int k1;
      int j3;
      l = i;
      int j2 = i + 8;
      this.spr_u201D_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      i = j2 + 4;
      i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j2);
      int k2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k2 + 4;
      this.spr_u2020_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      int l2 = i + 16;
      this.spr_u2018_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l2);
      j3 = j + j1;
      i = l2 + 4;
      i = j3;
      label42:
      if (k) {
         try {
            this.spr_u2031_ = new String(abyte, i, i1 * 2, sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0012\u0015kbp\u001f\u0003"));
            i += i1 * 2;
         } catch (UnsupportedEncodingException unsupportedencodingexception) {
            char[] achar1 = new char[i1];
            char c0 = '\u0001';
            char[] achar = achar1;

            int i2;
            for (int i3 = i2 = 0; i3 < i1; i3 = i2) {
               int j4 = i2;
               c0 = sprjsfa.spr_u250A__u2020__uFEFF__u2014_/* $VF was: spr┊†﻿— */(abyte, i);
               i2++;
               achar[j4] = c0;
               i += 2;
            }

            this.spr_u2031_ = new String(achar);
            j3 = k1;
            break label42;
         }

         j3 = k1;
      } else {
         this.spr_u2026_ = spr_u2546__u2020__uFEFF__u2014_/* $VF was: spr╆†﻿— */(abyte, i, i1);
         j3 = k1;
      }

      if (j3 > 0) {
         i = j + k1;
         int[] aint1 = new int[(this.spr_u2020_ & 8192) != 0 ? 2 * i1 : i1];
         boolean flag = true;
         this.spr_u203C_ = aint1;

         int l1;
         for (int k3 = l1 = 0; k3 < this.spr_u203C_.length; k3 = l1) {
            int[] aint = this.spr_u203C_;
            int l3 = l1;
            int i4 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
            l1++;
            aint[l3] = i4;
            i += 4;
         }
      }

      return i - l;
   }

   public int spr_u258A__u2021__uFEFF__u2014_/* $VF was: spr▊‡﻿— */(boolean i, int j) {
      int k = i ? 40 + sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(j) - j : 40;
      return this.spr_u203C_ != null
         ? sprjsfa.spr_u215F__u2021__uFEFF__u2014_/* $VF was: spr⅟‡﻿— */(k + this.spr_u2031_.length() * (i ? 2 : 1)) + this.spr_u203C_.length * 4
         : k + this.spr_u2031_.length() * (i ? 2 : 1);
   }

   public int spr_u251A__u2504_/* $VF was: spr┚┄ */(byte[] abyte, int i, int j, boolean k) {
      int l;
      int i1;
      byte[] abyte1;
      sprdsfa sprdsfa;
      l = i;
      int l1 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u201D_);
      i = l1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l1, this.spr_u2031_.length());
      i1 = 40 + j;
      abyte1 = null;
      label33:
      if (k) {
         try {
            abyte1 = this.spr_u2031_.getBytes(sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("M6^O)TT'"));
            i1 = sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(i1);
         } catch (Exception exception) {
            sprdsfa = this;
            break label33;
         }

         sprdsfa = this;
      } else {
         sprdsfa = this;
         abyte1 = this.spr_u2026_;
      }

      int j1 = sprdsfa.spr_u203C_ != null ? sprjsfa.spr_u215F__u2021__uFEFF__u2014_/* $VF was: spr⅟‡﻿— */(i1 + abyte1.length) : 0;
      int i2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, i1);
      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, this.spr_u2020_);
      int j2 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2018_);
      i = j2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, j1);
      System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
      i += abyte1.length;
      if (j1 > 0) {
         i = j1 - j + l;

         int k1;
         for (int k2 = k1 = 0; k2 < this.spr_u203C_.length; k2 = k1) {
            sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u203C_[k1++]);
            i += 4;
         }
      }

      return i;
   }
}
