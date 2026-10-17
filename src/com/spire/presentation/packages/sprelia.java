package com.spire.presentation.packages;

public class sprelia extends sprjdia {
   private String spr_u2031_;

   public sprelia(sprjdia sprjdia, String s) {
      super(sprjdia.spr_u252D__u222E__uFEFF__u2014_/* $VF was: spr┭∮﻿— */(), sprjdia.spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */());
      this.spr_u2031_ = s;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return new StringBuilder().insert(0, this.spr_u2031_).append(super.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).toString();
   }
}
