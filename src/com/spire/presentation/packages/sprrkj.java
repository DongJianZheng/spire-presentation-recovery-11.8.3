package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;

public class sprrkj extends InvalidKeyException {
   public final javax.crypto.BadPaddingException spr_u201D_;
   public final sprcqj spr_u2031_;

   public sprrkj(sprcqj sprcqj, String s, BadPaddingException badpaddingexception) {
      super(s);
      this.spr_u2031_ = sprcqj;
      this.spr_u201D_ = badpaddingexception;
   }

   @Override
   public synchronized Throwable getCause() {
      return this.spr_u201D_;
   }
}
