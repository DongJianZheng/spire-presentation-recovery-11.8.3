package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

public class sprrhc implements LoadStoreParameter {
   private final OutputStream spr_u203C_;
   private final ProtectionParameter spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public ProtectionParameter getProtectionParameter() {
      return this.spr_u201D_;
   }

   public sprrhc(OutputStream outputstream, char[] achar, boolean i) {
      this(outputstream, new PasswordProtection(achar), (boolean)i);
   }

   public boolean spr_u2534__u2031_/* $VF was: spr┴‱ */() {
      return this.spr_u2031_;
   }

   public sprrhc(OutputStream outputstream, ProtectionParameter protectionparameter) {
      this(outputstream, protectionparameter, false);
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   public sprrhc(OutputStream outputstream, ProtectionParameter protectionparameter, boolean i) {
      this.spr_u203C_ = outputstream;
      this.spr_u201D_ = protectionparameter;
      this.spr_u2031_ = (boolean)i;
   }

   public sprrhc(OutputStream outputstream, char[] achar) {
      this(outputstream, achar, false);
   }
}
