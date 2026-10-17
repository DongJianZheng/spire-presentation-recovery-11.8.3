package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprteea extends spramea {
   private boolean spr_u201D_;
   private int[] spr_u2031_;

   public sprteea(sprmmea sprmmea, BufferedImage bufferedimage) {
      super(sprmmea, bufferedimage);
      this.spr_u201D_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */() != null;
      if (this.spr_u201D_) {
         this.spr_u2031_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */().spr_u2013__u2013__uFEFF__u2014_/* $VF was: spr––﻿— */();
      }
   }

   @Override
   public void spr_u203C__u00AC__uFEFF__u2014_/* $VF was: spr‼¬﻿— */(sprnkea sprnkea, int[] aint) {
      if (!sprnkea.spr_u201D_) {
         sprnkea = sprnkea.spr_u2328__u00A9__uFEFF__u2014_/* $VF was: spr⌨©﻿— */();
      }

      boolean flag = sprnkea.spr_u2020_ == sprddea.spr_u2031_;
      sprdfea sprdfea = ((spramea)this).spr_u201D_.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u250A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┊﻿—﻿— */();
      int[] aint2 = new int[3];
      boolean flag1 = true;
      int[] aint1 = aint2;

      int i;
      for (int l = i = 0; l < aint.length; l = ++i) {
         int j = flag ? sprnkea.spr_u00B6_[i] & 0xFF : sprnkea.spr_u2018_[i];
         if (j >= sprdfea.spr_u2582__u2013__uFEFF__u2014_/* $VF was: spr▂–﻿— */()) {
            aint1[0] = aint1[1] = aint1[2] = 0;
            aint2 = aint;
         } else {
            sprdfea.spr_u2589__u2013__uFEFF__u2014_/* $VF was: spr▉–﻿— */(j, aint1);
            aint2 = aint;
         }

         aint2[i] = aint1[0] << 16 | aint1[1] << 8 | aint1[2];
         if (this.spr_u201D_) {
            int k = j < this.spr_u2031_.length ? this.spr_u2031_[j] : 255;
            aint[i] |= k << 24;
         } else {
            aint[i] |= -16777216;
         }
      }
   }
}
