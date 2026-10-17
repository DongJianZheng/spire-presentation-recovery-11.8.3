package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;

public class sprinl extends OutputStream {
   private static final byte[] spr_u201D_;
   private Cipher spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.update(abyte, i, j);
   }

   static {
      byte[] abyte = new byte[1];
      boolean flag = true;
      spr_u201D_ = abyte;
   }

   public sprinl(Cipher cipher) {
      this.spr_u2031_ = cipher;
   }

   @Override
   public void write(int i) throws IOException {
      spr_u201D_[0] = (byte)i;
      this.spr_u2031_.update(spr_u201D_, 0, 1);
   }
}
