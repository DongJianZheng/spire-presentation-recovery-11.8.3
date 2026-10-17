package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSession;

public class sprink implements spryz {
   private final Set<String> spr_u201D_;
   private static Logger spr_u2031_ = Logger.getLogger(sprink.class.getName());

   public static boolean spr_u2153__u2444_/* $VF was: spr⅓⑄ */(String s, String s1, Set<String> set) throws IOException {
      if (s1.contains("*")) {
         int i;
         if ((i = s1.indexOf(42)) == s1.lastIndexOf("*")) {
            if (!s1.contains(sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zI")) && s1.charAt(s1.length() - 1) != '*') {
               int j = s1.indexOf(46, i);
               if (set != null && set.contains(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s1.substring(j)))) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(0, sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("~1E<J9[<\t8"))
                        .append(s1)
                        .append(sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4G9\u0006 \u0004<\u0002'G?\t;\u0010:G$\u00126\u000b=\u0004t\u0014!\u00012\u000e,I"))
                        .toString()
                  );
               } else {
                  String s2 = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s1.substring(i + 1));
                  String s3;
                  if ((s3 = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s)).equals(s2)) {
                     return false;
                  } else if (s2.length() > s3.length()) {
                     return false;
                  } else if (i > 0) {
                     return !s3.startsWith(s1.substring(0, i)) || !s3.endsWith(s2) ? false : s3.substring(i, s3.length() - s2.length()).indexOf(46) < 0;
                  } else {
                     return s3.substring(0, s3.length() - s2.length()).indexOf(46) > 0 ? false : s3.endsWith(s2);
                  }
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return s.equalsIgnoreCase(s1);
      }
   }

   public boolean spr_u2501__u2446_/* $VF was: spr━⑆ */(String s, X509Certificate x509certificate) throws IOException {
      try {
         Collection collection;
         if ((collection = x509certificate.getSubjectAlternativeNames()) != null) {
            Iterator iterator = collection.iterator();

            while (iterator.hasNext()) {
               List list;
               int k;
               switch (k = ((Number)(list = (List)iterator.next()).get(0)).intValue()) {
                  case 2:

                     if (spr_u2153__u2444_/* $VF was: spr⅓⑄ */(s, list.get(1).toString(), this.spr_u201D_)) {
                        return true;
                     }
                     break;
                  case 7:
                     if (InetAddress.getByName(s).equals(InetAddress.getByName(list.get(1).toString()))) {
                        return true;
                     }
                     break;
                  default:
                     if (spr_u2031_.isLoggable(Level.INFO)) {
                        String s1;
                        if (list.get(1) instanceof byte[]) {
                           s1 = sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */((byte[])list.get(1));
                        } else {
                           s1 = list.get(1).toString();
                        }

                        spr_u2031_.log(
                           Level.INFO,
                           new StringBuilder()
                              .insert(0, sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("@?G7[1G?\t,P(Lx"))
                              .append(k)
                              .append(sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\"\u00068\u00121GiG"))
                              .append(s1)
                              .toString()
                        );
                     }
               }
            }

            return false;
         }
      } catch (Exception exception) {
         throw new sprkfk(exception.getMessage(), exception);
      }

      if (x509certificate.getSubjectX500Principal() == null) {
         return false;
      }

      int i;
      sprxjm[] asprxjm;
      for (int i1 = i = (asprxjm = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getSubjectX500Principal().getEncoded()).spr_u2525__u21C6_/* $VF was: spr┥⇆ */()).length
            - 1;
         i1 >= 0;
         i1 = --i
      ) {
         sprxjm sprxjm;
         sprmem[] asprmem = (sprxjm = asprxjm[i]).spr_u2540__u21C6_/* $VF was: spr╀⇆ */();

         int j;
         for (int l = j = 0; l != asprmem.length; l = ++j) {
            sprmem sprmem;
            if ((sprmem = asprmem[j]).spr_u2583_/* $VF was: spr▃ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u2042_)) {
               return spr_u2153__u2444_/* $VF was: spr⅓⑄ */(s, sprmem.spr_u2540_/* $VF was: spr╀ */().toString(), this.spr_u201D_);
            }
         }
      }

      return false;
   }

   @Override
   public boolean spr_u00AE__u2013_/* $VF was: spr®– */(String s, SSLSession sslsession) throws IOException {
      try {
         CertificateFactory certificatefactory = CertificateFactory.getInstance(sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("qm\u0019a"));
         X509Certificate x509certificate = (X509Certificate)certificatefactory.generateCertificate(
            new ByteArrayInputStream(sslsession.getPeerCertificates()[0].getEncoded())
         );
         return this.spr_u2501__u2446_/* $VF was: spr━⑆ */(s, x509certificate);
      } catch (Exception exception) {
         if (exception instanceof sprkfk) {
            throw (sprkfk)exception;
         } else {
            throw new sprkfk(exception.getMessage(), exception);
         }
      }
   }

   public sprink(Set<String> set) {
      this.spr_u201D_ = set;
   }
}
