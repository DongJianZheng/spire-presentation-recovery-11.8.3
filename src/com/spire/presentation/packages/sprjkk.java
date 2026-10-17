package com.spire.presentation.packages;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CRL;
import java.security.cert.CertificateException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.Set;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.X509TrustManager;

public class sprjkk {
   public static X509TrustManager spr_u252D__u2446_/* $VF was: spr┭⑆ */() {
      return new sprtlk();
   }

   public static X509TrustManager[] spr_uFE34__u2446_/* $VF was: spr︴⑆ */(Set<TrustAnchor> set, CRL[] acrl) {
      X509Certificate[] ax509certificate1 = new X509Certificate[set.size()];
      int j = 1;
      X509Certificate[] ax509certificate = ax509certificate1;
      int i = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = set.iterator();

      while (iterator1.hasNext()) {
         TrustAnchor trustanchor = (TrustAnchor)iterator.next();
         iterator1 = iterator;
         j = i;
         X509Certificate x509certificate = trustanchor.getTrustedCert();
         i++;
         ax509certificate[j] = x509certificate;
      }

      X509TrustManager[] ax509trustmanager = new X509TrustManager[1];
      boolean flag = true;
      boolean flag1 = false;
      ax509trustmanager[0] = new sprthk(set, acrl, ax509certificate);
      return ax509trustmanager;
   }

   public static KeyManagerFactory spr_u250E__u2446_/* $VF was: spr┎⑆ */(String s, String s1, KeyStore keystore, char[] achar) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
      KeyManagerFactory keymanagerfactory = null;
      (s == null && s1 == null
            ? (keymanagerfactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()))
            : (s1 == null ? (keymanagerfactory = KeyManagerFactory.getInstance(s)) : (keymanagerfactory = KeyManagerFactory.getInstance(s, s1))))
         .init(keystore, achar);
      return keymanagerfactory;
   }

   public static void spr_u250B__u2446_/* $VF was: spr┋⑆ */(X509Certificate x509certificate) throws CertificateException {
      try {
         sprtpl sprtpl;
         sprfam sprfam;
         if ((sprfam = com.spire.presentation.packages.sprfam.spr_u2122__u222C_/* $VF was: spr™∬ */((sprtpl = new sprtpl(x509certificate.getEncoded())).spr_u25A1__u201D_/* $VF was: spr□” */())) != null) {
            if (sprfam.spr_u215A__u21AE_/* $VF was: spr⅚↮ */(4)) {
               throw new CertificateException(
                  sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "l\u000f^JR\u0019F\rBJJ\u001fT\u001e\u0007\u0004H\u001e\u0007\tH\u0004S\u000bN\u0004\u0007\u0001B\u0013d\u000fU\u001et\u0003@\u0004"
                  )
               );
            }

            if (!sprfam.spr_u215A__u21AE_/* $VF was: spr⅚↮ */(128) && !sprfam.spr_u215A__u21AE_/* $VF was: spr⅚↮ */(32)) {
               throw new CertificateException(
                  sprzgia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004E6\u0000:S.G*\u0000\"U<ToB*\u0000!O!Ec\u0000+I(I;A#s&G!A;U=EoO=\u0000$E6e!C&P'E=M*N;")
               );
            }
         }

         sprnyl sprnyl;
         if ((sprnyl = com.spire.presentation.packages.sprnyl.spr_u2122__u222C_/* $VF was: spr™∬ */(sprtpl.spr_u25A1__u201D_/* $VF was: spr□” */())) != null
            && !sprnyl.spr_u251C__u2500_/* $VF was: spr├─ */(sprpdm.spr_u2026_)
            && !sprnyl.spr_u251C__u2500_/* $VF was: spr├─ */(sprpdm.spr_u00AC_)
            && !sprnyl.spr_u251C__u2500_/* $VF was: spr├─ */(sprpdm.spr_u203B_)) {
            throw new CertificateException(
               sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "d\u000fU\u001eN\fN\tF\u001eBJB\u0012S\u000fI\u000eB\u000e\u0007\u0001B\u0013\u0007\u001fT\u000b@\u000f\u0007\u0007R\u0019SJN\u0004D\u0006R\u000eBJT\u000fU\u001cB\u0018f\u001fS\u0002\u000bJJ\u0019t-dJH\u0018\u0007\u0004T9`)"
               )
            );
         }
      } catch (CertificateException certificateexception) {
         throw certificateexception;
      } catch (Exception exception) {
         throw new CertificateException(exception.getMessage(), exception);
      }
   }
}
