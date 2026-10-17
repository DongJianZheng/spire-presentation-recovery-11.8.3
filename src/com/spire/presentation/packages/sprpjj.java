package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

/** @deprecated */
public class sprpjj extends sprolj {
   public sprpjj(OutputStream outputstream, ProtectionParameter protectionparameter) {
      super(outputstream, protectionparameter, false);
   }

   public sprpjj(OutputStream outputstream, ProtectionParameter protectionparameter, boolean i) {
      super(outputstream, protectionparameter, (boolean)i);
   }

   public sprpjj(OutputStream outputstream, char[] achar) {
      super(outputstream, achar, false);
   }

   public sprpjj(OutputStream outputstream, char[] achar, boolean i) {
      super(outputstream, new PasswordProtection(achar), (boolean)i);
   }
}
