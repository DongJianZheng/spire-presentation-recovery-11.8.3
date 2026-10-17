package com.spire.presentation.packages;

public class sprvffa extends sprvsea {
   public sprvffa(spreen spreen) {
      super(spreen);
   }

   public void spr_u2022__u00AE_/* $VF was: spr•® */(int i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)((i & 65535) >> 8));
      this.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(0xFF & i & 65535));
   }

   public sprvffa(spreen spreen, boolean i) {
      super(spreen, (boolean)i);
   }
}
