package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Mac;

public class sprqxj extends OutputStream {
   private Mac spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.update(abyte);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.update(abyte, i, j);
   }

   public sprqxj(Mac mac) {
      this.spr_u2031_ = mac;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.update((byte)i);
   }
}
