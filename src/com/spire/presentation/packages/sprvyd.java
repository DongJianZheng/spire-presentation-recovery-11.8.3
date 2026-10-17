package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprvyd extends spryod {
   private final Provider spr_u2031_;

   public sprvyd(sprttd sprttd, Provider provider) {
      super(sprttd, null);
      this.spr_u2031_ = provider;
   }

   @Override
   public spraa spr_u2449__u21A0_/* $VF was: spr⑉↠ */() throws sprfya {
      return new sprvhb().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public sprja spr_u2247__u21A0_/* $VF was: spr≇↠ */(PublicKey publickey) throws sprfya {
      return new sprncb().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2525__u203B_/* $VF was: spr┥※ */(publickey);
   }

   @Override
   public sprja spr_u2585__u21A0_/* $VF was: spr▅↠ */(X509Certificate x509certificate) throws sprfya {
      return new sprncb().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(x509certificate);
   }

   @Override
   public sprja spr_u2534__u21A0_/* $VF was: spr┴↠ */(sprcyd sprcyd) throws sprfya, CertificateException {
      return new sprncb().spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(this.spr_u2031_).spr_u2532_/* $VF was: spr┲ */(sprcyd);
   }
}
