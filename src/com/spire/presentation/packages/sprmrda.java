package com.spire.presentation.packages;

public abstract class sprmrda extends sprgrda {
   public sprmrda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprefea(this);
   }

   public int spr_u2587__u2121_/* $VF was: spr▇℡ */(int i, int j) {
      int k;
      return (k = j * 255 + i) >> 5 > 255 ? sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(k) & 0xFF : k >> 5 & 0xFF;
   }
}
