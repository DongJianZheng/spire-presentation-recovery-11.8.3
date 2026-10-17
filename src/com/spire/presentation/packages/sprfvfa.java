package com.spire.presentation.packages;

import javax.imageio.ImageWriter;

public class sprfvfa extends sprimfa {
   public final spronfa spr_u2031_;

   public sprfvfa(spronfa spronfa) {
      super(spronfa, null);
      this.spr_u2031_ = spronfa;
   }

   @Override
   public void imageProgress(ImageWriter imagewriter, float f) {
      spronfa.spr_u203B__u2021__uFEFF__u2014_/* $VF was: spr※‡﻿— */(this.spr_u2031_, f);
   }
}
