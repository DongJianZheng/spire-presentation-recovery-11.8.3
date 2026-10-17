package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class sprbzfa extends spridga {
   public float spr_u215F_;
   public Rectangle spr_u00B6__uFEFF__u2014_;
   public float spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public sprdsfa spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u00B6__uFEFF__u2014_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u252E__uFEFF__u2014_);
      ByteBuffer bytebuffer;
      (bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN)).putFloat(this.spr_u2525__uFEFF__u2014_);
      i += 8;
      bytebuffer.putFloat(this.spr_u215F_);
      return this.spr_u2031_.spr_u251A__u2504_/* $VF was: spr┚┄ */(abyte, i, 36, this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */());
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 28 + this.spr_u2031_.spr_u258A__u2021__uFEFF__u2014_/* $VF was: spr▊‡﻿— */(this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */(), 28);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2159__u2021__uFEFF__u2014_/* $VF was: spr⅙‡﻿— */(sprgsfa, this.spr_u2031_, this.spr_u252E__uFEFF__u2014_, this.spr_u2525__uFEFF__u2014_, this.spr_u215F_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public abstract boolean spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */();

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 16;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
      ByteBuffer bytebuffer;
      this.spr_u2525__uFEFF__u2014_ = (bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN)).getFloat();
      i += 8;
      this.spr_u215F_ = bytebuffer.getFloat();
      this.spr_u2031_ = new sprdsfa();
      i += this.spr_u2031_.spr_u252A__u2021__uFEFF__u2014_/* $VF was: spr┪‡﻿— */(abyte, i, -8, this.spr_u2154__u2021__uFEFF__u2014_/* $VF was: spr⅔‡﻿— */());
   }
}
