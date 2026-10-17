package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprtdea extends spramea {
   private boolean spr_u2031_;

   @Override
   public void spr_u203C__u00AC__uFEFF__u2014_/* $VF was: spr‼¬﻿— */(sprnkea sprnkea, int[] aint) {
      int i;
      if (this.spr_u2031_) {
         for (int i1 = i = 0; i1 < aint.length; i1 = i) {
            int j1 = i;
            int k1 = sprrmea.spr_u2521__u00AC__uFEFF__u2014_/* $VF was: spr┡¬﻿— */(sprnkea, i);
            i++;
            aint[j1] = k1;
         }
      } else {
         for (int j = i = 0; j < aint.length; j = i) {
            int k = i;
            int l = sprrmea.spr_u2326__u00AC__uFEFF__u2014_/* $VF was: spr⌦¬﻿— */(sprnkea, i);
            i++;
            aint[k] = l;
         }
      }
   }

   public sprtdea(sprmmea sprmmea, BufferedImage bufferedimage) {
      super(sprmmea, bufferedimage);
      this.spr_u2031_ = sprmmea.spr_u2030_.spr_u00B6_ > 32;
   }
}
