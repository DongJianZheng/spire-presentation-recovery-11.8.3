package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprfwc extends OutputStream {
   private sprkxc spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u201D_.spr_u2031__u2023_/* $VF was: spr‱‣ */(abyte, i, j);
   }

   public sprfwc(sprkxc sprkxc) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = sprkxc;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_[0] = (byte)i;
      this.write(this.spr_u2031_, 0, 1);
   }
}
