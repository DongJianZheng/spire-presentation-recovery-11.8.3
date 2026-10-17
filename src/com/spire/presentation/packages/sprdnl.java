package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.cert.CertStore;
import java.security.cert.CollectionCertStoreParameters;
import java.util.ArrayList;
import java.util.List;

public class sprdnl {
   private Object spr_u2018_;
   private spryul spr_u2020_;
   private sprztl spr_u2026_;
   private List spr_u203C_;
   private List spr_u201D_ = new ArrayList();
   private String spr_u2031_;

   public sprdnl spr_u2587__u21AE_/* $VF was: spr▇↮ */(String s) {
      this.spr_u2031_ = s;
      return this;
   }

   public sprdnl() {
      this.spr_u203C_ = new ArrayList();
      this.spr_u2020_ = new spryul();
      this.spr_u2026_ = new sprztl();
      this.spr_u2031_ = "Collection";
   }

   public sprdnl spr_u222B__u233A_/* $VF was: spr∫⌺ */(sprtpl sprtpl) {
      this.spr_u201D_.add(sprtpl);
      return this;
   }

   public java.security.cert.CertStore spr_u2535__u2013_() throws java.security.GeneralSecurityException {
      com.spire.presentation.packages.spryul recoveredValue0 = this.spr_u2020_;
      com.spire.presentation.packages.sprztl recoveredValue1 = this.spr_u2026_;
      java.security.cert.CollectionCertStoreParameters recoveredValue2 = this.spr_u21C7__u2500_((com.spire.presentation.packages.spryul)(recoveredValue0), (com.spire.presentation.packages.sprztl)(recoveredValue1));
      java.security.cert.CollectionCertStoreParameters recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = this.spr_u2018_;
      boolean recoveredValue5 = (recoveredValue4 instanceof java.lang.String);
      if ((recoveredValue5 ? 1 : 0) == 0) {
         java.lang.Object recoveredValue6 = this.spr_u2018_;
         boolean recoveredValue7 = (recoveredValue6 instanceof java.security.Provider);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.lang.String recoveredValue8 = this.spr_u2031_;
            java.security.cert.CertStore recoveredValue9 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue8), (java.security.cert.CertStoreParameters)(recoveredValue3));
            return (java.security.cert.CertStore)(recoveredValue9);
         } else {
            java.lang.String recoveredValue10 = this.spr_u2031_;
            java.lang.Object recoveredValue11 = this.spr_u2018_;
            java.security.Provider recoveredValue12 = (java.security.Provider)(recoveredValue11);
            java.security.cert.CertStore recoveredValue13 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue10), (java.security.cert.CertStoreParameters)(recoveredValue3), (java.security.Provider)(recoveredValue12));
            return (java.security.cert.CertStore)(recoveredValue13);
         }
      } else {
         java.lang.String recoveredValue14 = this.spr_u2031_;
         java.lang.Object recoveredValue15 = this.spr_u2018_;
         java.lang.String recoveredValue16 = (java.lang.String)(recoveredValue15);
         java.security.cert.CertStore recoveredValue17 = java.security.cert.CertStore.getInstance((java.lang.String)(recoveredValue14), (java.security.cert.CertStoreParameters)(recoveredValue3), (java.lang.String)(recoveredValue16));
         return (java.security.cert.CertStore)(recoveredValue17);
      }
   }

   public sprdnl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u2026_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u2018_ = provider;
      return this;
   }

   public sprdnl spr_u258A__u222E_/* $VF was: spr▊∮ */(sprug sprug) {
      this.spr_u201D_.addAll(sprug.spr_u2159_/* $VF was: spr⅙ */(null));
      return this;
   }

   public sprdnl spr_u2538__u222D_/* $VF was: spr┸∭ */(sprug sprug) {
      this.spr_u203C_.addAll(sprug.spr_u2159_/* $VF was: spr⅙ */(null));
      return this;
   }

   public sprdnl spr_u2503__u246B_/* $VF was: spr┃⑫ */(sprpxl sprpxl) {
      this.spr_u203C_.add(sprpxl);
      return this;
   }

   public sprdnl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u2026_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u2018_ = s;
      return this;
   }

   private java.security.cert.CollectionCertStoreParameters spr_u21C7__u2500_(com.spire.presentation.packages.spryul arg0, com.spire.presentation.packages.sprztl arg1) throws java.security.cert.CertificateException, java.security.cert.CRLException {
      java.util.ArrayList recoveredValue6 = new java.util.ArrayList((int)((((((java.util.List)((((com.spire.presentation.packages.sprdnl)(this)).spr_u201D_))).size()) + (((java.util.List)((((com.spire.presentation.packages.sprdnl)(this)).spr_u203C_))).size())))));
      java.util.ArrayList recoveredValue7 = recoveredValue6;
      java.util.List recoveredValue8 = ((com.spire.presentation.packages.sprdnl)(this)).spr_u201D_;
      java.util.Iterator recoveredValue9 = ((java.util.List)(recoveredValue8)).iterator();
      java.util.Iterator recoveredValue10 = recoveredValue9;
      java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue9);
      looprecoveredValue12: while (true) {
         boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue11)).hasNext();
         if ((recoveredValue13 ? 1 : 0) == 0) {
            java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprdnl)(this)).spr_u203C_;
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
                  com.spire.presentation.packages.sprpxl recoveredValue23 = (com.spire.presentation.packages.sprpxl)(recoveredValue22);
                  java.security.cert.X509CRL recoveredValue24 = ((com.spire.presentation.packages.sprztl)(arg1)).spr_u2523__u2476_((com.spire.presentation.packages.sprpxl)(recoveredValue23));
                  boolean recoveredValue25 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue24));
                  java.util.Iterator recoveredValue26 = (java.util.Iterator)(recoveredValue16);
                  recoveredValue17 = recoveredValue26;
                  continue looprecoveredValue18;
               }
            }
         } else {
            java.lang.Object recoveredValue27 = ((java.util.Iterator)(recoveredValue10)).next();
            com.spire.presentation.packages.sprtpl recoveredValue28 = (com.spire.presentation.packages.sprtpl)(recoveredValue27);
            java.security.cert.X509Certificate recoveredValue29 = ((com.spire.presentation.packages.spryul)(arg0)).spr_u2503__u2500_((com.spire.presentation.packages.sprtpl)(recoveredValue28));
            boolean recoveredValue30 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue29));
            java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue10);
            recoveredValue11 = recoveredValue31;
            continue looprecoveredValue12;
         }
      }
   }
}
