package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprmvf implements sprgm {
   private SecureRandom spr_u203C_;
   private sprxvf spr_u201D_;
   private sprsbg spr_u2031_;

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprrtf sprrtf = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */();
      int i = sprrtf.spr_u2449_ + (sprrtf.spr_u2511_ - 1) * (sprrtf.spr_u2449_ - sprrtf.spr_u2444_) + 7 >>> 3;
      byte[] abyte2 = new byte[abyte.length + i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, i, abyte.length);
      sprrtf.spr_u2584__u224C_/* $VF was: spr▄≌ */(this.spr_u203C_, abyte1, abyte, 0, abyte.length, this.spr_u2031_.spr_u2031_);
      return abyte1;
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2541__u201C_/* $VF was: spr╁“ */().spr_u25CF__u2243_/* $VF was: spr●≃ */(this.spr_u201D_.spr_u250D__u2247_/* $VF was: spr┍≇ */(), abyte, abyte1)
         != 0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            this.spr_u2031_ = (sprsbg)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u203C_ = ((sprbgk)sprbj).spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         } else {
            this.spr_u2031_ = (sprsbg)sprbj;
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }
      } else {
         this.spr_u201D_ = (sprxvf)sprbj;
      }
   }
}
