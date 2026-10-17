package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Reader;

public final class sprefq extends Reader {
   @Override
   public void close() throws IOException {
      throw new AssertionError();
   }

   @Override
   public int read(char[] achar, int i, int j) throws IOException {
      throw new AssertionError();
   }
}
