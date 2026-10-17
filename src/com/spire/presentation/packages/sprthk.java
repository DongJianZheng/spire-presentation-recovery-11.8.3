package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.cert.CRL;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;
import javax.net.ssl.X509TrustManager;

public final class sprthk implements X509TrustManager {
   public final java.security.cert.X509Certificate[] spr_u203C_;
   public final java.util.Set spr_u201D_;
   public final java.security.cert.CRL[] spr_u2031_;

   @Override
   public X509Certificate[] getAcceptedIssuers() {
      X509Certificate[] ax509certificate1 = new X509Certificate[this.spr_u203C_.length];
      boolean flag = true;
      X509Certificate[] ax509certificate = ax509certificate1;
      System.arraycopy(this.spr_u203C_, 0, ax509certificate, 0, ax509certificate.length);
      return ax509certificate;
   }

   @Override
   public void checkClientTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
      throw new IllegalStateException(sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("hb}sdf}6}y)w|basgb`uhbl6jz`sgb)ufxgsjb`yg"));
   }

   @Override
   public void checkServerTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
      try {
         CertStore certstore = CertStore.getInstance("Collection", new CollectionCertStoreParameters(Arrays.asList(ax509certificate)), "BC");
         CertPathBuilder certpathbuilder = CertPathBuilder.getInstance(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("*Y3J"), "BC");
         X509CertSelector x509certselector;
         (x509certselector = new X509CertSelector()).setCertificate(ax509certificate[0]);
         PKIXBuilderParameters pkixbuilderparameters = new PKIXBuilderParameters(this.spr_u201D_, x509certselector);
         pkixbuilderparameters.addCertStore(certstore);
         CertPathBuilder certpathbuilder1;
         if (this.spr_u2031_ != null) {
            certpathbuilder1 = certpathbuilder;
            pkixbuilderparameters.setRevocationEnabled(true);
            pkixbuilderparameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(Arrays.asList(this.spr_u2031_))));
         } else {
            pkixbuilderparameters.setRevocationEnabled(false);
            certpathbuilder1 = certpathbuilder;
         }

         PKIXCertPathValidatorResult pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)certpathbuilder1.build(pkixbuilderparameters);
         sprjkk.spr_u250B__u2446_/* $VF was: spr┋⑆ */(ax509certificate[0]);
      } catch (CertificateException certificateexception) {
         throw certificateexception;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new CertificateException(
            new StringBuilder()
               .insert(0, sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("cgwkzl6}y)f{yjsze)uld}\u007fo\u007fjw}sz,)"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprthk(Set set, CRL[] acrl, X509Certificate[] ax509certificate) {
      this.spr_u201D_ = set;
      this.spr_u2031_ = acrl;
      this.spr_u203C_ = ax509certificate;
   }
}
