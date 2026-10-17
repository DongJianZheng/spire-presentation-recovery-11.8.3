package com.spire.presentation.packages;

import java.awt.image.BufferedImage;

public class spragea extends spramea {
   private int spr_u2026_;
   private boolean spr_u203C_ = false;
   private byte[] spr_u201D_;
   private boolean spr_u2031_;

   public spragea(sprmmea sprmmea, BufferedImage bufferedimage) {
      super(sprmmea, bufferedimage);
      this.spr_u2026_ = 0;
      this.spr_u2031_ = false;
      this.spr_u201D_ = sprhqfa.spr_u25A5__u201C__uFEFF__u2014_/* $VF was: spr▥“﻿— */(sprmmea.spr_u2030_.spr_u00B6_);
      this.spr_u203C_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */() != null;
      if (this.spr_u203C_) {
         this.spr_u2026_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */().spr_uFEFF__u2014__u2013__uFEFF__u2014_/* $VF was: spr﻿—–﻿— */();
      }

      this.spr_u2031_ = sprmmea.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */().spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u222F__u2013__uFEFF__u2014_/* $VF was: spr∯–﻿— */() == 16;
   }

   @Override
   public void spr_u203C__u00AC__uFEFF__u2014_/* $VF was: spr‼¬﻿— */(sprnkea sprnkea, int[] aint) {
      int i;
      for (int l = i = 0; l < aint.length; l = ++i) {
         int j = sprnkea.spr_u2018_[i];
         int k = this.spr_u201D_[j] & 255;
         if (!this.spr_u203C_ || j != this.spr_u2026_) {
            aint[i] = 0xFF000000 | k << 16 | k << 8 | k;
         } else if (this.spr_u2031_) {
            aint[i] = k << 16 | k << 8 | k;
         } else {
            aint[i] = 0;
         }
      }
   }
}
