package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

public class sprsyg extends sprlsg {
   public sprsyg(InputStream inputstream) throws IOException, sprtqg {
      super(inputstream, new sprmwg());
   }

   public sprsyg(Collection<sprbrg> collection) {
      super(collection);
   }

   public sprsyg(byte[] abyte) throws IOException, sprtqg {
      this(new ByteArrayInputStream(abyte));
   }
}
