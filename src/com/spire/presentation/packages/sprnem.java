package com.spire.presentation.packages;

import java.io.IOException;

public class sprnem extends sprzcm {
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u253B__u232C_/* $VF was: spr┻⌬ */(19, this.spr_u2031_, false);
   }

   public sprnem(sprmam sprmam) throws IOException {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(this.spr_u2031_);
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2031_, 0, abyte, 0, abyte.length);
      return abyte;
   }

   public sprnem(byte[] abyte) throws IOException {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
   }
}
