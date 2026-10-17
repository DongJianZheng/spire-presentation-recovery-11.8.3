package com.spire.presentation.packages;

import java.security.cert.CertSelector;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class sprmdk {
   private Set<TrustAnchor> spr_u2022_;
   private Map<sprigm, sprkl> spr_u00AE_;
   private final Date spr_u00A9_;
   private sprexj spr_u2019_;
   private List<sprkl> spr_u00B6_;
   private boolean spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   private Map<sprigm, sprgv> spr_u2026_;
   private final Date spr_u203C_;
   private final PKIXParameters spr_u201D_;
   private List<sprgv> spr_u2031_ = new ArrayList<>();

   public sprmdk spr_u2020__u2021_/* $VF was: spr†‡ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
      return this;
   }

   public sprmdk(sprgak sprgak) {
      this.spr_u2026_ = new HashMap<>();
      this.spr_u00B6_ = new ArrayList<>();
      this.spr_u00AE_ = new HashMap<>();
      this.spr_u2018_ = 0;
      this.spr_u2020_ = false;
      this.spr_u201D_ = sprgak.spr_u2326__u2440_/* $VF was: spr⌦⑀ */(sprgak);
      this.spr_u203C_ = sprgak.spr_uFE34__u2444_/* $VF was: spr︴⑄ */(sprgak);
      this.spr_u00A9_ = sprgak.spr_u2505__u2444_/* $VF was: spr┅⑄ */(sprgak);
      this.spr_u2019_ = sprgak.spr_u2592__u2440_/* $VF was: spr▒⑀ */(sprgak);
      this.spr_u2031_ = new ArrayList<>(sprgak.spr_u2159__u2440_/* $VF was: spr⅙⑀ */(sprgak));
      this.spr_u2026_ = new HashMap<>(sprgak.spr_u25CD__u2440_/* $VF was: spr◍⑀ */(sprgak));
      this.spr_u00B6_ = new ArrayList<>(sprgak.spr_u2158__u2440_/* $VF was: spr⅘⑀ */(sprgak));
      this.spr_u00AE_ = new HashMap<>(sprgak.spr_u2242__u2440_/* $VF was: spr≂⑀ */(sprgak));
      this.spr_u2020_ = sprgak.spr_u2585__u2440_/* $VF was: spr▅⑀ */(sprgak);
      this.spr_u2018_ = sprgak.spr_u2594__u2440_/* $VF was: spr▔⑀ */(sprgak);
      this.spr_u201C_ = sprgak.spr_u233B__u2440_/* $VF was: spr⌻⑀ */();
      this.spr_u2022_ = sprgak.spr_u252B__u2440_/* $VF was: spr┫⑀ */();
   }

   public sprmdk spr_u322B__u20E1__u2440_/* $VF was: spr㈫⃡⑀ */(sprexj sprexj) {
      this.spr_u2019_ = sprexj;
      return this;
   }

   public sprmdk spr_u2521__u2440_/* $VF was: spr┡⑀ */(sprgv sprgv) {
      this.spr_u2031_.add(sprgv);
      return this;
   }

   public sprmdk spr_u2584__u2440_/* $VF was: spr▄⑀ */(sprigm sprigm, sprgv sprgv) {
      this.spr_u2026_.put(sprigm, sprgv);
      return this;
   }

   public sprmdk spr_u232E__u2440_/* $VF was: spr⌮⑀ */(TrustAnchor trustanchor) {
      this.spr_u2022_ = Collections.singleton(trustanchor);
      return this;
   }

   public void spr_u2247__u2440_/* $VF was: spr≇⑀ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public sprmdk spr_u21C7__u2440_/* $VF was: spr⇇⑀ */(sprigm sprigm, sprkl sprkl) {
      this.spr_u00AE_.put(sprigm, sprkl);
      return this;
   }

   public com.spire.presentation.packages.sprgak spr_u2535__u2013_() {
      com.spire.presentation.packages.sprgak recoveredValue1 = new com.spire.presentation.packages.sprgak((com.spire.presentation.packages.sprmdk)(this), (com.spire.presentation.packages.sprqck)(null));
      return (com.spire.presentation.packages.sprgak)(recoveredValue1);
   }

   public sprmdk spr_u2506__u2021_/* $VF was: spr┆‡ */(int i) {
      this.spr_u2018_ = i;
      return this;
   }

   public sprmdk(PKIXParameters pkixparameters) {
      this.spr_u2026_ = new HashMap<>();
      this.spr_u00B6_ = new ArrayList<>();
      this.spr_u00AE_ = new HashMap<>();
      this.spr_u2018_ = 0;
      this.spr_u2020_ = false;
      this.spr_u201D_ = (PKIXParameters)pkixparameters.clone();
      CertSelector certselector;
      if ((certselector = pkixparameters.getTargetCertConstraints()) != null) {
         this.spr_u2019_ = new sprddk(certselector).spr_u2535__u2013_/* $VF was: spr┵– */();
      }

      this.spr_u203C_ = pkixparameters.getDate();
      this.spr_u00A9_ = this.spr_u203C_ == null ? new Date() : this.spr_u203C_;
      this.spr_u201C_ = pkixparameters.isRevocationEnabled();
      this.spr_u2022_ = pkixparameters.getTrustAnchors();
   }

   public sprmdk spr_u250A__u2444_/* $VF was: spr┊⑄ */(Set<TrustAnchor> set) {
      this.spr_u2022_ = set;
      return this;
   }

   public sprmdk spr_u2510__u2444_/* $VF was: spr┐⑄ */(sprkl sprkl) {
      this.spr_u00B6_.add(sprkl);
      return this;
   }

   public static java.util.Map spr_u201C__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u00AE_;
      return (java.util.Map)(recoveredValue0);
   }

   public static int spr_u250B__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2018_;
      return (int)(recoveredValue0);
   }

   public static java.util.List spr_u224C__u2444_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u00B6_;
      return (java.util.List)(recoveredValue0);
   }

   public static java.util.List spr_u258C__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2031_;
      return (java.util.List)(recoveredValue0);
   }

   public static boolean spr_u2581__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u201C_;
      return recoveredValue0;
   }

   public static java.util.Map spr_u2013__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2026_;
      return (java.util.Map)(recoveredValue0);
   }

   public static java.util.Date spr_u00AC__u2444_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.Date recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u00A9_;
      return (java.util.Date)(recoveredValue0);
   }

   public static boolean spr_u253C__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2020_;
      return recoveredValue0;
   }

   public static java.util.Set spr_u233A__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.Set recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2022_;
      return (java.util.Set)(recoveredValue0);
   }

   public static java.security.cert.PKIXParameters spr_u215A__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      java.security.cert.PKIXParameters recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u201D_;
      return (java.security.cert.PKIXParameters)(recoveredValue0);
   }

   public static java.util.Date spr_u21C6__u2444_(com.spire.presentation.packages.sprmdk arg0) {
      java.util.Date recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u203C_;
      return (java.util.Date)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprexj spr_u25D1__u2440_(com.spire.presentation.packages.sprmdk arg0) {
      com.spire.presentation.packages.sprexj recoveredValue0 = ((com.spire.presentation.packages.sprmdk)(arg0)).spr_u2019_;
      return (com.spire.presentation.packages.sprexj)(recoveredValue0);
   }
}
