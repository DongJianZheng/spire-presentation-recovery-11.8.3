package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.geom.Arc2D.Float;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class sprjaga extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public float spr_u203C_;
   public float spr_u201D_;
   public Point spr_u2031_;

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 20;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 41;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2031_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u252E__uFEFF__u2014_);
      ByteBuffer bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN);
      bytebuffer.putFloat(this.spr_u203C_);
      bytebuffer.putFloat(this.spr_u201D_);
      return i + 8;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 8;
      this.spr_u2031_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      i = k + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k);
      ByteBuffer bytebuffer;
      this.spr_u203C_ = (bytebuffer = ByteBuffer.wrap(abyte, i, 8).order(ByteOrder.LITTLE_ENDIAN)).getFloat();
      this.spr_u201D_ = bytebuffer.getFloat();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Float f = new Float(this.spr_u2031_.x - this.spr_u252E__uFEFF__u2014_, this.spr_u2031_.y - this.spr_u252E__uFEFF__u2014_, this.spr_u252E__uFEFF__u2014_ * 2, this.spr_u252E__uFEFF__u2014_ * 2, this.spr_u203C_, this.spr_u201D_, 0);
      sprocga.spr_u251E__u2021__uFEFF__u2014_/* $VF was: spr┞‡﻿— */(f);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }
}
