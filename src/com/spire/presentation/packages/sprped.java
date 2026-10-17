package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public class sprped implements PrivilegedAction {
   public final sprpmd spr_u2031_;

   public sprped(sprpmd sprpmd) {
      this.spr_u2031_ = sprpmd;
   }

   @Override
   public Object run() {
      return System.getProperty("org.bouncycastle.pkcs1.strict");
   }
}
