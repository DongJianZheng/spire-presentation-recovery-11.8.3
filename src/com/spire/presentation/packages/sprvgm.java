package com.spire.presentation.packages;

import java.io.IOException;

public class sprvgm extends sprzcm implements sprtg {
   private byte[] spr_u244A_;
   private int spr_u222F_;

   public sprvgm(int i, sprmam sprmam) throws IOException {
      this.spr_u222F_ = i;
      this.spr_u244A_ = sprmam.spr_uFEFF__u2014_/* $VF was: spr﻿— */();
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(this.spr_u222F_, this.spr_u244A_);
   }

   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u222F_;
   }

   public byte[] spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u244A_);
   }
}
