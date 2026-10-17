package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

public class sproyg extends OutputStream {
   private MessageDigest spr_u2031_;

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.update((byte)i);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.update(abyte);
   }

   public sproyg(MessageDigest messagedigest) {
      this.spr_u2031_ = messagedigest;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.update(abyte, i, j);
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_.digest();
   }
}
