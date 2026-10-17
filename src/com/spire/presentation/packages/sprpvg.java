package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

public class sprpvg extends sprryg {
   public sprpvg(InputStream inputstream) throws IOException, sprtqg {
      super(inputstream, new sprmwg());
   }

   public sprpvg(Collection<sprtbh> collection) {
      super(collection);
   }

   public sprpvg(byte[] abyte) throws IOException, sprtqg {
      this(new ByteArrayInputStream(abyte));
   }
}
