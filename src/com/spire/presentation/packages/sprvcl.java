package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprvcl extends FilterInputStream {
   private long spr_u2031_;

   public sprvcl(InputStream inputstream, long i) {
      super(inputstream);
      this.spr_u2031_ = i;
   }

   @Override
   public int read() throws IOException {
      int i;
      if (this.spr_u2031_ < 0L || (i = super.in.read()) >= 0 && --this.spr_u2031_ < 0L) {
         throw new sprlte(sprtada.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q8D!Z$Q$\u0014\"M4Q`X)Y)@`Q8W%Q$Q$"));
      } else {
         return i;
      }
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (j < 1) {
         return super.read(abyte, i, j);
      }

      if (this.spr_u2031_ < 1L) {
         this.read();
         return -1;
      }

      int k = this.spr_u2031_ > j ? j : (int)this.spr_u2031_;
      int l;
      if ((l = super.in.read(abyte, i, k)) > 0) {
         this.spr_u2031_ -= l;
      }

      return l;
   }
}
