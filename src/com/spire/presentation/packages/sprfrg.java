package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

public class sprfrg extends DeflaterOutputStream {
   public sprfrg(OutputStream outputstream, int i, boolean j) {
      super(outputstream, new Deflater(i, (boolean)j));
   }

   @Override
   public void close() throws IOException {
      this.finish();
      this.def.end();
   }
}
