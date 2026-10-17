package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprmhm extends sprzcm {
   public byte[] spr_u2031_;

   public sprmhm(int i) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2031_[0] = (byte)i;
   }

   public byte[] spr_uFE3C__u2500_/* $VF was: spr︼─ */() {
      return this.spr_u2031_;
   }

   public sprmhm(sprmam sprmam) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprmam sprmamx = sprmam;

      int i;
      while ((i = sprmamx.read()) >= 0) {
         sprmamx = sprmam;
         bytearrayoutputstream.write(i);
      }

      this.spr_u2031_ = bytearrayoutputstream.toByteArray();
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(12, this.spr_u2031_);
   }
}
