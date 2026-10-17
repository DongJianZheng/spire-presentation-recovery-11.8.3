package com.spire.presentation.packages;

public class sprhok extends sprtpk {
   private int spr_u2031_;

   public sprhok(byte[] abyte) {
      this(abyte, abyte.length > 128 ? 1024 : abyte.length * 8);
   }

   public int spr_u250E__uFE34_/* $VF was: spr┎︴ */() {
      return this.spr_u2031_;
   }

   public sprhok(byte[] abyte, int i) {
      super(abyte);
      this.spr_u2031_ = i;
   }
}
