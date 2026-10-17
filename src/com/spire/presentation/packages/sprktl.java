package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprktl extends FilterInputStream {
   public sprktl(InputStream inputstream) {
      super(inputstream);
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (j == 0) {
         return 0;
      }

      int k;
      return (k = sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(super.in, abyte, i, j)) > 0 ? k : -1;
   }
}
