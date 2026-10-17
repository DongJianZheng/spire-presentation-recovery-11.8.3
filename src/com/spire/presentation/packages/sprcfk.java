package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class sprcfk extends sprlik {
   public sprcfk(byte[] abyte, sprrk sprrk, sprux sprux) throws IOException, NoSuchProviderException, NoSuchAlgorithmException {
      super(abyte, sprrk, sprux);
   }

   public sprcfk(InputStream inputstream, sprrk sprrk, sprux sprux) throws IOException {
      super(inputstream, sprrk, sprux);
   }
}
