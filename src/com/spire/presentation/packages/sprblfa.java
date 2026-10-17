package com.spire.presentation.packages;

import java.io.IOException;

public final class sprblfa extends sprpofa {
   public sprzyfa spr_u201D_;
   public byte[] spr_u2031_;

   public sprblfa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.length : this.spr_u201D_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 763;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprtcga sprtcga = new sprtcga(sprocga, this.spr_u201D_);
      sprocga.spr_u2585__u2021__uFEFF__u2014_/* $VF was: spr▅‡﻿— */(sprtcga);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprblfa(sprzyfa sprzyfa) {
      this.spr_u201D_ = sprzyfa;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u201D_ = new sprzyfa();
      this.spr_u201D_.spr_u2509__u2020__uFEFF__u2014_/* $VF was: spr┉†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      if (this.spr_u2031_ != null) {
         System.arraycopy(this.spr_u2031_, 0, abyte, i, this.spr_u2031_.length);
         return i + this.spr_u2031_.length;
      } else {
         return this.spr_u201D_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
      }
   }
}
