package com.spire.presentation.packages;

public final class sprumq {
   private long spr_u2031_;

   public static long spr_u21A1__u252C_/* $VF was: spr↡┬ */(sprumq sprumq) {
      return sprumq.spr_u2031_ & 4294967295L;
   }

   public static byte[] spr_u215C__u252D_/* $VF was: spr⅜┭ */(sprumq sprumq) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      long a = sprumq.spr_u2031_ & 4294967295L;
      abyte[3] = (byte)(a & 255L);
      abyte[2] = (byte)(a >> 8 & 255L);
      abyte[1] = (byte)(a >> 16 & 255L);
      abyte[0] = (byte)(a >> 24 & 255L);
      return abyte;
   }

   public static sprumq spr_u2517__u252C_/* $VF was: spr┗┬ */(long i) {
      sprumq sprumq = new sprumq();
      sprumq.spr_u2031_ = ((i & 4294967295L & 255L) << 24 | (i & 4294967295L & 65280L) << 8 | (i & 4294967295L & 16711680L) >> 8 | (i & 4294967295L) >> 24)
         & 4294967295L;
      return sprumq;
   }
}
