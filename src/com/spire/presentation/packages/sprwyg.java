package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprwyg extends sprtbh {
   private static sprrk spr_u2031_ = new sprmwg();

   public sprwyg(InputStream inputstream) throws IOException {
      super(inputstream, spr_u2031_);
   }

   public sprwyg(byte[] abyte) throws IOException {
      super(abyte, spr_u2031_);
   }
}
