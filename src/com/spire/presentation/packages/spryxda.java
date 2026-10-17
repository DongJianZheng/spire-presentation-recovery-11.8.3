package com.spire.presentation.packages;

public class spryxda extends sprmrda {
   public spryxda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      int i = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int l = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int i1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int l1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int i2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j << 8 | i) & 255;
      int j2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(l << 8 | k) & 255;
      int k2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j1 << 8 | i1) & 255;
      return this.spr_u2587__u2121_/* $VF was: spr▇℡ */(k1, l1) << 24 | k2 << 16 | j2 << 8 | i2;
   }
}
