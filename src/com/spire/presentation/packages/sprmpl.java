package com.spire.presentation.packages;

import java.util.Date;

public class sprmpl extends sprpnl {
   public sprmpl(boolean i, Date date) {
      super(2, (boolean)i, false, spr_u2531__u2476_/* $VF was: spr┱⑶ */(date));
   }

   public static byte[] spr_u2531__u2476_/* $VF was: spr┱⑶ */(Date date) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      long i = date.getTime() / 1000L;
      abyte[0] = (byte)(i >> 24);
      abyte[1] = (byte)(i >> 16);
      abyte[2] = (byte)(i >> 8);
      abyte[3] = (byte)i;
      return abyte;
   }

   public Date spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      long i = (long)(this.spr_u203C_[0] & 0xFF) << 24 | (this.spr_u203C_[1] & 255) << 16 | (this.spr_u203C_[2] & 255) << 8 | this.spr_u203C_[3] & 0xFF;
      return new Date(i * 1000L);
   }

   public sprmpl(boolean i, boolean j, byte[] abyte) {
      super(2, (boolean)i, (boolean)j, abyte);
   }
}
