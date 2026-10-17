package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprdoe extends InputStream {
   private final InputStream spr_u201D_;
   private final OutputStream spr_u2031_;

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   @Override
   public void close() throws IOException {
      this.spr_u201D_.close();
      this.spr_u2031_.close();
   }

   @Override
   public int available() throws IOException {
      return this.spr_u201D_.available();
   }

   public sprdoe(InputStream inputstream, OutputStream outputstream) {
      this.spr_u201D_ = inputstream;
      this.spr_u2031_ = outputstream;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.spr_u201D_.read()) >= 0) {
         this.spr_u2031_.write(i);
      }

      return i;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.spr_u201D_.read(abyte, i, j)) > 0) {
         this.spr_u2031_.write(abyte, i, k);
      }

      return k;
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }
}
