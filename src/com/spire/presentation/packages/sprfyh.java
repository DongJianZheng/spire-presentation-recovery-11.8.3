package com.spire.presentation.packages;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;

public class sprfyh implements sprke {
   private final PKIXCertPathChecker spr_u2031_;

   public sprfyh(PKIXCertPathChecker pkixcertpathchecker) {
      this.spr_u2031_ = pkixcertpathchecker;
   }

   @Override
   public void spr_u2522__u2013_/* $VF was: spr┢– */(sprwzj sprwzj) throws CertPathValidatorException {
      this.spr_u2031_.init(false);
   }

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
   }

   @Override
   public void check(Certificate certificate) throws CertPathValidatorException {
      this.spr_u2031_.check(certificate, null);
   }
}
