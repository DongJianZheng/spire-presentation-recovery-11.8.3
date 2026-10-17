package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class sprdyfa extends spridga {
   public float spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public sprdsfa[] spr_u203C_;
   public float spr_u201D_;
   public Rectangle spr_u2031_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      int i = 0;
      int j;
      if (this.spr_u203C_ != null) {
         for (int k = j = 0; k < this.spr_u203C_.length; k = j) {
            sprdsfa sprdsfa = this.spr_u203C_[j];
            boolean flag = this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */();
            j++;
            i += sprdsfa.spr_u258A__u2021__uFEFF__u2014_/* $VF was: spr▊‡﻿— */(flag, i);
         }
      }

      return 32 + i;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2587__u2021__uFEFF__u2014_/* $VF was: spr▇‡﻿— */(sprgsfa, this.spr_u203C_, this.spr_u252E__uFEFF__u2014_, this.spr_u201D_, this.spr_u2525__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public abstract boolean spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */();

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int i1 = i + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = i1 + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      ByteBuffer bytebuffer;
      this.spr_u201D_ = (bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN)).getFloat();
      i += 8;
      this.spr_u2525__uFEFF__u2014_ = bytebuffer.getFloat();
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      sprdsfa[] asprdsfa = new sprdsfa[k];
      i += 4;
      boolean flag = true;
      this.spr_u203C_ = asprdsfa;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         this.spr_u203C_[l] = new sprdsfa();
         sprdsfa sprdsfa = this.spr_u203C_[l];
         boolean flag1 = this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */();
         l++;
         i += sprdsfa.spr_u252A__u2021__uFEFF__u2014_/* $VF was: spr┪‡﻿— */(abyte, i, -8, flag1);
      }
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int l = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2031_);
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u252E__uFEFF__u2014_);
      ByteBuffer bytebuffer;
      (bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN)).putFloat(this.spr_u201D_);
      i += 8;
      bytebuffer.putFloat(this.spr_u2525__uFEFF__u2014_);
      int i1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u203C_.length);

      int k;
      for (int k1 = k = 0; k1 < this.spr_u203C_.length; k1 = k) {
         sprdsfa sprdsfa = this.spr_u203C_[k];
         int j1 = i1 - j;
         k++;
         i1 = sprdsfa.spr_u251A__u2504_/* $VF was: spr┚┄ */(abyte, i1, j1, this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */());
      }

      return i1;
   }
}
