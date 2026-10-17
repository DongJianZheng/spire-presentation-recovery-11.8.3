package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprxbd extends InputStream {
   private sprkxc spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public int available() throws IOException {
      return this.spr_u201D_.spr_u222C__uFE34_/* $VF was: spr∬︴ */();
   }

   @Override
   public int read() throws IOException {
      return this.read(this.spr_u2031_) < 0 ? -1 : this.spr_u2031_[0] & 0xFF;
   }

   public sprxbd(sprkxc sprkxc) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = null;
      this.spr_u201D_ = sprkxc;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      return this.spr_u201D_.spr_u222C__u2023_/* $VF was: spr∬‣ */(abyte, i, j);
   }
}
