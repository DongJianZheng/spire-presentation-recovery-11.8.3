package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spruva extends OutputStream {
   private OutputStream spr_u201D_;
   private OutputStream spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u201D_.close();
      this.spr_u2031_.close();
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.flush();
      this.spr_u2031_.flush();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.write(i);
      this.spr_u2031_.write(i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u201D_.write(abyte, i, j);
      this.spr_u2031_.write(abyte, i, j);
   }

   

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u201D_.write(abyte);
      this.spr_u2031_.write(abyte);
   }


   public spruva(java.io.OutputStream arg0, java.io.OutputStream arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
