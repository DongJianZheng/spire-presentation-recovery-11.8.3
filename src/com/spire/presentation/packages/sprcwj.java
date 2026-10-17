package com.spire.presentation.packages;

import javax.crypto.interfaces.PBEKey;

public class sprcwj extends spruck implements PBEKey {
   private final byte[] spr_u201D_;
   private final int spr_u2031_;

   public sprcwj(char[] achar, boolean i, byte[] abyte, int j) {
      super(achar, (boolean)i);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2031_ = j;
   }

   @Override
   public int getIterationCount() {
      return this.spr_u2031_;
   }

   public sprcwj(char[] achar, byte[] abyte, int i) {
      super(achar);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2031_ = i;
   }

   @Override
   public byte[] getSalt() {
      return this.spr_u201D_;
   }

   @Override
   public char[] getPassword() { return this.spr_u2522_(); }
}
