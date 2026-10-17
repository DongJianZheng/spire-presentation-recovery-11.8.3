package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprmug extends BufferedInputStream {
   @Override
   public synchronized int available() throws IOException {
      int i;
      if ((i = super.available()) < 0) {
         i = Integer.MAX_VALUE;
      }

      return i;
   }

   public sprmug(InputStream inputstream) {
      super(inputstream);
   }
}
