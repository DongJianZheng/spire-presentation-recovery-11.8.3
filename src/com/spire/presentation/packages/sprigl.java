package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;

public class sprigl extends OutputStream {
   private byte[] spr_u201D_;
   private Cipher spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.update(abyte, i, j);
   }

   public sprigl(Cipher cipher) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = cipher;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_[0] = (byte)i;
      this.spr_u2031_.update(this.spr_u201D_);
   }
}
