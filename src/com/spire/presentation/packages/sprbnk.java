package com.spire.presentation.packages;

public class sprbnk implements sprux {
   private final sprudl spr_u201D_;
   private final sprwil spr_u2031_ = new sprwil();

   public sprbnk() {
      this.spr_u201D_ = new sprudl();
   }

   @Override
   public boolean spr_u3004__uFEFF__u2014_/* $VF was: spr〄﻿— */(byte[] abyte, byte[] abyte1) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte3 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte1)) {
         if (abyte1[0] == 0 && abyte1[1] == 0 && abyte1[2] == 0 && abyte1[3] == 0) {
            this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
            this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte2, 4);
            return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte1);
         } else {
            return false;
         }
      } else {
         return true;
      }
   }
}
