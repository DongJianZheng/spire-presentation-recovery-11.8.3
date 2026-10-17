package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprkhd extends FilterInputStream {
   public sprta spr_u2031_;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) > 0) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, k);
      }

      return k;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }

      return i;
   }

   public sprkhd(InputStream inputstream, sprta sprta) {
      super(inputstream);
      this.spr_u2031_ = sprta;
   }

   public sprta spr_u203B__uFE3C_/* $VF was: spr※︼ */() {
      return this.spr_u2031_;
   }
}
