package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;

/** @deprecated */
public class sprswh implements LoadStoreParameter {
   private OutputStream spr_u203C_;
   private ProtectionParameter spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u2503__u2030_/* $VF was: spr┃‰ */(char[] achar) {
      this.spr_u201D_ = new PasswordProtection(achar);
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   @Override
   public ProtectionParameter getProtectionParameter() {
      return this.spr_u201D_;
   }

   public void spr_u25CD__u2030_/* $VF was: spr◍‰ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2157__u2030_/* $VF was: spr⅗‰ */(OutputStream outputstream) {
      this.spr_u203C_ = outputstream;
   }

   public void spr_u2515__u2031_/* $VF was: spr┕‱ */(ProtectionParameter protectionparameter) {
      this.spr_u201D_ = protectionparameter;
   }

   public boolean spr_u2447__u2031_/* $VF was: spr⑇‱ */() {
      return this.spr_u2031_;
   }
}
