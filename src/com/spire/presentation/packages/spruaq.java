package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Writer;

public final class spruaq extends Writer {
   @Override
   public void flush() throws IOException {
      throw new AssertionError();
   }

   @Override
   public void close() throws IOException {
      throw new AssertionError();
   }

   @Override
   public void write(char[] achar, int i, int j) {
      throw new AssertionError();
   }
}
