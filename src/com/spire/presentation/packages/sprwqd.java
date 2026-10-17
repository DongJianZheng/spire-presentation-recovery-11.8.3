package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

public class sprwqd {
   private sprmtd spr_u2031_ = new sprqvd();

   public X509Certificate spr_u2023__u21AE_/* $VF was: spr‣↮ */(sprcyd sprcyd) throws CertificateException {
      try {
         CertificateFactory certificatefactory = this.spr_u2031_.spr_u257C__u21AE_/* $VF was: spr╼↮ */(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001f \u0001,"));
         return (X509Certificate)certificatefactory.generateCertificate(new ByteArrayInputStream(sprcyd.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprrxd(
            this,
            new StringBuilder()
               .insert(0, sprjzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0013Z\u000eI\u001fP\u0004WKI\nK\u0018P\u0005^KZ\u000eK\u001fP\rP\bX\u001f\\Q\u0019"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprzvd(
            this,
            new StringBuilder()
               .insert(0, sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rt_{^a\u0011sX{U5Cp@`XgTq\u0011eCzG|UpC/"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      }
   }

   public sprwqd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprhzd(provider);
      return this;
   }

   public sprwqd() {
      this.spr_u2031_ = new sprqvd();
   }

   public sprwqd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprrtd(s);
      return this;
   }
}
