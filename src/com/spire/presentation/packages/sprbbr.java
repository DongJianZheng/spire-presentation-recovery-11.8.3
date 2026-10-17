package com.spire.presentation.packages;

public class sprbbr extends sprjfr {
   public final sprqbr spr_u2122_;

   public byte[] spr_uFE3B_;
   public final int spr_u203B_;
   public int spr_u00A7_;
   public final int spr_u2046_;
   public int spr_u2021_;

   @Override
   public void spr_u322B__u20E1__u2538_/* $VF was: spr㈫⃡┸ */(byte[] abyte, int[] aint) {
      this.spr_u2021_ = spr_u253B__u2538_/* $VF was: spr┻┸ */(abyte, aint);
      this.spr_u00A7_ = spr_u253B__u2538_/* $VF was: spr┻┸ */(abyte, aint);
      this.spr_uFE3B_ = spr_u00AC__u2538_/* $VF was: spr¬┸ */(abyte, 20, aint);
   }

   public sprbbr(sprqbr sprqbr) {
      this.spr_u2122_ = sprqbr;
      this.spr_u203B_ = 28;
      this.spr_u2046_ = 20;
      this.spr_u2021_ = -131071;
      this.spr_u00A7_ = 2563;
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_uFE3B_ = abyte;
   }

   public void spr_u215F__u2538_/* $VF was: spr⅟┸ */(sprpdja sprpdja) {
      byte[] abyte = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(this.spr_u2021_);
      sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, 4);
      abyte = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(this.spr_u00A7_);
      sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, 4);
      if (this.spr_uFE3B_ == null) {
         byte[] abyte1 = new byte[20];
         boolean flag = true;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, 20);
      } else {
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_uFE3B_, 0, 20);
      }
   }

   @Override
   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return 28;
   }

   @Override
   public int spr_u06E9__u2538_/* $VF was: spr۩┸ */(byte[] abyte, int[] aint) {
      spr_u3027__u2538_/* $VF was: spr〧┸ */(abyte, aint, -131071);
      spr_u3027__u2538_/* $VF was: spr〧┸ */(abyte, aint, 2563);
      byte[] abyte1 = new byte[20];
      boolean flag = true;
      abyte1[0] = -1;
      abyte1[1] = -1;
      abyte1[2] = -1;
      abyte1[3] = -1;
      abyte1[4] = 101;
      abyte1[5] = -54;
      abyte1[6] = 1;
      abyte1[7] = -72;
      abyte1[8] = -4;
      abyte1[9] = -95;
      abyte1[10] = -48;
      abyte1[11] = 17;
      abyte1[12] = -123;
      abyte1[13] = -83;
      abyte1[14] = 68;
      abyte1[15] = 69;
      abyte1[16] = 83;
      abyte1[17] = 84;
      abyte1[18] = 0;
      abyte1[19] = 0;
      this.spr_uFE3B_ = abyte1;
      spr_u2543__u2538_/* $VF was: spr╃┸ */(abyte, aint, this.spr_uFE3B_);
      return aint[0];
   }
}
