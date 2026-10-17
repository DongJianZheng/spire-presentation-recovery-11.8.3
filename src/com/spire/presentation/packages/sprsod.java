package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.cert.CertStore;
import java.security.cert.CollectionCertStoreParameters;
import java.util.ArrayList;
import java.util.List;

public class sprsod {
   private List spr_u2018_ = new ArrayList();
   private sprjqd spr_u2020_;
   private Object spr_u2026_;
   private String spr_u203C_;
   private List spr_u201D_ = new ArrayList();
   private sprwqd spr_u2031_ = new sprwqd();

   public sprsod spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u2020_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u2026_ = s;
      return this;
   }

   public sprsod spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u2020_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u2026_ = provider;
      return this;
   }

   public sprsod spr_u2515__u21A0_/* $VF was: spr┕↠ */(spreud spreud) {
      this.spr_u201D_.add(spreud);
      return this;
   }

   public sprsod spr_u2546__u21A0_/* $VF was: spr╆↠ */(sprcyd sprcyd) {
      this.spr_u2018_.add(sprcyd);
      return this;
   }

   public sprsod() {
      this.spr_u2020_ = new sprjqd();
      this.spr_u203C_ = "Collection";
   }

   public sprsod spr_u2327__u2021_/* $VF was: spr⌧‡ */(spro spro) {
      this.spr_u2018_.addAll(spro.spr_u2019_/* $VF was: spr’ */(null));
      return this;
   }

   public sprsod spr_u2587__u21AE_/* $VF was: spr▇↮ */(String s) {
      this.spr_u203C_ = s;
      return this;
   }

   public java.security.cert.CertStore spr_u2535__u2013_() throws java.security.GeneralSecurityException {
      com.spire.presentation.packages.sprwqd recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprjqd recoveredValue1 = this.spr_u2020_;
      java.security.cert.CollectionCertStoreParameters recoveredValue2 = this.spr_u250E__u21AE_((com.spire.presentation.packages.sprwqd)(recoveredValue0), (com.spire.presentation.packages.sprjqd)(recoveredValue1));
      java.security.cert.CollectionCertStoreParameters recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = this.spr_u2026_;
      boolean recoveredValue5 = (recoveredValue4 instanceof java.lang.String);
      if ((recoveredValue5 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue6 = this.spr_u2026_;
         boolean recoveredValue7 = (recoveredValue6 instanceof java.security.Provider);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.lang.String recoveredValue8 = this.spr_u203C_;
            java.security.cert.CertStore recoveredValue9 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue8), (java.security.cert.CertStoreParameters)(recoveredValue3));
            return (java.security.cert.CertStore)(recoveredValue9);
         } else {
            java.lang.String recoveredValue10 = this.spr_u203C_;
            java.lang.Object recoveredValue11 = this.spr_u2026_;
            java.security.Provider recoveredValue12 = (java.security.Provider)(recoveredValue11);
            java.security.cert.CertStore recoveredValue13 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue10), (java.security.cert.CertStoreParameters)(recoveredValue3), (java.security.Provider)(recoveredValue12));
            return (java.security.cert.CertStore)(recoveredValue13);
         }
      } else {
         java.lang.String recoveredValue14 = this.spr_u203C_;
         java.lang.Object recoveredValue15 = this.spr_u2026_;
         java.lang.String recoveredValue16 = (java.lang.String)(recoveredValue15);
         java.security.cert.CertStore recoveredValue17 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue14), (java.security.cert.CertStoreParameters)(recoveredValue3), (java.lang.String)(recoveredValue16));
         return (java.security.cert.CertStore)(recoveredValue17);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 4;
      int i1 = 5 << 4 ^ 5 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public sprsod spr_u2519__u2021_/* $VF was: spr┙‡ */(spro spro) {
      this.spr_u201D_.addAll(spro.spr_u2019_/* $VF was: spr’ */(null));
      return this;
   }

   private java.security.cert.CollectionCertStoreParameters spr_u250E__u21AE_(com.spire.presentation.packages.sprwqd arg0, com.spire.presentation.packages.sprjqd arg1) throws java.security.cert.CertificateException, java.security.cert.CRLException {
      java.util.ArrayList recoveredValue6 = new java.util.ArrayList((int)((((((java.util.List)((((com.spire.presentation.packages.sprsod)(this)).spr_u2018_))).size()) + (((java.util.List)((((com.spire.presentation.packages.sprsod)(this)).spr_u201D_))).size())))));
      java.util.ArrayList recoveredValue7 = recoveredValue6;
      java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprsod)(this)).spr_u2018_;
      java.util.Iterator recoveredValue9 = ((java.util.List)(recoveredValue8)).iterator();
      java.util.Iterator recoveredValue10 = recoveredValue9;
      java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue9);
      looprecoveredValue12: while (true) {
         boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
         if ((recoveredValue13 ? 1 : 0) == 0) {
            java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprsod)(this)).spr_u201D_;
            java.util.Iterator recoveredValue15 = ((java.util.List)(recoveredValue14)).iterator();
            java.util.Iterator recoveredValue16 = recoveredValue15;
            java.util.Iterator recoveredValue17 = (java.util.Iterator)(recoveredValue15);
            looprecoveredValue18: while (true) {
               boolean recoveredValue19 = ((java.util.Iterator)(recoveredValue17)).hasNext();
               if ((recoveredValue19 ? 1 : 0) == 0) {
                  java.security.cert.CollectionCertStoreParameters recoveredValue21 = new java.security.cert.CollectionCertStoreParameters((java.util.Collection)(recoveredValue7));
                  return (java.security.cert.CollectionCertStoreParameters)(recoveredValue21);
               } else {
                  java.lang.Object recoveredValue22 = ((java.util.Iterator)(recoveredValue16)).next();
                  com.spire.presentation.packages.spreud recoveredValue23 = (com.spire.presentation.packages.spreud)(recoveredValue22);
                  java.security.cert.X509CRL recoveredValue24 = ((com.spire.presentation.packages.sprjqd)(arg1)).spr_u00A7__u21AE_((com.spire.presentation.packages.spreud)(recoveredValue23));
                  boolean recoveredValue25 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue24));
                  java.util.Iterator recoveredValue26 = (java.util.Iterator)(recoveredValue16);
                  recoveredValue17 = recoveredValue26;
                  continue looprecoveredValue18;
               }
            }
         } else {
            java.lang.Object recoveredValue27 = ((java.util.Iterator)(recoveredValue10)).next();
            com.spire.presentation.packages.sprcyd recoveredValue28 = (com.spire.presentation.packages.sprcyd)(recoveredValue27);
            java.security.cert.X509Certificate recoveredValue29 = ((com.spire.presentation.packages.sprwqd)(arg0)).spr_u2023__u21AE_((com.spire.presentation.packages.sprcyd)(recoveredValue28));
            boolean recoveredValue30 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue29));
            java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue10);
            recoveredValue11 = recoveredValue31;
            continue looprecoveredValue12;
         }
      }
   }
}
