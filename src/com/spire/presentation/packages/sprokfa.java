package com.spire.presentation.packages;

import javax.imageio.ImageReader;
import javax.imageio.event.IIOReadWarningListener;

public class sprokfa implements IIOReadWarningListener {
   public final sprjlfa spr_u2031_;

   public sprokfa(sprjlfa sprjlfa) {
      this.spr_u2031_ = sprjlfa;
   }

   @Override
   public void warningOccurred(ImageReader imagereader, String s) {
      sprjlfa.spr_u252C__u201D__uFEFF__u2014_/* $VF was: spr┬”﻿— */(this.spr_u2031_, s);
   }
}
