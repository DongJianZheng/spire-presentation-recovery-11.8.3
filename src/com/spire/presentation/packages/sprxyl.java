package com.spire.presentation.packages;

public class sprxyl extends sprpnl {
   public sprxyl(boolean i, boolean j, byte[] abyte) {
      super(16, (boolean)i, (boolean)j, abyte);
   }

   public sprxyl(boolean i, long j) {
      super(16, (boolean)i, false, spr_u257D__u2476_/* $VF was: spr╽⑶ */(j));
   }

   public static byte[] spr_u257D__u2476_/* $VF was: spr╽⑶ */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >> 56);
      abyte[1] = (byte)(i >> 48);
      abyte[2] = (byte)(i >> 40);
      abyte[3] = (byte)(i >> 32);
      abyte[4] = (byte)(i >> 24);
      abyte[5] = (byte)(i >> 16);
      abyte[6] = (byte)(i >> 8);
      abyte[7] = (byte)i;
      return abyte;
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return (long)(this.spr_u203C_[0] & 0xFF) << 56
         | (long)(this.spr_u203C_[1] & 0xFF) << 48
         | (long)(this.spr_u203C_[2] & 0xFF) << 40
         | (long)(this.spr_u203C_[3] & 0xFF) << 32
         | (long)(this.spr_u203C_[4] & 0xFF) << 24
         | (this.spr_u203C_[5] & 255) << 16
         | (this.spr_u203C_[6] & 255) << 8
         | this.spr_u203C_[7] & 0xFF;
   }
}
