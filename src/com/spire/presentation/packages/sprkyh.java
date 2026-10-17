package com.spire.presentation.packages;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;

public class sprkyh implements sprke {
   private final sprrr spr_u203C_;
   private Date spr_u201D_ = null;
   private sprwzj spr_u2031_;

   public void spr_u2504__u233E_/* $VF was: spr┄⌾ */(boolean i) throws CertPathValidatorException {
      if (i) {
         throw new CertPathValidatorException(sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("|2h*{/~}y5\u007f>q4t::3u):.o-j2h)\u007f9"));
      }

      this.spr_u2031_ = null;
      this.spr_u201D_ = new Date();
   }

   public sprkyh(sprrr sprrr) {
      this.spr_u203C_ = sprrr;
   }

   @Override
   public void spr_u2522__u2013_/* $VF was: spr┢– */(sprwzj sprwzj) {
      this.spr_u2031_ = sprwzj;
      this.spr_u201D_ = new Date();
   }

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
   }

   @Override
   public void check(Certificate certificate) throws CertPathValidatorException {
      try {
         sprmuh.spr_u2046__u233C_/* $VF was: spr⁆⌼ */(
            this.spr_u2031_,
            this.spr_u2031_.spr_u2019__u2444_/* $VF was: spr’⑄ */(),
            this.spr_u201D_,
            this.spr_u2031_.spr_u232D__u2444_/* $VF was: spr⌭⑄ */(),
            (X509Certificate)certificate,
            this.spr_u2031_.spr_u2120__u2440_/* $VF was: spr℠⑀ */(),
            this.spr_u2031_.spr_u2013__u2444_/* $VF was: spr–⑄ */(),
            this.spr_u2031_.spr_u3027__u2019_/* $VF was: spr〧’ */().getCertificates(),
            this.spr_u203C_
         );
      } catch (sprlhi sprlhi) {
         Throwable throwable = sprlhi;
         if (null != sprlhi.getCause()) {
            throwable = sprlhi.getCause();
         }

         throw new CertPathValidatorException(sprlhi.getMessage(), throwable, this.spr_u2031_.spr_u3027__u2019_/* $VF was: spr〧’ */(), this.spr_u2031_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */());
      }
   }
}
