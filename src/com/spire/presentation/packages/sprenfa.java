package com.spire.presentation.packages;

import java.io.IOException;

public final class sprenfa extends sprpofa {
   public sprqlfa spr_u2031_;

   public sprenfa() {
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u2031_.spr_u2542__u2021__uFEFF__u2014_/* $VF was: spr╂‡﻿— */();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2585__u2021__uFEFF__u2014_/* $VF was: spr▅‡﻿— */(this.spr_u2031_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      return this.spr_u2031_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1791;
   }

   public sprenfa(sprqlfa sprqlfa) {
      this.spr_u2031_ = sprqlfa;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u2031_ = new sprqlfa();
      i += this.spr_u2031_.spr_u2594__u2021__uFEFF__u2014_/* $VF was: spr▔‡﻿— */(abyte, i);
   }
}
