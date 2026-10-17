package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprwjd extends FilterInputStream {
   public sprlc spr_u2031_;

   public sprwjd(InputStream inputstream, sprlc sprlc) {
      super(inputstream);
      this.spr_u2031_ = sprlc;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }

      return i;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) > 0) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, k);
      }

      return k;
   }

   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }
}
