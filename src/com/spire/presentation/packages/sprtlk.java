package com.spire.presentation.packages;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public final class sprtlk implements X509TrustManager {
   @Override
   public void checkServerTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
   }

   @Override
   public X509Certificate[] getAcceptedIssuers() {
      X509Certificate[] ax509certificate = new X509Certificate[0];
      boolean flag = true;
      return ax509certificate;
   }

   @Override
   public void checkClientTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
      throw new IllegalStateException(
         sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\fD\u0019U\u0000@\u0019\u0010\u0019_MQ\u0018D\u0005U\u0003D\u0004S\fD\b\u0010\u000e\\\u0004U\u0003DMS\u0002^\u0003U\u000eD\u0004_\u0003"
         )
      );
   }
}
