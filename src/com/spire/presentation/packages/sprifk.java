package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprifk extends sprlik {
   public sprifk(byte[] abyte) throws IOException {
      super(abyte, new sprlzg(), new sprbnk());
   }

   public sprifk(InputStream inputstream) throws IOException {
      super(inputstream, new sprlzg(), new sprbnk());
   }
}
