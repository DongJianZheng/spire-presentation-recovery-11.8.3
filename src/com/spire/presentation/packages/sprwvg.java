package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class sprwvg extends sprqug {
   public sprwvg(InputStream inputstream) {
      super(inputstream, new sprmwg());
   }

   public sprwvg(byte[] abyte) {
      this(new ByteArrayInputStream(abyte));
   }
}
