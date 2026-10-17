package com.spire.presentation.packages;

public class sprjhk implements sprut {
   public byte[] spr_u2031_;

   public sprjhk(byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, i, this.spr_u2031_, 0, j);
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u2031_;
   }

   public sprjhk(byte[] abyte) {
      this(abyte, 0, abyte.length);
   }
}
