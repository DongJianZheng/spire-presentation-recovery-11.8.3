package com.spire.presentation.packages;

import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

public final class spreeq {
   private final String spr_u203C_;
   private final List<Certificate> spr_u201D_;
   private final List<Certificate> spr_u2031_;

   private spreeq(String cipherSuite, List<Certificate> peerCertificates, List<Certificate> localCertificates) {
      this.spr_u203C_ = cipherSuite;
      this.spr_u201D_ = peerCertificates;
      this.spr_u2031_ = localCertificates;
   }

   public List<Certificate> spr_u00AE__u2533_/* $VF was: spr®┳ */() {
      return this.spr_u2031_;
   }

   public static spreeq spr_u21A1__u2533_/* $VF was: spr↡┳ */(SSLSession sslsession) {
      String s;
      if ((s = sslsession.getCipherSuite()) == null) {
         throw new IllegalStateException(sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("~xmyxcNdtex1 ,=\u007fh}q"));
      }

      Certificate[] acertificate;
      Certificate[] acertificate2;
      label26: {
         try {
            acertificate = sslsession.getPeerCertificates();
         } catch (SSLPeerUnverifiedException sslpeerunverifiedexception) {
            acertificate2 = acertificate = null;
            break label26;
         }

         acertificate2 = acertificate;
      }

      List list = acertificate2 != null ? sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(acertificate) : Collections.emptyList();
      Certificate[] acertificate1;
      List list1 = (acertificate1 = sslsession.getLocalCertificates()) != null ? sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(acertificate1) : Collections.emptyList();
      return new spreeq(s, list, list1);
   }

   public String spr_u2031__u2533_/* $VF was: spr‱┳ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof spreeq)) {
         return false;
      }

      spreeq spreeq = (spreeq)object;
      return this.spr_u203C_.equals(spreeq.spr_u203C_) && this.spr_u201D_.equals(spreeq.spr_u201D_) && this.spr_u2031_.equals(spreeq.spr_u2031_);
   }

   @Override
   public int hashCode() {
      int i = 17;
      i = 31 * i + this.spr_u203C_.hashCode();
      i = 31 * i + this.spr_u201D_.hashCode();
      return 31 * i + this.spr_u2031_.hashCode();
   }

   public Principal spr_u25A8__u2534_/* $VF was: spr▨┴ */() {
      return !this.spr_u2031_.isEmpty() ? ((X509Certificate)this.spr_u2031_.get(0)).getSubjectX500Principal() : null;
   }

   public static spreeq spr_u2585__u2533_/* $VF was: spr▅┳ */(String s, List<Certificate> list, List<Certificate> list1) {
      if (s == null) {
         throw new IllegalArgumentException(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N;]:H ~'D&Hr\u0010o\r<X>A"));
      } else {
         return new spreeq(s, sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list), sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list1));
      }
   }

   public List<Certificate> spr_u250E__u2533_/* $VF was: spr┎┳ */() {
      return this.spr_u201D_;
   }

   public Principal spr_u2242__u2533_/* $VF was: spr≂┳ */() {
      return !this.spr_u201D_.isEmpty() ? ((X509Certificate)this.spr_u201D_.get(0)).getSubjectX500Principal() : null;
   }
}
