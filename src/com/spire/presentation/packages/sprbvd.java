package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprbvd extends sprjzd {
   private final String spr_u2031_;
   public final sprzyd spr_u2031_owner_;

   @Override
   public sprja spr_u2247__u21A0_/* $VF was: spr≇↠ */(PublicKey publickey) throws sprfya {
      return new sprncb().spr_u253B__u2042_/* $VF was: spr┻⁂ */(this.spr_u2031_).spr_u2525__u203B_/* $VF was: spr┥※ */(publickey);
   }

   public sprbvd(sprzyd sprzyd, String s) {
      super(sprzyd, null);
      this.spr_u2031_owner_ = sprzyd;
      this.spr_u2031_ = s;
   }

   @Override
   public sprja spr_u2534__u21A0_/* $VF was: spr┴↠ */(sprcyd sprcyd) throws sprfya, CertificateException {
      return new sprncb().spr_u253B__u2042_/* $VF was: spr┻⁂ */(this.spr_u2031_).spr_u2532_/* $VF was: spr┲ */(sprcyd);
   }

   @Override
   public spraa spr_u2449__u21A0_/* $VF was: spr⑉↠ */() throws sprfya {
      return new sprvhb().spr_u253B__u2042_/* $VF was: spr┻⁂ */(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public sprja spr_u2585__u21A0_/* $VF was: spr▅↠ */(X509Certificate x509certificate) throws sprfya {
      return new sprncb().spr_u253B__u2042_/* $VF was: spr┻⁂ */(this.spr_u2031_).spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(x509certificate);
   }
}
