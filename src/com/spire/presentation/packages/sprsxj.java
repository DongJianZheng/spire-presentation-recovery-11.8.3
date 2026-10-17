package com.spire.presentation.packages;

import javax.crypto.interfaces.PBEKey;

public class sprsxj extends sproak implements PBEKey {
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public byte[] getSalt() {
      return this.spr_u2031_;
   }

   public sprsxj(char[] achar, sprgn sprgn, byte[] abyte, int i) {
      super(achar, sprgn);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = i;
   }

   @Override
   public int getIterationCount() {
      return this.spr_u201D_;
   }

   @Override
   public char[] getPassword() { return this.spr_u2522_(); }
}
