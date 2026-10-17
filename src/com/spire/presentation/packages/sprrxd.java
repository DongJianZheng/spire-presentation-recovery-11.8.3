package com.spire.presentation.packages;

import java.security.cert.CertificateParsingException;

public class sprrxd extends CertificateParsingException {
   public final sprwqd spr_u2031_;

   private Throwable spr_u201D_;

   public sprrxd(sprwqd sprwqd, String s, Throwable throwable) {
      super(s);
      this.spr_u2031_ = sprwqd;
      this.spr_u201D_ = throwable;
   }

   @Override
   public Throwable getCause() {
      return this.spr_u201D_;
   }
}
