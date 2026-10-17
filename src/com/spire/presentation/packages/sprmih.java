package com.spire.presentation.packages;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class sprmih extends FilterOutputStream {
   public sprmih(OutputStream outputstream) {
      super(outputstream);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (abyte == null) {
         throw new NullPointerException();
      }

      if ((i | j | abyte.length - (j + i) | i + j) < 0) {
         throw new IndexOutOfBoundsException();
      }

      this.out.write(abyte, i, j);
   }

   @Override
   public void close() throws IOException {
   }
}
