package com.spire.presentation.packages;

public class sprlyda extends sprgrda {
   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new spryzda(this);
   }

   public sprlyda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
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
      int k1 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j << 8 | i) & 255;
      int l1 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(l << 8 | k) & 255;
      int i2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j1 << 8 | i1) & 255;
      return 0xFF000000 | i2 << 16 | l1 << 8 | k1;
   }
}
