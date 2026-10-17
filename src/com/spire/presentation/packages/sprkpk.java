package com.spire.presentation.packages;

public class sprkpk implements sprbj {
   private byte[] spr_u201D_;
   private sprbj spr_u2031_;

   public sprkpk(sprbj sprbj, byte[] abyte) {
      this(sprbj, abyte, 0, abyte.length);
   }

   public sprkpk(sprbj sprbj, byte[] abyte, int i, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      this.spr_u2031_ = sprbj;
      System.arraycopy(abyte, i, this.spr_u201D_, 0, j);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_;
   }

   public sprbj spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }
}
