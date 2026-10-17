package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class sprvdea extends spramea {
   private boolean spr_u203C_;
   private int spr_u201D_ = 0;
   private boolean spr_u2031_;

   @Override
   public void spr_u203C__u00AC__uFEFF__u2014_/* $VF was: spr‼¬﻿— */(sprnkea sprnkea, int[] aint) {
      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         sprvdea sprvdea;
         if (this.spr_u203C_) {
            sprvdea = this;
            aint[i] = sprrmea.spr_u25A7__u00AC__uFEFF__u2014_/* $VF was: spr▧¬﻿— */(sprnkea, i);
         } else {
            aint[i] = sprrmea.spr_u2531__u00AC__uFEFF__u2014_/* $VF was: spr┱¬﻿— */(sprnkea, i);
            sprvdea = this;
         }

         if (!sprvdea.spr_u2031_ || aint[i] != this.spr_u201D_) {
            aint[i] |= -16777216;
         }
      }
   }

   public sprvdea(sprmmea sprmmea, BufferedImage bufferedimage) {
      super(sprmmea, bufferedimage);
      this.spr_u2031_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */() != null;
      if (this.spr_u2031_) {
         int[] aint = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */().spr_u00B6__u25A1_/* $VF was: spr¶□ */();
         this.spr_u201D_ = aint[0] << 16 | aint[1] << 8 | aint[2];
      }

      this.spr_u203C_ = sprmmea.spr_u2030_.spr_u00B6_ > 32;
   }
}
