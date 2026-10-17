package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprdok extends InputStream {
   private final InputStream spr_u2031_;

   @Override
   public int available() throws IOException {
      return this.spr_u2031_.available();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public int read() throws IOException {
      return this.spr_u2031_.read();
   }

   public sprdok(java.io.InputStream arg0, com.spire.presentation.packages.sprcnk arg1) {
      this((java.io.InputStream)(arg0));
   }

   private sprdok(java.io.InputStream arg0) {
      super();
      this.spr_u2031_ = arg0;
   }
}
