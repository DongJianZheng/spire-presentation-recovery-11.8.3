package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprgnea extends spramea {
   public sprgnea(sprmmea sprmmea, BufferedImage bufferedimage) {
      super(sprmmea, bufferedimage);
   }

   @Override
   public void spr_u203C__u00AC__uFEFF__u2014_/* $VF was: spr‼¬﻿— */(sprnkea sprnkea, int[] aint) {
      int i;
      for (int i1 = i = 0; i1 < aint.length; i1 = i) {
         int j = i * this.spr_u201D_.spr_u2030_.spr_u2019_;
         int k = sprnkea.spr_u2018_[j];
         int l = sprnkea.spr_u2018_[j + 1];
         int j1 = i;
         int k1 = l << 24 | k << 16 | k << 8 | k;
         i++;
         aint[j1] = k1;
      }
   }
}
