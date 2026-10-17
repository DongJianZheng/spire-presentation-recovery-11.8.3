package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprulfa extends sprpofa {
   public short spr_u246B_;
   public short spr_u232C_;
   public sproxfa spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      i = k + 2;
      this.spr_u2031_ = new sproxfa();
      this.spr_u2031_.spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(abyte, i, j - i, false);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 4 + this.spr_u2031_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u246B_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u232C_);
      return this.spr_u2031_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprndga sprndga = new sprndga(this.spr_u2031_.spr_u2021_);
      sprocga.spr_u2585__u2021__uFEFF__u2014_/* $VF was: spr▅‡﻿— */(sprndga);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprulfa(spreufa spreufa) {
      this.spr_u246B_ = spreufa.spr_u201D_;
      this.spr_u232C_ = spreufa.spr_u2031_;
      this.spr_u2031_ = spreufa.spr_u203C_;
   }

   public sprulfa() {
   }
}
