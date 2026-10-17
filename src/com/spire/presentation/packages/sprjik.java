package com.spire.presentation.packages;

public class sprjik implements sprbj {
   private byte[] spr_u201D_;
   private sprbj spr_u2031_;

   public sprjik(sprbj sprbj, byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = sprbj;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, j);
   }

   public sprbj spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public sprjik(sprbj sprbj, byte[] abyte) {
      this(sprbj, abyte, 0, abyte.length);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return this.spr_u201D_;
   }
}
