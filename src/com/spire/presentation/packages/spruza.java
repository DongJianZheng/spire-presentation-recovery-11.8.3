package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

public class spruza extends OutputStream {
   public final sprvhb spr_u201D_;

   private MessageDigest spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.update(abyte, i, j);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.update(abyte);
   }

   public spruza(sprvhb sprvhb, MessageDigest messagedigest) {
      this.spr_u201D_ = sprvhb;
      this.spr_u2031_ = messagedigest;
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_.digest();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.update((byte)i);
   }
}
