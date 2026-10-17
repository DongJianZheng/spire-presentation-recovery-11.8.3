package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;

/** @deprecated */
public class sprasc extends sprybd {
   public sprasc(InputStream inputstream, OutputStream outputstream, SecureRandom securerandom) {
      super(inputstream, outputstream, securerandom);
   }

   public sprasc(InputStream inputstream, OutputStream outputstream) {
      super(inputstream, outputstream);
   }
}
