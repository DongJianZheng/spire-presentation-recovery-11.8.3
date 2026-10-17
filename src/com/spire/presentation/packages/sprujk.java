package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprujk extends OutputStream {
   private final OutputStream spr_u2031_;

   public sprujk(OutputStream outputstream) {
      this.spr_u2031_ = outputstream;
   }

   @Override
   public void write(int i) throws IOException {
      System.out.print(String.valueOf((char)i));
      this.spr_u2031_.write(i);
   }
}
