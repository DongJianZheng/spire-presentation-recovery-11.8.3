package com.spire.presentation.packages;

public class sprufd implements sprt {
   private byte[] spr_u201D_;
   private sprt spr_u2031_;

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u201D_;
   }

   public sprufd(sprt sprt, byte[] abyte) {
      this(sprt, abyte, 0, abyte.length);
   }

   public sprufd(sprt sprt, byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = sprt;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, j);
   }

   public sprt spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }
}
