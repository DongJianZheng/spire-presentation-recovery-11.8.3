package com.spire.presentation.packages;

public class sprkkd implements sprt {
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public int spr_u250E__uFE34_/* $VF was: spr┎︴ */() {
      return this.spr_u2031_;
   }

   public sprkkd(byte[] abyte, int i) {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = i;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u201D_;
   }

   public sprkkd(byte[] abyte) {
      this(abyte, abyte.length > 128 ? 1024 : abyte.length * 8);
   }
}
