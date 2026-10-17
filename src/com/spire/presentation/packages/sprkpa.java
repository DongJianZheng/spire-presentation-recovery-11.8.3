package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprkpa extends InputStream {
   private final OutputStream spr_u201D_;
   private final InputStream spr_u2031_;

   public sprkpa(InputStream inputstream, OutputStream outputstream) {
      this.spr_u2031_ = inputstream;
      this.spr_u201D_ = outputstream;
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u201D_;
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
      this.spr_u201D_.close();
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.spr_u2031_.read()) >= 0) {
         this.spr_u201D_.write(i);
      }

      return i;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.spr_u2031_.read(abyte, i, j)) > 0) {
         this.spr_u201D_.write(abyte, i, k);
      }

      return k;
   }

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }
}
