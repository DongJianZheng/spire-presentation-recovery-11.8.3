package com.spire.presentation.packages;

import javax.crypto.interfaces.PBEKey;

public class sprrzj extends sprhtj implements PBEKey {
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   public sprrzj(char[] achar, sprgn sprgn, byte[] abyte, int i) {
      super(achar, sprgn);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2031_ = i;
   }

   @Override
   public byte[] getSalt() {
      return this.spr_u201D_;
   }

   @Override
   public int getIterationCount() {
      return this.spr_u2031_;
   }

   @Override
   public char[] getPassword() { return this.spr_u2522_(); }
}
