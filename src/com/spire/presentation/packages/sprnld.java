package com.spire.presentation.packages;

public class sprnld implements sprt {
   private byte[] spr_u2031_;

   public sprnld(byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, j);
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2031_;
   }

   public sprnld(byte[] abyte) {
      this(abyte, 0, abyte.length);
   }
}
