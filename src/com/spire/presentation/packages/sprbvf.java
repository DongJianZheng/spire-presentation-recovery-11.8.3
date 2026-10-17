package com.spire.presentation.packages;

public class sprbvf extends sprxzf {
   private final sprohl spr_u203C_ = new sprohl();
   private final sprocl spr_u201D_ = new sprocl();
   private final sprswk spr_u2031_ = new sprswk(new sprael());

   @Override
   public void spr_u2532__u2243_/* $VF was: spr┲≃ */(byte[] abyte, byte[] abyte1, int i, int j) {
      sprtpk sprtpk = new sprtpk(abyte1, 0, i);
      byte[] abyte4 = new byte[16];
      boolean flag1 = true;
      sprkpk sprkpk = new sprkpk(sprtpk, abyte4);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
      byte[] abyte3 = new byte[j];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte2, 0, j, abyte, 0);
   }

   @Override
   public void spr_u2122__u2243_/* $VF was: spr™≃ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   @Override
   public void spr_u2476__u2243_/* $VF was: spr⑶≃ */(byte[] abyte, byte[] abyte1) {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
   }
}
