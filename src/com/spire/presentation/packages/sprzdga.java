package com.spire.presentation.packages;

import java.io.IOException;

public final class sprzdga extends spridga {
   public int spr_u2544__uFEFF__u2014_;
   public int[] spr_u2506__uFEFF__u2014_;
   public int spr_u215F_;
   public sproxfa spr_u00B6__uFEFF__u2014_;
   public sprzwfa spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;

   public sprzdga(sprfnfa sprfnfa, int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
      this.spr_u2525__uFEFF__u2014_ = sprfnfa.spr_u2020_;
      this.spr_u00B6__uFEFF__u2014_ = null;
      this.spr_u2544__uFEFF__u2014_ = sprfnfa.spr_u2026_;
      this.spr_u215F_ = sprfnfa.spr_u2031_;
      this.spr_u2506__uFEFF__u2014_ = sprfnfa.spr_u203C_;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 95;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u252E__uFEFF__u2014_ = this.spr_u2524__u2021__uFEFF__u2014_/* $VF was: spr┤‡﻿— */(aint, this.spr_u252E__uFEFF__u2014_);
   }

   public sprzdga() {
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int l1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;
      if (this.spr_u00B6__uFEFF__u2014_ != null) {
         k = 32 + (this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */() : 0) + (this.spr_u2506__uFEFF__u2014_ != null ? this.spr_u2506__uFEFF__u2014_.length : 0) * 4 + 8;
         l = this.spr_u00B6__uFEFF__u2014_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         i1 = k + l;
         j1 = this.spr_u00B6__uFEFF__u2014_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      i = l1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l1, k);
      int i2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l);
      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, i1);
      int j2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, j1);
      i = j2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, this.spr_u2544__uFEFF__u2014_);
      int k2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u215F_);
      i = this.spr_u2525__uFEFF__u2014_.spr_u2526__u2021__uFEFF__u2014_/* $VF was: spr┦‡﻿— */(abyte, k2);
      if (this.spr_u2506__uFEFF__u2014_ != null) {
         i += 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2506__uFEFF__u2014_.length);

         int k1;
         for (int l2 = k1 = 0; l2 < this.spr_u2506__uFEFF__u2014_.length; l2 = k1) {
            sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2506__uFEFF__u2014_[k1++]);
            i += 4;
         }

         if (k > 0) {
            return this.spr_u00B6__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i1);
         }
      } else {
         i += 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, 0);
      }

      return i;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = this.spr_u2506__uFEFF__u2014_ != null ? this.spr_u2506__uFEFF__u2014_.length : 0;
      return 32
         + (this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */() : 0)
         + i * 4
         + (this.spr_u00B6__uFEFF__u2014_ != null ? this.spr_u00B6__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprxyfa sprxyfa = new sprxyfa(this.spr_u2544__uFEFF__u2014_, this.spr_u215F_, this.spr_u2525__uFEFF__u2014_, this.spr_u2506__uFEFF__u2014_, this.spr_u00B6__uFEFF__u2014_);
      sprocga.spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u252E__uFEFF__u2014_, sprxyfa);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int j2 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j2 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j2);
      int k2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k2 + 4;
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      int l2 = i + 4;
      this.spr_u2544__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u215F_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l2);
      i = l2 + 4;
      this.spr_u2525__uFEFF__u2014_ = new sprzwfa();
      int i3;
      int l1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i3 = i + this.spr_u2525__uFEFF__u2014_.spr_u2505__u2021__uFEFF__u2014_/* $VF was: spr┅‡﻿— */(abyte, i));
      int[] aint1 = new int[l1];
      i = i3 + 4;
      boolean flag = true;
      this.spr_u2506__uFEFF__u2014_ = aint1;

      int i2;
      for (int k3 = i2 = 0; k3 < l1; k3 = i2) {
         int[] aint = this.spr_u2506__uFEFF__u2014_;
         int j3 = i2;
         int l3 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         i2++;
         aint[j3] = l3;
         i += 4;
      }

      if (l > 0) {
         this.spr_u00B6__uFEFF__u2014_ = new sproxfa();
         i = k + l;
         this.spr_u00B6__uFEFF__u2014_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
      }
   }
}
