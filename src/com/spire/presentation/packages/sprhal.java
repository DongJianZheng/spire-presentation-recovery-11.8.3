package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprhal extends FilterInputStream {
   public sprgf spr_u2031_;

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }

      return i;
   }

   public sprhal(InputStream inputstream, sprgf sprgf) {
      super(inputstream);
      this.spr_u2031_ = sprgf;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) > 0) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, k);
      }

      return k;
   }
}
