package com.spire.presentation.packages;

public abstract class sprztea {
   public int spr_u203C_;
   public int spr_u201D_;
   public long spr_u2031_;

   public void spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(int i) {
      this.spr_u2031_ = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) >> i, 10);
      this.spr_u203C_ -= i;
   }

   public int spr_u232C__u00A7__uFEFF__u2014_/* $VF was: spr⌬§﻿— */(int i) {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(this.spr_u2031_, 10) & (1 << i) - 1, 11), 11);
   }

   public void spr_u250F__u2541_/* $VF was: spr┏╁ */() {
      this.spr_u201D_ = this.spr_u203C_ = 0;
      this.spr_u2031_ = 0L;
   }

   public void spr_u251F__u2122__uFEFF__u2014_/* $VF was: spr┟™﻿— */() {
      this.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(this.spr_u203C_ - (this.spr_u203C_ & -8));
   }
}
