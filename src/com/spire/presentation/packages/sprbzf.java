package com.spire.presentation.packages;

public class sprbzf extends sprlag {
   private final sprocl spr_u203C_;
   private final sprswk spr_u201D_;
   private final sprohl spr_u2031_ = new sprohl();

   @Override
   public void spr_u252C__u2328_/* $VF was: spr┬⌨ */(byte[] abyte, int i, int j) {
      this.spr_u2526__u2328_/* $VF was: spr┦⌨ */(abyte, i, j);
   }

   @Override
   public void spr_u2122__u2243_/* $VF was: spr™≃ */(byte[] abyte, byte[] abyte1, int i) {
      this.spr_u246B__u2328_/* $VF was: spr⑫⌨ */(this.spr_u2031_, abyte, abyte1, i);
   }

   @Override
   public void spr_u2476__u2243_/* $VF was: spr⑶≃ */(byte[] abyte, byte[] abyte1) {
      this.spr_u246B__u2328_/* $VF was: spr⑫⌨ */(this.spr_u203C_, abyte, abyte1, 0);
   }

   public sprbzf() {
      super(64);
      this.spr_u203C_ = new sprocl();
      this.spr_u201D_ = new sprswk(new sprael());
   }

   @Override
   public void spr_u2122__u2247_/* $VF was: spr™≇ */(byte[] abyte, byte[] abyte1, byte i) {
      byte[] abyte3 = new byte[12];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      abyte3[0] = (byte)i;
      sprkpk sprkpk = new sprkpk(new sprtpk(abyte1, 0, 32), abyte2);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
      this.spr_u2526__u2328_/* $VF was: spr┦⌨ */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u257F__u2328_/* $VF was: spr╿⌨ */(byte[] abyte, byte i, byte j) {
      byte[] abyte2 = new byte[12];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = (byte)i;
      abyte1[1] = (byte)j;
      sprkpk sprkpk = new sprkpk(new sprtpk(abyte, 0, 32), abyte1);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
   }

   @Override
   public void spr_u2523__u2328_/* $VF was: spr┣⌨ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[32];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u246B__u2328_/* $VF was: spr⑫⌨ */(this.spr_u2031_, abyte2, abyte1, 0);
      System.arraycopy(abyte3, 0, abyte, 0, abyte.length);
   }

   private void spr_u246B__u2328_(sprpl arg0, byte[] arg1, byte[] arg2, int arg3) {
      arg0.spr_u2449_(arg2, 0, arg2.length);
      arg0.spr_u257E_(arg1, arg3);
   }

   private void spr_u2526__u2328_(byte[] arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = new byte[arg2];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprswk recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprswk)(recoveredValue2)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue1), (int)(0), (int)(arg2), (byte[])(arg0), (int)(arg1));
      return;
   }
}
