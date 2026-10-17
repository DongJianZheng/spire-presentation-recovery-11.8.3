package com.spire.presentation.packages;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Provider;
import java.security.cert.CRL;
import java.security.cert.CertStore;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class sprqgg {
   private List<CertStore> spr_u00AE_ = new ArrayList<>();
   private boolean spr_u00A9_;
   private String spr_u2019_;
   private Date spr_u00B6_;
   private long spr_u201C_;
   private boolean spr_u2018_;
   private long spr_u2020_;
   private Provider spr_u2026_;
   private Set<TrustAnchor> spr_u203C_;
   private List<sprug<CRL>> spr_u201D_ = new ArrayList<>();
   private int spr_u2031_ = 0;

   public sprqgg spr_uFE34__u2327_/* $VF was: spr︴⌧ */(boolean i, long j) {
      this.spr_u00A9_ = (boolean)i;
      this.spr_u201C_ = j;
      this.spr_u2020_ = -1L;
      return this;
   }

   public sprqgg spr_u2154__u2327_/* $VF was: spr⅔⌧ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
      return this;
   }

   public sprqgg spr_u2592__u2327_/* $VF was: spr▒⌧ */(Provider provider) {
      this.spr_u2026_ = provider;
      return this;
   }

   public sprqgg(Set<TrustAnchor> set) {
      this.spr_u00B6_ = new Date();
      this.spr_u203C_ = new HashSet<>(set);
   }

   public sprqgg(KeyStore keystore) throws KeyStoreException {
      this.spr_u00B6_ = new Date();
      this.spr_u203C_ = new HashSet<>();
      Enumeration enumeration = keystore.aliases();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         if (keystore.isCertificateEntry(s)) {
            this.spr_u203C_.add(new TrustAnchor((X509Certificate)keystore.getCertificate(s), null));
         }
      }
   }

   public sprqgg spr_u2506__u2021_/* $VF was: spr┆‡ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprqgg spr_u2019__u2327_/* $VF was: spr’⌧ */(sprug<CRL> sprug) {
      this.spr_u201D_.add(sprug);
      return this;
   }

   public sprqgg spr_u2102__u2327_/* $VF was: sprℂ⌧ */(Date date) {
      this.spr_u00B6_ = new Date(date.getTime());
      return this;
   }

   public sprqgg spr_u2122__u2326_/* $VF was: spr™⌦ */(CertStore certstore) {
      this.spr_u00AE_.add(certstore);
      return this;
   }

   public sprqgg spr_u233E__u2327_/* $VF was: spr⌾⌧ */(String s) {
      this.spr_u2019_ = s;
      return this;
   }

   public sprqgg spr_u253D__u2327_/* $VF was: spr┽⌧ */(boolean i, long j) {
      this.spr_u00A9_ = (boolean)i;
      this.spr_u201C_ = j * 3L / 4L;
      this.spr_u2020_ = j;
      return this;
   }

   public sprqgg(TrustAnchor trustanchor) {
      this.spr_u00B6_ = new Date();
      this.spr_u203C_ = Collections.singleton(trustanchor);
   }

   public com.spire.presentation.packages.sprzhg spr_u2535__u2013_() {
      com.spire.presentation.packages.sprzhg recoveredValue1 = new com.spire.presentation.packages.sprzhg((com.spire.presentation.packages.sprqgg)(this), (com.spire.presentation.packages.sprwgg)(null));
      return (com.spire.presentation.packages.sprzhg)(recoveredValue1);
   }

   public static long spr_uFE3B__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u2020_;
      return (long)(recoveredValue0);
   }

   public static long spr_u203C__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u201C_;
      return (long)(recoveredValue0);
   }

   public static int spr_u3020__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u2031_;
      return (int)(recoveredValue0);
   }

   public static java.util.List spr_u2508__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u00AE_;
      return (java.util.List)(recoveredValue0);
   }

   public static boolean spr_u00AE__u2326_(com.spire.presentation.packages.sprqgg arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u00A9_;
      return recoveredValue0;
   }

   public static java.util.Set spr_u222F__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      java.util.Set recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u203C_;
      return (java.util.Set)(recoveredValue0);
   }

   public static java.security.Provider spr_u2504__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      java.security.Provider recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u2026_;
      return (java.security.Provider)(recoveredValue0);
   }

   public static boolean spr_u2153__u2328_(com.spire.presentation.packages.sprqgg arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u2018_;
      return recoveredValue0;
   }

   public static java.util.List spr_u2447__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u201D_;
      return (java.util.List)(recoveredValue0);
   }

   public static java.util.Date spr_u25A2__u2328_(com.spire.presentation.packages.sprqgg arg0) {
      java.util.Date recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u00B6_;
      return (java.util.Date)(recoveredValue0);
   }

   public static java.lang.String spr_u2506__u2327_(com.spire.presentation.packages.sprqgg arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprqgg)(arg0)).spr_u2019_;
      return (java.lang.String)(recoveredValue0);
   }
}
