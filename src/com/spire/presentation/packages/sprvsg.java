package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

public class sprvsg extends sprlsg {
   public sprvsg(Collection<sprbrg> collection) {
      super(collection);
   }

   public sprvsg(byte[] abyte) throws IOException, sprtqg {
      this(new ByteArrayInputStream(abyte));
   }

   public sprvsg(InputStream inputstream) throws IOException, sprtqg {
      super(inputstream, new sprlzg());
   }
}
