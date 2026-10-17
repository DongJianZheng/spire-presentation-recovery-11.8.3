package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprejh extends OutputStream {
   private final OutputStream spr_u201D_;
   private final OutputStream spr_u2031_;

   public sprejh(OutputStream outputstream, OutputStream outputstream1) {
      this.spr_u2031_ = outputstream;
      this.spr_u201D_ = outputstream1;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.write(abyte);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.close();
      }
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.write(i);
   }
}
