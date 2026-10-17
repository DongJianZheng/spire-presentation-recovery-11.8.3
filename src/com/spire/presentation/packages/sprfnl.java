package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprfnl extends sprjtl {
   private final Provider spr_u2031_;

   @Override
   public sprhk spr_u254B__u246B_/* $VF was: spr╋⑫ */(sprtpl sprtpl) throws sprhjg, CertificateException {
      return new sprhpg().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u322B__u20E1__uFEFF__u2014_/* $VF was: spr㈫⃡﻿— */(sprtpl);
   }

   @Override
   public sprhk spr_u2585__u21A0_/* $VF was: spr▅↠ */(X509Certificate x509certificate) throws sprhjg {
      return new sprhpg().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(x509certificate);
   }

   @Override
   public sprhk spr_u2247__u21A0_/* $VF was: spr≇↠ */(PublicKey publickey) throws sprhjg {
      return new sprhpg().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2525__u203B_/* $VF was: spr┥※ */(publickey);
   }

   @Override
   public sprlj spr_u2449__u21A0_/* $VF was: spr⑉↠ */() throws sprhjg {
      return new sprzlg().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public sprfnl(Provider provider) {
      super(null);
      this.spr_u2031_ = provider;
   }
}
