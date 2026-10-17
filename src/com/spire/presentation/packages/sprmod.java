package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprmod extends FilterInputStream {
   public sprmod(InputStream inputstream) {
      super(inputstream);
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      return (k = sprbsa.spr_u2542__u201D_/* $VF was: spr╂” */(super.in, abyte, i, j)) > 0 ? k : -1;
   }
}
