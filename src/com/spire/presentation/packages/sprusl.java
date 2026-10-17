package com.spire.presentation.packages;

public class sprusl extends sprpnl {
   public long spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return (long)(this.spr_u203C_[0] & 0xFF) << 24 | (this.spr_u203C_[1] & 255) << 16 | (this.spr_u203C_[2] & 255) << 8 | this.spr_u203C_[3] & 0xFF;
   }

   public sprusl(boolean i, long j) {
      super(3, (boolean)i, false, spr_uFEFF__u2014__u2476_/* $VF was: spr﻿—⑶ */(j));
   }

   public sprusl(boolean i, boolean j, byte[] abyte) {
      super(3, (boolean)i, (boolean)j, abyte);
   }

   public static byte[] spr_uFEFF__u2014__u2476_/* $VF was: spr﻿—⑶ */(long i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 24);
      abyte[1] = (byte)(i >> 16);
      abyte[2] = (byte)(i >> 8);
      abyte[3] = (byte)i;
      return abyte;
   }
}
