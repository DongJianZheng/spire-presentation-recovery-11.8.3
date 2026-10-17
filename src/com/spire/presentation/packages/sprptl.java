package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprptl {
   private sprjtl spr_u2031_ = new sprjtl(null);

   public sprptl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprfnl(provider);
      return this;
   }

   public sprptl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprvul(s);
      return this;
   }

   public sprsvl spr_u2525__u203B_/* $VF was: spr┥※ */(PublicKey publickey) throws sprhjg {
      return new sprsvl(new sprevl(), new sprhmg(), this.spr_u2031_.spr_u2247__u21A0_/* $VF was: spr≇↠ */(publickey), this.spr_u2031_.spr_u2449__u21A0_/* $VF was: spr⑉↠ */());
   }

   public sprsvl spr_u322B__u20E1__uFEFF__u2014_/* $VF was: spr㈫⃡﻿— */(sprtpl sprtpl) throws sprhjg, CertificateException {
      return new sprsvl(new sprevl(), new sprhmg(), this.spr_u2031_.spr_u254B__u246B_/* $VF was: spr╋⑫ */(sprtpl), this.spr_u2031_.spr_u2449__u21A0_/* $VF was: spr⑉↠ */());
   }

   public sprsvl spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(X509Certificate x509certificate) throws sprhjg {
      return new sprsvl(new sprevl(), new sprhmg(), this.spr_u2031_.spr_u2585__u21A0_/* $VF was: spr▅↠ */(x509certificate), this.spr_u2031_.spr_u2449__u21A0_/* $VF was: spr⑉↠ */());
   }
}
