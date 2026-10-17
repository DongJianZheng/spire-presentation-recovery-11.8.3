package com.spire.presentation.packages;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public class sprsuda implements X509TrustManager {
   @Override
   public void checkClientTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
   }

   @Override
   public void checkServerTrusted(X509Certificate[] ax509certificate, String s) throws CertificateException {
   }

   @Override
   public X509Certificate[] getAcceptedIssuers() {
      X509Certificate[] ax509certificate = new X509Certificate[0];
      boolean flag = true;
      return ax509certificate;
   }
}
