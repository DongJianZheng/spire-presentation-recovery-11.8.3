package com.spire.presentation.packages;

public class sprsbg extends sproeg {
   public final byte[] spr_u2031_;

   public sprsbg(sprlbg sprlbg, byte[] abyte) {
      super(false, sprlbg);
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
