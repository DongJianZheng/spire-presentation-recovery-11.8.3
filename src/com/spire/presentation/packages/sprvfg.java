package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import javax.security.auth.x500.X500Principal;

public class sprvfg extends sprnjg {
   public CertPath spr_u2030_;
   public TrustAnchor spr_uFE3C_;
   public PolicyNode spr_u2023_;
   private static final String spr_u2013_ = sprrdm.spr_u2046_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public List[] spr_uFEFF__u2014_;
   private static final String spr_u00AC_ = sprrdm.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public List spr_u2046_;
   public Date spr_u2122_;
   private boolean spr_u2021_;
   public List[] spr_u2022_;
   private static final String spr_u00AE_ = sprrdm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u00A9_ = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
   public PublicKey spr_u2026_;
   public PKIXParameters spr_u203C_;
   public Date spr_u201D_;
   public int spr_u2031_;

   public PolicyNode spr_u2444__u201C_/* $VF was: spr⑄“ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_u2023_;
   }

   public void spr_u2103__u201C_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2021_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("sDVC_R\u001cHSR\u001cOROHO]JU\\YB\u0012\u0006\u007fGPJ\u001cOROH\u000e\u0015\u0006ZONUH\b"))))));
         throw recoveredValue4;
      }
      java.util.List[] recoveredValue5 = ((com.spire.presentation.packages.sprvfg)(this)).spr_uFEFF__u2014_;
      if (recoveredValue5 != null) {
         return;
      } else {
         int recoveredValue6 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
         int recoveredValue7 = (recoveredValue6 + 1);
         java.util.List[] recoveredValue8 = new java.util.List[recoveredValue7];
         ((com.spire.presentation.packages.sprvfg)(this)).spr_uFEFF__u2014_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
         int recoveredValue10 = (recoveredValue9 + 1);
         java.util.List[] recoveredValue11 = new java.util.List[recoveredValue10];
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u2022_ = recoveredValue11;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            java.util.List[] recoveredValue16 = ((com.spire.presentation.packages.sprvfg)(this)).spr_uFEFF__u2014_;
            int recoveredValue17 = recoveredValue16.length;
            if (recoveredValue14 >= recoveredValue17) {
               this.spr_u222C__u2021_();
               this.spr_u257F__u201C_();
               this.spr_u25A9__u201D_();
               this.spr_u258B__u2019_();
               this.spr_u2026__u201D_();
               return;
            } else {
               java.util.List[] recoveredValue18 = ((com.spire.presentation.packages.sprvfg)(this)).spr_uFEFF__u2014_;
               java.util.ArrayList recoveredValue20 = new java.util.ArrayList();
               ((java.lang.Object[])(recoveredValue18))[recoveredValue13] = recoveredValue20;
               java.util.List[] recoveredValue21 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2022_;
               java.util.ArrayList recoveredValue23 = new java.util.ArrayList();
               int recoveredValue24 = recoveredValue13 + (1);
               ((java.lang.Object[])(recoveredValue21))[recoveredValue13] = recoveredValue23;
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               recoveredValue13 = recoveredValue25;
               recoveredValue14 = recoveredValue26;
               continue looprecoveredValue15;
            }
         }
      }
   }

   public void spr_u25A7__u2328_/* $VF was: spr▧⌨ */(sprxlg sprxlg) {
      this.spr_uFEFF__u2014_[0].add(sprxlg);
   }

   public void spr_u25A9__u2327_/* $VF was: spr▩⌧ */(sprxlg sprxlg, int i) {
      if (i >= -1 && i < this.spr_u2031_) {
         this.spr_uFEFF__u2014_[i + 1].add(sprxlg);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public List spr_u2580__u201C_/* $VF was: spr▀“ */(int i) {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_uFEFF__u2014_[i + 1];
   }

   public Vector spr_u246B__u222C_/* $VF was: spr⑫∬ */(sprvcm sprvcm) {
      Vector vector = new Vector();
      if (sprvcm != null) {
         sprjgm[] asprjgm = sprvcm.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();

         int i;
         for (int l = i = 0; l < asprjgm.length; l = ++i) {
            sprhhm sprhhm;
            if ((sprhhm = asprjgm[i].spr_u3181__u21A0_/* $VF was: sprㆁ↠ */()).spr_u2583_/* $VF was: spr▃ */() == 0) {
               sprigm[] asprigm = spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2542__u2019_/* $VF was: spr╂’ */();

               int j;
               for (int k = j = 0; k < asprigm.length; k = ++j) {
                  if (asprigm[j].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 6) {
                     String s = ((sprupm)asprigm[j].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */();
                     vector.add(s);
                  }
               }
            }
         }
      }

      return vector;
   }

   public sprvfg(CertPath certpath, PKIXParameters pkixparameters) throws sprvig {
      this.spr_u3028__u2019_/* $VF was: spr〨’ */(certpath, pkixparameters);
   }

   public void spr_u222B__u2021_/* $VF was: spr∫‡ */(
      PKIXParameters pkixparameters,
      X509Certificate x509certificate,
      Date date,
      X509Certificate x509certificate1,
      PublicKey publickey,
      Vector vector,
      Vector vector1,
      int i
   ) throws sprvig {
      this.spr_u3180__u201C_/* $VF was: sprㆀ“ */(pkixparameters, x509certificate, date, x509certificate1, publickey, vector, i);
   }

   public void spr_u250D__u2327_/* $VF was: spr┍⌧ */(sprxlg sprxlg, int i) {
      if (i >= -1 && i < this.spr_u2031_) {
         this.spr_u2022_[i + 1].add(sprxlg);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public CertPath spr_u3027__u2019_/* $VF was: spr〧’ */() {
      return this.spr_u2030_;
   }

   public boolean spr_u2122__u201C_/* $VF was: spr™“ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      boolean flag = true;

      int i;
      for (int j = i = 0; j < this.spr_u2022_.length; j = ++i) {
         if (!this.spr_u2022_[i].isEmpty()) {
            flag = false;
            return false;
         }
      }

      return flag;
   }

   public sprvfg() {
   }

   public List spr_u253A__u201C_/* $VF was: spr┺“ */(int i) {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_u2022_[i + 1];
   }

   public Vector spr_u203C__u222D_/* $VF was: spr‼∭ */(spream spream) {
      Vector vector = new Vector();
      if (spream != null) {
         sprufm[] asprufm = spream.spr_u222F__u21C6_/* $VF was: spr∯⇆ */();

         int i;
         for (int j = i = 0; j < asprufm.length; j = ++i) {
            sprigm sprigm;
            if (asprufm[i].spr_u2506__u21C6_/* $VF was: spr┆⇆ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprufm.spr_u2031_)
               && (sprigm = asprufm[i].spr_u233B__u21C7_/* $VF was: spr⌻⇇ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 6) {
               String s = ((sprupm)sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */();
               vector.add(s);
            }
         }
      }

      return vector;
   }

   public Collection spr_u2446__u201C_/* $VF was: spr⑆“ */(X509Certificate x509certificate, Set set) throws sprvig {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = set.iterator();
      X509CertSelector x509certselector = new X509CertSelector();

      try {
         x509certselector.setSubject(spr_u2535__u201C_/* $VF was: spr┵“ */(x509certificate).getEncoded());
         byte[] abyte;
         if ((abyte = x509certificate.getExtensionValue(sprrdm.spr_u203B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
            sprzne sprzne;
            if ((sprzne = com.spire.presentation.packages.sprzne.spr_u2531__u201C_/* $VF was: spr┱“ */(
                     sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(((sproug)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
                  ))
                  .spr_u2122__u2019_/* $VF was: spr™’ */()
               != null) {
               x509certselector.setSerialNumber(sprzne.spr_u2122__u2019_/* $VF was: spr™’ */());
            } else {
               byte[] abyte1;
               if ((abyte1 = sprzne.spr_u2589__u201C_/* $VF was: spr▉“ */()) != null) {
                  x509certselector.setSubjectKeyIdentifier(new sprfvg(abyte1).spr_u2018_/* $VF was: spr‘ */());
               }
            }
         }
      } catch (IOException ioexception) {
         sprxlg sprxlg = new sprxlg(
            "com.spire.psmodel.security.pkix.CertPathReviewerMessages",
            sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[@\u0007A\u0006@4Z\u0016\\\u001aF<G\u0006A\u0010F0F\u0007[\u0007")
         );
         throw new sprvig(sprxlg);
      }

      while (iterator.hasNext()) {
         TrustAnchor trustanchor;
         if ((trustanchor = (TrustAnchor)iterator.next()).getTrustedCert() != null) {
            if (x509certselector.match(trustanchor.getTrustedCert())) {
               arraylist.add(trustanchor);
            }
         } else if (trustanchor.getCAName() != null && trustanchor.getCAPublicKey() != null) {
            X500Principal x500principal = spr_u2535__u201C_/* $VF was: spr┵“ */(x509certificate);
            X500Principal x500principal1 = new X500Principal(trustanchor.getCAName());
            if (x500principal.equals(x500principal1)) {
               arraylist.add(trustanchor);
            }
         }
      }

      return arraylist;
   }

   public List[] spr_u25A8__u2019_/* $VF was: spr▨’ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_uFEFF__u2014_;
   }

   public PublicKey spr_u25CF__u2019_/* $VF was: spr●’ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_u2026_;
   }

   public void spr_u3028__u2019_/* $VF was: spr〨’ */(CertPath certpath, PKIXParameters pkixparameters) throws sprvig {
      if (this.spr_u2021_) {
         throw new IllegalStateException(
            sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0017^\u0010W\u0001\u0014\u001cGUU\u0019F\u0010U\u0011MU]\u001b]\u0001]\u0014X\u001cN\u0010PT")
         );
      }

      this.spr_u2021_ = true;
      if (certpath == null) {
         throw new NullPointerException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("EYTHv]RT\u0006KGO\u0006RSPJ"));
      }

      List list;
      sprvfg sprvfg;
      if ((list = certpath.getCertificates()).size() != 1) {
         HashSet hashset = new HashSet();
         Iterator iterator;
         Iterator iterator1 = iterator = pkixparameters.getTrustAnchors().iterator();

         while (iterator1.hasNext()) {
            TrustAnchor trustanchor = (TrustAnchor)iterator.next();
            iterator1 = iterator;
            hashset.add(trustanchor.getTrustedCert());
         }

         ArrayList arraylist = new ArrayList();

         int i;
         for (int j = i = 0; j != list.size(); j = ++i) {
            if (!hashset.contains(list.get(i))) {
               arraylist.add(list.get(i));
            }
         }

         try {
            CertificateFactory certificatefactory = CertificateFactory.getInstance(sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u001a@\u0004L"), "BC");
            this.spr_u2030_ = certificatefactory.generateCertPath(arraylist);
         } catch (GeneralSecurityException generalsecurityexception) {
            throw new IllegalStateException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("IH]DPC\u001cRS\u0006NC^SUJX\u0006_CNRLGHN"));
         }

         this.spr_u2046_ = arraylist;
         sprvfg = this;
      } else {
         sprvfg = this;
         this.spr_u2030_ = certpath;
         this.spr_u2046_ = certpath.getCertificates();
      }

      sprvfg.spr_u2031_ = this.spr_u2046_.size();
      if (this.spr_u2046_.isEmpty()) {
         throw new sprvig(
            new sprxlg(
               "com.spire.psmodel.security.pkix.CertPathReviewerMessages",
               sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0010Y\u0005@\fw\u0010F\u0001d\u0014@\u001d")
            )
         );
      }

      this.spr_u203C_ = (PKIXParameters)pkixparameters.clone();
      this.spr_u201D_ = new Date();
      this.spr_u2122_ = spr_u25A0__u222C_/* $VF was: spr■∬ */(this.spr_u203C_, this.spr_u201D_);
      this.spr_uFEFF__u2014_ = null;
      this.spr_u2022_ = null;
      this.spr_uFE3C_ = null;
      this.spr_u2026_ = null;
      this.spr_u2023_ = null;
   }

   public int spr_u2158__u201C_/* $VF was: spr⅘“ */() {
      return this.spr_u2031_;
   }

   public TrustAnchor spr_u2155__u201C_/* $VF was: spr⅕“ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_uFE3C_;
   }

   public List[] spr_u233A__u2122_/* $VF was: spr⌺™ */() {
      this.spr_u2103__u201C_/* $VF was: spr℃“ */();
      return this.spr_u2022_;
   }

   public void spr_u3180__u201C_(java.security.cert.PKIXParameters arg0, java.security.cert.X509Certificate arg1, java.util.Date arg2, java.security.cert.X509Certificate arg3, java.security.PublicKey arg4, java.util.Vector arg5, int arg6) throws com.spire.presentation.packages.sprvig {
      com.spire.presentation.packages.sprwng recoveredValue1 = new com.spire.presentation.packages.sprwng();
      com.spire.presentation.packages.sprwng recoveredValue2 = recoveredValue1;
      tryExitrecoveredValue3: {
try {
         javax.security.auth.x500.X500Principal recoveredValue4 = com.spire.presentation.packages.sprvfg.spr_u2535__u201C_((java.lang.Object)(arg1));
         byte[] recoveredValue5 = ((javax.security.auth.x500.X500Principal)(recoveredValue4)).getEncoded();
         ((com.spire.presentation.packages.sprwng)(recoveredValue2)).addIssuerName((byte[])(recoveredValue5));
         
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue7) {
         com.spire.presentation.packages.sprxlg recoveredValue12 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPoOUICNcDEYVHOSH"))))));
         com.spire.presentation.packages.sprxlg recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprvig recoveredValue15 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue13), (java.lang.Throwable)(recoveredValue7));
         throw recoveredValue15;
      }
      }
      ((com.spire.presentation.packages.sprwng)(recoveredValue2)).setCertificateChecking((java.security.cert.X509Certificate)(arg1));
      java.util.Iterator recoveredValue76;
      java.util.Set recoveredValue77;
      java.util.Iterator recoveredValue78;
      java.util.ArrayList recoveredValue79;
      int recoveredValue80;
      com.spire.presentation.packages.sprxlg recoveredValue81;
      java.util.Iterator recoveredValue82;
      java.lang.Object recoveredValue83;
      tryExitrecoveredValue16: {
tryExitrecoveredValue17: {
try {
         java.util.Set recoveredValue18 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue2), (java.security.cert.PKIXParameters)(arg0));
         java.util.Set recoveredValue19 = recoveredValue18;
         java.util.Iterator recoveredValue20 = ((java.util.Collection)(recoveredValue18)).iterator();
         java.util.Iterator recoveredValue21 = recoveredValue20;
         boolean recoveredValue22 = ((java.util.Collection)(recoveredValue18)).isEmpty();
         if ((recoveredValue22 ? 1 : 0) == 0) {
            recoveredValue82 = (java.util.Iterator)(recoveredValue21);
recoveredValue83 = (java.lang.Object)(recoveredValue19);
            break tryExitrecoveredValue17;
         } else {
            com.spire.presentation.packages.sprwng recoveredValue25 = new com.spire.presentation.packages.sprwng();
            java.util.Set recoveredValue26 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue25), (java.security.cert.PKIXParameters)(arg0));
            java.util.Set recoveredValue27 = recoveredValue26;
            java.util.Iterator recoveredValue28 = ((java.util.Collection)(recoveredValue26)).iterator();
            java.util.Iterator recoveredValue29 = recoveredValue28;
            java.util.ArrayList recoveredValue31 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue32 = recoveredValue31;
            java.util.Iterator recoveredValue33 = (java.util.Iterator)(recoveredValue29);
            looprecoveredValue34: while (true) {
               boolean recoveredValue35 = ((java.util.Iterator)(recoveredValue33)).hasNext();
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  int recoveredValue36 = ((java.util.List)(recoveredValue32)).size();
                  int recoveredValue37 = recoveredValue36;
                  java.lang.String recoveredValue39;
                  java.lang.String recoveredValue40;
                  java.lang.String recoveredValue41;
                  java.lang.Object[] recoveredValue42;
                  com.spire.presentation.packages.sprckg recoveredValue45;
                  com.spire.presentation.packages.sprckg recoveredValue47;
                  java.lang.Integer recoveredValue48;
                  com.spire.presentation.packages.sprxlg recoveredValue49 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue39 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue40 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u001aw\u0007X<Z6Q\u0007@\u0006@\u001aF\u0010";
                     recoveredValue41 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
                     recoveredValue42 = new java.lang.Object[3];
                     recoveredValue45 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((com.spire.presentation.packages.sprwng)(recoveredValue2)).getIssuerNames())));
                     ((java.lang.Object[])(recoveredValue42))[0] = recoveredValue45;
                     recoveredValue47 = new com.spire.presentation.packages.sprckg((java.lang.Object)(recoveredValue32));
                     ((java.lang.Object[])(recoveredValue42))[1] = recoveredValue47;
                     recoveredValue48 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue37));
                     ((java.lang.Object[])(recoveredValue42))[2] = recoveredValue48;
                     yield (java.lang.String)(recoveredValue39);
                  } }), (java.lang.String)(recoveredValue41), (java.lang.Object[])(recoveredValue42));
                  com.spire.presentation.packages.sprxlg recoveredValue50 = recoveredValue49;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue50), (int)(arg6));
                  recoveredValue76 = (java.util.Iterator)(recoveredValue21);
recoveredValue77 = (java.util.Set)(recoveredValue27);
recoveredValue78 = (java.util.Iterator)(recoveredValue29);
recoveredValue79 = (java.util.ArrayList)(recoveredValue32);
recoveredValue80 = (int)(recoveredValue37);
recoveredValue81 = (com.spire.presentation.packages.sprxlg)(recoveredValue50);
                  break tryExitrecoveredValue16;
               } else {
                  java.lang.Object recoveredValue52 = ((java.util.Iterator)(recoveredValue29)).next();
                  java.security.cert.X509CRL recoveredValue53 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue52));
                  javax.security.auth.x500.X500Principal recoveredValue54 = ((java.security.cert.X509CRL)(recoveredValue53)).getIssuerX500Principal();
                  boolean recoveredValue55 = ((java.util.List)(recoveredValue32)).add((java.lang.Object)(recoveredValue54));
                  java.util.Iterator recoveredValue56 = (java.util.Iterator)(recoveredValue29);
                  recoveredValue33 = recoveredValue56;
                  continue looprecoveredValue34;
               }
            }
         }
      } catch (com.spire.presentation.packages.sprglg recoveredValue57) {
         java.lang.String recoveredValue59;
         java.lang.String recoveredValue60;
         java.lang.String recoveredValue61;
         java.lang.Object[] recoveredValue62;
         java.lang.Throwable recoveredValue63;
         java.lang.String recoveredValue64;
         java.lang.Throwable recoveredValue65;
         java.lang.Throwable recoveredValue66;
         java.lang.Class recoveredValue67;
         java.lang.String recoveredValue68;
         com.spire.presentation.packages.sprxlg recoveredValue69 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
            recoveredValue59 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
            recoveredValue60 = "eYTHv]RTtYPUCKCN\b_TPcDRNG_RUIRcNTST";
            recoveredValue61 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
            recoveredValue62 = new java.lang.Object[3];
            recoveredValue63 = ((com.spire.presentation.packages.sprglg)(recoveredValue57)).getCause();
            recoveredValue64 = ((java.lang.Throwable)(recoveredValue63)).getMessage();
            ((java.lang.Object[])(recoveredValue62))[0] = recoveredValue64;
            recoveredValue65 = ((com.spire.presentation.packages.sprglg)(recoveredValue57)).getCause();
            ((java.lang.Object[])(recoveredValue62))[1] = recoveredValue65;
            recoveredValue66 = ((com.spire.presentation.packages.sprglg)(recoveredValue57)).getCause();
            recoveredValue67 = ((java.lang.Object)(recoveredValue66)).getClass();
            recoveredValue68 = ((java.lang.Class)(recoveredValue67)).getName();
            ((java.lang.Object[])(recoveredValue62))[2] = recoveredValue68;
            yield (java.lang.String)(recoveredValue59);
         } }), (java.lang.String)(recoveredValue61), (java.lang.Object[])(recoveredValue62));
         com.spire.presentation.packages.sprxlg recoveredValue70 = recoveredValue69;
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue70), (int)(arg6));
         java.util.ArrayList recoveredValue72 = new java.util.ArrayList();
         java.util.Iterator recoveredValue73 = ((java.util.ArrayList)(recoveredValue72)).iterator();
         java.util.Iterator recoveredValue74 = recoveredValue73;
         recoveredValue82 = (java.util.Iterator)(recoveredValue74);
recoveredValue83 = (java.lang.Object)(recoveredValue57);
         break tryExitrecoveredValue17;
      }
      }
      int recoveredValue84 = 0;
      java.lang.Object recoveredValue85 = null;
      int recoveredValue86 = (int)(recoveredValue84);
      java.security.cert.X509CRL recoveredValue87 = (java.security.cert.X509CRL)((java.security.cert.X509CRL)(recoveredValue85));
      java.util.Iterator recoveredValue88 = (java.util.Iterator)(recoveredValue82);
      looprecoveredValue89: while (true) {
         boolean recoveredValue90 = ((java.util.Iterator)(recoveredValue88)).hasNext();
         int recoveredValue127;
         java.security.cert.X509CRL recoveredValue128;
         int recoveredValue129;
         joinrecoveredValue91: {
   if ((recoveredValue90 ? 1 : 0) == 0) {
            recoveredValue127 = (int)(recoveredValue86);
   recoveredValue128 = (java.security.cert.X509CRL)(recoveredValue87);
   recoveredValue129 = (int)(recoveredValue86);
            break joinrecoveredValue91;
         } else {
            java.lang.Object recoveredValue93 = ((java.util.Iterator)(recoveredValue82)).next();
            java.security.cert.X509CRL recoveredValue94 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue93));
            java.security.cert.X509CRL recoveredValue95 = recoveredValue94;
            java.util.Date recoveredValue96 = ((java.security.cert.X509CRL)(recoveredValue94)).getThisUpdate();
            java.util.Date recoveredValue97 = recoveredValue96;
            java.util.Date recoveredValue98 = ((java.security.cert.X509CRL)(recoveredValue94)).getNextUpdate();
            java.util.Date recoveredValue99 = recoveredValue98;
            java.lang.Object[] recoveredValue100 = new java.lang.Object[2];
            com.spire.presentation.packages.sprefg recoveredValue102 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue97));
            ((java.lang.Object[])(recoveredValue100))[0] = recoveredValue102;
            com.spire.presentation.packages.sprefg recoveredValue104 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue99));
            ((java.lang.Object[])(recoveredValue100))[1] = recoveredValue104;
            java.lang.Object[] recoveredValue105 = recoveredValue100;
            joinrecoveredValue106: {
      if (recoveredValue99 == null) {
               
               break joinrecoveredValue106;
            } else {
               boolean recoveredValue108 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue99));
               if ((recoveredValue108 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxlg recoveredValue113 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012JSE]JuHJGPOXenj"))))), (java.lang.Object[])(recoveredValue105));
                  com.spire.presentation.packages.sprxlg recoveredValue114 = recoveredValue113;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue114), (int)(arg6));
                  int recoveredValue115 = (int)(recoveredValue86);
                  java.security.cert.X509CRL recoveredValue116 = (java.security.cert.X509CRL)(recoveredValue95);
                  java.util.Iterator recoveredValue117 = (java.util.Iterator)(recoveredValue82);
                  recoveredValue86 = recoveredValue115;
                  recoveredValue87 = recoveredValue116;
                  recoveredValue88 = recoveredValue117;
                  continue looprecoveredValue89;
               } else {
                  
                  break joinrecoveredValue106;
               }
            }
            }
            int recoveredValue119 = 1;
            com.spire.presentation.packages.sprxlg recoveredValue124 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0019[\u0016U\u0019b\u0014X\u001cP6f9"))))), (java.lang.Object[])(recoveredValue105));
            com.spire.presentation.packages.sprxlg recoveredValue125 = recoveredValue124;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue125), (int)(arg6));
            recoveredValue127 = (int)(recoveredValue119);
   recoveredValue128 = (java.security.cert.X509CRL)(recoveredValue95);
   recoveredValue129 = (int)(recoveredValue119);
            break joinrecoveredValue91;
         }
         }
         if (recoveredValue129 != 0) {
            if (recoveredValue128 == null) {
               if (!(recoveredValue127 != 0)) {
                  com.spire.presentation.packages.sprxlg recoveredValue134 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue135 = recoveredValue134;
                  com.spire.presentation.packages.sprvig recoveredValue137 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue135));
                  throw recoveredValue137;
               }
               return;
            } else {
               joinrecoveredValue138: {
         if (arg3 == null) {
                  
                  break joinrecoveredValue138;
               } else {
                  boolean[] recoveredValue140 = ((java.security.cert.X509Certificate)(arg3)).getKeyUsage();
                  boolean[] recoveredValue141 = recoveredValue140;
                  if (recoveredValue140 == null) {
                     
                     break joinrecoveredValue138;
                  } else {
                     int recoveredValue143 = recoveredValue141.length;
                     if (recoveredValue143 <= 6) {
                        com.spire.presentation.packages.sprxlg recoveredValue148 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue149 = recoveredValue148;
                        com.spire.presentation.packages.sprvig recoveredValue151 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue149));
                        throw recoveredValue151;
                     } else {
                        boolean recoveredValue152 = recoveredValue141[6];
                        if (!((recoveredValue152 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue157 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue158 = recoveredValue157;
                           com.spire.presentation.packages.sprvig recoveredValue160 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue158));
                           throw recoveredValue160;
                        }
                        
                        break joinrecoveredValue138;
                     }
                  }
               }
               }
               if (arg4 == null) {
                  com.spire.presentation.packages.sprxlg recoveredValue166 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPhSoOUICNvIDPO_mY_"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue167 = recoveredValue166;
                  com.spire.presentation.packages.sprvig recoveredValue169 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue167));
                  throw recoveredValue169;
               } else {
                  tryExitrecoveredValue170: {
            try {
                     java.lang.String recoveredValue171 = "BC";
                     ((java.security.cert.X509CRL)(recoveredValue128)).verify((java.security.PublicKey)(arg4), (java.lang.String)(recoveredValue171));
                     
                     break tryExitrecoveredValue170;
                  } catch (java.lang.Exception recoveredValue173) {
                     com.spire.presentation.packages.sprxlg recoveredValue178 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019b\u0010F\u001cR\fr\u0014]\u0019Q\u0011"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue179 = recoveredValue178;
                     com.spire.presentation.packages.sprvig recoveredValue181 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue179), (java.lang.Throwable)(recoveredValue173));
                     throw recoveredValue181;
                  }
                  }
                  java.math.BigInteger recoveredValue182 = ((java.security.cert.X509Certificate)(arg1)).getSerialNumber();
                  java.security.cert.X509CRLEntry recoveredValue183 = ((java.security.cert.X509CRL)(recoveredValue128)).getRevokedCertificate((java.math.BigInteger)(recoveredValue182));
                  java.security.cert.X509CRLEntry recoveredValue184 = recoveredValue183;
                  java.lang.Object recoveredValue257;
                  joinrecoveredValue185: {
            if (recoveredValue183 == null) {
                     com.spire.presentation.packages.sprxlg recoveredValue190 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRIHtYPSMYB"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue191 = recoveredValue190;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue191), (int)(arg6));
                     recoveredValue257 = (java.lang.Object)(recoveredValue191);
                     break joinrecoveredValue185;
                  } else {
                     java.lang.Object recoveredValue193 = null;
                     boolean recoveredValue194 = ((java.security.cert.X509CRLEntry)(recoveredValue184)).hasExtensions();
                     java.lang.String recoveredValue220;
                     joinrecoveredValue195: {
               if ((recoveredValue194 ? 1 : 0) == 0) {
                        recoveredValue220 = (java.lang.String)((java.lang.String)(recoveredValue193));
                        break joinrecoveredValue195;
                     } else {
                        com.spire.presentation.packages.sprqvg recoveredValue213;
                        tryExitrecoveredValue197: {
                  try {
                           com.spire.presentation.packages.sprlem recoveredValue198 = com.spire.presentation.packages.sprrdm.spr_u222E_;
                           java.lang.String recoveredValue199 = ((com.spire.presentation.packages.sprlem)(recoveredValue198)).spr_u2539__u2018_();
                           com.spire.presentation.packages.sprxgf recoveredValue200 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue184), (java.lang.String)(recoveredValue199));
                           com.spire.presentation.packages.sprqvg recoveredValue201 = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue200));
                           com.spire.presentation.packages.sprqvg recoveredValue202 = recoveredValue201;
                           recoveredValue213 = (com.spire.presentation.packages.sprqvg)(recoveredValue202);
                           break tryExitrecoveredValue197;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue204) {
                           com.spire.presentation.packages.sprxlg recoveredValue209 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019f\u0010U\u0006[\u001bq\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue210 = recoveredValue209;
                           com.spire.presentation.packages.sprvig recoveredValue212 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue210), (java.lang.Throwable)(recoveredValue204));
                           throw recoveredValue212;
                        }
                        }
                        if (recoveredValue213 == null) {
                           recoveredValue220 = (java.lang.String)((java.lang.String)(recoveredValue193));
                           break joinrecoveredValue195;
                        } else {
                           java.lang.String[] recoveredValue215 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                           int recoveredValue216 = ((com.spire.presentation.packages.sprqvg)(recoveredValue213)).spr_u2122__u232E_();
                           java.lang.String recoveredValue217 = recoveredValue215[recoveredValue216];
                           java.lang.String recoveredValue218 = recoveredValue217;
                           recoveredValue220 = (java.lang.String)(recoveredValue218);
                           break joinrecoveredValue195;
                        }
                     }
                     }
                     java.lang.String recoveredValue227;
                     joinrecoveredValue221: {
               if (recoveredValue220 != null) {
                        recoveredValue227 = (java.lang.String)(recoveredValue220);
                        break joinrecoveredValue221;
                     } else {
                        java.lang.String[] recoveredValue223 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                        java.lang.String recoveredValue224 = recoveredValue223[7];
                        java.lang.String recoveredValue225 = recoveredValue224;
                        recoveredValue227 = (java.lang.String)(recoveredValue225);
                        break joinrecoveredValue221;
                     }
                     }
                     com.spire.presentation.packages.sprpgg recoveredValue230 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)(recoveredValue227));
                     com.spire.presentation.packages.sprpgg recoveredValue231 = recoveredValue230;
                     java.util.Date recoveredValue232 = ((java.security.cert.X509CRLEntry)(recoveredValue184)).getRevocationDate();
                     boolean recoveredValue233 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue232));
                     if (!((recoveredValue233 ? 1 : 0) != 0)) {
                        java.lang.String recoveredValue235;
                        java.lang.String recoveredValue236;
                        java.lang.String recoveredValue237;
                        java.lang.Object[] recoveredValue238;
                        com.spire.presentation.packages.sprefg recoveredValue241;
                        com.spire.presentation.packages.sprxlg recoveredValue242 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue235 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue236 = "\u007fCNRlGHNnCJOYQYT\u0012EYTHtYPSMYB";
                           recoveredValue237 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue236));
                           recoveredValue238 = new java.lang.Object[2];
                           recoveredValue241 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue184)).getRevocationDate())));
                           ((java.lang.Object[])(recoveredValue238))[0] = recoveredValue241;
                           ((java.lang.Object[])(recoveredValue238))[1] = recoveredValue231;
                           yield (java.lang.String)(recoveredValue235);
                        } }), (java.lang.String)(recoveredValue237), (java.lang.Object[])(recoveredValue238));
                        com.spire.presentation.packages.sprxlg recoveredValue243 = recoveredValue242;
                        com.spire.presentation.packages.sprvig recoveredValue245 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue243));
                        throw recoveredValue245;
                     }
                     java.lang.String recoveredValue247;
                     java.lang.String recoveredValue248;
                     java.lang.String recoveredValue249;
                     java.lang.Object[] recoveredValue250;
                     com.spire.presentation.packages.sprefg recoveredValue253;
                     com.spire.presentation.packages.sprxlg recoveredValue254 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue247 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue248 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[F\u0010B\u001a_\u0010P4R\u0001Q\u0007b\u0014X\u001cP\u0014@\u001c[\u001b";
                        recoveredValue249 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue248));
                        recoveredValue250 = new java.lang.Object[2];
                        recoveredValue253 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue184)).getRevocationDate())));
                        ((java.lang.Object[])(recoveredValue250))[0] = recoveredValue253;
                        ((java.lang.Object[])(recoveredValue250))[1] = recoveredValue231;
                        yield (java.lang.String)(recoveredValue247);
                     } }), (java.lang.String)(recoveredValue249), (java.lang.Object[])(recoveredValue250));
                     com.spire.presentation.packages.sprxlg recoveredValue255 = recoveredValue254;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue255), (int)(arg6));
                     recoveredValue257 = (java.lang.Object)(recoveredValue227);
                     break joinrecoveredValue185;
                  }
                  }
                  java.util.Date recoveredValue258 = ((java.security.cert.X509CRL)(recoveredValue128)).getNextUpdate();
                  java.util.Date recoveredValue259 = recoveredValue258;
                  joinrecoveredValue260: {
            if (recoveredValue258 == null) {
                     
                     break joinrecoveredValue260;
                  } else {
                     boolean recoveredValue262 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue259));
                     if ((recoveredValue262 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue260;
                     } else {
                        java.lang.String recoveredValue265;
                        java.lang.String recoveredValue266;
                        java.lang.String recoveredValue267;
                        java.lang.Object[] recoveredValue268;
                        com.spire.presentation.packages.sprefg recoveredValue270;
                        com.spire.presentation.packages.sprxlg recoveredValue271 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue265 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue266 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X D\u0011U\u0001Q4B\u0014]\u0019U\u0017X\u0010";
                           recoveredValue267 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue266));
                           recoveredValue268 = new java.lang.Object[1];
                           recoveredValue270 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue259));
                           ((java.lang.Object[])(recoveredValue268))[0] = recoveredValue270;
                           yield (java.lang.String)(recoveredValue265);
                        } }), (java.lang.String)(recoveredValue267), (java.lang.Object[])(recoveredValue268));
                        com.spire.presentation.packages.sprxlg recoveredValue272 = recoveredValue271;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue272), (int)(arg6));
                        
                        break joinrecoveredValue260;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprxgf recoveredValue288;
                  tryExitrecoveredValue274: {
            try {
                     java.lang.String recoveredValue275 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                     com.spire.presentation.packages.sprxgf recoveredValue276 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue128), (java.lang.String)(recoveredValue275));
                     com.spire.presentation.packages.sprxgf recoveredValue277 = recoveredValue276;
                     recoveredValue288 = (com.spire.presentation.packages.sprxgf)(recoveredValue277);
                     break tryExitrecoveredValue274;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue279) {
                     com.spire.presentation.packages.sprxlg recoveredValue284 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012BUUHTlRy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue285 = recoveredValue284;
                     com.spire.presentation.packages.sprvig recoveredValue287 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue285));
                     throw recoveredValue287;
                  }
                  }
                  com.spire.presentation.packages.sprxgf recoveredValue303;
                  tryExitrecoveredValue289: {
            try {
                     java.lang.String recoveredValue290 = com.spire.presentation.packages.sprnjg.spr_u201D_;
                     com.spire.presentation.packages.sprxgf recoveredValue291 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue128), (java.lang.String)(recoveredValue290));
                     com.spire.presentation.packages.sprxgf recoveredValue292 = recoveredValue291;
                     recoveredValue303 = (com.spire.presentation.packages.sprxgf)(recoveredValue292);
                     break tryExitrecoveredValue289;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue294) {
                     com.spire.presentation.packages.sprxlg recoveredValue299 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[P\u0010X\u0001U6F\u0019q\r@0F\u0007[\u0007"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue300 = recoveredValue299;
                     com.spire.presentation.packages.sprvig recoveredValue302 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue300));
                     throw recoveredValue302;
                  }
                  }
                  if (recoveredValue303 == null) {
                     joinrecoveredValue304: {
               if (recoveredValue288 == null) {
                        
                        break joinrecoveredValue304;
                     } else {
                        com.spire.presentation.packages.sprwzl recoveredValue306 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue288));
                        com.spire.presentation.packages.sprwzl recoveredValue307 = recoveredValue306;
                        java.lang.Object recoveredValue308 = null;
                        com.spire.presentation.packages.sprbcm recoveredValue324;
                        tryExitrecoveredValue309: {
                  try {
                           java.lang.String recoveredValue310 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                           com.spire.presentation.packages.sprxgf recoveredValue311 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue310));
                           com.spire.presentation.packages.sprbcm recoveredValue312 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue311));
                           com.spire.presentation.packages.sprbcm recoveredValue313 = recoveredValue312;
                           recoveredValue324 = (com.spire.presentation.packages.sprbcm)(recoveredValue313);
                           break tryExitrecoveredValue309;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue315) {
                           com.spire.presentation.packages.sprxlg recoveredValue320 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue321 = recoveredValue320;
                           com.spire.presentation.packages.sprvig recoveredValue323 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue321), (java.lang.Throwable)(recoveredValue315));
                           throw recoveredValue323;
                        }
                        }
                        boolean recoveredValue325 = ((com.spire.presentation.packages.sprwzl)(recoveredValue307)).spr_u203C__u21C7_();
                        joinrecoveredValue326: {
                  if ((recoveredValue325 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue326;
                        } else {
                           if (recoveredValue324 == null) {
                              
                              break joinrecoveredValue326;
                           } else {
                              boolean recoveredValue329 = ((com.spire.presentation.packages.sprbcm)(recoveredValue324)).spr_u2578__u21C7_();
                              if (!((recoveredValue329 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue334 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue335 = recoveredValue334;
                                 com.spire.presentation.packages.sprvig recoveredValue337 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue335));
                                 throw recoveredValue337;
                              }
                              
                              break joinrecoveredValue326;
                           }
                        }
                        }
                        boolean recoveredValue339 = ((com.spire.presentation.packages.sprwzl)(recoveredValue307)).spr_u322C__u20DD__u21A0_();
                        joinrecoveredValue340: {
                  if ((recoveredValue339 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue340;
                        } else {
                           joinrecoveredValue342: {
                     if (recoveredValue324 == null) {
                              
                              break joinrecoveredValue342;
                           } else {
                              boolean recoveredValue344 = ((com.spire.presentation.packages.sprbcm)(recoveredValue324)).spr_u2578__u21C7_();
                              if (!((recoveredValue344 ? 1 : 0) != 0)) {
                                 
                                 break joinrecoveredValue342;
                              }
                              
                              break joinrecoveredValue340;
                           }
                           }
                           com.spire.presentation.packages.sprxlg recoveredValue351 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue352 = recoveredValue351;
                           com.spire.presentation.packages.sprvig recoveredValue354 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue352));
                           throw recoveredValue354;
                        }
                        }
                        boolean recoveredValue355 = ((com.spire.presentation.packages.sprwzl)(recoveredValue307)).spr_u2554__u21AE_();
                        if (!((recoveredValue355 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue360 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue361 = recoveredValue360;
                           com.spire.presentation.packages.sprvig recoveredValue363 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue361));
                           throw recoveredValue363;
                        }
                        
                        break joinrecoveredValue304;
                     }
                     }
                     if (!(recoveredValue127 != 0)) {
                        com.spire.presentation.packages.sprxlg recoveredValue369 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue370 = recoveredValue369;
                        com.spire.presentation.packages.sprvig recoveredValue372 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue370));
                        throw recoveredValue372;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprwng recoveredValue374 = new com.spire.presentation.packages.sprwng();
                     com.spire.presentation.packages.sprwng recoveredValue375 = recoveredValue374;
                     tryExitrecoveredValue376: {
               try {
                        javax.security.auth.x500.X500Principal recoveredValue377 = com.spire.presentation.packages.sprvfg.spr_u2550__u201C_((java.security.cert.X509CRL)(recoveredValue128));
                        byte[] recoveredValue378 = ((javax.security.auth.x500.X500Principal)(recoveredValue377)).getEncoded();
                        ((com.spire.presentation.packages.sprwng)(recoveredValue375)).addIssuerName((byte[])(recoveredValue378));
                        
                        break tryExitrecoveredValue376;
                     } catch (java.io.IOException recoveredValue380) {
                        com.spire.presentation.packages.sprxlg recoveredValue385 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPoOUICNcDEYVHOSH"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue386 = recoveredValue385;
                        com.spire.presentation.packages.sprvig recoveredValue388 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue386), (java.lang.Throwable)(recoveredValue380));
                        throw recoveredValue388;
                     }
                     }
                     com.spire.presentation.packages.sprktm recoveredValue389 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue303));
                     java.math.BigInteger recoveredValue390 = ((com.spire.presentation.packages.sprktm)(recoveredValue389)).spr_u322C__u20DD__u21C6_();
                     ((com.spire.presentation.packages.sprwng)(recoveredValue375)).setMinCRLNumber((java.math.BigInteger)(recoveredValue390));
                     tryExitrecoveredValue391: {
               try {
                        java.lang.String recoveredValue392 = com.spire.presentation.packages.sprnjg.spr_u00A7_;
                        com.spire.presentation.packages.sprxgf recoveredValue393 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue128), (java.lang.String)(recoveredValue392));
                        com.spire.presentation.packages.sprktm recoveredValue394 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue393));
                        java.math.BigInteger recoveredValue395 = ((com.spire.presentation.packages.sprktm)(recoveredValue394)).spr_u322C__u20DD__u21C6_();
                        java.math.BigInteger recoveredValue396 = java.math.BigInteger.valueOf((long)(1L));
                        java.math.BigInteger recoveredValue397 = ((java.math.BigInteger)(recoveredValue395)).subtract((java.math.BigInteger)(recoveredValue396));
                        ((com.spire.presentation.packages.sprwng)(recoveredValue375)).setMaxCRLNumber((java.math.BigInteger)(recoveredValue397));
                        
                        break tryExitrecoveredValue391;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue399) {
                        com.spire.presentation.packages.sprxlg recoveredValue404 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X;V\u0007q\r@0F\u0007[\u0007"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue405 = recoveredValue404;
                        com.spire.presentation.packages.sprvig recoveredValue407 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue405), (java.lang.Throwable)(recoveredValue399));
                        throw recoveredValue407;
                     }
                     }
                     int recoveredValue408 = 0;
                     java.util.Iterator recoveredValue423;
                     tryExitrecoveredValue409: {
               try {
                        java.util.Set recoveredValue410 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue375), (java.security.cert.PKIXParameters)(arg0));
                        java.util.Iterator recoveredValue411 = ((java.util.Set)(recoveredValue410)).iterator();
                        java.util.Iterator recoveredValue412 = recoveredValue411;
                        recoveredValue423 = (java.util.Iterator)(recoveredValue412);
                        break tryExitrecoveredValue409;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue414) {
                        com.spire.presentation.packages.sprxlg recoveredValue419 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPcDRNG_RUIRcNTST"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue420 = recoveredValue419;
                        com.spire.presentation.packages.sprvig recoveredValue422 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue420), (java.lang.Throwable)(recoveredValue414));
                        throw recoveredValue422;
                     }
                     }
                     boolean recoveredValue424 = ((java.util.Iterator)(recoveredValue423)).hasNext();
                     if ((recoveredValue424 ? 1 : 0) == 0) {
                        if (!(recoveredValue408 != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue429 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue430 = recoveredValue429;
                           com.spire.presentation.packages.sprvig recoveredValue432 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue430));
                           throw recoveredValue432;
                        }
                        joinrecoveredValue433: {
                  if (recoveredValue288 == null) {
                           
                           break joinrecoveredValue433;
                        } else {
                           com.spire.presentation.packages.sprwzl recoveredValue435 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue288));
                           com.spire.presentation.packages.sprwzl recoveredValue436 = recoveredValue435;
                           java.lang.Object recoveredValue437 = null;
                           com.spire.presentation.packages.sprbcm recoveredValue453;
                           tryExitrecoveredValue438: {
                     try {
                              java.lang.String recoveredValue439 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                              com.spire.presentation.packages.sprxgf recoveredValue440 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue439));
                              com.spire.presentation.packages.sprbcm recoveredValue441 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue440));
                              com.spire.presentation.packages.sprbcm recoveredValue442 = recoveredValue441;
                              recoveredValue453 = (com.spire.presentation.packages.sprbcm)(recoveredValue442);
                              break tryExitrecoveredValue438;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue444) {
                              com.spire.presentation.packages.sprxlg recoveredValue449 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue450 = recoveredValue449;
                              com.spire.presentation.packages.sprvig recoveredValue452 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue450), (java.lang.Throwable)(recoveredValue444));
                              throw recoveredValue452;
                           }
                           }
                           boolean recoveredValue454 = ((com.spire.presentation.packages.sprwzl)(recoveredValue436)).spr_u203C__u21C7_();
                           joinrecoveredValue455: {
                     if ((recoveredValue454 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue455;
                           } else {
                              if (recoveredValue453 == null) {
                                 
                                 break joinrecoveredValue455;
                              } else {
                                 boolean recoveredValue458 = ((com.spire.presentation.packages.sprbcm)(recoveredValue453)).spr_u2578__u21C7_();
                                 if (!((recoveredValue458 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue463 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue464 = recoveredValue463;
                                    com.spire.presentation.packages.sprvig recoveredValue466 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue464));
                                    throw recoveredValue466;
                                 }
                                 
                                 break joinrecoveredValue455;
                              }
                           }
                           }
                           boolean recoveredValue468 = ((com.spire.presentation.packages.sprwzl)(recoveredValue436)).spr_u322C__u20DD__u21A0_();
                           joinrecoveredValue469: {
                     if ((recoveredValue468 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue469;
                           } else {
                              joinrecoveredValue471: {
                        if (recoveredValue453 == null) {
                                 
                                 break joinrecoveredValue471;
                              } else {
                                 boolean recoveredValue473 = ((com.spire.presentation.packages.sprbcm)(recoveredValue453)).spr_u2578__u21C7_();
                                 if (!((recoveredValue473 ? 1 : 0) != 0)) {
                                    
                                    break joinrecoveredValue471;
                                 }
                                 
                                 break joinrecoveredValue469;
                              }
                              }
                              com.spire.presentation.packages.sprxlg recoveredValue480 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue481 = recoveredValue480;
                              com.spire.presentation.packages.sprvig recoveredValue483 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue481));
                              throw recoveredValue483;
                           }
                           }
                           boolean recoveredValue484 = ((com.spire.presentation.packages.sprwzl)(recoveredValue436)).spr_u2554__u21AE_();
                           if (!((recoveredValue484 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue489 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue490 = recoveredValue489;
                              com.spire.presentation.packages.sprvig recoveredValue492 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue490));
                              throw recoveredValue492;
                           }
                           
                           break joinrecoveredValue433;
                        }
                        }
                        if (!(recoveredValue127 != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue498 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue499 = recoveredValue498;
                           com.spire.presentation.packages.sprvig recoveredValue501 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue499));
                           throw recoveredValue501;
                        }
                        return;
                     } else {
                        java.lang.Object recoveredValue502 = ((java.util.Iterator)(recoveredValue423)).next();
                        java.security.cert.X509CRL recoveredValue503 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue502));
                        java.security.cert.X509CRL recoveredValue504 = recoveredValue503;
                        com.spire.presentation.packages.sprxgf recoveredValue519;
                        tryExitrecoveredValue505: {
                  try {
                           java.lang.String recoveredValue506 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                           com.spire.presentation.packages.sprxgf recoveredValue507 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue504), (java.lang.String)(recoveredValue506));
                           com.spire.presentation.packages.sprxgf recoveredValue508 = recoveredValue507;
                           recoveredValue519 = (com.spire.presentation.packages.sprxgf)(recoveredValue508);
                           break tryExitrecoveredValue505;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue510) {
                           com.spire.presentation.packages.sprxlg recoveredValue515 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue516 = recoveredValue515;
                           com.spire.presentation.packages.sprvig recoveredValue518 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue516), (java.lang.Throwable)(recoveredValue510));
                           throw recoveredValue518;
                        }
                        }
                        boolean recoveredValue520 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue288), (java.lang.Object)(recoveredValue519));
                        if ((recoveredValue520 ? 1 : 0) == 0) {
                           int recoveredValue521 = (int)(recoveredValue408);
                           looprecoveredValue522: while (true) {
                              boolean recoveredValue523 = ((java.util.Iterator)(recoveredValue423)).hasNext();
                              int recoveredValue548;
                              int recoveredValue549;
                              joinrecoveredValue524: {
                        if ((recoveredValue523 ? 1 : 0) == 0) {
                                 recoveredValue548 = (int)(recoveredValue521);
                        recoveredValue549 = (int)(recoveredValue521);
                                 break joinrecoveredValue524;
                              } else {
                                 java.lang.Object recoveredValue526 = ((java.util.Iterator)(recoveredValue423)).next();
                                 java.security.cert.X509CRL recoveredValue527 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue526));
                                 java.security.cert.X509CRL recoveredValue528 = recoveredValue527;
                                 com.spire.presentation.packages.sprxgf recoveredValue543;
                                 tryExitrecoveredValue529: {
                           try {
                                    java.lang.String recoveredValue530 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                    com.spire.presentation.packages.sprxgf recoveredValue531 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue528), (java.lang.String)(recoveredValue530));
                                    com.spire.presentation.packages.sprxgf recoveredValue532 = recoveredValue531;
                                    recoveredValue543 = (com.spire.presentation.packages.sprxgf)(recoveredValue532);
                                    break tryExitrecoveredValue529;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue534) {
                                    com.spire.presentation.packages.sprxlg recoveredValue539 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue540 = recoveredValue539;
                                    com.spire.presentation.packages.sprvig recoveredValue542 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue540), (java.lang.Throwable)(recoveredValue534));
                                    throw recoveredValue542;
                                 }
                                 }
                                 boolean recoveredValue544 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue288), (java.lang.Object)(recoveredValue543));
                                 if ((recoveredValue544 ? 1 : 0) == 0) {
                                    int recoveredValue545 = (int)(recoveredValue521);
                                    recoveredValue521 = recoveredValue545;
                                    continue looprecoveredValue522;
                                 } else {
                                    int recoveredValue546 = 1;
                                    recoveredValue548 = (int)(recoveredValue546);
                        recoveredValue549 = (int)(1);
                                    break joinrecoveredValue524;
                                 }
                              }
                              }
                              if (!(recoveredValue549 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue554 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue555 = recoveredValue554;
                                 com.spire.presentation.packages.sprvig recoveredValue557 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue555));
                                 throw recoveredValue557;
                              }
                              joinrecoveredValue558: {
                        if (recoveredValue288 == null) {
                                 
                                 break joinrecoveredValue558;
                              } else {
                                 com.spire.presentation.packages.sprwzl recoveredValue560 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue288));
                                 com.spire.presentation.packages.sprwzl recoveredValue561 = recoveredValue560;
                                 java.lang.Object recoveredValue562 = null;
                                 com.spire.presentation.packages.sprbcm recoveredValue578;
                                 tryExitrecoveredValue563: {
                           try {
                                    java.lang.String recoveredValue564 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                    com.spire.presentation.packages.sprxgf recoveredValue565 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue564));
                                    com.spire.presentation.packages.sprbcm recoveredValue566 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue565));
                                    com.spire.presentation.packages.sprbcm recoveredValue567 = recoveredValue566;
                                    recoveredValue578 = (com.spire.presentation.packages.sprbcm)(recoveredValue567);
                                    break tryExitrecoveredValue563;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue569) {
                                    com.spire.presentation.packages.sprxlg recoveredValue574 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue575 = recoveredValue574;
                                    com.spire.presentation.packages.sprvig recoveredValue577 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue575), (java.lang.Throwable)(recoveredValue569));
                                    throw recoveredValue577;
                                 }
                                 }
                                 boolean recoveredValue579 = ((com.spire.presentation.packages.sprwzl)(recoveredValue561)).spr_u203C__u21C7_();
                                 joinrecoveredValue580: {
                           if ((recoveredValue579 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue580;
                                 } else {
                                    if (recoveredValue578 == null) {
                                       
                                       break joinrecoveredValue580;
                                    } else {
                                       boolean recoveredValue583 = ((com.spire.presentation.packages.sprbcm)(recoveredValue578)).spr_u2578__u21C7_();
                                       if (!((recoveredValue583 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue588 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue589 = recoveredValue588;
                                          com.spire.presentation.packages.sprvig recoveredValue591 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue589));
                                          throw recoveredValue591;
                                       }
                                       
                                       break joinrecoveredValue580;
                                    }
                                 }
                                 }
                                 boolean recoveredValue593 = ((com.spire.presentation.packages.sprwzl)(recoveredValue561)).spr_u322C__u20DD__u21A0_();
                                 joinrecoveredValue594: {
                           if ((recoveredValue593 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue594;
                                 } else {
                                    joinrecoveredValue596: {
                              if (recoveredValue578 == null) {
                                       
                                       break joinrecoveredValue596;
                                    } else {
                                       boolean recoveredValue598 = ((com.spire.presentation.packages.sprbcm)(recoveredValue578)).spr_u2578__u21C7_();
                                       if (!((recoveredValue598 ? 1 : 0) != 0)) {
                                          
                                          break joinrecoveredValue596;
                                       }
                                       
                                       break joinrecoveredValue594;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxlg recoveredValue605 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue606 = recoveredValue605;
                                    com.spire.presentation.packages.sprvig recoveredValue608 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue606));
                                    throw recoveredValue608;
                                 }
                                 }
                                 boolean recoveredValue609 = ((com.spire.presentation.packages.sprwzl)(recoveredValue561)).spr_u2554__u21AE_();
                                 if (!((recoveredValue609 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue614 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue615 = recoveredValue614;
                                    com.spire.presentation.packages.sprvig recoveredValue617 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue615));
                                    throw recoveredValue617;
                                 }
                                 
                                 break joinrecoveredValue558;
                              }
                              }
                              if (!(recoveredValue127 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue623 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue624 = recoveredValue623;
                                 com.spire.presentation.packages.sprvig recoveredValue626 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue624));
                                 throw recoveredValue626;
                              }
                              return;
                           }
                        } else {
                           int recoveredValue627 = 1;
                           if (!(1 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue632 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue633 = recoveredValue632;
                              com.spire.presentation.packages.sprvig recoveredValue635 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue633));
                              throw recoveredValue635;
                           }
                           joinrecoveredValue636: {
                     if (recoveredValue288 == null) {
                              
                              break joinrecoveredValue636;
                           } else {
                              com.spire.presentation.packages.sprwzl recoveredValue638 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue288));
                              com.spire.presentation.packages.sprwzl recoveredValue639 = recoveredValue638;
                              java.lang.Object recoveredValue640 = null;
                              com.spire.presentation.packages.sprbcm recoveredValue656;
                              tryExitrecoveredValue641: {
                        try {
                                 java.lang.String recoveredValue642 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                 com.spire.presentation.packages.sprxgf recoveredValue643 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue642));
                                 com.spire.presentation.packages.sprbcm recoveredValue644 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue643));
                                 com.spire.presentation.packages.sprbcm recoveredValue645 = recoveredValue644;
                                 recoveredValue656 = (com.spire.presentation.packages.sprbcm)(recoveredValue645);
                                 break tryExitrecoveredValue641;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue647) {
                                 com.spire.presentation.packages.sprxlg recoveredValue652 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue653 = recoveredValue652;
                                 com.spire.presentation.packages.sprvig recoveredValue655 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue653), (java.lang.Throwable)(recoveredValue647));
                                 throw recoveredValue655;
                              }
                              }
                              boolean recoveredValue657 = ((com.spire.presentation.packages.sprwzl)(recoveredValue639)).spr_u203C__u21C7_();
                              joinrecoveredValue658: {
                        if ((recoveredValue657 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue658;
                              } else {
                                 if (recoveredValue656 == null) {
                                    
                                    break joinrecoveredValue658;
                                 } else {
                                    boolean recoveredValue661 = ((com.spire.presentation.packages.sprbcm)(recoveredValue656)).spr_u2578__u21C7_();
                                    if (!((recoveredValue661 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue666 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue667 = recoveredValue666;
                                       com.spire.presentation.packages.sprvig recoveredValue669 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue667));
                                       throw recoveredValue669;
                                    }
                                    
                                    break joinrecoveredValue658;
                                 }
                              }
                              }
                              boolean recoveredValue671 = ((com.spire.presentation.packages.sprwzl)(recoveredValue639)).spr_u322C__u20DD__u21A0_();
                              joinrecoveredValue672: {
                        if ((recoveredValue671 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue672;
                              } else {
                                 joinrecoveredValue674: {
                           if (recoveredValue656 == null) {
                                    
                                    break joinrecoveredValue674;
                                 } else {
                                    boolean recoveredValue676 = ((com.spire.presentation.packages.sprbcm)(recoveredValue656)).spr_u2578__u21C7_();
                                    if (!((recoveredValue676 ? 1 : 0) != 0)) {
                                       
                                       break joinrecoveredValue674;
                                    }
                                    
                                    break joinrecoveredValue672;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxlg recoveredValue683 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue684 = recoveredValue683;
                                 com.spire.presentation.packages.sprvig recoveredValue686 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue684));
                                 throw recoveredValue686;
                              }
                              }
                              boolean recoveredValue687 = ((com.spire.presentation.packages.sprwzl)(recoveredValue639)).spr_u2554__u21AE_();
                              if (!((recoveredValue687 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue692 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue693 = recoveredValue692;
                                 com.spire.presentation.packages.sprvig recoveredValue695 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue693));
                                 throw recoveredValue695;
                              }
                              
                              break joinrecoveredValue636;
                           }
                           }
                           if (!(recoveredValue127 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue701 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue702 = recoveredValue701;
                              com.spire.presentation.packages.sprvig recoveredValue704 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue702));
                              throw recoveredValue704;
                           }
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            javax.security.auth.x500.X500Principal recoveredValue705 = ((java.security.cert.X509Certificate)(arg1)).getIssuerX500Principal();
            javax.security.auth.x500.X500Principal recoveredValue706 = recoveredValue705;
            java.lang.Object recoveredValue707 = null;
            java.util.Iterator recoveredValue708 = ((java.util.Vector)(arg5)).iterator();
            java.util.Iterator recoveredValue709 = recoveredValue708;
            int recoveredValue710 = (int)(recoveredValue127);
            java.security.cert.X509CRL recoveredValue711 = (java.security.cert.X509CRL)(recoveredValue128);
            looprecoveredValue712: while (true) {
               int recoveredValue713 = (int)(recoveredValue710);
               java.security.cert.X509CRL recoveredValue714 = (java.security.cert.X509CRL)(recoveredValue711);
               java.util.Iterator recoveredValue715 = (java.util.Iterator)(recoveredValue709);
               looprecoveredValue716: while (true) {
                  boolean recoveredValue717 = ((java.util.Iterator)(recoveredValue715)).hasNext();
                  int recoveredValue816;
                  java.security.cert.X509CRL recoveredValue817;
                  java.security.cert.X509CRL recoveredValue818;
                  joinrecoveredValue718: {
            if ((recoveredValue717 ? 1 : 0) == 0) {
                     recoveredValue816 = (int)(recoveredValue713);
            recoveredValue817 = (java.security.cert.X509CRL)(recoveredValue714);
            recoveredValue818 = (java.security.cert.X509CRL)(recoveredValue714);
                     break joinrecoveredValue718;
                  } else {
                     int recoveredValue720 = (int)(recoveredValue713);
                     java.security.cert.X509CRL recoveredValue721 = (java.security.cert.X509CRL)(recoveredValue714);
                     java.security.cert.X509CRL recoveredValue794;
                     int recoveredValue795;
                     java.security.cert.X509CRL recoveredValue796;
                     java.security.cert.X509CRL recoveredValue797;
                     java.security.cert.X509CRL recoveredValue798;
                     java.lang.String recoveredValue799;
                     javax.security.auth.x500.X500Principal recoveredValue800;
                     java.util.Date recoveredValue801;
                     java.util.Date recoveredValue802;
                     java.lang.Object[] recoveredValue803;
                     com.spire.presentation.packages.sprxlg recoveredValue804;
                     int recoveredValue805;
                     java.security.cert.X509CRL recoveredValue806;
                     java.security.cert.X509CRL recoveredValue807;
                     tryExitrecoveredValue722: {
               tryExitrecoveredValue723: {
               tryExitrecoveredValue724: {
               tryExitrecoveredValue725: {
               try {
                        java.lang.Object recoveredValue726 = ((java.util.Iterator)(recoveredValue709)).next();
                        java.lang.String recoveredValue727 = (java.lang.String)((java.lang.Object)(recoveredValue726));
                        java.lang.String recoveredValue728 = recoveredValue727;
                        java.security.cert.X509CRL recoveredValue729 = this.spr_u2551__u201C_((java.lang.String)(recoveredValue728));
                        java.security.cert.X509CRL recoveredValue730 = recoveredValue729;
                        if (recoveredValue729 == null) {
                           recoveredValue794 = (java.security.cert.X509CRL)(recoveredValue730);
                           break tryExitrecoveredValue722;
                        } else {
                           javax.security.auth.x500.X500Principal recoveredValue732 = ((java.security.cert.X509CRL)(recoveredValue730)).getIssuerX500Principal();
                           javax.security.auth.x500.X500Principal recoveredValue733 = recoveredValue732;
                           boolean recoveredValue734 = ((javax.security.auth.x500.X500Principal)(recoveredValue706)).equals((java.lang.Object)(recoveredValue733));
                           if ((recoveredValue734 ? 1 : 0) != 0) {
                              java.util.Date recoveredValue735 = ((java.security.cert.X509CRL)(recoveredValue730)).getThisUpdate();
                              java.util.Date recoveredValue736 = recoveredValue735;
                              java.util.Date recoveredValue737 = ((java.security.cert.X509CRL)(recoveredValue730)).getNextUpdate();
                              java.util.Date recoveredValue738 = recoveredValue737;
                              java.lang.Object[] recoveredValue739 = new java.lang.Object[3];
                              com.spire.presentation.packages.sprefg recoveredValue741 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue736));
                              ((java.lang.Object[])(recoveredValue739))[0] = recoveredValue741;
                              com.spire.presentation.packages.sprefg recoveredValue743 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue738));
                              ((java.lang.Object[])(recoveredValue739))[1] = recoveredValue743;
                              com.spire.presentation.packages.sprskg recoveredValue745 = new com.spire.presentation.packages.sprskg((java.lang.Object)(recoveredValue728));
                              ((java.lang.Object[])(recoveredValue739))[2] = recoveredValue745;
                              java.lang.Object[] recoveredValue746 = recoveredValue739;
                              if (recoveredValue738 == null) {
                                 int recoveredValue747 = 1;
                                 recoveredValue720 = (int)(recoveredValue747);
                                 com.spire.presentation.packages.sprxlg recoveredValue752 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bSHPORCjGPOXenj"))))), (java.lang.Object[])(recoveredValue746));
                                 com.spire.presentation.packages.sprxlg recoveredValue753 = recoveredValue752;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue753), (int)(arg6));
                                 java.security.cert.X509CRL recoveredValue754 = recoveredValue730;
                                 recoveredValue721 = (java.security.cert.X509CRL)(recoveredValue754);
                                 recoveredValue805 = (int)(recoveredValue747);
               recoveredValue806 = (java.security.cert.X509CRL)(recoveredValue754);
               recoveredValue807 = (java.security.cert.X509CRL)(recoveredValue754);
                                 break tryExitrecoveredValue725;
                              } else {
                                 boolean recoveredValue756 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue738));
                                 if ((recoveredValue756 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprxlg recoveredValue761 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[[\u001bX\u001cZ\u0010}\u001bB\u0014X\u001cP6f9"))))), (java.lang.Object[])(recoveredValue746));
                                    com.spire.presentation.packages.sprxlg recoveredValue762 = recoveredValue761;
                                    ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue762), (int)(arg6));
                                    recoveredValue798 = (java.security.cert.X509CRL)(recoveredValue730);
               recoveredValue799 = (java.lang.String)(recoveredValue728);
               recoveredValue800 = (javax.security.auth.x500.X500Principal)(recoveredValue733);
               recoveredValue801 = (java.util.Date)(recoveredValue736);
               recoveredValue802 = (java.util.Date)(recoveredValue738);
               recoveredValue803 = (java.lang.Object[])(recoveredValue746);
               recoveredValue804 = (com.spire.presentation.packages.sprxlg)(recoveredValue762);
                                    break tryExitrecoveredValue724;
                                 } else {
                                    int recoveredValue764 = 1;
                                    recoveredValue720 = (int)(recoveredValue764);
                                    com.spire.presentation.packages.sprxlg recoveredValue769 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bSHPORCjGPOXenj"))))), (java.lang.Object[])(recoveredValue746));
                                    com.spire.presentation.packages.sprxlg recoveredValue770 = recoveredValue769;
                                    ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue770), (int)(arg6));
                                    java.security.cert.X509CRL recoveredValue771 = recoveredValue730;
                                    recoveredValue721 = (java.security.cert.X509CRL)(recoveredValue771);
                                    recoveredValue805 = (int)(recoveredValue764);
               recoveredValue806 = (java.security.cert.X509CRL)(recoveredValue771);
               recoveredValue807 = (java.security.cert.X509CRL)(recoveredValue771);
                                    break tryExitrecoveredValue725;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue774;
                              java.lang.String recoveredValue775;
                              java.lang.String recoveredValue776;
                              java.lang.Object[] recoveredValue777;
                              com.spire.presentation.packages.sprckg recoveredValue780;
                              com.spire.presentation.packages.sprckg recoveredValue783;
                              com.spire.presentation.packages.sprskg recoveredValue785;
                              com.spire.presentation.packages.sprxlg recoveredValue786 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue774 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue775 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[[\u001bX\u001cZ\u0010w'x\"F\u001aZ\u0012w4";
                                 recoveredValue776 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue775));
                                 recoveredValue777 = new java.lang.Object[3];
                                 recoveredValue780 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue733)).getName())));
                                 ((java.lang.Object[])(recoveredValue777))[0] = recoveredValue780;
                                 recoveredValue783 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue706)).getName())));
                                 ((java.lang.Object[])(recoveredValue777))[1] = recoveredValue783;
                                 recoveredValue785 = new com.spire.presentation.packages.sprskg((java.lang.Object)(recoveredValue728));
                                 ((java.lang.Object[])(recoveredValue777))[2] = recoveredValue785;
                                 yield (java.lang.String)(recoveredValue774);
                              } }), (java.lang.String)(recoveredValue776), (java.lang.Object[])(recoveredValue777));
                              com.spire.presentation.packages.sprxlg recoveredValue787 = recoveredValue786;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue787), (int)(arg6));
                              recoveredValue795 = (int)(recoveredValue713);
               recoveredValue796 = (java.security.cert.X509CRL)(recoveredValue714);
               recoveredValue797 = (java.security.cert.X509CRL)(recoveredValue730);
                              break tryExitrecoveredValue723;
                           }
                        }
                     } catch (com.spire.presentation.packages.sprvig recoveredValue789) {
                        int recoveredValue790 = recoveredValue720;
                        java.security.cert.X509CRL recoveredValue791 = recoveredValue721;
                        com.spire.presentation.packages.sprxlg recoveredValue792 = ((com.spire.presentation.packages.sprvig)(recoveredValue789)).spr_u2525__u2021_();
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue792), (int)(arg6));
                        recoveredValue795 = (int)(recoveredValue790);
               recoveredValue796 = (java.security.cert.X509CRL)(recoveredValue791);
               recoveredValue797 = (java.security.cert.X509CRL)((java.security.cert.X509CRL)(recoveredValue707));
                        break tryExitrecoveredValue723;
                     }
                     }
                     recoveredValue816 = (int)(recoveredValue805);
            recoveredValue817 = (java.security.cert.X509CRL)(recoveredValue806);
            recoveredValue818 = (java.security.cert.X509CRL)(recoveredValue807);
                     break joinrecoveredValue718;
               
                     }
                     int recoveredValue809 = (int)(recoveredValue713);
                     java.security.cert.X509CRL recoveredValue810 = (java.security.cert.X509CRL)(recoveredValue714);
                     recoveredValue710 = recoveredValue809;
                     recoveredValue711 = recoveredValue810;
                     continue looprecoveredValue712;
               
                     }
                     int recoveredValue811 = (int)(recoveredValue795);
                     java.security.cert.X509CRL recoveredValue812 = (java.security.cert.X509CRL)(recoveredValue796);
                     java.util.Iterator recoveredValue813 = (java.util.Iterator)(recoveredValue709);
                     recoveredValue713 = recoveredValue811;
                     recoveredValue714 = recoveredValue812;
                     recoveredValue715 = recoveredValue813;
                     continue looprecoveredValue716;
               
                     }
                     int recoveredValue814 = (int)(recoveredValue713);
                     java.security.cert.X509CRL recoveredValue815 = (java.security.cert.X509CRL)(recoveredValue714);
                     recoveredValue710 = recoveredValue814;
                     recoveredValue711 = recoveredValue815;
                     continue looprecoveredValue712;
                  }
                  }
                  if (recoveredValue818 == null) {
                     if (!(recoveredValue816 != 0)) {
                        com.spire.presentation.packages.sprxlg recoveredValue823 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue824 = recoveredValue823;
                        com.spire.presentation.packages.sprvig recoveredValue826 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue824));
                        throw recoveredValue826;
                     }
                     return;
                  } else {
                     joinrecoveredValue827: {
               if (arg3 == null) {
                        
                        break joinrecoveredValue827;
                     } else {
                        boolean[] recoveredValue829 = ((java.security.cert.X509Certificate)(arg3)).getKeyUsage();
                        boolean[] recoveredValue830 = recoveredValue829;
                        if (recoveredValue829 == null) {
                           
                           break joinrecoveredValue827;
                        } else {
                           int recoveredValue832 = recoveredValue830.length;
                           if (recoveredValue832 <= 6) {
                              com.spire.presentation.packages.sprxlg recoveredValue837 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue838 = recoveredValue837;
                              com.spire.presentation.packages.sprvig recoveredValue840 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue838));
                              throw recoveredValue840;
                           } else {
                              boolean recoveredValue841 = recoveredValue830[6];
                              if (!((recoveredValue841 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue846 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue847 = recoveredValue846;
                                 com.spire.presentation.packages.sprvig recoveredValue849 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue847));
                                 throw recoveredValue849;
                              }
                              
                              break joinrecoveredValue827;
                           }
                        }
                     }
                     }
                     if (arg4 == null) {
                        com.spire.presentation.packages.sprxlg recoveredValue855 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPhSoOUICNvIDPO_mY_"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue856 = recoveredValue855;
                        com.spire.presentation.packages.sprvig recoveredValue858 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue856));
                        throw recoveredValue858;
                     } else {
                        tryExitrecoveredValue859: {
                  try {
                           java.lang.String recoveredValue860 = "BC";
                           ((java.security.cert.X509CRL)(recoveredValue817)).verify((java.security.PublicKey)(arg4), (java.lang.String)(recoveredValue860));
                           
                           break tryExitrecoveredValue859;
                        } catch (java.lang.Exception recoveredValue862) {
                           com.spire.presentation.packages.sprxlg recoveredValue867 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019b\u0010F\u001cR\fr\u0014]\u0019Q\u0011"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue868 = recoveredValue867;
                           com.spire.presentation.packages.sprvig recoveredValue870 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue868), (java.lang.Throwable)(recoveredValue862));
                           throw recoveredValue870;
                        }
                        }
                        java.math.BigInteger recoveredValue871 = ((java.security.cert.X509Certificate)(arg1)).getSerialNumber();
                        java.security.cert.X509CRLEntry recoveredValue872 = ((java.security.cert.X509CRL)(recoveredValue817)).getRevokedCertificate((java.math.BigInteger)(recoveredValue871));
                        java.security.cert.X509CRLEntry recoveredValue873 = recoveredValue872;
                        java.lang.Object recoveredValue946;
                        joinrecoveredValue874: {
                  if (recoveredValue872 == null) {
                           com.spire.presentation.packages.sprxlg recoveredValue879 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRIHtYPSMYB"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue880 = recoveredValue879;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue880), (int)(arg6));
                           recoveredValue946 = (java.lang.Object)(recoveredValue880);
                           break joinrecoveredValue874;
                        } else {
                           java.lang.Object recoveredValue882 = null;
                           boolean recoveredValue883 = ((java.security.cert.X509CRLEntry)(recoveredValue873)).hasExtensions();
                           java.lang.String recoveredValue909;
                           joinrecoveredValue884: {
                     if ((recoveredValue883 ? 1 : 0) == 0) {
                              recoveredValue909 = (java.lang.String)((java.lang.String)(recoveredValue882));
                              break joinrecoveredValue884;
                           } else {
                              com.spire.presentation.packages.sprqvg recoveredValue902;
                              tryExitrecoveredValue886: {
                        try {
                                 com.spire.presentation.packages.sprlem recoveredValue887 = com.spire.presentation.packages.sprrdm.spr_u222E_;
                                 java.lang.String recoveredValue888 = ((com.spire.presentation.packages.sprlem)(recoveredValue887)).spr_u2539__u2018_();
                                 com.spire.presentation.packages.sprxgf recoveredValue889 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue873), (java.lang.String)(recoveredValue888));
                                 com.spire.presentation.packages.sprqvg recoveredValue890 = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue889));
                                 com.spire.presentation.packages.sprqvg recoveredValue891 = recoveredValue890;
                                 recoveredValue902 = (com.spire.presentation.packages.sprqvg)(recoveredValue891);
                                 break tryExitrecoveredValue886;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue893) {
                                 com.spire.presentation.packages.sprxlg recoveredValue898 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019f\u0010U\u0006[\u001bq\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue899 = recoveredValue898;
                                 com.spire.presentation.packages.sprvig recoveredValue901 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue899), (java.lang.Throwable)(recoveredValue893));
                                 throw recoveredValue901;
                              }
                              }
                              if (recoveredValue902 == null) {
                                 recoveredValue909 = (java.lang.String)((java.lang.String)(recoveredValue882));
                                 break joinrecoveredValue884;
                              } else {
                                 java.lang.String[] recoveredValue904 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                                 int recoveredValue905 = ((com.spire.presentation.packages.sprqvg)(recoveredValue902)).spr_u2122__u232E_();
                                 java.lang.String recoveredValue906 = recoveredValue904[recoveredValue905];
                                 java.lang.String recoveredValue907 = recoveredValue906;
                                 recoveredValue909 = (java.lang.String)(recoveredValue907);
                                 break joinrecoveredValue884;
                              }
                           }
                           }
                           java.lang.String recoveredValue916;
                           joinrecoveredValue910: {
                     if (recoveredValue909 != null) {
                              recoveredValue916 = (java.lang.String)(recoveredValue909);
                              break joinrecoveredValue910;
                           } else {
                              java.lang.String[] recoveredValue912 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                              java.lang.String recoveredValue913 = recoveredValue912[7];
                              java.lang.String recoveredValue914 = recoveredValue913;
                              recoveredValue916 = (java.lang.String)(recoveredValue914);
                              break joinrecoveredValue910;
                           }
                           }
                           com.spire.presentation.packages.sprpgg recoveredValue919 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)(recoveredValue916));
                           com.spire.presentation.packages.sprpgg recoveredValue920 = recoveredValue919;
                           java.util.Date recoveredValue921 = ((java.security.cert.X509CRLEntry)(recoveredValue873)).getRevocationDate();
                           boolean recoveredValue922 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue921));
                           if (!((recoveredValue922 ? 1 : 0) != 0)) {
                              java.lang.String recoveredValue924;
                              java.lang.String recoveredValue925;
                              java.lang.String recoveredValue926;
                              java.lang.Object[] recoveredValue927;
                              com.spire.presentation.packages.sprefg recoveredValue930;
                              com.spire.presentation.packages.sprxlg recoveredValue931 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue924 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue925 = "\u007fCNRlGHNnCJOYQYT\u0012EYTHtYPSMYB";
                                 recoveredValue926 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue925));
                                 recoveredValue927 = new java.lang.Object[2];
                                 recoveredValue930 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue873)).getRevocationDate())));
                                 ((java.lang.Object[])(recoveredValue927))[0] = recoveredValue930;
                                 ((java.lang.Object[])(recoveredValue927))[1] = recoveredValue920;
                                 yield (java.lang.String)(recoveredValue924);
                              } }), (java.lang.String)(recoveredValue926), (java.lang.Object[])(recoveredValue927));
                              com.spire.presentation.packages.sprxlg recoveredValue932 = recoveredValue931;
                              com.spire.presentation.packages.sprvig recoveredValue934 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue932));
                              throw recoveredValue934;
                           }
                           java.lang.String recoveredValue936;
                           java.lang.String recoveredValue937;
                           java.lang.String recoveredValue938;
                           java.lang.Object[] recoveredValue939;
                           com.spire.presentation.packages.sprefg recoveredValue942;
                           com.spire.presentation.packages.sprxlg recoveredValue943 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                              recoveredValue936 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                              recoveredValue937 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[F\u0010B\u001a_\u0010P4R\u0001Q\u0007b\u0014X\u001cP\u0014@\u001c[\u001b";
                              recoveredValue938 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue937));
                              recoveredValue939 = new java.lang.Object[2];
                              recoveredValue942 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue873)).getRevocationDate())));
                              ((java.lang.Object[])(recoveredValue939))[0] = recoveredValue942;
                              ((java.lang.Object[])(recoveredValue939))[1] = recoveredValue920;
                              yield (java.lang.String)(recoveredValue936);
                           } }), (java.lang.String)(recoveredValue938), (java.lang.Object[])(recoveredValue939));
                           com.spire.presentation.packages.sprxlg recoveredValue944 = recoveredValue943;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue944), (int)(arg6));
                           recoveredValue946 = (java.lang.Object)(recoveredValue916);
                           break joinrecoveredValue874;
                        }
                        }
                        java.util.Date recoveredValue947 = ((java.security.cert.X509CRL)(recoveredValue817)).getNextUpdate();
                        java.util.Date recoveredValue948 = recoveredValue947;
                        joinrecoveredValue949: {
                  if (recoveredValue947 == null) {
                           
                           break joinrecoveredValue949;
                        } else {
                           boolean recoveredValue951 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue948));
                           if ((recoveredValue951 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue949;
                           } else {
                              java.lang.String recoveredValue954;
                              java.lang.String recoveredValue955;
                              java.lang.String recoveredValue956;
                              java.lang.Object[] recoveredValue957;
                              com.spire.presentation.packages.sprefg recoveredValue959;
                              com.spire.presentation.packages.sprxlg recoveredValue960 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue954 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue955 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X D\u0011U\u0001Q4B\u0014]\u0019U\u0017X\u0010";
                                 recoveredValue956 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue955));
                                 recoveredValue957 = new java.lang.Object[1];
                                 recoveredValue959 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue948));
                                 ((java.lang.Object[])(recoveredValue957))[0] = recoveredValue959;
                                 yield (java.lang.String)(recoveredValue954);
                              } }), (java.lang.String)(recoveredValue956), (java.lang.Object[])(recoveredValue957));
                              com.spire.presentation.packages.sprxlg recoveredValue961 = recoveredValue960;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue961), (int)(arg6));
                              
                              break joinrecoveredValue949;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprxgf recoveredValue977;
                        tryExitrecoveredValue963: {
                  try {
                           java.lang.String recoveredValue964 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                           com.spire.presentation.packages.sprxgf recoveredValue965 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue817), (java.lang.String)(recoveredValue964));
                           com.spire.presentation.packages.sprxgf recoveredValue966 = recoveredValue965;
                           recoveredValue977 = (com.spire.presentation.packages.sprxgf)(recoveredValue966);
                           break tryExitrecoveredValue963;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue968) {
                           com.spire.presentation.packages.sprxlg recoveredValue973 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012BUUHTlRy^HcNTST"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue974 = recoveredValue973;
                           com.spire.presentation.packages.sprvig recoveredValue976 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue974));
                           throw recoveredValue976;
                        }
                        }
                        com.spire.presentation.packages.sprxgf recoveredValue992;
                        tryExitrecoveredValue978: {
                  try {
                           java.lang.String recoveredValue979 = com.spire.presentation.packages.sprnjg.spr_u201D_;
                           com.spire.presentation.packages.sprxgf recoveredValue980 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue817), (java.lang.String)(recoveredValue979));
                           com.spire.presentation.packages.sprxgf recoveredValue981 = recoveredValue980;
                           recoveredValue992 = (com.spire.presentation.packages.sprxgf)(recoveredValue981);
                           break tryExitrecoveredValue978;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue983) {
                           com.spire.presentation.packages.sprxlg recoveredValue988 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[P\u0010X\u0001U6F\u0019q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue989 = recoveredValue988;
                           com.spire.presentation.packages.sprvig recoveredValue991 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue989));
                           throw recoveredValue991;
                        }
                        }
                        if (recoveredValue992 == null) {
                           joinrecoveredValue993: {
                     if (recoveredValue977 == null) {
                              
                              break joinrecoveredValue993;
                           } else {
                              com.spire.presentation.packages.sprwzl recoveredValue995 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue977));
                              com.spire.presentation.packages.sprwzl recoveredValue996 = recoveredValue995;
                              java.lang.Object recoveredValue997 = null;
                              com.spire.presentation.packages.sprbcm recoveredValue1013;
                              tryExitrecoveredValue998: {
                        try {
                                 java.lang.String recoveredValue999 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                 com.spire.presentation.packages.sprxgf recoveredValue1000 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue999));
                                 com.spire.presentation.packages.sprbcm recoveredValue1001 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1000));
                                 com.spire.presentation.packages.sprbcm recoveredValue1002 = recoveredValue1001;
                                 recoveredValue1013 = (com.spire.presentation.packages.sprbcm)(recoveredValue1002);
                                 break tryExitrecoveredValue998;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue1004) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1009 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1010 = recoveredValue1009;
                                 com.spire.presentation.packages.sprvig recoveredValue1012 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1010), (java.lang.Throwable)(recoveredValue1004));
                                 throw recoveredValue1012;
                              }
                              }
                              boolean recoveredValue1014 = ((com.spire.presentation.packages.sprwzl)(recoveredValue996)).spr_u203C__u21C7_();
                              joinrecoveredValue1015: {
                        if ((recoveredValue1014 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue1015;
                              } else {
                                 if (recoveredValue1013 == null) {
                                    
                                    break joinrecoveredValue1015;
                                 } else {
                                    boolean recoveredValue1018 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1013)).spr_u2578__u21C7_();
                                    if (!((recoveredValue1018 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1023 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1024 = recoveredValue1023;
                                       com.spire.presentation.packages.sprvig recoveredValue1026 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1024));
                                       throw recoveredValue1026;
                                    }
                                    
                                    break joinrecoveredValue1015;
                                 }
                              }
                              }
                              boolean recoveredValue1028 = ((com.spire.presentation.packages.sprwzl)(recoveredValue996)).spr_u322C__u20DD__u21A0_();
                              joinrecoveredValue1029: {
                        if ((recoveredValue1028 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue1029;
                              } else {
                                 joinrecoveredValue1031: {
                           if (recoveredValue1013 == null) {
                                    
                                    break joinrecoveredValue1031;
                                 } else {
                                    boolean recoveredValue1033 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1013)).spr_u2578__u21C7_();
                                    if (!((recoveredValue1033 ? 1 : 0) != 0)) {
                                       
                                       break joinrecoveredValue1031;
                                    }
                                    
                                    break joinrecoveredValue1029;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxlg recoveredValue1040 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1041 = recoveredValue1040;
                                 com.spire.presentation.packages.sprvig recoveredValue1043 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1041));
                                 throw recoveredValue1043;
                              }
                              }
                              boolean recoveredValue1044 = ((com.spire.presentation.packages.sprwzl)(recoveredValue996)).spr_u2554__u21AE_();
                              if (!((recoveredValue1044 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1049 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1050 = recoveredValue1049;
                                 com.spire.presentation.packages.sprvig recoveredValue1052 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1050));
                                 throw recoveredValue1052;
                              }
                              
                              break joinrecoveredValue993;
                           }
                           }
                           if (!(recoveredValue816 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue1058 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1059 = recoveredValue1058;
                              com.spire.presentation.packages.sprvig recoveredValue1061 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1059));
                              throw recoveredValue1061;
                           }
                           return;
                        } else {
                           com.spire.presentation.packages.sprwng recoveredValue1063 = new com.spire.presentation.packages.sprwng();
                           com.spire.presentation.packages.sprwng recoveredValue1064 = recoveredValue1063;
                           tryExitrecoveredValue1065: {
                     try {
                              javax.security.auth.x500.X500Principal recoveredValue1066 = com.spire.presentation.packages.sprvfg.spr_u2550__u201C_((java.security.cert.X509CRL)(recoveredValue817));
                              byte[] recoveredValue1067 = ((javax.security.auth.x500.X500Principal)(recoveredValue1066)).getEncoded();
                              ((com.spire.presentation.packages.sprwng)(recoveredValue1064)).addIssuerName((byte[])(recoveredValue1067));
                              
                              break tryExitrecoveredValue1065;
                           } catch (java.io.IOException recoveredValue1069) {
                              com.spire.presentation.packages.sprxlg recoveredValue1074 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPoOUICNcDEYVHOSH"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1075 = recoveredValue1074;
                              com.spire.presentation.packages.sprvig recoveredValue1077 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1075), (java.lang.Throwable)(recoveredValue1069));
                              throw recoveredValue1077;
                           }
                           }
                           com.spire.presentation.packages.sprktm recoveredValue1078 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue992));
                           java.math.BigInteger recoveredValue1079 = ((com.spire.presentation.packages.sprktm)(recoveredValue1078)).spr_u322C__u20DD__u21C6_();
                           ((com.spire.presentation.packages.sprwng)(recoveredValue1064)).setMinCRLNumber((java.math.BigInteger)(recoveredValue1079));
                           tryExitrecoveredValue1080: {
                     try {
                              java.lang.String recoveredValue1081 = com.spire.presentation.packages.sprnjg.spr_u00A7_;
                              com.spire.presentation.packages.sprxgf recoveredValue1082 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue817), (java.lang.String)(recoveredValue1081));
                              com.spire.presentation.packages.sprktm recoveredValue1083 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1082));
                              java.math.BigInteger recoveredValue1084 = ((com.spire.presentation.packages.sprktm)(recoveredValue1083)).spr_u322C__u20DD__u21C6_();
                              java.math.BigInteger recoveredValue1085 = java.math.BigInteger.valueOf((long)(1L));
                              java.math.BigInteger recoveredValue1086 = ((java.math.BigInteger)(recoveredValue1084)).subtract((java.math.BigInteger)(recoveredValue1085));
                              ((com.spire.presentation.packages.sprwng)(recoveredValue1064)).setMaxCRLNumber((java.math.BigInteger)(recoveredValue1086));
                              
                              break tryExitrecoveredValue1080;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue1088) {
                              com.spire.presentation.packages.sprxlg recoveredValue1093 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X;V\u0007q\r@0F\u0007[\u0007"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1094 = recoveredValue1093;
                              com.spire.presentation.packages.sprvig recoveredValue1096 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1094), (java.lang.Throwable)(recoveredValue1088));
                              throw recoveredValue1096;
                           }
                           }
                           int recoveredValue1097 = 0;
                           java.util.Iterator recoveredValue1112;
                           tryExitrecoveredValue1098: {
                     try {
                              java.util.Set recoveredValue1099 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue1064), (java.security.cert.PKIXParameters)(arg0));
                              java.util.Iterator recoveredValue1100 = ((java.util.Set)(recoveredValue1099)).iterator();
                              java.util.Iterator recoveredValue1101 = recoveredValue1100;
                              recoveredValue1112 = (java.util.Iterator)(recoveredValue1101);
                              break tryExitrecoveredValue1098;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue1103) {
                              com.spire.presentation.packages.sprxlg recoveredValue1108 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPcDRNG_RUIRcNTST"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1109 = recoveredValue1108;
                              com.spire.presentation.packages.sprvig recoveredValue1111 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1109), (java.lang.Throwable)(recoveredValue1103));
                              throw recoveredValue1111;
                           }
                           }
                           boolean recoveredValue1113 = ((java.util.Iterator)(recoveredValue1112)).hasNext();
                           if ((recoveredValue1113 ? 1 : 0) == 0) {
                              if (!(recoveredValue1097 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1118 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1119 = recoveredValue1118;
                                 com.spire.presentation.packages.sprvig recoveredValue1121 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1119));
                                 throw recoveredValue1121;
                              }
                              joinrecoveredValue1122: {
                        if (recoveredValue977 == null) {
                                 
                                 break joinrecoveredValue1122;
                              } else {
                                 com.spire.presentation.packages.sprwzl recoveredValue1124 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue977));
                                 com.spire.presentation.packages.sprwzl recoveredValue1125 = recoveredValue1124;
                                 java.lang.Object recoveredValue1126 = null;
                                 com.spire.presentation.packages.sprbcm recoveredValue1142;
                                 tryExitrecoveredValue1127: {
                           try {
                                    java.lang.String recoveredValue1128 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                    com.spire.presentation.packages.sprxgf recoveredValue1129 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1128));
                                    com.spire.presentation.packages.sprbcm recoveredValue1130 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1129));
                                    com.spire.presentation.packages.sprbcm recoveredValue1131 = recoveredValue1130;
                                    recoveredValue1142 = (com.spire.presentation.packages.sprbcm)(recoveredValue1131);
                                    break tryExitrecoveredValue1127;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue1133) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1138 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1139 = recoveredValue1138;
                                    com.spire.presentation.packages.sprvig recoveredValue1141 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1139), (java.lang.Throwable)(recoveredValue1133));
                                    throw recoveredValue1141;
                                 }
                                 }
                                 boolean recoveredValue1143 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1125)).spr_u203C__u21C7_();
                                 joinrecoveredValue1144: {
                           if ((recoveredValue1143 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue1144;
                                 } else {
                                    if (recoveredValue1142 == null) {
                                       
                                       break joinrecoveredValue1144;
                                    } else {
                                       boolean recoveredValue1147 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1142)).spr_u2578__u21C7_();
                                       if (!((recoveredValue1147 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1152 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1153 = recoveredValue1152;
                                          com.spire.presentation.packages.sprvig recoveredValue1155 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1153));
                                          throw recoveredValue1155;
                                       }
                                       
                                       break joinrecoveredValue1144;
                                    }
                                 }
                                 }
                                 boolean recoveredValue1157 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1125)).spr_u322C__u20DD__u21A0_();
                                 joinrecoveredValue1158: {
                           if ((recoveredValue1157 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue1158;
                                 } else {
                                    joinrecoveredValue1160: {
                              if (recoveredValue1142 == null) {
                                       
                                       break joinrecoveredValue1160;
                                    } else {
                                       boolean recoveredValue1162 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1142)).spr_u2578__u21C7_();
                                       if (!((recoveredValue1162 ? 1 : 0) != 0)) {
                                          
                                          break joinrecoveredValue1160;
                                       }
                                       
                                       break joinrecoveredValue1158;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxlg recoveredValue1169 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1170 = recoveredValue1169;
                                    com.spire.presentation.packages.sprvig recoveredValue1172 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1170));
                                    throw recoveredValue1172;
                                 }
                                 }
                                 boolean recoveredValue1173 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1125)).spr_u2554__u21AE_();
                                 if (!((recoveredValue1173 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1178 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1179 = recoveredValue1178;
                                    com.spire.presentation.packages.sprvig recoveredValue1181 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1179));
                                    throw recoveredValue1181;
                                 }
                                 
                                 break joinrecoveredValue1122;
                              }
                              }
                              if (!(recoveredValue816 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1187 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1188 = recoveredValue1187;
                                 com.spire.presentation.packages.sprvig recoveredValue1190 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1188));
                                 throw recoveredValue1190;
                              }
                              return;
                           } else {
                              java.lang.Object recoveredValue1191 = ((java.util.Iterator)(recoveredValue1112)).next();
                              java.security.cert.X509CRL recoveredValue1192 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue1191));
                              java.security.cert.X509CRL recoveredValue1193 = recoveredValue1192;
                              com.spire.presentation.packages.sprxgf recoveredValue1208;
                              tryExitrecoveredValue1194: {
                        try {
                                 java.lang.String recoveredValue1195 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                 com.spire.presentation.packages.sprxgf recoveredValue1196 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1193), (java.lang.String)(recoveredValue1195));
                                 com.spire.presentation.packages.sprxgf recoveredValue1197 = recoveredValue1196;
                                 recoveredValue1208 = (com.spire.presentation.packages.sprxgf)(recoveredValue1197);
                                 break tryExitrecoveredValue1194;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue1199) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1204 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1205 = recoveredValue1204;
                                 com.spire.presentation.packages.sprvig recoveredValue1207 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1205), (java.lang.Throwable)(recoveredValue1199));
                                 throw recoveredValue1207;
                              }
                              }
                              boolean recoveredValue1209 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue977), (java.lang.Object)(recoveredValue1208));
                              if ((recoveredValue1209 ? 1 : 0) == 0) {
                                 int recoveredValue1210 = (int)(recoveredValue1097);
                                 looprecoveredValue1211: while (true) {
                                    boolean recoveredValue1212 = ((java.util.Iterator)(recoveredValue1112)).hasNext();
                                    int recoveredValue1237;
                                    int recoveredValue1238;
                                    joinrecoveredValue1213: {
                              if ((recoveredValue1212 ? 1 : 0) == 0) {
                                       recoveredValue1237 = (int)(recoveredValue1210);
                              recoveredValue1238 = (int)(recoveredValue1210);
                                       break joinrecoveredValue1213;
                                    } else {
                                       java.lang.Object recoveredValue1215 = ((java.util.Iterator)(recoveredValue1112)).next();
                                       java.security.cert.X509CRL recoveredValue1216 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue1215));
                                       java.security.cert.X509CRL recoveredValue1217 = recoveredValue1216;
                                       com.spire.presentation.packages.sprxgf recoveredValue1232;
                                       tryExitrecoveredValue1218: {
                                 try {
                                          java.lang.String recoveredValue1219 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                          com.spire.presentation.packages.sprxgf recoveredValue1220 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1217), (java.lang.String)(recoveredValue1219));
                                          com.spire.presentation.packages.sprxgf recoveredValue1221 = recoveredValue1220;
                                          recoveredValue1232 = (com.spire.presentation.packages.sprxgf)(recoveredValue1221);
                                          break tryExitrecoveredValue1218;
                                       } catch (com.spire.presentation.packages.sprglg recoveredValue1223) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1228 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1229 = recoveredValue1228;
                                          com.spire.presentation.packages.sprvig recoveredValue1231 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1229), (java.lang.Throwable)(recoveredValue1223));
                                          throw recoveredValue1231;
                                       }
                                       }
                                       boolean recoveredValue1233 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue977), (java.lang.Object)(recoveredValue1232));
                                       if ((recoveredValue1233 ? 1 : 0) == 0) {
                                          int recoveredValue1234 = (int)(recoveredValue1210);
                                          recoveredValue1210 = recoveredValue1234;
                                          continue looprecoveredValue1211;
                                       } else {
                                          int recoveredValue1235 = 1;
                                          recoveredValue1237 = (int)(recoveredValue1235);
                              recoveredValue1238 = (int)(1);
                                          break joinrecoveredValue1213;
                                       }
                                    }
                                    }
                                    if (!(recoveredValue1238 != 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1243 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1244 = recoveredValue1243;
                                       com.spire.presentation.packages.sprvig recoveredValue1246 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1244));
                                       throw recoveredValue1246;
                                    }
                                    joinrecoveredValue1247: {
                              if (recoveredValue977 == null) {
                                       
                                       break joinrecoveredValue1247;
                                    } else {
                                       com.spire.presentation.packages.sprwzl recoveredValue1249 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue977));
                                       com.spire.presentation.packages.sprwzl recoveredValue1250 = recoveredValue1249;
                                       java.lang.Object recoveredValue1251 = null;
                                       com.spire.presentation.packages.sprbcm recoveredValue1267;
                                       tryExitrecoveredValue1252: {
                                 try {
                                          java.lang.String recoveredValue1253 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                          com.spire.presentation.packages.sprxgf recoveredValue1254 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1253));
                                          com.spire.presentation.packages.sprbcm recoveredValue1255 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1254));
                                          com.spire.presentation.packages.sprbcm recoveredValue1256 = recoveredValue1255;
                                          recoveredValue1267 = (com.spire.presentation.packages.sprbcm)(recoveredValue1256);
                                          break tryExitrecoveredValue1252;
                                       } catch (com.spire.presentation.packages.sprglg recoveredValue1258) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1263 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1264 = recoveredValue1263;
                                          com.spire.presentation.packages.sprvig recoveredValue1266 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1264), (java.lang.Throwable)(recoveredValue1258));
                                          throw recoveredValue1266;
                                       }
                                       }
                                       boolean recoveredValue1268 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1250)).spr_u203C__u21C7_();
                                       joinrecoveredValue1269: {
                                 if ((recoveredValue1268 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue1269;
                                       } else {
                                          if (recoveredValue1267 == null) {
                                             
                                             break joinrecoveredValue1269;
                                          } else {
                                             boolean recoveredValue1272 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1267)).spr_u2578__u21C7_();
                                             if (!((recoveredValue1272 ? 1 : 0) == 0)) {
                                                com.spire.presentation.packages.sprxlg recoveredValue1277 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                                com.spire.presentation.packages.sprxlg recoveredValue1278 = recoveredValue1277;
                                                com.spire.presentation.packages.sprvig recoveredValue1280 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1278));
                                                throw recoveredValue1280;
                                             }
                                             
                                             break joinrecoveredValue1269;
                                          }
                                       }
                                       }
                                       boolean recoveredValue1282 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1250)).spr_u322C__u20DD__u21A0_();
                                       joinrecoveredValue1283: {
                                 if ((recoveredValue1282 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue1283;
                                       } else {
                                          joinrecoveredValue1285: {
                                    if (recoveredValue1267 == null) {
                                             
                                             break joinrecoveredValue1285;
                                          } else {
                                             boolean recoveredValue1287 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1267)).spr_u2578__u21C7_();
                                             if (!((recoveredValue1287 ? 1 : 0) != 0)) {
                                                
                                                break joinrecoveredValue1285;
                                             }
                                             
                                             break joinrecoveredValue1283;
                                          }
                                          }
                                          com.spire.presentation.packages.sprxlg recoveredValue1294 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1295 = recoveredValue1294;
                                          com.spire.presentation.packages.sprvig recoveredValue1297 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1295));
                                          throw recoveredValue1297;
                                       }
                                       }
                                       boolean recoveredValue1298 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1250)).spr_u2554__u21AE_();
                                       if (!((recoveredValue1298 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1303 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1304 = recoveredValue1303;
                                          com.spire.presentation.packages.sprvig recoveredValue1306 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1304));
                                          throw recoveredValue1306;
                                       }
                                       
                                       break joinrecoveredValue1247;
                                    }
                                    }
                                    if (!(recoveredValue816 != 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1312 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1313 = recoveredValue1312;
                                       com.spire.presentation.packages.sprvig recoveredValue1315 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1313));
                                       throw recoveredValue1315;
                                    }
                                    return;
                                 }
                              } else {
                                 int recoveredValue1316 = 1;
                                 if (!(1 != 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1321 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1322 = recoveredValue1321;
                                    com.spire.presentation.packages.sprvig recoveredValue1324 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1322));
                                    throw recoveredValue1324;
                                 }
                                 joinrecoveredValue1325: {
                           if (recoveredValue977 == null) {
                                    
                                    break joinrecoveredValue1325;
                                 } else {
                                    com.spire.presentation.packages.sprwzl recoveredValue1327 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue977));
                                    com.spire.presentation.packages.sprwzl recoveredValue1328 = recoveredValue1327;
                                    java.lang.Object recoveredValue1329 = null;
                                    com.spire.presentation.packages.sprbcm recoveredValue1345;
                                    tryExitrecoveredValue1330: {
                              try {
                                       java.lang.String recoveredValue1331 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                       com.spire.presentation.packages.sprxgf recoveredValue1332 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1331));
                                       com.spire.presentation.packages.sprbcm recoveredValue1333 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1332));
                                       com.spire.presentation.packages.sprbcm recoveredValue1334 = recoveredValue1333;
                                       recoveredValue1345 = (com.spire.presentation.packages.sprbcm)(recoveredValue1334);
                                       break tryExitrecoveredValue1330;
                                    } catch (com.spire.presentation.packages.sprglg recoveredValue1336) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1341 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1342 = recoveredValue1341;
                                       com.spire.presentation.packages.sprvig recoveredValue1344 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1342), (java.lang.Throwable)(recoveredValue1336));
                                       throw recoveredValue1344;
                                    }
                                    }
                                    boolean recoveredValue1346 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1328)).spr_u203C__u21C7_();
                                    joinrecoveredValue1347: {
                              if ((recoveredValue1346 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue1347;
                                    } else {
                                       if (recoveredValue1345 == null) {
                                          
                                          break joinrecoveredValue1347;
                                       } else {
                                          boolean recoveredValue1350 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1345)).spr_u2578__u21C7_();
                                          if (!((recoveredValue1350 ? 1 : 0) == 0)) {
                                             com.spire.presentation.packages.sprxlg recoveredValue1355 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                             com.spire.presentation.packages.sprxlg recoveredValue1356 = recoveredValue1355;
                                             com.spire.presentation.packages.sprvig recoveredValue1358 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1356));
                                             throw recoveredValue1358;
                                          }
                                          
                                          break joinrecoveredValue1347;
                                       }
                                    }
                                    }
                                    boolean recoveredValue1360 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1328)).spr_u322C__u20DD__u21A0_();
                                    joinrecoveredValue1361: {
                              if ((recoveredValue1360 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue1361;
                                    } else {
                                       joinrecoveredValue1363: {
                                 if (recoveredValue1345 == null) {
                                          
                                          break joinrecoveredValue1363;
                                       } else {
                                          boolean recoveredValue1365 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1345)).spr_u2578__u21C7_();
                                          if (!((recoveredValue1365 ? 1 : 0) != 0)) {
                                             
                                             break joinrecoveredValue1363;
                                          }
                                          
                                          break joinrecoveredValue1361;
                                       }
                                       }
                                       com.spire.presentation.packages.sprxlg recoveredValue1372 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1373 = recoveredValue1372;
                                       com.spire.presentation.packages.sprvig recoveredValue1375 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1373));
                                       throw recoveredValue1375;
                                    }
                                    }
                                    boolean recoveredValue1376 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1328)).spr_u2554__u21AE_();
                                    if (!((recoveredValue1376 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1381 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1382 = recoveredValue1381;
                                       com.spire.presentation.packages.sprvig recoveredValue1384 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1382));
                                       throw recoveredValue1384;
                                    }
                                    
                                    break joinrecoveredValue1325;
                                 }
                                 }
                                 if (!(recoveredValue816 != 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1390 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1391 = recoveredValue1390;
                                    com.spire.presentation.packages.sprvig recoveredValue1393 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1391));
                                    throw recoveredValue1393;
                                 }
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      }
      int recoveredValue1394 = 0;
      java.lang.Object recoveredValue1395 = null;
      int recoveredValue1396 = (int)(recoveredValue1394);
      java.security.cert.X509CRL recoveredValue1397 = (java.security.cert.X509CRL)((java.security.cert.X509CRL)(recoveredValue1395));
      java.util.Iterator recoveredValue1398 = (java.util.Iterator)(recoveredValue76);
      looprecoveredValue1399: while (true) {
         boolean recoveredValue1400 = ((java.util.Iterator)(recoveredValue1398)).hasNext();
         int recoveredValue1437;
         java.security.cert.X509CRL recoveredValue1438;
         int recoveredValue1439;
         joinrecoveredValue1401: {
   if ((recoveredValue1400 ? 1 : 0) == 0) {
            recoveredValue1437 = (int)(recoveredValue1396);
   recoveredValue1438 = (java.security.cert.X509CRL)(recoveredValue1397);
   recoveredValue1439 = (int)(recoveredValue1396);
            break joinrecoveredValue1401;
         } else {
            java.lang.Object recoveredValue1403 = ((java.util.Iterator)(recoveredValue76)).next();
            java.security.cert.X509CRL recoveredValue1404 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue1403));
            java.security.cert.X509CRL recoveredValue1405 = recoveredValue1404;
            java.util.Date recoveredValue1406 = ((java.security.cert.X509CRL)(recoveredValue1404)).getThisUpdate();
            java.util.Date recoveredValue1407 = recoveredValue1406;
            java.util.Date recoveredValue1408 = ((java.security.cert.X509CRL)(recoveredValue1404)).getNextUpdate();
            java.util.Date recoveredValue1409 = recoveredValue1408;
            java.lang.Object[] recoveredValue1410 = new java.lang.Object[2];
            com.spire.presentation.packages.sprefg recoveredValue1412 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue1407));
            ((java.lang.Object[])(recoveredValue1410))[0] = recoveredValue1412;
            com.spire.presentation.packages.sprefg recoveredValue1414 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue1409));
            ((java.lang.Object[])(recoveredValue1410))[1] = recoveredValue1414;
            java.lang.Object[] recoveredValue1415 = recoveredValue1410;
            joinrecoveredValue1416: {
      if (recoveredValue1409 == null) {
               
               break joinrecoveredValue1416;
            } else {
               boolean recoveredValue1418 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue1409));
               if ((recoveredValue1418 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxlg recoveredValue1423 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012JSE]JuHJGPOXenj"))))), (java.lang.Object[])(recoveredValue1415));
                  com.spire.presentation.packages.sprxlg recoveredValue1424 = recoveredValue1423;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1424), (int)(arg6));
                  int recoveredValue1425 = (int)(recoveredValue1396);
                  java.security.cert.X509CRL recoveredValue1426 = (java.security.cert.X509CRL)(recoveredValue1405);
                  java.util.Iterator recoveredValue1427 = (java.util.Iterator)(recoveredValue76);
                  recoveredValue1396 = recoveredValue1425;
                  recoveredValue1397 = recoveredValue1426;
                  recoveredValue1398 = recoveredValue1427;
                  continue looprecoveredValue1399;
               } else {
                  
                  break joinrecoveredValue1416;
               }
            }
            }
            int recoveredValue1429 = 1;
            com.spire.presentation.packages.sprxlg recoveredValue1434 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0019[\u0016U\u0019b\u0014X\u001cP6f9"))))), (java.lang.Object[])(recoveredValue1415));
            com.spire.presentation.packages.sprxlg recoveredValue1435 = recoveredValue1434;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1435), (int)(arg6));
            recoveredValue1437 = (int)(recoveredValue1429);
   recoveredValue1438 = (java.security.cert.X509CRL)(recoveredValue1405);
   recoveredValue1439 = (int)(recoveredValue1429);
            break joinrecoveredValue1401;
         }
         }
         if (recoveredValue1439 != 0) {
            if (recoveredValue1438 == null) {
               if (!(recoveredValue1437 != 0)) {
                  com.spire.presentation.packages.sprxlg recoveredValue1444 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1445 = recoveredValue1444;
                  com.spire.presentation.packages.sprvig recoveredValue1447 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1445));
                  throw recoveredValue1447;
               }
               return;
            } else {
               joinrecoveredValue1448: {
         if (arg3 == null) {
                  
                  break joinrecoveredValue1448;
               } else {
                  boolean[] recoveredValue1450 = ((java.security.cert.X509Certificate)(arg3)).getKeyUsage();
                  boolean[] recoveredValue1451 = recoveredValue1450;
                  if (recoveredValue1450 == null) {
                     
                     break joinrecoveredValue1448;
                  } else {
                     int recoveredValue1453 = recoveredValue1451.length;
                     if (recoveredValue1453 <= 6) {
                        com.spire.presentation.packages.sprxlg recoveredValue1458 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1459 = recoveredValue1458;
                        com.spire.presentation.packages.sprvig recoveredValue1461 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1459));
                        throw recoveredValue1461;
                     } else {
                        boolean recoveredValue1462 = recoveredValue1451[6];
                        if (!((recoveredValue1462 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue1467 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1468 = recoveredValue1467;
                           com.spire.presentation.packages.sprvig recoveredValue1470 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1468));
                           throw recoveredValue1470;
                        }
                        
                        break joinrecoveredValue1448;
                     }
                  }
               }
               }
               if (arg4 == null) {
                  com.spire.presentation.packages.sprxlg recoveredValue1476 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPhSoOUICNvIDPO_mY_"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1477 = recoveredValue1476;
                  com.spire.presentation.packages.sprvig recoveredValue1479 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1477));
                  throw recoveredValue1479;
               } else {
                  tryExitrecoveredValue1480: {
            try {
                     java.lang.String recoveredValue1481 = "BC";
                     ((java.security.cert.X509CRL)(recoveredValue1438)).verify((java.security.PublicKey)(arg4), (java.lang.String)(recoveredValue1481));
                     
                     break tryExitrecoveredValue1480;
                  } catch (java.lang.Exception recoveredValue1483) {
                     com.spire.presentation.packages.sprxlg recoveredValue1488 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019b\u0010F\u001cR\fr\u0014]\u0019Q\u0011"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1489 = recoveredValue1488;
                     com.spire.presentation.packages.sprvig recoveredValue1491 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1489), (java.lang.Throwable)(recoveredValue1483));
                     throw recoveredValue1491;
                  }
                  }
                  java.math.BigInteger recoveredValue1492 = ((java.security.cert.X509Certificate)(arg1)).getSerialNumber();
                  java.security.cert.X509CRLEntry recoveredValue1493 = ((java.security.cert.X509CRL)(recoveredValue1438)).getRevokedCertificate((java.math.BigInteger)(recoveredValue1492));
                  java.security.cert.X509CRLEntry recoveredValue1494 = recoveredValue1493;
                  java.lang.Object recoveredValue1567;
                  joinrecoveredValue1495: {
            if (recoveredValue1493 == null) {
                     com.spire.presentation.packages.sprxlg recoveredValue1500 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRIHtYPSMYB"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1501 = recoveredValue1500;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1501), (int)(arg6));
                     recoveredValue1567 = (java.lang.Object)(recoveredValue1501);
                     break joinrecoveredValue1495;
                  } else {
                     java.lang.Object recoveredValue1503 = null;
                     boolean recoveredValue1504 = ((java.security.cert.X509CRLEntry)(recoveredValue1494)).hasExtensions();
                     java.lang.String recoveredValue1530;
                     joinrecoveredValue1505: {
               if ((recoveredValue1504 ? 1 : 0) == 0) {
                        recoveredValue1530 = (java.lang.String)((java.lang.String)(recoveredValue1503));
                        break joinrecoveredValue1505;
                     } else {
                        com.spire.presentation.packages.sprqvg recoveredValue1523;
                        tryExitrecoveredValue1507: {
                  try {
                           com.spire.presentation.packages.sprlem recoveredValue1508 = com.spire.presentation.packages.sprrdm.spr_u222E_;
                           java.lang.String recoveredValue1509 = ((com.spire.presentation.packages.sprlem)(recoveredValue1508)).spr_u2539__u2018_();
                           com.spire.presentation.packages.sprxgf recoveredValue1510 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1494), (java.lang.String)(recoveredValue1509));
                           com.spire.presentation.packages.sprqvg recoveredValue1511 = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue1510));
                           com.spire.presentation.packages.sprqvg recoveredValue1512 = recoveredValue1511;
                           recoveredValue1523 = (com.spire.presentation.packages.sprqvg)(recoveredValue1512);
                           break tryExitrecoveredValue1507;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue1514) {
                           com.spire.presentation.packages.sprxlg recoveredValue1519 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019f\u0010U\u0006[\u001bq\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1520 = recoveredValue1519;
                           com.spire.presentation.packages.sprvig recoveredValue1522 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1520), (java.lang.Throwable)(recoveredValue1514));
                           throw recoveredValue1522;
                        }
                        }
                        if (recoveredValue1523 == null) {
                           recoveredValue1530 = (java.lang.String)((java.lang.String)(recoveredValue1503));
                           break joinrecoveredValue1505;
                        } else {
                           java.lang.String[] recoveredValue1525 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                           int recoveredValue1526 = ((com.spire.presentation.packages.sprqvg)(recoveredValue1523)).spr_u2122__u232E_();
                           java.lang.String recoveredValue1527 = recoveredValue1525[recoveredValue1526];
                           java.lang.String recoveredValue1528 = recoveredValue1527;
                           recoveredValue1530 = (java.lang.String)(recoveredValue1528);
                           break joinrecoveredValue1505;
                        }
                     }
                     }
                     java.lang.String recoveredValue1537;
                     joinrecoveredValue1531: {
               if (recoveredValue1530 != null) {
                        recoveredValue1537 = (java.lang.String)(recoveredValue1530);
                        break joinrecoveredValue1531;
                     } else {
                        java.lang.String[] recoveredValue1533 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                        java.lang.String recoveredValue1534 = recoveredValue1533[7];
                        java.lang.String recoveredValue1535 = recoveredValue1534;
                        recoveredValue1537 = (java.lang.String)(recoveredValue1535);
                        break joinrecoveredValue1531;
                     }
                     }
                     com.spire.presentation.packages.sprpgg recoveredValue1540 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)(recoveredValue1537));
                     com.spire.presentation.packages.sprpgg recoveredValue1541 = recoveredValue1540;
                     java.util.Date recoveredValue1542 = ((java.security.cert.X509CRLEntry)(recoveredValue1494)).getRevocationDate();
                     boolean recoveredValue1543 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue1542));
                     if (!((recoveredValue1543 ? 1 : 0) != 0)) {
                        java.lang.String recoveredValue1545;
                        java.lang.String recoveredValue1546;
                        java.lang.String recoveredValue1547;
                        java.lang.Object[] recoveredValue1548;
                        com.spire.presentation.packages.sprefg recoveredValue1551;
                        com.spire.presentation.packages.sprxlg recoveredValue1552 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue1545 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue1546 = "\u007fCNRlGHNnCJOYQYT\u0012EYTHtYPSMYB";
                           recoveredValue1547 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1546));
                           recoveredValue1548 = new java.lang.Object[2];
                           recoveredValue1551 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue1494)).getRevocationDate())));
                           ((java.lang.Object[])(recoveredValue1548))[0] = recoveredValue1551;
                           ((java.lang.Object[])(recoveredValue1548))[1] = recoveredValue1541;
                           yield (java.lang.String)(recoveredValue1545);
                        } }), (java.lang.String)(recoveredValue1547), (java.lang.Object[])(recoveredValue1548));
                        com.spire.presentation.packages.sprxlg recoveredValue1553 = recoveredValue1552;
                        com.spire.presentation.packages.sprvig recoveredValue1555 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1553));
                        throw recoveredValue1555;
                     }
                     java.lang.String recoveredValue1557;
                     java.lang.String recoveredValue1558;
                     java.lang.String recoveredValue1559;
                     java.lang.Object[] recoveredValue1560;
                     com.spire.presentation.packages.sprefg recoveredValue1563;
                     com.spire.presentation.packages.sprxlg recoveredValue1564 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1557 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1558 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[F\u0010B\u001a_\u0010P4R\u0001Q\u0007b\u0014X\u001cP\u0014@\u001c[\u001b";
                        recoveredValue1559 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1558));
                        recoveredValue1560 = new java.lang.Object[2];
                        recoveredValue1563 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue1494)).getRevocationDate())));
                        ((java.lang.Object[])(recoveredValue1560))[0] = recoveredValue1563;
                        ((java.lang.Object[])(recoveredValue1560))[1] = recoveredValue1541;
                        yield (java.lang.String)(recoveredValue1557);
                     } }), (java.lang.String)(recoveredValue1559), (java.lang.Object[])(recoveredValue1560));
                     com.spire.presentation.packages.sprxlg recoveredValue1565 = recoveredValue1564;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1565), (int)(arg6));
                     recoveredValue1567 = (java.lang.Object)(recoveredValue1537);
                     break joinrecoveredValue1495;
                  }
                  }
                  java.util.Date recoveredValue1568 = ((java.security.cert.X509CRL)(recoveredValue1438)).getNextUpdate();
                  java.util.Date recoveredValue1569 = recoveredValue1568;
                  joinrecoveredValue1570: {
            if (recoveredValue1568 == null) {
                     
                     break joinrecoveredValue1570;
                  } else {
                     boolean recoveredValue1572 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue1569));
                     if ((recoveredValue1572 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue1570;
                     } else {
                        java.lang.String recoveredValue1575;
                        java.lang.String recoveredValue1576;
                        java.lang.String recoveredValue1577;
                        java.lang.Object[] recoveredValue1578;
                        com.spire.presentation.packages.sprefg recoveredValue1580;
                        com.spire.presentation.packages.sprxlg recoveredValue1581 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue1575 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue1576 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X D\u0011U\u0001Q4B\u0014]\u0019U\u0017X\u0010";
                           recoveredValue1577 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1576));
                           recoveredValue1578 = new java.lang.Object[1];
                           recoveredValue1580 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue1569));
                           ((java.lang.Object[])(recoveredValue1578))[0] = recoveredValue1580;
                           yield (java.lang.String)(recoveredValue1575);
                        } }), (java.lang.String)(recoveredValue1577), (java.lang.Object[])(recoveredValue1578));
                        com.spire.presentation.packages.sprxlg recoveredValue1582 = recoveredValue1581;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1582), (int)(arg6));
                        
                        break joinrecoveredValue1570;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprxgf recoveredValue1598;
                  tryExitrecoveredValue1584: {
            try {
                     java.lang.String recoveredValue1585 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                     com.spire.presentation.packages.sprxgf recoveredValue1586 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1438), (java.lang.String)(recoveredValue1585));
                     com.spire.presentation.packages.sprxgf recoveredValue1587 = recoveredValue1586;
                     recoveredValue1598 = (com.spire.presentation.packages.sprxgf)(recoveredValue1587);
                     break tryExitrecoveredValue1584;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1589) {
                     com.spire.presentation.packages.sprxlg recoveredValue1594 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012BUUHTlRy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1595 = recoveredValue1594;
                     com.spire.presentation.packages.sprvig recoveredValue1597 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1595));
                     throw recoveredValue1597;
                  }
                  }
                  com.spire.presentation.packages.sprxgf recoveredValue1613;
                  tryExitrecoveredValue1599: {
            try {
                     java.lang.String recoveredValue1600 = com.spire.presentation.packages.sprnjg.spr_u201D_;
                     com.spire.presentation.packages.sprxgf recoveredValue1601 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1438), (java.lang.String)(recoveredValue1600));
                     com.spire.presentation.packages.sprxgf recoveredValue1602 = recoveredValue1601;
                     recoveredValue1613 = (com.spire.presentation.packages.sprxgf)(recoveredValue1602);
                     break tryExitrecoveredValue1599;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1604) {
                     com.spire.presentation.packages.sprxlg recoveredValue1609 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[P\u0010X\u0001U6F\u0019q\r@0F\u0007[\u0007"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1610 = recoveredValue1609;
                     com.spire.presentation.packages.sprvig recoveredValue1612 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1610));
                     throw recoveredValue1612;
                  }
                  }
                  if (recoveredValue1613 == null) {
                     joinrecoveredValue1614: {
               if (recoveredValue1598 == null) {
                        
                        break joinrecoveredValue1614;
                     } else {
                        com.spire.presentation.packages.sprwzl recoveredValue1616 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue1598));
                        com.spire.presentation.packages.sprwzl recoveredValue1617 = recoveredValue1616;
                        java.lang.Object recoveredValue1618 = null;
                        com.spire.presentation.packages.sprbcm recoveredValue1634;
                        tryExitrecoveredValue1619: {
                  try {
                           java.lang.String recoveredValue1620 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                           com.spire.presentation.packages.sprxgf recoveredValue1621 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1620));
                           com.spire.presentation.packages.sprbcm recoveredValue1622 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1621));
                           com.spire.presentation.packages.sprbcm recoveredValue1623 = recoveredValue1622;
                           recoveredValue1634 = (com.spire.presentation.packages.sprbcm)(recoveredValue1623);
                           break tryExitrecoveredValue1619;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue1625) {
                           com.spire.presentation.packages.sprxlg recoveredValue1630 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1631 = recoveredValue1630;
                           com.spire.presentation.packages.sprvig recoveredValue1633 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1631), (java.lang.Throwable)(recoveredValue1625));
                           throw recoveredValue1633;
                        }
                        }
                        boolean recoveredValue1635 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1617)).spr_u203C__u21C7_();
                        joinrecoveredValue1636: {
                  if ((recoveredValue1635 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue1636;
                        } else {
                           if (recoveredValue1634 == null) {
                              
                              break joinrecoveredValue1636;
                           } else {
                              boolean recoveredValue1639 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1634)).spr_u2578__u21C7_();
                              if (!((recoveredValue1639 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1644 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1645 = recoveredValue1644;
                                 com.spire.presentation.packages.sprvig recoveredValue1647 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1645));
                                 throw recoveredValue1647;
                              }
                              
                              break joinrecoveredValue1636;
                           }
                        }
                        }
                        boolean recoveredValue1649 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1617)).spr_u322C__u20DD__u21A0_();
                        joinrecoveredValue1650: {
                  if ((recoveredValue1649 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue1650;
                        } else {
                           joinrecoveredValue1652: {
                     if (recoveredValue1634 == null) {
                              
                              break joinrecoveredValue1652;
                           } else {
                              boolean recoveredValue1654 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1634)).spr_u2578__u21C7_();
                              if (!((recoveredValue1654 ? 1 : 0) != 0)) {
                                 
                                 break joinrecoveredValue1652;
                              }
                              
                              break joinrecoveredValue1650;
                           }
                           }
                           com.spire.presentation.packages.sprxlg recoveredValue1661 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1662 = recoveredValue1661;
                           com.spire.presentation.packages.sprvig recoveredValue1664 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1662));
                           throw recoveredValue1664;
                        }
                        }
                        boolean recoveredValue1665 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1617)).spr_u2554__u21AE_();
                        if (!((recoveredValue1665 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue1670 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1671 = recoveredValue1670;
                           com.spire.presentation.packages.sprvig recoveredValue1673 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1671));
                           throw recoveredValue1673;
                        }
                        
                        break joinrecoveredValue1614;
                     }
                     }
                     if (!(recoveredValue1437 != 0)) {
                        com.spire.presentation.packages.sprxlg recoveredValue1679 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1680 = recoveredValue1679;
                        com.spire.presentation.packages.sprvig recoveredValue1682 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1680));
                        throw recoveredValue1682;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprwng recoveredValue1684 = new com.spire.presentation.packages.sprwng();
                     com.spire.presentation.packages.sprwng recoveredValue1685 = recoveredValue1684;
                     tryExitrecoveredValue1686: {
               try {
                        javax.security.auth.x500.X500Principal recoveredValue1687 = com.spire.presentation.packages.sprvfg.spr_u2550__u201C_((java.security.cert.X509CRL)(recoveredValue1438));
                        byte[] recoveredValue1688 = ((javax.security.auth.x500.X500Principal)(recoveredValue1687)).getEncoded();
                        ((com.spire.presentation.packages.sprwng)(recoveredValue1685)).addIssuerName((byte[])(recoveredValue1688));
                        
                        break tryExitrecoveredValue1686;
                     } catch (java.io.IOException recoveredValue1690) {
                        com.spire.presentation.packages.sprxlg recoveredValue1695 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPoOUICNcDEYVHOSH"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1696 = recoveredValue1695;
                        com.spire.presentation.packages.sprvig recoveredValue1698 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1696), (java.lang.Throwable)(recoveredValue1690));
                        throw recoveredValue1698;
                     }
                     }
                     com.spire.presentation.packages.sprktm recoveredValue1699 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1613));
                     java.math.BigInteger recoveredValue1700 = ((com.spire.presentation.packages.sprktm)(recoveredValue1699)).spr_u322C__u20DD__u21C6_();
                     ((com.spire.presentation.packages.sprwng)(recoveredValue1685)).setMinCRLNumber((java.math.BigInteger)(recoveredValue1700));
                     tryExitrecoveredValue1701: {
               try {
                        java.lang.String recoveredValue1702 = com.spire.presentation.packages.sprnjg.spr_u00A7_;
                        com.spire.presentation.packages.sprxgf recoveredValue1703 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1438), (java.lang.String)(recoveredValue1702));
                        com.spire.presentation.packages.sprktm recoveredValue1704 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1703));
                        java.math.BigInteger recoveredValue1705 = ((com.spire.presentation.packages.sprktm)(recoveredValue1704)).spr_u322C__u20DD__u21C6_();
                        java.math.BigInteger recoveredValue1706 = java.math.BigInteger.valueOf((long)(1L));
                        java.math.BigInteger recoveredValue1707 = ((java.math.BigInteger)(recoveredValue1705)).subtract((java.math.BigInteger)(recoveredValue1706));
                        ((com.spire.presentation.packages.sprwng)(recoveredValue1685)).setMaxCRLNumber((java.math.BigInteger)(recoveredValue1707));
                        
                        break tryExitrecoveredValue1701;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue1709) {
                        com.spire.presentation.packages.sprxlg recoveredValue1714 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X;V\u0007q\r@0F\u0007[\u0007"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1715 = recoveredValue1714;
                        com.spire.presentation.packages.sprvig recoveredValue1717 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1715), (java.lang.Throwable)(recoveredValue1709));
                        throw recoveredValue1717;
                     }
                     }
                     int recoveredValue1718 = 0;
                     java.util.Iterator recoveredValue1733;
                     tryExitrecoveredValue1719: {
               try {
                        java.util.Set recoveredValue1720 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue1685), (java.security.cert.PKIXParameters)(arg0));
                        java.util.Iterator recoveredValue1721 = ((java.util.Set)(recoveredValue1720)).iterator();
                        java.util.Iterator recoveredValue1722 = recoveredValue1721;
                        recoveredValue1733 = (java.util.Iterator)(recoveredValue1722);
                        break tryExitrecoveredValue1719;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue1724) {
                        com.spire.presentation.packages.sprxlg recoveredValue1729 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPcDRNG_RUIRcNTST"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1730 = recoveredValue1729;
                        com.spire.presentation.packages.sprvig recoveredValue1732 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1730), (java.lang.Throwable)(recoveredValue1724));
                        throw recoveredValue1732;
                     }
                     }
                     boolean recoveredValue1734 = ((java.util.Iterator)(recoveredValue1733)).hasNext();
                     if ((recoveredValue1734 ? 1 : 0) == 0) {
                        if (!(recoveredValue1718 != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue1739 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1740 = recoveredValue1739;
                           com.spire.presentation.packages.sprvig recoveredValue1742 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1740));
                           throw recoveredValue1742;
                        }
                        joinrecoveredValue1743: {
                  if (recoveredValue1598 == null) {
                           
                           break joinrecoveredValue1743;
                        } else {
                           com.spire.presentation.packages.sprwzl recoveredValue1745 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue1598));
                           com.spire.presentation.packages.sprwzl recoveredValue1746 = recoveredValue1745;
                           java.lang.Object recoveredValue1747 = null;
                           com.spire.presentation.packages.sprbcm recoveredValue1763;
                           tryExitrecoveredValue1748: {
                     try {
                              java.lang.String recoveredValue1749 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                              com.spire.presentation.packages.sprxgf recoveredValue1750 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1749));
                              com.spire.presentation.packages.sprbcm recoveredValue1751 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1750));
                              com.spire.presentation.packages.sprbcm recoveredValue1752 = recoveredValue1751;
                              recoveredValue1763 = (com.spire.presentation.packages.sprbcm)(recoveredValue1752);
                              break tryExitrecoveredValue1748;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue1754) {
                              com.spire.presentation.packages.sprxlg recoveredValue1759 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1760 = recoveredValue1759;
                              com.spire.presentation.packages.sprvig recoveredValue1762 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1760), (java.lang.Throwable)(recoveredValue1754));
                              throw recoveredValue1762;
                           }
                           }
                           boolean recoveredValue1764 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1746)).spr_u203C__u21C7_();
                           joinrecoveredValue1765: {
                     if ((recoveredValue1764 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue1765;
                           } else {
                              if (recoveredValue1763 == null) {
                                 
                                 break joinrecoveredValue1765;
                              } else {
                                 boolean recoveredValue1768 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1763)).spr_u2578__u21C7_();
                                 if (!((recoveredValue1768 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1773 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1774 = recoveredValue1773;
                                    com.spire.presentation.packages.sprvig recoveredValue1776 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1774));
                                    throw recoveredValue1776;
                                 }
                                 
                                 break joinrecoveredValue1765;
                              }
                           }
                           }
                           boolean recoveredValue1778 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1746)).spr_u322C__u20DD__u21A0_();
                           joinrecoveredValue1779: {
                     if ((recoveredValue1778 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue1779;
                           } else {
                              joinrecoveredValue1781: {
                        if (recoveredValue1763 == null) {
                                 
                                 break joinrecoveredValue1781;
                              } else {
                                 boolean recoveredValue1783 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1763)).spr_u2578__u21C7_();
                                 if (!((recoveredValue1783 ? 1 : 0) != 0)) {
                                    
                                    break joinrecoveredValue1781;
                                 }
                                 
                                 break joinrecoveredValue1779;
                              }
                              }
                              com.spire.presentation.packages.sprxlg recoveredValue1790 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1791 = recoveredValue1790;
                              com.spire.presentation.packages.sprvig recoveredValue1793 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1791));
                              throw recoveredValue1793;
                           }
                           }
                           boolean recoveredValue1794 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1746)).spr_u2554__u21AE_();
                           if (!((recoveredValue1794 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue1799 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1800 = recoveredValue1799;
                              com.spire.presentation.packages.sprvig recoveredValue1802 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1800));
                              throw recoveredValue1802;
                           }
                           
                           break joinrecoveredValue1743;
                        }
                        }
                        if (!(recoveredValue1437 != 0)) {
                           com.spire.presentation.packages.sprxlg recoveredValue1808 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1809 = recoveredValue1808;
                           com.spire.presentation.packages.sprvig recoveredValue1811 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1809));
                           throw recoveredValue1811;
                        }
                        return;
                     } else {
                        java.lang.Object recoveredValue1812 = ((java.util.Iterator)(recoveredValue1733)).next();
                        java.security.cert.X509CRL recoveredValue1813 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue1812));
                        java.security.cert.X509CRL recoveredValue1814 = recoveredValue1813;
                        com.spire.presentation.packages.sprxgf recoveredValue1829;
                        tryExitrecoveredValue1815: {
                  try {
                           java.lang.String recoveredValue1816 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                           com.spire.presentation.packages.sprxgf recoveredValue1817 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1814), (java.lang.String)(recoveredValue1816));
                           com.spire.presentation.packages.sprxgf recoveredValue1818 = recoveredValue1817;
                           recoveredValue1829 = (com.spire.presentation.packages.sprxgf)(recoveredValue1818);
                           break tryExitrecoveredValue1815;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue1820) {
                           com.spire.presentation.packages.sprxlg recoveredValue1825 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue1826 = recoveredValue1825;
                           com.spire.presentation.packages.sprvig recoveredValue1828 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1826), (java.lang.Throwable)(recoveredValue1820));
                           throw recoveredValue1828;
                        }
                        }
                        boolean recoveredValue1830 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue1598), (java.lang.Object)(recoveredValue1829));
                        if ((recoveredValue1830 ? 1 : 0) == 0) {
                           int recoveredValue1831 = (int)(recoveredValue1718);
                           looprecoveredValue1832: while (true) {
                              boolean recoveredValue1833 = ((java.util.Iterator)(recoveredValue1733)).hasNext();
                              int recoveredValue1858;
                              int recoveredValue1859;
                              joinrecoveredValue1834: {
                        if ((recoveredValue1833 ? 1 : 0) == 0) {
                                 recoveredValue1858 = (int)(recoveredValue1831);
                        recoveredValue1859 = (int)(recoveredValue1831);
                                 break joinrecoveredValue1834;
                              } else {
                                 java.lang.Object recoveredValue1836 = ((java.util.Iterator)(recoveredValue1733)).next();
                                 java.security.cert.X509CRL recoveredValue1837 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue1836));
                                 java.security.cert.X509CRL recoveredValue1838 = recoveredValue1837;
                                 com.spire.presentation.packages.sprxgf recoveredValue1853;
                                 tryExitrecoveredValue1839: {
                           try {
                                    java.lang.String recoveredValue1840 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                    com.spire.presentation.packages.sprxgf recoveredValue1841 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1838), (java.lang.String)(recoveredValue1840));
                                    com.spire.presentation.packages.sprxgf recoveredValue1842 = recoveredValue1841;
                                    recoveredValue1853 = (com.spire.presentation.packages.sprxgf)(recoveredValue1842);
                                    break tryExitrecoveredValue1839;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue1844) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1849 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1850 = recoveredValue1849;
                                    com.spire.presentation.packages.sprvig recoveredValue1852 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1850), (java.lang.Throwable)(recoveredValue1844));
                                    throw recoveredValue1852;
                                 }
                                 }
                                 boolean recoveredValue1854 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue1598), (java.lang.Object)(recoveredValue1853));
                                 if ((recoveredValue1854 ? 1 : 0) == 0) {
                                    int recoveredValue1855 = (int)(recoveredValue1831);
                                    recoveredValue1831 = recoveredValue1855;
                                    continue looprecoveredValue1832;
                                 } else {
                                    int recoveredValue1856 = 1;
                                    recoveredValue1858 = (int)(recoveredValue1856);
                        recoveredValue1859 = (int)(1);
                                    break joinrecoveredValue1834;
                                 }
                              }
                              }
                              if (!(recoveredValue1859 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1864 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1865 = recoveredValue1864;
                                 com.spire.presentation.packages.sprvig recoveredValue1867 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1865));
                                 throw recoveredValue1867;
                              }
                              joinrecoveredValue1868: {
                        if (recoveredValue1598 == null) {
                                 
                                 break joinrecoveredValue1868;
                              } else {
                                 com.spire.presentation.packages.sprwzl recoveredValue1870 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue1598));
                                 com.spire.presentation.packages.sprwzl recoveredValue1871 = recoveredValue1870;
                                 java.lang.Object recoveredValue1872 = null;
                                 com.spire.presentation.packages.sprbcm recoveredValue1888;
                                 tryExitrecoveredValue1873: {
                           try {
                                    java.lang.String recoveredValue1874 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                    com.spire.presentation.packages.sprxgf recoveredValue1875 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1874));
                                    com.spire.presentation.packages.sprbcm recoveredValue1876 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1875));
                                    com.spire.presentation.packages.sprbcm recoveredValue1877 = recoveredValue1876;
                                    recoveredValue1888 = (com.spire.presentation.packages.sprbcm)(recoveredValue1877);
                                    break tryExitrecoveredValue1873;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue1879) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1884 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1885 = recoveredValue1884;
                                    com.spire.presentation.packages.sprvig recoveredValue1887 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1885), (java.lang.Throwable)(recoveredValue1879));
                                    throw recoveredValue1887;
                                 }
                                 }
                                 boolean recoveredValue1889 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1871)).spr_u203C__u21C7_();
                                 joinrecoveredValue1890: {
                           if ((recoveredValue1889 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue1890;
                                 } else {
                                    if (recoveredValue1888 == null) {
                                       
                                       break joinrecoveredValue1890;
                                    } else {
                                       boolean recoveredValue1893 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1888)).spr_u2578__u21C7_();
                                       if (!((recoveredValue1893 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1898 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1899 = recoveredValue1898;
                                          com.spire.presentation.packages.sprvig recoveredValue1901 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1899));
                                          throw recoveredValue1901;
                                       }
                                       
                                       break joinrecoveredValue1890;
                                    }
                                 }
                                 }
                                 boolean recoveredValue1903 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1871)).spr_u322C__u20DD__u21A0_();
                                 joinrecoveredValue1904: {
                           if ((recoveredValue1903 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue1904;
                                 } else {
                                    joinrecoveredValue1906: {
                              if (recoveredValue1888 == null) {
                                       
                                       break joinrecoveredValue1906;
                                    } else {
                                       boolean recoveredValue1908 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1888)).spr_u2578__u21C7_();
                                       if (!((recoveredValue1908 ? 1 : 0) != 0)) {
                                          
                                          break joinrecoveredValue1906;
                                       }
                                       
                                       break joinrecoveredValue1904;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxlg recoveredValue1915 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1916 = recoveredValue1915;
                                    com.spire.presentation.packages.sprvig recoveredValue1918 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1916));
                                    throw recoveredValue1918;
                                 }
                                 }
                                 boolean recoveredValue1919 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1871)).spr_u2554__u21AE_();
                                 if (!((recoveredValue1919 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1924 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1925 = recoveredValue1924;
                                    com.spire.presentation.packages.sprvig recoveredValue1927 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1925));
                                    throw recoveredValue1927;
                                 }
                                 
                                 break joinrecoveredValue1868;
                              }
                              }
                              if (!(recoveredValue1437 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1933 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1934 = recoveredValue1933;
                                 com.spire.presentation.packages.sprvig recoveredValue1936 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1934));
                                 throw recoveredValue1936;
                              }
                              return;
                           }
                        } else {
                           int recoveredValue1937 = 1;
                           if (!(1 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue1942 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1943 = recoveredValue1942;
                              com.spire.presentation.packages.sprvig recoveredValue1945 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1943));
                              throw recoveredValue1945;
                           }
                           joinrecoveredValue1946: {
                     if (recoveredValue1598 == null) {
                              
                              break joinrecoveredValue1946;
                           } else {
                              com.spire.presentation.packages.sprwzl recoveredValue1948 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue1598));
                              com.spire.presentation.packages.sprwzl recoveredValue1949 = recoveredValue1948;
                              java.lang.Object recoveredValue1950 = null;
                              com.spire.presentation.packages.sprbcm recoveredValue1966;
                              tryExitrecoveredValue1951: {
                        try {
                                 java.lang.String recoveredValue1952 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                 com.spire.presentation.packages.sprxgf recoveredValue1953 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue1952));
                                 com.spire.presentation.packages.sprbcm recoveredValue1954 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1953));
                                 com.spire.presentation.packages.sprbcm recoveredValue1955 = recoveredValue1954;
                                 recoveredValue1966 = (com.spire.presentation.packages.sprbcm)(recoveredValue1955);
                                 break tryExitrecoveredValue1951;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue1957) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1962 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1963 = recoveredValue1962;
                                 com.spire.presentation.packages.sprvig recoveredValue1965 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1963), (java.lang.Throwable)(recoveredValue1957));
                                 throw recoveredValue1965;
                              }
                              }
                              boolean recoveredValue1967 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1949)).spr_u203C__u21C7_();
                              joinrecoveredValue1968: {
                        if ((recoveredValue1967 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue1968;
                              } else {
                                 if (recoveredValue1966 == null) {
                                    
                                    break joinrecoveredValue1968;
                                 } else {
                                    boolean recoveredValue1971 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1966)).spr_u2578__u21C7_();
                                    if (!((recoveredValue1971 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1976 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1977 = recoveredValue1976;
                                       com.spire.presentation.packages.sprvig recoveredValue1979 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1977));
                                       throw recoveredValue1979;
                                    }
                                    
                                    break joinrecoveredValue1968;
                                 }
                              }
                              }
                              boolean recoveredValue1981 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1949)).spr_u322C__u20DD__u21A0_();
                              joinrecoveredValue1982: {
                        if ((recoveredValue1981 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue1982;
                              } else {
                                 joinrecoveredValue1984: {
                           if (recoveredValue1966 == null) {
                                    
                                    break joinrecoveredValue1984;
                                 } else {
                                    boolean recoveredValue1986 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1966)).spr_u2578__u21C7_();
                                    if (!((recoveredValue1986 ? 1 : 0) != 0)) {
                                       
                                       break joinrecoveredValue1984;
                                    }
                                    
                                    break joinrecoveredValue1982;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxlg recoveredValue1993 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1994 = recoveredValue1993;
                                 com.spire.presentation.packages.sprvig recoveredValue1996 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1994));
                                 throw recoveredValue1996;
                              }
                              }
                              boolean recoveredValue1997 = ((com.spire.presentation.packages.sprwzl)(recoveredValue1949)).spr_u2554__u21AE_();
                              if (!((recoveredValue1997 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2002 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2003 = recoveredValue2002;
                                 com.spire.presentation.packages.sprvig recoveredValue2005 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2003));
                                 throw recoveredValue2005;
                              }
                              
                              break joinrecoveredValue1946;
                           }
                           }
                           if (!(recoveredValue1437 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue2011 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2012 = recoveredValue2011;
                              com.spire.presentation.packages.sprvig recoveredValue2014 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2012));
                              throw recoveredValue2014;
                           }
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            javax.security.auth.x500.X500Principal recoveredValue2015 = ((java.security.cert.X509Certificate)(arg1)).getIssuerX500Principal();
            javax.security.auth.x500.X500Principal recoveredValue2016 = recoveredValue2015;
            java.lang.Object recoveredValue2017 = null;
            java.util.Iterator recoveredValue2018 = ((java.util.Vector)(arg5)).iterator();
            java.util.Iterator recoveredValue2019 = recoveredValue2018;
            int recoveredValue2020 = (int)(recoveredValue1437);
            java.security.cert.X509CRL recoveredValue2021 = (java.security.cert.X509CRL)(recoveredValue1438);
            looprecoveredValue2022: while (true) {
               int recoveredValue2023 = (int)(recoveredValue2020);
               java.security.cert.X509CRL recoveredValue2024 = (java.security.cert.X509CRL)(recoveredValue2021);
               java.util.Iterator recoveredValue2025 = (java.util.Iterator)(recoveredValue2019);
               looprecoveredValue2026: while (true) {
                  boolean recoveredValue2027 = ((java.util.Iterator)(recoveredValue2025)).hasNext();
                  int recoveredValue2126;
                  java.security.cert.X509CRL recoveredValue2127;
                  java.security.cert.X509CRL recoveredValue2128;
                  joinrecoveredValue2028: {
            if ((recoveredValue2027 ? 1 : 0) == 0) {
                     recoveredValue2126 = (int)(recoveredValue2023);
            recoveredValue2127 = (java.security.cert.X509CRL)(recoveredValue2024);
            recoveredValue2128 = (java.security.cert.X509CRL)(recoveredValue2024);
                     break joinrecoveredValue2028;
                  } else {
                     int recoveredValue2030 = (int)(recoveredValue2023);
                     java.security.cert.X509CRL recoveredValue2031 = (java.security.cert.X509CRL)(recoveredValue2024);
                     java.security.cert.X509CRL recoveredValue2104;
                     int recoveredValue2105;
                     java.security.cert.X509CRL recoveredValue2106;
                     java.security.cert.X509CRL recoveredValue2107;
                     java.security.cert.X509CRL recoveredValue2108;
                     java.lang.String recoveredValue2109;
                     javax.security.auth.x500.X500Principal recoveredValue2110;
                     java.util.Date recoveredValue2111;
                     java.util.Date recoveredValue2112;
                     java.lang.Object[] recoveredValue2113;
                     com.spire.presentation.packages.sprxlg recoveredValue2114;
                     int recoveredValue2115;
                     java.security.cert.X509CRL recoveredValue2116;
                     java.security.cert.X509CRL recoveredValue2117;
                     tryExitrecoveredValue2032: {
               tryExitrecoveredValue2033: {
               tryExitrecoveredValue2034: {
               tryExitrecoveredValue2035: {
               try {
                        java.lang.Object recoveredValue2036 = ((java.util.Iterator)(recoveredValue2019)).next();
                        java.lang.String recoveredValue2037 = (java.lang.String)((java.lang.Object)(recoveredValue2036));
                        java.lang.String recoveredValue2038 = recoveredValue2037;
                        java.security.cert.X509CRL recoveredValue2039 = this.spr_u2551__u201C_((java.lang.String)(recoveredValue2038));
                        java.security.cert.X509CRL recoveredValue2040 = recoveredValue2039;
                        if (recoveredValue2039 == null) {
                           recoveredValue2104 = (java.security.cert.X509CRL)(recoveredValue2040);
                           break tryExitrecoveredValue2032;
                        } else {
                           javax.security.auth.x500.X500Principal recoveredValue2042 = ((java.security.cert.X509CRL)(recoveredValue2040)).getIssuerX500Principal();
                           javax.security.auth.x500.X500Principal recoveredValue2043 = recoveredValue2042;
                           boolean recoveredValue2044 = ((javax.security.auth.x500.X500Principal)(recoveredValue2016)).equals((java.lang.Object)(recoveredValue2043));
                           if ((recoveredValue2044 ? 1 : 0) != 0) {
                              java.util.Date recoveredValue2045 = ((java.security.cert.X509CRL)(recoveredValue2040)).getThisUpdate();
                              java.util.Date recoveredValue2046 = recoveredValue2045;
                              java.util.Date recoveredValue2047 = ((java.security.cert.X509CRL)(recoveredValue2040)).getNextUpdate();
                              java.util.Date recoveredValue2048 = recoveredValue2047;
                              java.lang.Object[] recoveredValue2049 = new java.lang.Object[3];
                              com.spire.presentation.packages.sprefg recoveredValue2051 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue2046));
                              ((java.lang.Object[])(recoveredValue2049))[0] = recoveredValue2051;
                              com.spire.presentation.packages.sprefg recoveredValue2053 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue2048));
                              ((java.lang.Object[])(recoveredValue2049))[1] = recoveredValue2053;
                              com.spire.presentation.packages.sprskg recoveredValue2055 = new com.spire.presentation.packages.sprskg((java.lang.Object)(recoveredValue2038));
                              ((java.lang.Object[])(recoveredValue2049))[2] = recoveredValue2055;
                              java.lang.Object[] recoveredValue2056 = recoveredValue2049;
                              if (recoveredValue2048 == null) {
                                 int recoveredValue2057 = 1;
                                 recoveredValue2030 = (int)(recoveredValue2057);
                                 com.spire.presentation.packages.sprxlg recoveredValue2062 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bSHPORCjGPOXenj"))))), (java.lang.Object[])(recoveredValue2056));
                                 com.spire.presentation.packages.sprxlg recoveredValue2063 = recoveredValue2062;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2063), (int)(arg6));
                                 java.security.cert.X509CRL recoveredValue2064 = recoveredValue2040;
                                 recoveredValue2031 = (java.security.cert.X509CRL)(recoveredValue2064);
                                 recoveredValue2115 = (int)(recoveredValue2057);
               recoveredValue2116 = (java.security.cert.X509CRL)(recoveredValue2064);
               recoveredValue2117 = (java.security.cert.X509CRL)(recoveredValue2064);
                                 break tryExitrecoveredValue2035;
                              } else {
                                 boolean recoveredValue2066 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue2048));
                                 if ((recoveredValue2066 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprxlg recoveredValue2071 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[[\u001bX\u001cZ\u0010}\u001bB\u0014X\u001cP6f9"))))), (java.lang.Object[])(recoveredValue2056));
                                    com.spire.presentation.packages.sprxlg recoveredValue2072 = recoveredValue2071;
                                    ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2072), (int)(arg6));
                                    recoveredValue2108 = (java.security.cert.X509CRL)(recoveredValue2040);
               recoveredValue2109 = (java.lang.String)(recoveredValue2038);
               recoveredValue2110 = (javax.security.auth.x500.X500Principal)(recoveredValue2043);
               recoveredValue2111 = (java.util.Date)(recoveredValue2046);
               recoveredValue2112 = (java.util.Date)(recoveredValue2048);
               recoveredValue2113 = (java.lang.Object[])(recoveredValue2056);
               recoveredValue2114 = (com.spire.presentation.packages.sprxlg)(recoveredValue2072);
                                    break tryExitrecoveredValue2034;
                                 } else {
                                    int recoveredValue2074 = 1;
                                    recoveredValue2030 = (int)(recoveredValue2074);
                                    com.spire.presentation.packages.sprxlg recoveredValue2079 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bSHPORCjGPOXenj"))))), (java.lang.Object[])(recoveredValue2056));
                                    com.spire.presentation.packages.sprxlg recoveredValue2080 = recoveredValue2079;
                                    ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2080), (int)(arg6));
                                    java.security.cert.X509CRL recoveredValue2081 = recoveredValue2040;
                                    recoveredValue2031 = (java.security.cert.X509CRL)(recoveredValue2081);
                                    recoveredValue2115 = (int)(recoveredValue2074);
               recoveredValue2116 = (java.security.cert.X509CRL)(recoveredValue2081);
               recoveredValue2117 = (java.security.cert.X509CRL)(recoveredValue2081);
                                    break tryExitrecoveredValue2035;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue2084;
                              java.lang.String recoveredValue2085;
                              java.lang.String recoveredValue2086;
                              java.lang.Object[] recoveredValue2087;
                              com.spire.presentation.packages.sprckg recoveredValue2090;
                              com.spire.presentation.packages.sprckg recoveredValue2093;
                              com.spire.presentation.packages.sprskg recoveredValue2095;
                              com.spire.presentation.packages.sprxlg recoveredValue2096 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue2084 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue2085 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[[\u001bX\u001cZ\u0010w'x\"F\u001aZ\u0012w4";
                                 recoveredValue2086 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue2085));
                                 recoveredValue2087 = new java.lang.Object[3];
                                 recoveredValue2090 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue2043)).getName())));
                                 ((java.lang.Object[])(recoveredValue2087))[0] = recoveredValue2090;
                                 recoveredValue2093 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue2016)).getName())));
                                 ((java.lang.Object[])(recoveredValue2087))[1] = recoveredValue2093;
                                 recoveredValue2095 = new com.spire.presentation.packages.sprskg((java.lang.Object)(recoveredValue2038));
                                 ((java.lang.Object[])(recoveredValue2087))[2] = recoveredValue2095;
                                 yield (java.lang.String)(recoveredValue2084);
                              } }), (java.lang.String)(recoveredValue2086), (java.lang.Object[])(recoveredValue2087));
                              com.spire.presentation.packages.sprxlg recoveredValue2097 = recoveredValue2096;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2097), (int)(arg6));
                              recoveredValue2105 = (int)(recoveredValue2023);
               recoveredValue2106 = (java.security.cert.X509CRL)(recoveredValue2024);
               recoveredValue2107 = (java.security.cert.X509CRL)(recoveredValue2040);
                              break tryExitrecoveredValue2033;
                           }
                        }
                     } catch (com.spire.presentation.packages.sprvig recoveredValue2099) {
                        int recoveredValue2100 = recoveredValue2030;
                        java.security.cert.X509CRL recoveredValue2101 = recoveredValue2031;
                        com.spire.presentation.packages.sprxlg recoveredValue2102 = ((com.spire.presentation.packages.sprvig)(recoveredValue2099)).spr_u2525__u2021_();
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2102), (int)(arg6));
                        recoveredValue2105 = (int)(recoveredValue2100);
               recoveredValue2106 = (java.security.cert.X509CRL)(recoveredValue2101);
               recoveredValue2107 = (java.security.cert.X509CRL)((java.security.cert.X509CRL)(recoveredValue2017));
                        break tryExitrecoveredValue2033;
                     }
                     }
                     recoveredValue2126 = (int)(recoveredValue2115);
            recoveredValue2127 = (java.security.cert.X509CRL)(recoveredValue2116);
            recoveredValue2128 = (java.security.cert.X509CRL)(recoveredValue2117);
                     break joinrecoveredValue2028;
               
                     }
                     int recoveredValue2119 = (int)(recoveredValue2023);
                     java.security.cert.X509CRL recoveredValue2120 = (java.security.cert.X509CRL)(recoveredValue2024);
                     recoveredValue2020 = recoveredValue2119;
                     recoveredValue2021 = recoveredValue2120;
                     continue looprecoveredValue2022;
               
                     }
                     int recoveredValue2121 = (int)(recoveredValue2105);
                     java.security.cert.X509CRL recoveredValue2122 = (java.security.cert.X509CRL)(recoveredValue2106);
                     java.util.Iterator recoveredValue2123 = (java.util.Iterator)(recoveredValue2019);
                     recoveredValue2023 = recoveredValue2121;
                     recoveredValue2024 = recoveredValue2122;
                     recoveredValue2025 = recoveredValue2123;
                     continue looprecoveredValue2026;
               
                     }
                     int recoveredValue2124 = (int)(recoveredValue2023);
                     java.security.cert.X509CRL recoveredValue2125 = (java.security.cert.X509CRL)(recoveredValue2024);
                     recoveredValue2020 = recoveredValue2124;
                     recoveredValue2021 = recoveredValue2125;
                     continue looprecoveredValue2022;
                  }
                  }
                  if (recoveredValue2128 == null) {
                     if (!(recoveredValue2126 != 0)) {
                        com.spire.presentation.packages.sprxlg recoveredValue2133 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue2134 = recoveredValue2133;
                        com.spire.presentation.packages.sprvig recoveredValue2136 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2134));
                        throw recoveredValue2136;
                     }
                     return;
                  } else {
                     joinrecoveredValue2137: {
               if (arg3 == null) {
                        
                        break joinrecoveredValue2137;
                     } else {
                        boolean[] recoveredValue2139 = ((java.security.cert.X509Certificate)(arg3)).getKeyUsage();
                        boolean[] recoveredValue2140 = recoveredValue2139;
                        if (recoveredValue2139 == null) {
                           
                           break joinrecoveredValue2137;
                        } else {
                           int recoveredValue2142 = recoveredValue2140.length;
                           if (recoveredValue2142 <= 6) {
                              com.spire.presentation.packages.sprxlg recoveredValue2147 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2148 = recoveredValue2147;
                              com.spire.presentation.packages.sprvig recoveredValue2150 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2148));
                              throw recoveredValue2150;
                           } else {
                              boolean recoveredValue2151 = recoveredValue2140[6];
                              if (!((recoveredValue2151 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2156 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fTPuUARORAlCNKURYB"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2157 = recoveredValue2156;
                                 com.spire.presentation.packages.sprvig recoveredValue2159 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2157));
                                 throw recoveredValue2159;
                              }
                              
                              break joinrecoveredValue2137;
                           }
                        }
                     }
                     }
                     if (arg4 == null) {
                        com.spire.presentation.packages.sprxlg recoveredValue2165 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPhSoOUICNvIDPO_mY_"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue2166 = recoveredValue2165;
                        com.spire.presentation.packages.sprvig recoveredValue2168 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2166));
                        throw recoveredValue2168;
                     } else {
                        tryExitrecoveredValue2169: {
                  try {
                           java.lang.String recoveredValue2170 = "BC";
                           ((java.security.cert.X509CRL)(recoveredValue2127)).verify((java.security.PublicKey)(arg4), (java.lang.String)(recoveredValue2170));
                           
                           break tryExitrecoveredValue2169;
                        } catch (java.lang.Exception recoveredValue2172) {
                           com.spire.presentation.packages.sprxlg recoveredValue2177 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019b\u0010F\u001cR\fr\u0014]\u0019Q\u0011"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue2178 = recoveredValue2177;
                           com.spire.presentation.packages.sprvig recoveredValue2180 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2178), (java.lang.Throwable)(recoveredValue2172));
                           throw recoveredValue2180;
                        }
                        }
                        java.math.BigInteger recoveredValue2181 = ((java.security.cert.X509Certificate)(arg1)).getSerialNumber();
                        java.security.cert.X509CRLEntry recoveredValue2182 = ((java.security.cert.X509CRL)(recoveredValue2127)).getRevokedCertificate((java.math.BigInteger)(recoveredValue2181));
                        java.security.cert.X509CRLEntry recoveredValue2183 = recoveredValue2182;
                        java.lang.Object recoveredValue2256;
                        joinrecoveredValue2184: {
                  if (recoveredValue2182 == null) {
                           com.spire.presentation.packages.sprxlg recoveredValue2189 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRIHtYPSMYB"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue2190 = recoveredValue2189;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2190), (int)(arg6));
                           recoveredValue2256 = (java.lang.Object)(recoveredValue2190);
                           break joinrecoveredValue2184;
                        } else {
                           java.lang.Object recoveredValue2192 = null;
                           boolean recoveredValue2193 = ((java.security.cert.X509CRLEntry)(recoveredValue2183)).hasExtensions();
                           java.lang.String recoveredValue2219;
                           joinrecoveredValue2194: {
                     if ((recoveredValue2193 ? 1 : 0) == 0) {
                              recoveredValue2219 = (java.lang.String)((java.lang.String)(recoveredValue2192));
                              break joinrecoveredValue2194;
                           } else {
                              com.spire.presentation.packages.sprqvg recoveredValue2212;
                              tryExitrecoveredValue2196: {
                        try {
                                 com.spire.presentation.packages.sprlem recoveredValue2197 = com.spire.presentation.packages.sprrdm.spr_u222E_;
                                 java.lang.String recoveredValue2198 = ((com.spire.presentation.packages.sprlem)(recoveredValue2197)).spr_u2539__u2018_();
                                 com.spire.presentation.packages.sprxgf recoveredValue2199 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2183), (java.lang.String)(recoveredValue2198));
                                 com.spire.presentation.packages.sprqvg recoveredValue2200 = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue2199));
                                 com.spire.presentation.packages.sprqvg recoveredValue2201 = recoveredValue2200;
                                 recoveredValue2212 = (com.spire.presentation.packages.sprqvg)(recoveredValue2201);
                                 break tryExitrecoveredValue2196;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue2203) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2208 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019f\u0010U\u0006[\u001bq\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2209 = recoveredValue2208;
                                 com.spire.presentation.packages.sprvig recoveredValue2211 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2209), (java.lang.Throwable)(recoveredValue2203));
                                 throw recoveredValue2211;
                              }
                              }
                              if (recoveredValue2212 == null) {
                                 recoveredValue2219 = (java.lang.String)((java.lang.String)(recoveredValue2192));
                                 break joinrecoveredValue2194;
                              } else {
                                 java.lang.String[] recoveredValue2214 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                                 int recoveredValue2215 = ((com.spire.presentation.packages.sprqvg)(recoveredValue2212)).spr_u2122__u232E_();
                                 java.lang.String recoveredValue2216 = recoveredValue2214[recoveredValue2215];
                                 java.lang.String recoveredValue2217 = recoveredValue2216;
                                 recoveredValue2219 = (java.lang.String)(recoveredValue2217);
                                 break joinrecoveredValue2194;
                              }
                           }
                           }
                           java.lang.String recoveredValue2226;
                           joinrecoveredValue2220: {
                     if (recoveredValue2219 != null) {
                              recoveredValue2226 = (java.lang.String)(recoveredValue2219);
                              break joinrecoveredValue2220;
                           } else {
                              java.lang.String[] recoveredValue2222 = com.spire.presentation.packages.sprnjg.spr_u2122_;
                              java.lang.String recoveredValue2223 = recoveredValue2222[7];
                              java.lang.String recoveredValue2224 = recoveredValue2223;
                              recoveredValue2226 = (java.lang.String)(recoveredValue2224);
                              break joinrecoveredValue2220;
                           }
                           }
                           com.spire.presentation.packages.sprpgg recoveredValue2229 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)(recoveredValue2226));
                           com.spire.presentation.packages.sprpgg recoveredValue2230 = recoveredValue2229;
                           java.util.Date recoveredValue2231 = ((java.security.cert.X509CRLEntry)(recoveredValue2183)).getRevocationDate();
                           boolean recoveredValue2232 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue2231));
                           if (!((recoveredValue2232 ? 1 : 0) != 0)) {
                              java.lang.String recoveredValue2234;
                              java.lang.String recoveredValue2235;
                              java.lang.String recoveredValue2236;
                              java.lang.Object[] recoveredValue2237;
                              com.spire.presentation.packages.sprefg recoveredValue2240;
                              com.spire.presentation.packages.sprxlg recoveredValue2241 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue2234 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue2235 = "\u007fCNRlGHNnCJOYQYT\u0012EYTHtYPSMYB";
                                 recoveredValue2236 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue2235));
                                 recoveredValue2237 = new java.lang.Object[2];
                                 recoveredValue2240 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue2183)).getRevocationDate())));
                                 ((java.lang.Object[])(recoveredValue2237))[0] = recoveredValue2240;
                                 ((java.lang.Object[])(recoveredValue2237))[1] = recoveredValue2230;
                                 yield (java.lang.String)(recoveredValue2234);
                              } }), (java.lang.String)(recoveredValue2236), (java.lang.Object[])(recoveredValue2237));
                              com.spire.presentation.packages.sprxlg recoveredValue2242 = recoveredValue2241;
                              com.spire.presentation.packages.sprvig recoveredValue2244 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2242));
                              throw recoveredValue2244;
                           }
                           java.lang.String recoveredValue2246;
                           java.lang.String recoveredValue2247;
                           java.lang.String recoveredValue2248;
                           java.lang.Object[] recoveredValue2249;
                           com.spire.presentation.packages.sprefg recoveredValue2252;
                           com.spire.presentation.packages.sprxlg recoveredValue2253 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                              recoveredValue2246 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                              recoveredValue2247 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[F\u0010B\u001a_\u0010P4R\u0001Q\u0007b\u0014X\u001cP\u0014@\u001c[\u001b";
                              recoveredValue2248 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue2247));
                              recoveredValue2249 = new java.lang.Object[2];
                              recoveredValue2252 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509CRLEntry)(recoveredValue2183)).getRevocationDate())));
                              ((java.lang.Object[])(recoveredValue2249))[0] = recoveredValue2252;
                              ((java.lang.Object[])(recoveredValue2249))[1] = recoveredValue2230;
                              yield (java.lang.String)(recoveredValue2246);
                           } }), (java.lang.String)(recoveredValue2248), (java.lang.Object[])(recoveredValue2249));
                           com.spire.presentation.packages.sprxlg recoveredValue2254 = recoveredValue2253;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2254), (int)(arg6));
                           recoveredValue2256 = (java.lang.Object)(recoveredValue2226);
                           break joinrecoveredValue2184;
                        }
                        }
                        java.util.Date recoveredValue2257 = ((java.security.cert.X509CRL)(recoveredValue2127)).getNextUpdate();
                        java.util.Date recoveredValue2258 = recoveredValue2257;
                        joinrecoveredValue2259: {
                  if (recoveredValue2257 == null) {
                           
                           break joinrecoveredValue2259;
                        } else {
                           boolean recoveredValue2261 = ((java.util.Date)(arg2)).before((java.util.Date)(recoveredValue2258));
                           if ((recoveredValue2261 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue2259;
                           } else {
                              java.lang.String recoveredValue2264;
                              java.lang.String recoveredValue2265;
                              java.lang.String recoveredValue2266;
                              java.lang.Object[] recoveredValue2267;
                              com.spire.presentation.packages.sprefg recoveredValue2269;
                              com.spire.presentation.packages.sprxlg recoveredValue2270 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue2264 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue2265 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X D\u0011U\u0001Q4B\u0014]\u0019U\u0017X\u0010";
                                 recoveredValue2266 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue2265));
                                 recoveredValue2267 = new java.lang.Object[1];
                                 recoveredValue2269 = new com.spire.presentation.packages.sprefg((java.lang.Object)(recoveredValue2258));
                                 ((java.lang.Object[])(recoveredValue2267))[0] = recoveredValue2269;
                                 yield (java.lang.String)(recoveredValue2264);
                              } }), (java.lang.String)(recoveredValue2266), (java.lang.Object[])(recoveredValue2267));
                              com.spire.presentation.packages.sprxlg recoveredValue2271 = recoveredValue2270;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2271), (int)(arg6));
                              
                              break joinrecoveredValue2259;
                           }
                        }
                        }
                        com.spire.presentation.packages.sprxgf recoveredValue2287;
                        tryExitrecoveredValue2273: {
                  try {
                           java.lang.String recoveredValue2274 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                           com.spire.presentation.packages.sprxgf recoveredValue2275 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2127), (java.lang.String)(recoveredValue2274));
                           com.spire.presentation.packages.sprxgf recoveredValue2276 = recoveredValue2275;
                           recoveredValue2287 = (com.spire.presentation.packages.sprxgf)(recoveredValue2276);
                           break tryExitrecoveredValue2273;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue2278) {
                           com.spire.presentation.packages.sprxlg recoveredValue2283 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012BUUHTlRy^HcNTST"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue2284 = recoveredValue2283;
                           com.spire.presentation.packages.sprvig recoveredValue2286 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2284));
                           throw recoveredValue2286;
                        }
                        }
                        com.spire.presentation.packages.sprxgf recoveredValue2302;
                        tryExitrecoveredValue2288: {
                  try {
                           java.lang.String recoveredValue2289 = com.spire.presentation.packages.sprnjg.spr_u201D_;
                           com.spire.presentation.packages.sprxgf recoveredValue2290 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2127), (java.lang.String)(recoveredValue2289));
                           com.spire.presentation.packages.sprxgf recoveredValue2291 = recoveredValue2290;
                           recoveredValue2302 = (com.spire.presentation.packages.sprxgf)(recoveredValue2291);
                           break tryExitrecoveredValue2288;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue2293) {
                           com.spire.presentation.packages.sprxlg recoveredValue2298 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[P\u0010X\u0001U6F\u0019q\r@0F\u0007[\u0007"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue2299 = recoveredValue2298;
                           com.spire.presentation.packages.sprvig recoveredValue2301 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2299));
                           throw recoveredValue2301;
                        }
                        }
                        if (recoveredValue2302 == null) {
                           joinrecoveredValue2303: {
                     if (recoveredValue2287 == null) {
                              
                              break joinrecoveredValue2303;
                           } else {
                              com.spire.presentation.packages.sprwzl recoveredValue2305 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue2287));
                              com.spire.presentation.packages.sprwzl recoveredValue2306 = recoveredValue2305;
                              java.lang.Object recoveredValue2307 = null;
                              com.spire.presentation.packages.sprbcm recoveredValue2323;
                              tryExitrecoveredValue2308: {
                        try {
                                 java.lang.String recoveredValue2309 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                 com.spire.presentation.packages.sprxgf recoveredValue2310 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue2309));
                                 com.spire.presentation.packages.sprbcm recoveredValue2311 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2310));
                                 com.spire.presentation.packages.sprbcm recoveredValue2312 = recoveredValue2311;
                                 recoveredValue2323 = (com.spire.presentation.packages.sprbcm)(recoveredValue2312);
                                 break tryExitrecoveredValue2308;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue2314) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2319 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2320 = recoveredValue2319;
                                 com.spire.presentation.packages.sprvig recoveredValue2322 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2320), (java.lang.Throwable)(recoveredValue2314));
                                 throw recoveredValue2322;
                              }
                              }
                              boolean recoveredValue2324 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2306)).spr_u203C__u21C7_();
                              joinrecoveredValue2325: {
                        if ((recoveredValue2324 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue2325;
                              } else {
                                 if (recoveredValue2323 == null) {
                                    
                                    break joinrecoveredValue2325;
                                 } else {
                                    boolean recoveredValue2328 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2323)).spr_u2578__u21C7_();
                                    if (!((recoveredValue2328 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue2333 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2334 = recoveredValue2333;
                                       com.spire.presentation.packages.sprvig recoveredValue2336 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2334));
                                       throw recoveredValue2336;
                                    }
                                    
                                    break joinrecoveredValue2325;
                                 }
                              }
                              }
                              boolean recoveredValue2338 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2306)).spr_u322C__u20DD__u21A0_();
                              joinrecoveredValue2339: {
                        if ((recoveredValue2338 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue2339;
                              } else {
                                 joinrecoveredValue2341: {
                           if (recoveredValue2323 == null) {
                                    
                                    break joinrecoveredValue2341;
                                 } else {
                                    boolean recoveredValue2343 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2323)).spr_u2578__u21C7_();
                                    if (!((recoveredValue2343 ? 1 : 0) != 0)) {
                                       
                                       break joinrecoveredValue2341;
                                    }
                                    
                                    break joinrecoveredValue2339;
                                 }
                                 }
                                 com.spire.presentation.packages.sprxlg recoveredValue2350 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2351 = recoveredValue2350;
                                 com.spire.presentation.packages.sprvig recoveredValue2353 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2351));
                                 throw recoveredValue2353;
                              }
                              }
                              boolean recoveredValue2354 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2306)).spr_u2554__u21AE_();
                              if (!((recoveredValue2354 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2359 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2360 = recoveredValue2359;
                                 com.spire.presentation.packages.sprvig recoveredValue2362 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2360));
                                 throw recoveredValue2362;
                              }
                              
                              break joinrecoveredValue2303;
                           }
                           }
                           if (!(recoveredValue2126 != 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue2368 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2369 = recoveredValue2368;
                              com.spire.presentation.packages.sprvig recoveredValue2371 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2369));
                              throw recoveredValue2371;
                           }
                           return;
                        } else {
                           com.spire.presentation.packages.sprwng recoveredValue2373 = new com.spire.presentation.packages.sprwng();
                           com.spire.presentation.packages.sprwng recoveredValue2374 = recoveredValue2373;
                           tryExitrecoveredValue2375: {
                     try {
                              javax.security.auth.x500.X500Principal recoveredValue2376 = com.spire.presentation.packages.sprvfg.spr_u2550__u201C_((java.security.cert.X509CRL)(recoveredValue2127));
                              byte[] recoveredValue2377 = ((javax.security.auth.x500.X500Principal)(recoveredValue2376)).getEncoded();
                              ((com.spire.presentation.packages.sprwng)(recoveredValue2374)).addIssuerName((byte[])(recoveredValue2377));
                              
                              break tryExitrecoveredValue2375;
                           } catch (java.io.IOException recoveredValue2379) {
                              com.spire.presentation.packages.sprxlg recoveredValue2384 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPoOUICNcDEYVHOSH"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2385 = recoveredValue2384;
                              com.spire.presentation.packages.sprvig recoveredValue2387 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2385), (java.lang.Throwable)(recoveredValue2379));
                              throw recoveredValue2387;
                           }
                           }
                           com.spire.presentation.packages.sprktm recoveredValue2388 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue2302));
                           java.math.BigInteger recoveredValue2389 = ((com.spire.presentation.packages.sprktm)(recoveredValue2388)).spr_u322C__u20DD__u21C6_();
                           ((com.spire.presentation.packages.sprwng)(recoveredValue2374)).setMinCRLNumber((java.math.BigInteger)(recoveredValue2389));
                           tryExitrecoveredValue2390: {
                     try {
                              java.lang.String recoveredValue2391 = com.spire.presentation.packages.sprnjg.spr_u00A7_;
                              com.spire.presentation.packages.sprxgf recoveredValue2392 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2127), (java.lang.String)(recoveredValue2391));
                              com.spire.presentation.packages.sprktm recoveredValue2393 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue2392));
                              java.math.BigInteger recoveredValue2394 = ((com.spire.presentation.packages.sprktm)(recoveredValue2393)).spr_u322C__u20DD__u21C6_();
                              java.math.BigInteger recoveredValue2395 = java.math.BigInteger.valueOf((long)(1L));
                              java.math.BigInteger recoveredValue2396 = ((java.math.BigInteger)(recoveredValue2394)).subtract((java.math.BigInteger)(recoveredValue2395));
                              ((com.spire.presentation.packages.sprwng)(recoveredValue2374)).setMaxCRLNumber((java.math.BigInteger)(recoveredValue2396));
                              
                              break tryExitrecoveredValue2390;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue2398) {
                              com.spire.presentation.packages.sprxlg recoveredValue2403 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X;V\u0007q\r@0F\u0007[\u0007"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2404 = recoveredValue2403;
                              com.spire.presentation.packages.sprvig recoveredValue2406 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2404), (java.lang.Throwable)(recoveredValue2398));
                              throw recoveredValue2406;
                           }
                           }
                           int recoveredValue2407 = 0;
                           java.util.Iterator recoveredValue2422;
                           tryExitrecoveredValue2408: {
                     try {
                              java.util.Set recoveredValue2409 = com.spire.presentation.packages.sprgkg.spr_u322B__u20E1__u2328_((com.spire.presentation.packages.sprwng)(recoveredValue2374), (java.security.cert.PKIXParameters)(arg0));
                              java.util.Iterator recoveredValue2410 = ((java.util.Set)(recoveredValue2409)).iterator();
                              java.util.Iterator recoveredValue2411 = recoveredValue2410;
                              recoveredValue2422 = (java.util.Iterator)(recoveredValue2411);
                              break tryExitrecoveredValue2408;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue2413) {
                              com.spire.presentation.packages.sprxlg recoveredValue2418 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\b_TPcDRNG_RUIRcNTST"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue2419 = recoveredValue2418;
                              com.spire.presentation.packages.sprvig recoveredValue2421 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2419), (java.lang.Throwable)(recoveredValue2413));
                              throw recoveredValue2421;
                           }
                           }
                           boolean recoveredValue2423 = ((java.util.Iterator)(recoveredValue2422)).hasNext();
                           if ((recoveredValue2423 ? 1 : 0) == 0) {
                              if (!(recoveredValue2407 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2428 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2429 = recoveredValue2428;
                                 com.spire.presentation.packages.sprvig recoveredValue2431 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2429));
                                 throw recoveredValue2431;
                              }
                              joinrecoveredValue2432: {
                        if (recoveredValue2287 == null) {
                                 
                                 break joinrecoveredValue2432;
                              } else {
                                 com.spire.presentation.packages.sprwzl recoveredValue2434 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue2287));
                                 com.spire.presentation.packages.sprwzl recoveredValue2435 = recoveredValue2434;
                                 java.lang.Object recoveredValue2436 = null;
                                 com.spire.presentation.packages.sprbcm recoveredValue2452;
                                 tryExitrecoveredValue2437: {
                           try {
                                    java.lang.String recoveredValue2438 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                    com.spire.presentation.packages.sprxgf recoveredValue2439 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue2438));
                                    com.spire.presentation.packages.sprbcm recoveredValue2440 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2439));
                                    com.spire.presentation.packages.sprbcm recoveredValue2441 = recoveredValue2440;
                                    recoveredValue2452 = (com.spire.presentation.packages.sprbcm)(recoveredValue2441);
                                    break tryExitrecoveredValue2437;
                                 } catch (com.spire.presentation.packages.sprglg recoveredValue2443) {
                                    com.spire.presentation.packages.sprxlg recoveredValue2448 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue2449 = recoveredValue2448;
                                    com.spire.presentation.packages.sprvig recoveredValue2451 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2449), (java.lang.Throwable)(recoveredValue2443));
                                    throw recoveredValue2451;
                                 }
                                 }
                                 boolean recoveredValue2453 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2435)).spr_u203C__u21C7_();
                                 joinrecoveredValue2454: {
                           if ((recoveredValue2453 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue2454;
                                 } else {
                                    if (recoveredValue2452 == null) {
                                       
                                       break joinrecoveredValue2454;
                                    } else {
                                       boolean recoveredValue2457 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2452)).spr_u2578__u21C7_();
                                       if (!((recoveredValue2457 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue2462 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue2463 = recoveredValue2462;
                                          com.spire.presentation.packages.sprvig recoveredValue2465 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2463));
                                          throw recoveredValue2465;
                                       }
                                       
                                       break joinrecoveredValue2454;
                                    }
                                 }
                                 }
                                 boolean recoveredValue2467 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2435)).spr_u322C__u20DD__u21A0_();
                                 joinrecoveredValue2468: {
                           if ((recoveredValue2467 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue2468;
                                 } else {
                                    joinrecoveredValue2470: {
                              if (recoveredValue2452 == null) {
                                       
                                       break joinrecoveredValue2470;
                                    } else {
                                       boolean recoveredValue2472 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2452)).spr_u2578__u21C7_();
                                       if (!((recoveredValue2472 ? 1 : 0) != 0)) {
                                          
                                          break joinrecoveredValue2470;
                                       }
                                       
                                       break joinrecoveredValue2468;
                                    }
                                    }
                                    com.spire.presentation.packages.sprxlg recoveredValue2479 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue2480 = recoveredValue2479;
                                    com.spire.presentation.packages.sprvig recoveredValue2482 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2480));
                                    throw recoveredValue2482;
                                 }
                                 }
                                 boolean recoveredValue2483 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2435)).spr_u2554__u21AE_();
                                 if (!((recoveredValue2483 ? 1 : 0) == 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue2488 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue2489 = recoveredValue2488;
                                    com.spire.presentation.packages.sprvig recoveredValue2491 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2489));
                                    throw recoveredValue2491;
                                 }
                                 
                                 break joinrecoveredValue2432;
                              }
                              }
                              if (!(recoveredValue2126 != 0)) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2497 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2498 = recoveredValue2497;
                                 com.spire.presentation.packages.sprvig recoveredValue2500 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2498));
                                 throw recoveredValue2500;
                              }
                              return;
                           } else {
                              java.lang.Object recoveredValue2501 = ((java.util.Iterator)(recoveredValue2422)).next();
                              java.security.cert.X509CRL recoveredValue2502 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue2501));
                              java.security.cert.X509CRL recoveredValue2503 = recoveredValue2502;
                              com.spire.presentation.packages.sprxgf recoveredValue2518;
                              tryExitrecoveredValue2504: {
                        try {
                                 java.lang.String recoveredValue2505 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                 com.spire.presentation.packages.sprxgf recoveredValue2506 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2503), (java.lang.String)(recoveredValue2505));
                                 com.spire.presentation.packages.sprxgf recoveredValue2507 = recoveredValue2506;
                                 recoveredValue2518 = (com.spire.presentation.packages.sprxgf)(recoveredValue2507);
                                 break tryExitrecoveredValue2504;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue2509) {
                                 com.spire.presentation.packages.sprxlg recoveredValue2514 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue2515 = recoveredValue2514;
                                 com.spire.presentation.packages.sprvig recoveredValue2517 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2515), (java.lang.Throwable)(recoveredValue2509));
                                 throw recoveredValue2517;
                              }
                              }
                              boolean recoveredValue2519 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue2287), (java.lang.Object)(recoveredValue2518));
                              if ((recoveredValue2519 ? 1 : 0) == 0) {
                                 int recoveredValue2520 = (int)(recoveredValue2407);
                                 looprecoveredValue2521: while (true) {
                                    boolean recoveredValue2522 = ((java.util.Iterator)(recoveredValue2422)).hasNext();
                                    int recoveredValue2547;
                                    int recoveredValue2548;
                                    joinrecoveredValue2523: {
                              if ((recoveredValue2522 ? 1 : 0) == 0) {
                                       recoveredValue2547 = (int)(recoveredValue2520);
                              recoveredValue2548 = (int)(recoveredValue2520);
                                       break joinrecoveredValue2523;
                                    } else {
                                       java.lang.Object recoveredValue2525 = ((java.util.Iterator)(recoveredValue2422)).next();
                                       java.security.cert.X509CRL recoveredValue2526 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue2525));
                                       java.security.cert.X509CRL recoveredValue2527 = recoveredValue2526;
                                       com.spire.presentation.packages.sprxgf recoveredValue2542;
                                       tryExitrecoveredValue2528: {
                                 try {
                                          java.lang.String recoveredValue2529 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                                          com.spire.presentation.packages.sprxgf recoveredValue2530 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue2527), (java.lang.String)(recoveredValue2529));
                                          com.spire.presentation.packages.sprxgf recoveredValue2531 = recoveredValue2530;
                                          recoveredValue2542 = (com.spire.presentation.packages.sprxgf)(recoveredValue2531);
                                          break tryExitrecoveredValue2528;
                                       } catch (com.spire.presentation.packages.sprglg recoveredValue2533) {
                                          com.spire.presentation.packages.sprxlg recoveredValue2538 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0011]\u0006@\u0007d\u0001q\r@0F\u0007[\u0007"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue2539 = recoveredValue2538;
                                          com.spire.presentation.packages.sprvig recoveredValue2541 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2539), (java.lang.Throwable)(recoveredValue2533));
                                          throw recoveredValue2541;
                                       }
                                       }
                                       boolean recoveredValue2543 = com.spire.presentation.packages.sprmye.spr_u2512__u222C_((java.lang.Object)(recoveredValue2287), (java.lang.Object)(recoveredValue2542));
                                       if ((recoveredValue2543 ? 1 : 0) == 0) {
                                          int recoveredValue2544 = (int)(recoveredValue2520);
                                          recoveredValue2520 = recoveredValue2544;
                                          continue looprecoveredValue2521;
                                       } else {
                                          int recoveredValue2545 = 1;
                                          recoveredValue2547 = (int)(recoveredValue2545);
                              recoveredValue2548 = (int)(1);
                                          break joinrecoveredValue2523;
                                       }
                                    }
                                    }
                                    if (!(recoveredValue2548 != 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue2553 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2554 = recoveredValue2553;
                                       com.spire.presentation.packages.sprvig recoveredValue2556 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2554));
                                       throw recoveredValue2556;
                                    }
                                    joinrecoveredValue2557: {
                              if (recoveredValue2287 == null) {
                                       
                                       break joinrecoveredValue2557;
                                    } else {
                                       com.spire.presentation.packages.sprwzl recoveredValue2559 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue2287));
                                       com.spire.presentation.packages.sprwzl recoveredValue2560 = recoveredValue2559;
                                       java.lang.Object recoveredValue2561 = null;
                                       com.spire.presentation.packages.sprbcm recoveredValue2577;
                                       tryExitrecoveredValue2562: {
                                 try {
                                          java.lang.String recoveredValue2563 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                          com.spire.presentation.packages.sprxgf recoveredValue2564 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue2563));
                                          com.spire.presentation.packages.sprbcm recoveredValue2565 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2564));
                                          com.spire.presentation.packages.sprbcm recoveredValue2566 = recoveredValue2565;
                                          recoveredValue2577 = (com.spire.presentation.packages.sprbcm)(recoveredValue2566);
                                          break tryExitrecoveredValue2562;
                                       } catch (com.spire.presentation.packages.sprglg recoveredValue2568) {
                                          com.spire.presentation.packages.sprxlg recoveredValue2573 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue2574 = recoveredValue2573;
                                          com.spire.presentation.packages.sprvig recoveredValue2576 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2574), (java.lang.Throwable)(recoveredValue2568));
                                          throw recoveredValue2576;
                                       }
                                       }
                                       boolean recoveredValue2578 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2560)).spr_u203C__u21C7_();
                                       joinrecoveredValue2579: {
                                 if ((recoveredValue2578 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue2579;
                                       } else {
                                          if (recoveredValue2577 == null) {
                                             
                                             break joinrecoveredValue2579;
                                          } else {
                                             boolean recoveredValue2582 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2577)).spr_u2578__u21C7_();
                                             if (!((recoveredValue2582 ? 1 : 0) == 0)) {
                                                com.spire.presentation.packages.sprxlg recoveredValue2587 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                                com.spire.presentation.packages.sprxlg recoveredValue2588 = recoveredValue2587;
                                                com.spire.presentation.packages.sprvig recoveredValue2590 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2588));
                                                throw recoveredValue2590;
                                             }
                                             
                                             break joinrecoveredValue2579;
                                          }
                                       }
                                       }
                                       boolean recoveredValue2592 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2560)).spr_u322C__u20DD__u21A0_();
                                       joinrecoveredValue2593: {
                                 if ((recoveredValue2592 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue2593;
                                       } else {
                                          joinrecoveredValue2595: {
                                    if (recoveredValue2577 == null) {
                                             
                                             break joinrecoveredValue2595;
                                          } else {
                                             boolean recoveredValue2597 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2577)).spr_u2578__u21C7_();
                                             if (!((recoveredValue2597 ? 1 : 0) != 0)) {
                                                
                                                break joinrecoveredValue2595;
                                             }
                                             
                                             break joinrecoveredValue2593;
                                          }
                                          }
                                          com.spire.presentation.packages.sprxlg recoveredValue2604 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue2605 = recoveredValue2604;
                                          com.spire.presentation.packages.sprvig recoveredValue2607 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2605));
                                          throw recoveredValue2607;
                                       }
                                       }
                                       boolean recoveredValue2608 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2560)).spr_u2554__u21AE_();
                                       if (!((recoveredValue2608 ? 1 : 0) == 0)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue2613 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue2614 = recoveredValue2613;
                                          com.spire.presentation.packages.sprvig recoveredValue2616 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2614));
                                          throw recoveredValue2616;
                                       }
                                       
                                       break joinrecoveredValue2557;
                                    }
                                    }
                                    if (!(recoveredValue2126 != 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue2622 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2623 = recoveredValue2622;
                                       com.spire.presentation.packages.sprvig recoveredValue2625 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2623));
                                       throw recoveredValue2625;
                                    }
                                    return;
                                 }
                              } else {
                                 int recoveredValue2626 = 1;
                                 if (!(1 != 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue2631 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012HSd]UYenj"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue2632 = recoveredValue2631;
                                    com.spire.presentation.packages.sprvig recoveredValue2634 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2632));
                                    throw recoveredValue2634;
                                 }
                                 joinrecoveredValue2635: {
                           if (recoveredValue2287 == null) {
                                    
                                    break joinrecoveredValue2635;
                                 } else {
                                    com.spire.presentation.packages.sprwzl recoveredValue2637 = com.spire.presentation.packages.sprwzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue2287));
                                    com.spire.presentation.packages.sprwzl recoveredValue2638 = recoveredValue2637;
                                    java.lang.Object recoveredValue2639 = null;
                                    com.spire.presentation.packages.sprbcm recoveredValue2655;
                                    tryExitrecoveredValue2640: {
                              try {
                                       java.lang.String recoveredValue2641 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                                       com.spire.presentation.packages.sprxgf recoveredValue2642 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg1), (java.lang.String)(recoveredValue2641));
                                       com.spire.presentation.packages.sprbcm recoveredValue2643 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2642));
                                       com.spire.presentation.packages.sprbcm recoveredValue2644 = recoveredValue2643;
                                       recoveredValue2655 = (com.spire.presentation.packages.sprbcm)(recoveredValue2644);
                                       break tryExitrecoveredValue2640;
                                    } catch (com.spire.presentation.packages.sprglg recoveredValue2646) {
                                       com.spire.presentation.packages.sprxlg recoveredValue2651 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019v6q\r@0F\u0007[\u0007"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2652 = recoveredValue2651;
                                       com.spire.presentation.packages.sprvig recoveredValue2654 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2652), (java.lang.Throwable)(recoveredValue2646));
                                       throw recoveredValue2654;
                                    }
                                    }
                                    boolean recoveredValue2656 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2638)).spr_u203C__u21C7_();
                                    joinrecoveredValue2657: {
                              if ((recoveredValue2656 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue2657;
                                    } else {
                                       if (recoveredValue2655 == null) {
                                          
                                          break joinrecoveredValue2657;
                                       } else {
                                          boolean recoveredValue2660 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2655)).spr_u2578__u21C7_();
                                          if (!((recoveredValue2660 ? 1 : 0) == 0)) {
                                             com.spire.presentation.packages.sprxlg recoveredValue2665 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_iUYT\u007fCNR"))))));
                                             com.spire.presentation.packages.sprxlg recoveredValue2666 = recoveredValue2665;
                                             com.spire.presentation.packages.sprvig recoveredValue2668 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2666));
                                             throw recoveredValue2668;
                                          }
                                          
                                          break joinrecoveredValue2657;
                                       }
                                    }
                                    }
                                    boolean recoveredValue2670 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2638)).spr_u322C__u20DD__u21A0_();
                                    joinrecoveredValue2671: {
                              if ((recoveredValue2670 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue2671;
                                    } else {
                                       joinrecoveredValue2673: {
                                 if (recoveredValue2655 == null) {
                                          
                                          break joinrecoveredValue2673;
                                       } else {
                                          boolean recoveredValue2675 = ((com.spire.presentation.packages.sprbcm)(recoveredValue2655)).spr_u2578__u21C7_();
                                          if (!((recoveredValue2675 ? 1 : 0) != 0)) {
                                             
                                             break joinrecoveredValue2673;
                                          }
                                          
                                          break joinrecoveredValue2671;
                                       }
                                       }
                                       com.spire.presentation.packages.sprxlg recoveredValue2682 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019{\u001bX\fw\u0014w\u0010F\u0001"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2683 = recoveredValue2682;
                                       com.spire.presentation.packages.sprvig recoveredValue2685 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2683));
                                       throw recoveredValue2685;
                                    }
                                    }
                                    boolean recoveredValue2686 = ((com.spire.presentation.packages.sprwzl)(recoveredValue2638)).spr_u2554__u21AE_();
                                    if (!((recoveredValue2686 ? 1 : 0) == 0)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue2691 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJsHP_}RHT\u007fCNR"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue2692 = recoveredValue2691;
                                       com.spire.presentation.packages.sprvig recoveredValue2694 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2692));
                                       throw recoveredValue2694;
                                    }
                                    
                                    break joinrecoveredValue2635;
                                 }
                                 }
                                 if (!(recoveredValue2126 != 0)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue2700 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011w\u0007X3[\u0000Z\u0011"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue2701 = recoveredValue2700;
                                    com.spire.presentation.packages.sprvig recoveredValue2703 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue2701));
                                    throw recoveredValue2703;
                                 }
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

   }

   public void spr_u222F__u2326_/* $VF was: spr∯⌦ */(sprxlg sprxlg) {
      this.spr_u2022_[0].add(sprxlg);
   }

   private java.security.cert.X509CRL spr_u2551__u201C_(java.lang.String arg0) throws com.spire.presentation.packages.sprvig {
      java.lang.Object recoveredValue0 = null;
      try {
         java.net.URL recoveredValue2 = new java.net.URL((java.lang.String)(arg0));
         java.net.URL recoveredValue3 = recoveredValue2;
         java.lang.String recoveredValue4 = ((java.net.URL)(recoveredValue2)).getProtocol();
         java.lang.String recoveredValue5 = "http";
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue5));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            java.net.URLConnection recoveredValue7 = ((java.net.URL)(recoveredValue3)).openConnection();
            java.net.HttpURLConnection recoveredValue8 = (java.net.HttpURLConnection)((java.lang.Object)(recoveredValue7));
            java.net.HttpURLConnection recoveredValue9 = recoveredValue8;
            ((java.net.HttpURLConnection)(recoveredValue9)).setUseCaches((boolean)(((0 & 1) != 0)));
            ((java.net.HttpURLConnection)(recoveredValue8)).setDoInput((boolean)(((1 & 1) != 0)));
            ((java.net.HttpURLConnection)(recoveredValue9)).connect();
            int recoveredValue10 = ((java.net.HttpURLConnection)(recoveredValue8)).getResponseCode();
            if (recoveredValue10 != 200) {
               java.lang.Exception recoveredValue13 = new java.lang.Exception((java.lang.String)((((java.net.HttpURLConnection)(recoveredValue9)).getResponseMessage())));
               throw recoveredValue13;
            } else {
               java.lang.String recoveredValue14 = "~\u0012\u0013\f\u001f";
               java.lang.String recoveredValue15 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
               java.lang.String recoveredValue16 = "BC";
               java.security.cert.CertificateFactory recoveredValue17 = java.security.cert.CertificateFactory.getInstance((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
               java.io.InputStream recoveredValue18 = ((java.net.HttpURLConnection)(recoveredValue9)).getInputStream();
               java.security.cert.CRL recoveredValue19 = ((java.security.cert.CertificateFactory)(recoveredValue17)).generateCRL((java.io.InputStream)(recoveredValue18));
               java.security.cert.X509CRL recoveredValue20 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue19));
               java.security.cert.X509CRL recoveredValue21 = recoveredValue20;
               return (java.security.cert.X509CRL)(recoveredValue21);
            }
         } else {
            java.lang.String recoveredValue22 = ((java.net.URL)(recoveredValue3)).getProtocol();
            java.lang.String recoveredValue23 = "https";
            boolean recoveredValue24 = ((java.lang.String)(recoveredValue22)).equals((java.lang.Object)(recoveredValue23));
            if ((recoveredValue24 ? 1 : 0) == 0) {
               return (java.security.cert.X509CRL)((java.security.cert.X509CRL)(recoveredValue0));
            } else {
               java.net.URLConnection recoveredValue25 = ((java.net.URL)(recoveredValue3)).openConnection();
               java.net.HttpURLConnection recoveredValue26 = (java.net.HttpURLConnection)((java.lang.Object)(recoveredValue25));
               java.net.HttpURLConnection recoveredValue27 = recoveredValue26;
               ((java.net.HttpURLConnection)(recoveredValue27)).setUseCaches((boolean)(((0 & 1) != 0)));
               ((java.net.HttpURLConnection)(recoveredValue26)).setDoInput((boolean)(((1 & 1) != 0)));
               ((java.net.HttpURLConnection)(recoveredValue27)).connect();
               int recoveredValue28 = ((java.net.HttpURLConnection)(recoveredValue26)).getResponseCode();
               if (recoveredValue28 != 200) {
                  java.lang.Exception recoveredValue31 = new java.lang.Exception((java.lang.String)((((java.net.HttpURLConnection)(recoveredValue27)).getResponseMessage())));
                  throw recoveredValue31;
               } else {
                  java.lang.String recoveredValue32 = "~\u0012\u0013\f\u001f";
                  java.lang.String recoveredValue33 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                  java.lang.String recoveredValue34 = "BC";
                  java.security.cert.CertificateFactory recoveredValue35 = java.security.cert.CertificateFactory.getInstance((java.lang.String)(recoveredValue33), (java.lang.String)(recoveredValue34));
                  java.io.InputStream recoveredValue36 = ((java.net.HttpURLConnection)(recoveredValue27)).getInputStream();
                  java.security.cert.CRL recoveredValue37 = ((java.security.cert.CertificateFactory)(recoveredValue35)).generateCRL((java.io.InputStream)(recoveredValue36));
                  java.security.cert.X509CRL recoveredValue38 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue37));
                  java.security.cert.X509CRL recoveredValue39 = recoveredValue38;
                  return (java.security.cert.X509CRL)(recoveredValue39);
               }
            }
         }
      } catch (java.lang.Exception recoveredValue40) {
         java.lang.String recoveredValue42;
         java.lang.String recoveredValue43;
         java.lang.String recoveredValue44;
         java.lang.Object[] recoveredValue45;
         com.spire.presentation.packages.sprckg recoveredValue47;
         java.lang.String recoveredValue48;
         java.lang.Class recoveredValue49;
         java.lang.String recoveredValue50;
         com.spire.presentation.packages.sprxlg recoveredValue51 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
            recoveredValue42 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
            recoveredValue43 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0019[\u0014P6F\u0019p\u001cG\u0001d\u001a]\u001b@0F\u0007[\u0007";
            recoveredValue44 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
            recoveredValue45 = new java.lang.Object[4];
            recoveredValue47 = new com.spire.presentation.packages.sprckg((java.lang.Object)(arg0));
            ((java.lang.Object[])(recoveredValue45))[0] = recoveredValue47;
            recoveredValue48 = ((java.lang.Exception)(recoveredValue40)).getMessage();
            ((java.lang.Object[])(recoveredValue45))[1] = recoveredValue48;
            ((java.lang.Object[])(recoveredValue45))[2] = recoveredValue40;
            recoveredValue49 = ((java.lang.Object)(recoveredValue40)).getClass();
            recoveredValue50 = ((java.lang.Class)(recoveredValue49)).getName();
            ((java.lang.Object[])(recoveredValue45))[3] = recoveredValue50;
            yield (java.lang.String)(recoveredValue42);
         } }), (java.lang.String)(recoveredValue44), (java.lang.Object[])(recoveredValue45));
         com.spire.presentation.packages.sprxlg recoveredValue52 = recoveredValue51;
         com.spire.presentation.packages.sprvig recoveredValue54 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue52));
         throw recoveredValue54;
      }
   }

   private void spr_u2026__u201D_() {
      java.security.cert.PKIXParameters recoveredValue0 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
      java.util.List recoveredValue1 = ((java.security.cert.PKIXParameters)(recoveredValue0)).getCertPathCheckers();
      java.util.List recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = ((java.util.List)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      looprecoveredValue5: while (true) {
         try {
            tryExitrecoveredValue6: {
      try {
               boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).hasNext();
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  
                  break tryExitrecoveredValue6;
               } else {
                  java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
                  java.security.cert.PKIXCertPathChecker recoveredValue10 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue9));
                  ((java.security.cert.PKIXCertPathChecker)(recoveredValue10)).init((boolean)(((0 & 1) != 0)));
                  continue looprecoveredValue5;
               }
            } catch (java.security.cert.CertPathValidatorException recoveredValue11) {
               java.lang.String recoveredValue13;
               java.lang.String recoveredValue14;
               java.lang.String recoveredValue15;
               java.lang.Object[] recoveredValue16;
               java.lang.String recoveredValue17;
               java.lang.Class recoveredValue18;
               java.lang.String recoveredValue19;
               com.spire.presentation.packages.sprxlg recoveredValue20 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue13 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue14 = "eYTHv]RTtYPUCKCN\b_CNRlGHN\u007fNYEWCNcNTST";
                  recoveredValue15 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
                  recoveredValue16 = new java.lang.Object[3];
                  recoveredValue17 = ((java.security.cert.CertPathValidatorException)(recoveredValue11)).getMessage();
                  ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue17;
                  ((java.lang.Object[])(recoveredValue16))[1] = recoveredValue11;
                  recoveredValue18 = ((java.lang.Object)(recoveredValue11)).getClass();
                  recoveredValue19 = ((java.lang.Class)(recoveredValue18)).getName();
                  ((java.lang.Object[])(recoveredValue16))[2] = recoveredValue19;
                  yield (java.lang.String)(recoveredValue13);
               } }), (java.lang.String)(recoveredValue15), (java.lang.Object[])(recoveredValue16));
               com.spire.presentation.packages.sprxlg recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprvig recoveredValue23 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue21), (java.lang.Throwable)(recoveredValue11));
               throw recoveredValue23;
            }
            }
            java.lang.Object recoveredValue24 = null;
            java.util.List recoveredValue25 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
            int recoveredValue26 = ((java.util.List)(recoveredValue25)).size();
            int recoveredValue27 = (recoveredValue26 - 1);
            int recoveredValue28 = recoveredValue27;
            java.security.cert.X509Certificate recoveredValue29 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue24));
            int recoveredValue30 = (int)(recoveredValue28);
            looprecoveredValue31: while (true) {
               if (recoveredValue30 < 0) {
                  return;
               } else {
                  java.util.List recoveredValue32 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
                  java.lang.Object recoveredValue33 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue30));
                  java.security.cert.X509Certificate recoveredValue34 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue33));
                  java.security.cert.X509Certificate recoveredValue35 = recoveredValue34;
                  java.util.Set recoveredValue36 = ((java.security.cert.X509Certificate)(recoveredValue34)).getCriticalExtensionOIDs();
                  java.util.Set recoveredValue37 = recoveredValue36;
                  if (recoveredValue36 == null) {
                     int recoveredValue38 = recoveredValue30 + (-1);
                     java.security.cert.X509Certificate recoveredValue39 = (java.security.cert.X509Certificate)(recoveredValue35);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue29 = recoveredValue39;
                     recoveredValue30 = recoveredValue40;
                     continue looprecoveredValue31;
                  } else {
                     boolean recoveredValue41 = ((java.util.Set)(recoveredValue37)).isEmpty();
                     if ((recoveredValue41 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue42 = com.spire.presentation.packages.sprnjg.spr_uFE3B_;
                        boolean recoveredValue43 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue42));
                        java.lang.String recoveredValue44 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                        boolean recoveredValue45 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue44));
                        java.lang.String recoveredValue46 = com.spire.presentation.packages.sprnjg.spr_u203C_;
                        boolean recoveredValue47 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue46));
                        java.lang.String recoveredValue48 = com.spire.presentation.packages.sprnjg.spr_u2022_;
                        boolean recoveredValue49 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue48));
                        java.lang.String recoveredValue50 = com.spire.presentation.packages.sprnjg.spr_u2019_;
                        boolean recoveredValue51 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue50));
                        java.lang.String recoveredValue52 = com.spire.presentation.packages.sprnjg.spr_u201D_;
                        boolean recoveredValue53 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue52));
                        java.lang.String recoveredValue54 = com.spire.presentation.packages.sprnjg.spr_u2018_;
                        boolean recoveredValue55 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue54));
                        java.lang.String recoveredValue56 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                        boolean recoveredValue57 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue56));
                        java.lang.String recoveredValue58 = com.spire.presentation.packages.sprnjg.spr_u2046_;
                        boolean recoveredValue59 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue58));
                        java.lang.String recoveredValue60 = com.spire.presentation.packages.sprnjg.spr_u203B_;
                        boolean recoveredValue61 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue60));
                        joinrecoveredValue62: {
                  if (recoveredValue30 != 0) {
                           
                           break joinrecoveredValue62;
                        } else {
                           com.spire.presentation.packages.sprlem recoveredValue64 = com.spire.presentation.packages.sprrdm.spr_u00AC_;
                           java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprlem)(recoveredValue64)).spr_u2539__u2018_();
                           boolean recoveredValue66 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue65));
                           
                           break joinrecoveredValue62;
                        }
                        }
                        java.lang.String recoveredValue68 = com.spire.presentation.packages.sprvfg.spr_u00AC_;
                        boolean recoveredValue69 = ((java.util.Set)(recoveredValue37)).contains((java.lang.Object)(recoveredValue68));
                        joinrecoveredValue70: {
                  if ((recoveredValue69 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue70;
                        } else {
                           boolean recoveredValue72 = this.spr_u3004__u2019_((java.security.cert.X509Certificate)(recoveredValue35), (int)(recoveredValue30));
                           if ((recoveredValue72 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue70;
                           } else {
                              java.lang.String recoveredValue74 = com.spire.presentation.packages.sprvfg.spr_u00AC_;
                              boolean recoveredValue75 = ((java.util.Set)(recoveredValue37)).remove((java.lang.Object)(recoveredValue74));
                              
                              break joinrecoveredValue70;
                           }
                        }
                        }
                        java.util.Iterator recoveredValue77 = ((java.util.List)(recoveredValue2)).iterator();
                        java.util.Iterator recoveredValue78 = recoveredValue77;
                        java.util.Iterator recoveredValue79 = (java.util.Iterator)(recoveredValue77);
                        looprecoveredValue80: while (true) {
                           boolean recoveredValue81 = ((java.util.Iterator)(recoveredValue79)).hasNext();
                           if ((recoveredValue81 ? 1 : 0) == 0) {
                              boolean recoveredValue82 = ((java.util.Set)(recoveredValue37)).isEmpty();
                              if ((recoveredValue82 ? 1 : 0) != 0) {
                                 int recoveredValue83 = recoveredValue30 + (-1);
                                 java.security.cert.X509Certificate recoveredValue84 = (java.security.cert.X509Certificate)(recoveredValue35);
                                 int recoveredValue85 = (int)(recoveredValue83);
                                 recoveredValue29 = recoveredValue84;
                                 recoveredValue30 = recoveredValue85;
                                 continue looprecoveredValue31;
                              } else {
                                 java.util.Iterator recoveredValue86 = ((java.util.Set)(recoveredValue37)).iterator();
                                 java.util.Iterator recoveredValue87 = recoveredValue86;
                                 java.util.Iterator recoveredValue88 = (java.util.Iterator)(recoveredValue86);
                                 looprecoveredValue89: while (true) {
                                    boolean recoveredValue90 = ((java.util.Iterator)(recoveredValue88)).hasNext();
                                    if ((recoveredValue90 ? 1 : 0) == 0) {
                                       int recoveredValue91 = recoveredValue30 + (-1);
                                       java.security.cert.X509Certificate recoveredValue92 = (java.security.cert.X509Certificate)(recoveredValue35);
                                       int recoveredValue93 = (int)(recoveredValue91);
                                       recoveredValue29 = recoveredValue92;
                                       recoveredValue30 = recoveredValue93;
                                       continue looprecoveredValue31;
                                    } else {
                                       java.lang.String recoveredValue95;
                                       java.lang.String recoveredValue96;
                                       java.lang.String recoveredValue97;
                                       java.lang.Object[] recoveredValue98;
                                       com.spire.presentation.packages.sprlem recoveredValue102;
                                       com.spire.presentation.packages.sprxlg recoveredValue103 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                          recoveredValue95 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                          recoveredValue96 = "eYTHv]RTtYPUCKCN\bIHWHSQReNOHO_GPcDR";
                                          recoveredValue97 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue96));
                                          recoveredValue98 = new java.lang.Object[1];
                                          recoveredValue102 = new com.spire.presentation.packages.sprlem((java.lang.String)(((java.lang.String)((java.lang.Object)((((java.util.Iterator)(recoveredValue87)).next()))))));
                                          ((java.lang.Object[])(recoveredValue98))[0] = recoveredValue102;
                                          yield (java.lang.String)(recoveredValue95);
                                       } }), (java.lang.String)(recoveredValue97), (java.lang.Object[])(recoveredValue98));
                                       com.spire.presentation.packages.sprxlg recoveredValue104 = recoveredValue103;
                                       ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue104), (int)(recoveredValue30));
                                       java.util.Iterator recoveredValue105 = (java.util.Iterator)(recoveredValue87);
                                       recoveredValue88 = recoveredValue105;
                                       continue looprecoveredValue89;
                                    }
                                 }
                              }
                           } else {
                              tryExitrecoveredValue106: {
                        try {
                                 java.lang.Object recoveredValue107 = ((java.util.Iterator)(recoveredValue78)).next();
                                 java.security.cert.PKIXCertPathChecker recoveredValue108 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue107));
                                 ((java.security.cert.PKIXCertPathChecker)(recoveredValue108)).check((java.security.cert.Certificate)(recoveredValue35), (java.util.Collection)(recoveredValue37));
                                 
                                 break tryExitrecoveredValue106;
                              } catch (java.security.cert.CertPathValidatorException recoveredValue110) {
                                 java.lang.String recoveredValue112;
                                 java.lang.String recoveredValue113;
                                 java.lang.String recoveredValue114;
                                 java.lang.Object[] recoveredValue115;
                                 java.lang.String recoveredValue116;
                                 java.lang.Class recoveredValue117;
                                 java.lang.String recoveredValue118;
                                 com.spire.presentation.packages.sprxlg recoveredValue119 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                    recoveredValue112 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                    recoveredValue113 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007]\u0001]\u0016U\u0019q\r@\u0010Z\u0006]\u001aZ0F\u0007[\u0007";
                                    recoveredValue114 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
                                    recoveredValue115 = new java.lang.Object[3];
                                    recoveredValue116 = ((java.security.cert.CertPathValidatorException)(recoveredValue110)).getMessage();
                                    ((java.lang.Object[])(recoveredValue115))[0] = recoveredValue116;
                                    ((java.lang.Object[])(recoveredValue115))[1] = recoveredValue110;
                                    recoveredValue117 = ((java.lang.Object)(recoveredValue110)).getClass();
                                    recoveredValue118 = ((java.lang.Class)(recoveredValue117)).getName();
                                    ((java.lang.Object[])(recoveredValue115))[2] = recoveredValue118;
                                    yield (java.lang.String)(recoveredValue112);
                                 } }), (java.lang.String)(recoveredValue114), (java.lang.Object[])(recoveredValue115));
                                 com.spire.presentation.packages.sprxlg recoveredValue120 = recoveredValue119;
                                 com.spire.presentation.packages.sprvig recoveredValue124 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue120), (java.lang.Throwable)((((java.security.cert.CertPathValidatorException)(recoveredValue110)).getCause())), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue30));
                                 throw recoveredValue124;
                              }
                              }
                              java.util.Iterator recoveredValue125 = (java.util.Iterator)(recoveredValue78);
                              recoveredValue79 = recoveredValue125;
                              continue looprecoveredValue80;
                           }
                        }
                     } else {
                        int recoveredValue126 = recoveredValue30 + (-1);
                        java.security.cert.X509Certificate recoveredValue127 = (java.security.cert.X509Certificate)(recoveredValue35);
                        int recoveredValue128 = (int)(recoveredValue126);
                        recoveredValue29 = recoveredValue127;
                        recoveredValue30 = recoveredValue128;
                        continue looprecoveredValue31;
                     }
                  }
               }
            }
         } catch (com.spire.presentation.packages.sprvig recoveredValue129) {
            com.spire.presentation.packages.sprxlg recoveredValue130 = ((com.spire.presentation.packages.sprvig)(recoveredValue129)).spr_u2525__u2021_();
            int recoveredValue131 = ((com.spire.presentation.packages.sprvig)(recoveredValue129)).spr_u250D__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue130), (int)(recoveredValue131));
            return;
         }
      }
   }

   private void spr_u25A9__u201D_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      java.lang.Object recoveredValue3 = null;
      java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
      int recoveredValue5 = ((java.util.List)(recoveredValue4)).size();
      int recoveredValue6 = (recoveredValue5 - 1);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (int)(recoveredValue1);
      int recoveredValue9 = (int)(recoveredValue2);
      java.security.cert.X509Certificate recoveredValue10 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue3));
      int recoveredValue11 = (int)(recoveredValue7);
      int recoveredValue12 = (int)(recoveredValue6);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 <= 0) {
            java.lang.String recoveredValue15;
            java.lang.String recoveredValue16;
            java.lang.String recoveredValue17;
            java.lang.Object[] recoveredValue18;
            java.lang.Integer recoveredValue19;
            com.spire.presentation.packages.sprxlg recoveredValue20 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
               recoveredValue15 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
               recoveredValue16 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001[\u0001U\u0019d\u0014@\u001dx\u0010Z\u0012@\u001d";
               recoveredValue17 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
               recoveredValue18 = new java.lang.Object[1];
               recoveredValue19 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue9));
               ((java.lang.Object[])(recoveredValue18))[0] = recoveredValue19;
               yield (java.lang.String)(recoveredValue15);
            } }), (java.lang.String)(recoveredValue17), (java.lang.Object[])(recoveredValue18));
            com.spire.presentation.packages.sprxlg recoveredValue21 = recoveredValue20;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue21));
            return;
         } else {
            int recoveredValue22 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
            int recoveredValue23 = (recoveredValue22 - recoveredValue11);
            int recoveredValue24 = recoveredValue23;
            java.util.List recoveredValue25 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
            java.lang.Object recoveredValue26 = ((java.util.List)(recoveredValue25)).get((int)(recoveredValue11));
            java.security.cert.X509Certificate recoveredValue27 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue26));
            java.security.cert.X509Certificate recoveredValue28 = recoveredValue27;
            boolean recoveredValue29 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue27));
            int recoveredValue44;
            int recoveredValue45;
            joinrecoveredValue30: {
      if ((recoveredValue29 ? 1 : 0) != 0) {
               recoveredValue44 = (int)(recoveredValue8);
      recoveredValue45 = (int)(recoveredValue9);
               break joinrecoveredValue30;
            } else {
               if (recoveredValue8 > 0) {
                  int recoveredValue32 = recoveredValue8 + (-1);
                  int recoveredValue33 = recoveredValue9 + (1);
                  recoveredValue44 = (int)(recoveredValue32);
      recoveredValue45 = (int)(recoveredValue33);
                  break joinrecoveredValue30;
               } else {
                  com.spire.presentation.packages.sprxlg recoveredValue39 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[D\u0014@\u001dx\u0010Z\u0012@\u001dq\r@\u0010Z\u0011Q\u0011"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue40 = recoveredValue39;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue40));
                  int recoveredValue41 = recoveredValue8 + (-1);
                  int recoveredValue42 = recoveredValue9 + (1);
                  recoveredValue44 = (int)(recoveredValue41);
      recoveredValue45 = (int)(recoveredValue42);
                  break joinrecoveredValue30;
               }
            }
            }
            com.spire.presentation.packages.sprbcm recoveredValue90;
            tryExitrecoveredValue46: {
      try {
               java.lang.String recoveredValue47 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
               com.spire.presentation.packages.sprxgf recoveredValue48 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue28), (java.lang.String)(recoveredValue47));
               com.spire.presentation.packages.sprbcm recoveredValue49 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue48));
               com.spire.presentation.packages.sprbcm recoveredValue50 = recoveredValue49;
               recoveredValue90 = (com.spire.presentation.packages.sprbcm)(recoveredValue50);
               break tryExitrecoveredValue46;
            } catch (com.spire.presentation.packages.sprglg recoveredValue52) {
               com.spire.presentation.packages.sprxlg recoveredValue57 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012VNI_COUpCRAHN\u007fIRUHcNTST"))))));
               com.spire.presentation.packages.sprxlg recoveredValue58 = recoveredValue57;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue58), (int)(recoveredValue11));
               java.lang.Object recoveredValue59 = null;
               if (null == null) {
                  int recoveredValue60 = recoveredValue11 + (-1);
                  int recoveredValue61 = (int)(recoveredValue44);
                  int recoveredValue62 = (int)(recoveredValue45);
                  java.security.cert.X509Certificate recoveredValue63 = (java.security.cert.X509Certificate)(recoveredValue28);
                  int recoveredValue64 = (int)(recoveredValue60);
                  int recoveredValue65 = (int)(recoveredValue60);
                  recoveredValue8 = recoveredValue61;
                  recoveredValue9 = recoveredValue62;
                  recoveredValue10 = recoveredValue63;
                  recoveredValue11 = recoveredValue64;
                  recoveredValue12 = recoveredValue65;
                  continue looprecoveredValue13;
               } else {
                  boolean recoveredValue66 = ((com.spire.presentation.packages.sprbcm)(recoveredValue59)).spr_u2578__u21C7_();
                  if ((recoveredValue66 ? 1 : 0) == 0) {
                     int recoveredValue67 = recoveredValue11 + (-1);
                     int recoveredValue68 = (int)(recoveredValue44);
                     int recoveredValue69 = (int)(recoveredValue45);
                     java.security.cert.X509Certificate recoveredValue70 = (java.security.cert.X509Certificate)(recoveredValue28);
                     int recoveredValue71 = (int)(recoveredValue67);
                     int recoveredValue72 = (int)(recoveredValue67);
                     recoveredValue8 = recoveredValue68;
                     recoveredValue9 = recoveredValue69;
                     recoveredValue10 = recoveredValue70;
                     recoveredValue11 = recoveredValue71;
                     recoveredValue12 = recoveredValue72;
                     continue looprecoveredValue13;
                  } else {
                     com.spire.presentation.packages.sprktm recoveredValue73 = ((com.spire.presentation.packages.sprbcm)(recoveredValue59)).spr_u252B__u2500_();
                     com.spire.presentation.packages.sprktm recoveredValue74 = recoveredValue73;
                     if (recoveredValue73 == null) {
                        int recoveredValue75 = recoveredValue11 + (-1);
                        int recoveredValue76 = (int)(recoveredValue44);
                        int recoveredValue77 = (int)(recoveredValue45);
                        java.security.cert.X509Certificate recoveredValue78 = (java.security.cert.X509Certificate)(recoveredValue28);
                        int recoveredValue79 = (int)(recoveredValue75);
                        int recoveredValue80 = (int)(recoveredValue75);
                        recoveredValue8 = recoveredValue76;
                        recoveredValue9 = recoveredValue77;
                        recoveredValue10 = recoveredValue78;
                        recoveredValue11 = recoveredValue79;
                        recoveredValue12 = recoveredValue80;
                        continue looprecoveredValue13;
                     } else {
                        int recoveredValue81 = ((com.spire.presentation.packages.sprktm)(recoveredValue74)).spr_u253B__u2500_();
                        int recoveredValue82 = java.lang.Math.min((int)(recoveredValue44), (int)(recoveredValue81));
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = recoveredValue11 + (-1);
                        int recoveredValue85 = (int)(recoveredValue83);
                        int recoveredValue86 = (int)(recoveredValue45);
                        java.security.cert.X509Certificate recoveredValue87 = (java.security.cert.X509Certificate)(recoveredValue28);
                        int recoveredValue88 = (int)(recoveredValue84);
                        int recoveredValue89 = (int)(recoveredValue84);
                        recoveredValue8 = recoveredValue85;
                        recoveredValue9 = recoveredValue86;
                        recoveredValue10 = recoveredValue87;
                        recoveredValue11 = recoveredValue88;
                        recoveredValue12 = recoveredValue89;
                        continue looprecoveredValue13;
                     }
                  }
               }
            }
            }
            if (recoveredValue90 == null) {
               int recoveredValue91 = recoveredValue11 + (-1);
               int recoveredValue92 = (int)(recoveredValue44);
               int recoveredValue93 = (int)(recoveredValue45);
               java.security.cert.X509Certificate recoveredValue94 = (java.security.cert.X509Certificate)(recoveredValue28);
               int recoveredValue95 = (int)(recoveredValue91);
               int recoveredValue96 = (int)(recoveredValue91);
               recoveredValue8 = recoveredValue92;
               recoveredValue9 = recoveredValue93;
               recoveredValue10 = recoveredValue94;
               recoveredValue11 = recoveredValue95;
               recoveredValue12 = recoveredValue96;
               continue looprecoveredValue13;
            } else {
               boolean recoveredValue97 = ((com.spire.presentation.packages.sprbcm)(recoveredValue90)).spr_u2578__u21C7_();
               if ((recoveredValue97 ? 1 : 0) == 0) {
                  int recoveredValue98 = recoveredValue11 + (-1);
                  int recoveredValue99 = (int)(recoveredValue44);
                  int recoveredValue100 = (int)(recoveredValue45);
                  java.security.cert.X509Certificate recoveredValue101 = (java.security.cert.X509Certificate)(recoveredValue28);
                  int recoveredValue102 = (int)(recoveredValue98);
                  int recoveredValue103 = (int)(recoveredValue98);
                  recoveredValue8 = recoveredValue99;
                  recoveredValue9 = recoveredValue100;
                  recoveredValue10 = recoveredValue101;
                  recoveredValue11 = recoveredValue102;
                  recoveredValue12 = recoveredValue103;
                  continue looprecoveredValue13;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue104 = ((com.spire.presentation.packages.sprbcm)(recoveredValue90)).spr_u252B__u2500_();
                  com.spire.presentation.packages.sprktm recoveredValue105 = recoveredValue104;
                  if (recoveredValue104 == null) {
                     int recoveredValue106 = recoveredValue11 + (-1);
                     int recoveredValue107 = (int)(recoveredValue44);
                     int recoveredValue108 = (int)(recoveredValue45);
                     java.security.cert.X509Certificate recoveredValue109 = (java.security.cert.X509Certificate)(recoveredValue28);
                     int recoveredValue110 = (int)(recoveredValue106);
                     int recoveredValue111 = (int)(recoveredValue106);
                     recoveredValue8 = recoveredValue107;
                     recoveredValue9 = recoveredValue108;
                     recoveredValue10 = recoveredValue109;
                     recoveredValue11 = recoveredValue110;
                     recoveredValue12 = recoveredValue111;
                     continue looprecoveredValue13;
                  } else {
                     int recoveredValue112 = ((com.spire.presentation.packages.sprktm)(recoveredValue105)).spr_u253B__u2500_();
                     int recoveredValue113 = java.lang.Math.min((int)(recoveredValue44), (int)(recoveredValue112));
                     int recoveredValue114 = recoveredValue113;
                     int recoveredValue115 = recoveredValue11 + (-1);
                     int recoveredValue116 = (int)(recoveredValue114);
                     int recoveredValue117 = (int)(recoveredValue45);
                     java.security.cert.X509Certificate recoveredValue118 = (java.security.cert.X509Certificate)(recoveredValue28);
                     int recoveredValue119 = (int)(recoveredValue115);
                     int recoveredValue120 = (int)(recoveredValue115);
                     recoveredValue8 = recoveredValue116;
                     recoveredValue9 = recoveredValue117;
                     recoveredValue10 = recoveredValue118;
                     recoveredValue11 = recoveredValue119;
                     recoveredValue12 = recoveredValue120;
                     continue looprecoveredValue13;
                  }
               }
            }
         }
      }
   }

   private boolean spr_u3004__u2019_(java.security.cert.X509Certificate arg0, int arg1) {
      try {
         int recoveredValue0 = 0;
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprvfg.spr_u00AC_;
         com.spire.presentation.packages.sprxgf recoveredValue2 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(arg0), (java.lang.String)(recoveredValue1));
         com.spire.presentation.packages.sprszm recoveredValue3 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprszm recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue5);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2339_();
            if (recoveredValue8 >= recoveredValue10) {
               if (!(recoveredValue6 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(recoveredValue7));
               com.spire.presentation.packages.sprrzl recoveredValue12 = com.spire.presentation.packages.sprrzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprrzl recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprlem recoveredValue14 = com.spire.presentation.packages.sprjw.spr_u00B6_;
               com.spire.presentation.packages.sprlem recoveredValue15 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u251F__u21AE_();
               boolean recoveredValue16 = ((com.spire.presentation.packages.sprlem)(recoveredValue14)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue15));
               int recoveredValue99;
               joinrecoveredValue17: {
         if ((recoveredValue16 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprlem recoveredValue18 = com.spire.presentation.packages.spros.spr_u00A9_;
                  com.spire.presentation.packages.sprlem recoveredValue19 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u251F__u21AE_();
                  boolean recoveredValue20 = ((com.spire.presentation.packages.sprlem)(recoveredValue18)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue19));
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprlem recoveredValue21 = com.spire.presentation.packages.sprjw.spr_u2019_;
                     com.spire.presentation.packages.sprlem recoveredValue22 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u251F__u21AE_();
                     boolean recoveredValue23 = ((com.spire.presentation.packages.sprlem)(recoveredValue21)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue22));
                     if ((recoveredValue23 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprlem recoveredValue24 = com.spire.presentation.packages.sprjw.spr_u203C_;
                        com.spire.presentation.packages.sprlem recoveredValue25 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u251F__u21AE_();
                        boolean recoveredValue26 = ((com.spire.presentation.packages.sprlem)(recoveredValue24)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue25));
                        if ((recoveredValue26 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue28;
                           java.lang.String recoveredValue29;
                           java.lang.String recoveredValue30;
                           java.lang.Object[] recoveredValue31;
                           com.spire.presentation.packages.sprlem recoveredValue32;
                           com.spire.presentation.packages.sprckg recoveredValue34;
                           com.spire.presentation.packages.sprxlg recoveredValue35 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                              recoveredValue28 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                              recoveredValue29 = "eYTHv]RTtYPUCKCN\bmEiHWHSQRuHGHCQCRR";
                              recoveredValue30 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                              recoveredValue31 = new java.lang.Object[2];
                              recoveredValue32 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u251F__u21AE_();
                              ((java.lang.Object[])(recoveredValue31))[0] = recoveredValue32;
                              recoveredValue34 = new com.spire.presentation.packages.sprckg((java.lang.Object)(recoveredValue13));
                              ((java.lang.Object[])(recoveredValue31))[1] = recoveredValue34;
                              yield (java.lang.String)(recoveredValue28);
                           } }), (java.lang.String)(recoveredValue30), (java.lang.Object[])(recoveredValue31));
                           com.spire.presentation.packages.sprxlg recoveredValue36 = recoveredValue35;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue36), (int)(arg1));
                           int recoveredValue37 = 1;
                           recoveredValue99 = (int)(recoveredValue37);
                           break joinrecoveredValue17;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue39 = ((com.spire.presentation.packages.sprrzl)(recoveredValue13)).spr_u322E__u20DE__u21A0_();
                           com.spire.presentation.packages.sprqdm recoveredValue40 = com.spire.presentation.packages.sprqdm.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
                           com.spire.presentation.packages.sprqdm recoveredValue41 = recoveredValue40;
                           com.spire.presentation.packages.spredm recoveredValue42 = ((com.spire.presentation.packages.sprqdm)(recoveredValue40)).spr_u2550__u21AE_();
                           com.spire.presentation.packages.spredm recoveredValue43 = recoveredValue42;
                           java.math.BigInteger recoveredValue44 = ((com.spire.presentation.packages.sprqdm)(recoveredValue40)).spr_u2159__u00B6_();
                           double recoveredValue45 = ((java.math.BigInteger)(recoveredValue44)).doubleValue();
                           java.math.BigInteger recoveredValue46 = ((com.spire.presentation.packages.sprqdm)(recoveredValue41)).spr_u2555__uFE3B_();
                           double recoveredValue47 = ((java.math.BigInteger)(recoveredValue46)).doubleValue();
                           double recoveredValue48 = java.lang.Math.pow((double)(10.0D), (double)(recoveredValue47));
                           double recoveredValue49 = (recoveredValue45 * recoveredValue48);
                           double recoveredValue50 = recoveredValue49;
                           com.spire.presentation.packages.spredm recoveredValue51 = ((com.spire.presentation.packages.sprqdm)(recoveredValue40)).spr_u2550__u21AE_();
                           boolean recoveredValue52 = ((com.spire.presentation.packages.spredm)(recoveredValue51)).spr_u2509__u21AE_();
                           com.spire.presentation.packages.sprxlg recoveredValue82;
                           joinrecoveredValue54: {
                     if ((recoveredValue52 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue55;
                              java.lang.String recoveredValue56;
                              java.lang.String recoveredValue57;
                              java.lang.Object[] recoveredValue58;
                              com.spire.presentation.packages.spredm recoveredValue59;
                              int recoveredValue60;
                              java.lang.Integer recoveredValue61;
                              com.spire.presentation.packages.sprefg recoveredValue65;
                              com.spire.presentation.packages.sprxlg recoveredValue66 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue55 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue56 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a$W9]\u0018]\u0001b\u0014X\u0000Q;A\u0018";
                                 recoveredValue57 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                                 recoveredValue58 = new java.lang.Object[3];
                                 recoveredValue59 = ((com.spire.presentation.packages.sprqdm)(recoveredValue41)).spr_u2550__u21AE_();
                                 recoveredValue60 = ((com.spire.presentation.packages.spredm)(recoveredValue59)).spr_u21A1__u21AE_();
                                 recoveredValue61 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue60));
                                 ((java.lang.Object[])(recoveredValue58))[0] = recoveredValue61;
                                 recoveredValue65 = new com.spire.presentation.packages.sprefg((java.lang.Object)((new java.lang.Double((double)(recoveredValue50)))));
                                 ((java.lang.Object[])(recoveredValue58))[1] = recoveredValue65;
                                 ((java.lang.Object[])(recoveredValue58))[2] = recoveredValue41;
                                 yield (java.lang.String)(recoveredValue55);
                              } }), (java.lang.String)(recoveredValue57), (java.lang.Object[])(recoveredValue58));
                              com.spire.presentation.packages.sprxlg recoveredValue67 = recoveredValue66;
                              recoveredValue82 = (com.spire.presentation.packages.sprxlg)(recoveredValue67);
                              break joinrecoveredValue54;
                           } else {
                              java.lang.String recoveredValue69;
                              java.lang.String recoveredValue70;
                              java.lang.String recoveredValue71;
                              java.lang.Object[] recoveredValue72;
                              com.spire.presentation.packages.spredm recoveredValue73;
                              java.lang.String recoveredValue74;
                              com.spire.presentation.packages.sprefg recoveredValue78;
                              com.spire.presentation.packages.sprxlg recoveredValue79 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue69 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue70 = "\u007fCNRlGHNnCJOYQYT\u0012w_jUKURjGPSYgPVTG";
                                 recoveredValue71 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue70));
                                 recoveredValue72 = new java.lang.Object[3];
                                 recoveredValue73 = ((com.spire.presentation.packages.sprqdm)(recoveredValue41)).spr_u2550__u21AE_();
                                 recoveredValue74 = ((com.spire.presentation.packages.spredm)(recoveredValue73)).spr_u201C__u21AE_();
                                 ((java.lang.Object[])(recoveredValue72))[0] = recoveredValue74;
                                 recoveredValue78 = new com.spire.presentation.packages.sprefg((java.lang.Object)((new java.lang.Double((double)(recoveredValue50)))));
                                 ((java.lang.Object[])(recoveredValue72))[1] = recoveredValue78;
                                 ((java.lang.Object[])(recoveredValue72))[2] = recoveredValue41;
                                 yield (java.lang.String)(recoveredValue69);
                              } }), (java.lang.String)(recoveredValue71), (java.lang.Object[])(recoveredValue72));
                              com.spire.presentation.packages.sprxlg recoveredValue80 = recoveredValue79;
                              recoveredValue82 = (com.spire.presentation.packages.sprxlg)(recoveredValue80);
                              break joinrecoveredValue54;
                           }
                           }
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue82), (int)(arg1));
                           recoveredValue99 = (int)(recoveredValue6);
                           break joinrecoveredValue17;
                        }
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue88 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[e\u0016g&w1"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue89 = recoveredValue88;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue89), (int)(arg1));
                        recoveredValue99 = (int)(recoveredValue6);
                        break joinrecoveredValue17;
                     }
                  } else {
                     recoveredValue99 = (int)(recoveredValue6);
                     break joinrecoveredValue17;
                  }
               } else {
                  com.spire.presentation.packages.sprxlg recoveredValue96 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bmEyS\u007fIQVPO]H_C"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue97 = recoveredValue96;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue97), (int)(arg1));
                  recoveredValue99 = (int)(recoveredValue6);
                  break joinrecoveredValue17;
               }
               }
               int recoveredValue100 = recoveredValue7 + (1);
               int recoveredValue101 = (int)(recoveredValue99);
               int recoveredValue102 = (int)(recoveredValue100);
               int recoveredValue103 = (int)(recoveredValue100);
               recoveredValue6 = recoveredValue101;
               recoveredValue7 = recoveredValue102;
               recoveredValue8 = recoveredValue103;
               continue looprecoveredValue9;
            }
         }
      } catch (com.spire.presentation.packages.sprglg recoveredValue104) {
         com.spire.presentation.packages.sprxlg recoveredValue109 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a$W&@\u0014@\u0010Y\u0010Z\u0001q\r@0F\u0007[\u0007"))))));
         com.spire.presentation.packages.sprxlg recoveredValue110 = recoveredValue109;
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue110), (int)(arg1));
         return ((0 & 1) != 0);
      }
   }

   private void spr_u257F__u201C_() {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.spramg recoveredValue2 = new com.spire.presentation.packages.spramg();
      com.spire.presentation.packages.spramg recoveredValue3 = recoveredValue2;
      try {
         java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
         int recoveredValue5 = ((java.util.List)(recoveredValue4)).size();
         int recoveredValue6 = (recoveredValue5 - 1);
         int recoveredValue7 = recoveredValue6;
         java.security.cert.X509Certificate recoveredValue8 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue0));
         int recoveredValue9 = (int)(recoveredValue7);
         looprecoveredValue10: while (true) {
            if (recoveredValue9 <= 0) {
               return;
            } else {
               int recoveredValue11 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
               int recoveredValue12 = (recoveredValue11 - recoveredValue9);
               int recoveredValue13 = recoveredValue12;
               java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
               java.lang.Object recoveredValue15 = ((java.util.List)(recoveredValue14)).get((int)(recoveredValue9));
               java.security.cert.X509Certificate recoveredValue16 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue15));
               java.security.cert.X509Certificate recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue16));
               if ((recoveredValue18 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprszm recoveredValue35;
                  tryExitrecoveredValue19: {
            try {
                     java.lang.String recoveredValue20 = com.spire.presentation.packages.sprnjg.spr_u203B_;
                     com.spire.presentation.packages.sprxgf recoveredValue21 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue17), (java.lang.String)(recoveredValue20));
                     com.spire.presentation.packages.sprszm recoveredValue22 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue21));
                     com.spire.presentation.packages.sprszm recoveredValue23 = recoveredValue22;
                     recoveredValue35 = (com.spire.presentation.packages.sprszm)(recoveredValue23);
                     break tryExitrecoveredValue19;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue25) {
                     com.spire.presentation.packages.sprxlg recoveredValue30 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bREy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue31 = recoveredValue30;
                     com.spire.presentation.packages.sprvig recoveredValue34 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue31), (java.lang.Throwable)(recoveredValue25), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                     throw recoveredValue34;
                  }
                  }
                  if (recoveredValue35 == null) {
                     int recoveredValue36 = recoveredValue9 + (-1);
                     java.security.cert.X509Certificate recoveredValue37 = (java.security.cert.X509Certificate)(recoveredValue17);
                     int recoveredValue38 = (int)(recoveredValue36);
                     recoveredValue8 = recoveredValue37;
                     recoveredValue9 = recoveredValue38;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprygm recoveredValue39 = com.spire.presentation.packages.sprygm.spr_u2531__u201C_((java.lang.Object)(recoveredValue35));
                     com.spire.presentation.packages.sprygm recoveredValue40 = recoveredValue39;
                     com.spire.presentation.packages.sprsem[] recoveredValue41 = ((com.spire.presentation.packages.sprygm)(recoveredValue39)).spr_u2157__u21AE_();
                     com.spire.presentation.packages.sprsem[] recoveredValue42 = recoveredValue41;
                     if (recoveredValue41 == null) {
                        com.spire.presentation.packages.sprsem[] recoveredValue43 = ((com.spire.presentation.packages.sprygm)(recoveredValue40)).spr_u2526__u21AE_();
                        com.spire.presentation.packages.sprsem[] recoveredValue44 = recoveredValue43;
                        if (recoveredValue43 == null) {
                           int recoveredValue45 = recoveredValue9 + (-1);
                           java.security.cert.X509Certificate recoveredValue46 = (java.security.cert.X509Certificate)(recoveredValue17);
                           int recoveredValue47 = (int)(recoveredValue45);
                           recoveredValue8 = recoveredValue46;
                           recoveredValue9 = recoveredValue47;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue48 = 0;
                           int recoveredValue49 = (int)(recoveredValue48);
                           int recoveredValue50 = (int)(0);
                           looprecoveredValue51: while (true) {
                              int recoveredValue52 = recoveredValue44.length;
                              if (recoveredValue50 == recoveredValue52) {
                                 int recoveredValue53 = recoveredValue9 + (-1);
                                 java.security.cert.X509Certificate recoveredValue54 = (java.security.cert.X509Certificate)(recoveredValue17);
                                 int recoveredValue55 = (int)(recoveredValue53);
                                 recoveredValue8 = recoveredValue54;
                                 recoveredValue9 = recoveredValue55;
                                 continue looprecoveredValue10;
                              } else {
                                 int recoveredValue56 = recoveredValue49 + (1);
                                 com.spire.presentation.packages.sprsem recoveredValue57 = recoveredValue44[recoveredValue49];
                                 ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue57));
                                 int recoveredValue58 = (int)(recoveredValue56);
                                 int recoveredValue59 = (int)(recoveredValue56);
                                 recoveredValue49 = recoveredValue58;
                                 recoveredValue50 = recoveredValue59;
                                 continue looprecoveredValue51;
                              }
                           }
                        }
                     } else {
                        ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u2583__u2013_((com.spire.presentation.packages.sprsem[])(recoveredValue42));
                        com.spire.presentation.packages.sprsem[] recoveredValue60 = ((com.spire.presentation.packages.sprygm)(recoveredValue40)).spr_u2526__u21AE_();
                        com.spire.presentation.packages.sprsem[] recoveredValue61 = recoveredValue60;
                        if (recoveredValue60 == null) {
                           int recoveredValue62 = recoveredValue9 + (-1);
                           java.security.cert.X509Certificate recoveredValue63 = (java.security.cert.X509Certificate)(recoveredValue17);
                           int recoveredValue64 = (int)(recoveredValue62);
                           recoveredValue8 = recoveredValue63;
                           recoveredValue9 = recoveredValue64;
                           continue looprecoveredValue10;
                        } else {
                           int recoveredValue65 = 0;
                           int recoveredValue66 = (int)(recoveredValue65);
                           int recoveredValue67 = (int)(0);
                           looprecoveredValue68: while (true) {
                              int recoveredValue69 = recoveredValue61.length;
                              if (recoveredValue67 == recoveredValue69) {
                                 int recoveredValue70 = recoveredValue9 + (-1);
                                 java.security.cert.X509Certificate recoveredValue71 = (java.security.cert.X509Certificate)(recoveredValue17);
                                 int recoveredValue72 = (int)(recoveredValue70);
                                 recoveredValue8 = recoveredValue71;
                                 recoveredValue9 = recoveredValue72;
                                 continue looprecoveredValue10;
                              } else {
                                 int recoveredValue73 = recoveredValue66 + (1);
                                 com.spire.presentation.packages.sprsem recoveredValue74 = recoveredValue61[recoveredValue66];
                                 ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue74));
                                 int recoveredValue75 = (int)(recoveredValue73);
                                 int recoveredValue76 = (int)(recoveredValue73);
                                 recoveredValue66 = recoveredValue75;
                                 recoveredValue67 = recoveredValue76;
                                 continue looprecoveredValue68;
                              }
                           }
                        }
                     }
                  }
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue77 = com.spire.presentation.packages.sprvfg.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue17));
                  javax.security.auth.x500.X500Principal recoveredValue78 = recoveredValue77;
                  com.spire.presentation.packages.sprrzm recoveredValue83 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])((((javax.security.auth.x500.X500Principal)(recoveredValue78)).getEncoded()))))));
                  com.spire.presentation.packages.sprrzm recoveredValue84 = recoveredValue83;
                  com.spire.presentation.packages.sprszm recoveredValue103;
                  tryExitrecoveredValue85: {
            try {
                     com.spire.presentation.packages.sprxgf recoveredValue86 = ((com.spire.presentation.packages.sprrzm)(recoveredValue84)).spr_u2500__uFEFF__u2014_();
                     com.spire.presentation.packages.sprszm recoveredValue87 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue86));
                     com.spire.presentation.packages.sprszm recoveredValue88 = recoveredValue87;
                     recoveredValue103 = (com.spire.presentation.packages.sprszm)(recoveredValue88);
                     break tryExitrecoveredValue85;
                  } catch (java.io.IOException recoveredValue90) {
                     java.lang.String recoveredValue92;
                     java.lang.String recoveredValue93;
                     java.lang.String recoveredValue94;
                     java.lang.Object[] recoveredValue95;
                     com.spire.presentation.packages.sprckg recoveredValue97;
                     com.spire.presentation.packages.sprxlg recoveredValue98 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue92 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue93 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u0016g\u0000V\u001fQ\u0016@;U\u0018Q0F\u0007[\u0007";
                        recoveredValue94 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue93));
                        recoveredValue95 = new java.lang.Object[1];
                        recoveredValue97 = new com.spire.presentation.packages.sprckg((java.lang.Object)(recoveredValue78));
                        ((java.lang.Object[])(recoveredValue95))[0] = recoveredValue97;
                        yield (java.lang.String)(recoveredValue92);
                     } }), (java.lang.String)(recoveredValue94), (java.lang.Object[])(recoveredValue95));
                     com.spire.presentation.packages.sprxlg recoveredValue99 = recoveredValue98;
                     com.spire.presentation.packages.sprvig recoveredValue102 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue99), (java.lang.Throwable)(recoveredValue90), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                     throw recoveredValue102;
                  }
                  }
                  tryExitrecoveredValue104: {
            try {
                     ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u222E__u2327_((com.spire.presentation.packages.sprszm)(recoveredValue103));
                     
                     break tryExitrecoveredValue104;
                  } catch (com.spire.presentation.packages.sprzgg recoveredValue106) {
                     java.lang.String recoveredValue108;
                     java.lang.String recoveredValue109;
                     java.lang.String recoveredValue110;
                     java.lang.Object[] recoveredValue111;
                     com.spire.presentation.packages.sprckg recoveredValue114;
                     com.spire.presentation.packages.sprxlg recoveredValue115 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue108 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue109 = "eYTHv]RTtYPUCKCN\bRIHvYTQOHRYBxh";
                        recoveredValue110 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                        recoveredValue111 = new java.lang.Object[1];
                        recoveredValue114 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue78)).getName())));
                        ((java.lang.Object[])(recoveredValue111))[0] = recoveredValue114;
                        yield (java.lang.String)(recoveredValue108);
                     } }), (java.lang.String)(recoveredValue110), (java.lang.Object[])(recoveredValue111));
                     com.spire.presentation.packages.sprxlg recoveredValue116 = recoveredValue115;
                     com.spire.presentation.packages.sprvig recoveredValue119 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue116), (java.lang.Throwable)(recoveredValue106), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                     throw recoveredValue119;
                  }
                  }
                  tryExitrecoveredValue120: {
            try {
                     ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u257D__u2327_((com.spire.presentation.packages.sprszm)(recoveredValue103));
                     
                     break tryExitrecoveredValue120;
                  } catch (com.spire.presentation.packages.sprzgg recoveredValue122) {
                     java.lang.String recoveredValue124;
                     java.lang.String recoveredValue125;
                     java.lang.String recoveredValue126;
                     java.lang.Object[] recoveredValue127;
                     com.spire.presentation.packages.sprckg recoveredValue130;
                     com.spire.presentation.packages.sprxlg recoveredValue131 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue124 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue125 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Q\rW\u0019A\u0011Q\u0011p;";
                        recoveredValue126 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue125));
                        recoveredValue127 = new java.lang.Object[1];
                        recoveredValue130 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((javax.security.auth.x500.X500Principal)(recoveredValue78)).getName())));
                        ((java.lang.Object[])(recoveredValue127))[0] = recoveredValue130;
                        yield (java.lang.String)(recoveredValue124);
                     } }), (java.lang.String)(recoveredValue126), (java.lang.Object[])(recoveredValue127));
                     com.spire.presentation.packages.sprxlg recoveredValue132 = recoveredValue131;
                     com.spire.presentation.packages.sprvig recoveredValue135 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue132), (java.lang.Throwable)(recoveredValue122), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                     throw recoveredValue135;
                  }
                  }
                  com.spire.presentation.packages.sprszm recoveredValue152;
                  tryExitrecoveredValue136: {
            try {
                     java.lang.String recoveredValue137 = com.spire.presentation.packages.sprnjg.spr_u2046_;
                     com.spire.presentation.packages.sprxgf recoveredValue138 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue17), (java.lang.String)(recoveredValue137));
                     com.spire.presentation.packages.sprszm recoveredValue139 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue138));
                     com.spire.presentation.packages.sprszm recoveredValue140 = recoveredValue139;
                     recoveredValue152 = (com.spire.presentation.packages.sprszm)(recoveredValue140);
                     break tryExitrecoveredValue136;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue142) {
                     com.spire.presentation.packages.sprxlg recoveredValue147 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012UIDVgPRrGQCy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue148 = recoveredValue147;
                     com.spire.presentation.packages.sprvig recoveredValue151 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue148), (java.lang.Throwable)(recoveredValue142), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                     throw recoveredValue151;
                  }
                  }
                  if (recoveredValue152 == null) {
                     com.spire.presentation.packages.sprszm recoveredValue169;
                     tryExitrecoveredValue153: {
               try {
                        java.lang.String recoveredValue154 = com.spire.presentation.packages.sprnjg.spr_u203B_;
                        com.spire.presentation.packages.sprxgf recoveredValue155 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue17), (java.lang.String)(recoveredValue154));
                        com.spire.presentation.packages.sprszm recoveredValue156 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue155));
                        com.spire.presentation.packages.sprszm recoveredValue157 = recoveredValue156;
                        recoveredValue169 = (com.spire.presentation.packages.sprszm)(recoveredValue157);
                        break tryExitrecoveredValue153;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue159) {
                        com.spire.presentation.packages.sprxlg recoveredValue164 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bREy^HcNTST"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue165 = recoveredValue164;
                        com.spire.presentation.packages.sprvig recoveredValue168 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue165), (java.lang.Throwable)(recoveredValue159), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                        throw recoveredValue168;
                     }
                     }
                     if (recoveredValue169 == null) {
                        int recoveredValue170 = recoveredValue9 + (-1);
                        java.security.cert.X509Certificate recoveredValue171 = (java.security.cert.X509Certificate)(recoveredValue17);
                        int recoveredValue172 = (int)(recoveredValue170);
                        recoveredValue8 = recoveredValue171;
                        recoveredValue9 = recoveredValue172;
                        continue looprecoveredValue10;
                     } else {
                        com.spire.presentation.packages.sprygm recoveredValue173 = com.spire.presentation.packages.sprygm.spr_u2531__u201C_((java.lang.Object)(recoveredValue169));
                        com.spire.presentation.packages.sprygm recoveredValue174 = recoveredValue173;
                        com.spire.presentation.packages.sprsem[] recoveredValue175 = ((com.spire.presentation.packages.sprygm)(recoveredValue173)).spr_u2157__u21AE_();
                        com.spire.presentation.packages.sprsem[] recoveredValue176 = recoveredValue175;
                        if (recoveredValue175 == null) {
                           com.spire.presentation.packages.sprsem[] recoveredValue177 = ((com.spire.presentation.packages.sprygm)(recoveredValue174)).spr_u2526__u21AE_();
                           com.spire.presentation.packages.sprsem[] recoveredValue178 = recoveredValue177;
                           if (recoveredValue177 == null) {
                              int recoveredValue179 = recoveredValue9 + (-1);
                              java.security.cert.X509Certificate recoveredValue180 = (java.security.cert.X509Certificate)(recoveredValue17);
                              int recoveredValue181 = (int)(recoveredValue179);
                              recoveredValue8 = recoveredValue180;
                              recoveredValue9 = recoveredValue181;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue182 = 0;
                              int recoveredValue183 = (int)(recoveredValue182);
                              int recoveredValue184 = (int)(0);
                              looprecoveredValue185: while (true) {
                                 int recoveredValue186 = recoveredValue178.length;
                                 if (recoveredValue184 == recoveredValue186) {
                                    int recoveredValue187 = recoveredValue9 + (-1);
                                    java.security.cert.X509Certificate recoveredValue188 = (java.security.cert.X509Certificate)(recoveredValue17);
                                    int recoveredValue189 = (int)(recoveredValue187);
                                    recoveredValue8 = recoveredValue188;
                                    recoveredValue9 = recoveredValue189;
                                    continue looprecoveredValue10;
                                 } else {
                                    int recoveredValue190 = recoveredValue183 + (1);
                                    com.spire.presentation.packages.sprsem recoveredValue191 = recoveredValue178[recoveredValue183];
                                    ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue191));
                                    int recoveredValue192 = (int)(recoveredValue190);
                                    int recoveredValue193 = (int)(recoveredValue190);
                                    recoveredValue183 = recoveredValue192;
                                    recoveredValue184 = recoveredValue193;
                                    continue looprecoveredValue185;
                                 }
                              }
                           }
                        } else {
                           ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u2583__u2013_((com.spire.presentation.packages.sprsem[])(recoveredValue176));
                           com.spire.presentation.packages.sprsem[] recoveredValue194 = ((com.spire.presentation.packages.sprygm)(recoveredValue174)).spr_u2526__u21AE_();
                           com.spire.presentation.packages.sprsem[] recoveredValue195 = recoveredValue194;
                           if (recoveredValue194 == null) {
                              int recoveredValue196 = recoveredValue9 + (-1);
                              java.security.cert.X509Certificate recoveredValue197 = (java.security.cert.X509Certificate)(recoveredValue17);
                              int recoveredValue198 = (int)(recoveredValue196);
                              recoveredValue8 = recoveredValue197;
                              recoveredValue9 = recoveredValue198;
                              continue looprecoveredValue10;
                           } else {
                              int recoveredValue199 = 0;
                              int recoveredValue200 = (int)(recoveredValue199);
                              int recoveredValue201 = (int)(0);
                              looprecoveredValue202: while (true) {
                                 int recoveredValue203 = recoveredValue195.length;
                                 if (recoveredValue201 == recoveredValue203) {
                                    int recoveredValue204 = recoveredValue9 + (-1);
                                    java.security.cert.X509Certificate recoveredValue205 = (java.security.cert.X509Certificate)(recoveredValue17);
                                    int recoveredValue206 = (int)(recoveredValue204);
                                    recoveredValue8 = recoveredValue205;
                                    recoveredValue9 = recoveredValue206;
                                    continue looprecoveredValue10;
                                 } else {
                                    int recoveredValue207 = recoveredValue200 + (1);
                                    com.spire.presentation.packages.sprsem recoveredValue208 = recoveredValue195[recoveredValue200];
                                    ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue208));
                                    int recoveredValue209 = (int)(recoveredValue207);
                                    int recoveredValue210 = (int)(recoveredValue207);
                                    recoveredValue200 = recoveredValue209;
                                    recoveredValue201 = recoveredValue210;
                                    continue looprecoveredValue202;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue211 = 0;
                     int recoveredValue212 = (int)(recoveredValue211);
                     int recoveredValue213 = (int)(0);
                     looprecoveredValue214: while (true) {
                        int recoveredValue215 = ((com.spire.presentation.packages.sprszm)(recoveredValue152)).spr_u2339_();
                        if (recoveredValue213 >= recoveredValue215) {
                           com.spire.presentation.packages.sprszm recoveredValue232;
                           tryExitrecoveredValue216: {
                     try {
                              java.lang.String recoveredValue217 = com.spire.presentation.packages.sprnjg.spr_u203B_;
                              com.spire.presentation.packages.sprxgf recoveredValue218 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue17), (java.lang.String)(recoveredValue217));
                              com.spire.presentation.packages.sprszm recoveredValue219 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue218));
                              com.spire.presentation.packages.sprszm recoveredValue220 = recoveredValue219;
                              recoveredValue232 = (com.spire.presentation.packages.sprszm)(recoveredValue220);
                              break tryExitrecoveredValue216;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue222) {
                              com.spire.presentation.packages.sprxlg recoveredValue227 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bREy^HcNTST"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue228 = recoveredValue227;
                              com.spire.presentation.packages.sprvig recoveredValue231 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue228), (java.lang.Throwable)(recoveredValue222), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                              throw recoveredValue231;
                           }
                           }
                           if (recoveredValue232 == null) {
                              int recoveredValue233 = recoveredValue9 + (-1);
                              java.security.cert.X509Certificate recoveredValue234 = (java.security.cert.X509Certificate)(recoveredValue17);
                              int recoveredValue235 = (int)(recoveredValue233);
                              recoveredValue8 = recoveredValue234;
                              recoveredValue9 = recoveredValue235;
                              continue looprecoveredValue10;
                           } else {
                              com.spire.presentation.packages.sprygm recoveredValue236 = com.spire.presentation.packages.sprygm.spr_u2531__u201C_((java.lang.Object)(recoveredValue232));
                              com.spire.presentation.packages.sprygm recoveredValue237 = recoveredValue236;
                              com.spire.presentation.packages.sprsem[] recoveredValue238 = ((com.spire.presentation.packages.sprygm)(recoveredValue236)).spr_u2157__u21AE_();
                              com.spire.presentation.packages.sprsem[] recoveredValue239 = recoveredValue238;
                              if (recoveredValue238 == null) {
                                 com.spire.presentation.packages.sprsem[] recoveredValue240 = ((com.spire.presentation.packages.sprygm)(recoveredValue237)).spr_u2526__u21AE_();
                                 com.spire.presentation.packages.sprsem[] recoveredValue241 = recoveredValue240;
                                 if (recoveredValue240 == null) {
                                    int recoveredValue242 = recoveredValue9 + (-1);
                                    java.security.cert.X509Certificate recoveredValue243 = (java.security.cert.X509Certificate)(recoveredValue17);
                                    int recoveredValue244 = (int)(recoveredValue242);
                                    recoveredValue8 = recoveredValue243;
                                    recoveredValue9 = recoveredValue244;
                                    continue looprecoveredValue10;
                                 } else {
                                    int recoveredValue245 = 0;
                                    int recoveredValue246 = (int)(recoveredValue245);
                                    int recoveredValue247 = (int)(0);
                                    looprecoveredValue248: while (true) {
                                       int recoveredValue249 = recoveredValue241.length;
                                       if (recoveredValue247 == recoveredValue249) {
                                          int recoveredValue250 = recoveredValue9 + (-1);
                                          java.security.cert.X509Certificate recoveredValue251 = (java.security.cert.X509Certificate)(recoveredValue17);
                                          int recoveredValue252 = (int)(recoveredValue250);
                                          recoveredValue8 = recoveredValue251;
                                          recoveredValue9 = recoveredValue252;
                                          continue looprecoveredValue10;
                                       } else {
                                          int recoveredValue253 = recoveredValue246 + (1);
                                          com.spire.presentation.packages.sprsem recoveredValue254 = recoveredValue241[recoveredValue246];
                                          ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue254));
                                          int recoveredValue255 = (int)(recoveredValue253);
                                          int recoveredValue256 = (int)(recoveredValue253);
                                          recoveredValue246 = recoveredValue255;
                                          recoveredValue247 = recoveredValue256;
                                          continue looprecoveredValue248;
                                       }
                                    }
                                 }
                              } else {
                                 ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u2583__u2013_((com.spire.presentation.packages.sprsem[])(recoveredValue239));
                                 com.spire.presentation.packages.sprsem[] recoveredValue257 = ((com.spire.presentation.packages.sprygm)(recoveredValue237)).spr_u2526__u21AE_();
                                 com.spire.presentation.packages.sprsem[] recoveredValue258 = recoveredValue257;
                                 if (recoveredValue257 == null) {
                                    int recoveredValue259 = recoveredValue9 + (-1);
                                    java.security.cert.X509Certificate recoveredValue260 = (java.security.cert.X509Certificate)(recoveredValue17);
                                    int recoveredValue261 = (int)(recoveredValue259);
                                    recoveredValue8 = recoveredValue260;
                                    recoveredValue9 = recoveredValue261;
                                    continue looprecoveredValue10;
                                 } else {
                                    int recoveredValue262 = 0;
                                    int recoveredValue263 = (int)(recoveredValue262);
                                    int recoveredValue264 = (int)(0);
                                    looprecoveredValue265: while (true) {
                                       int recoveredValue266 = recoveredValue258.length;
                                       if (recoveredValue264 == recoveredValue266) {
                                          int recoveredValue267 = recoveredValue9 + (-1);
                                          java.security.cert.X509Certificate recoveredValue268 = (java.security.cert.X509Certificate)(recoveredValue17);
                                          int recoveredValue269 = (int)(recoveredValue267);
                                          recoveredValue8 = recoveredValue268;
                                          recoveredValue9 = recoveredValue269;
                                          continue looprecoveredValue10;
                                       } else {
                                          int recoveredValue270 = recoveredValue263 + (1);
                                          com.spire.presentation.packages.sprsem recoveredValue271 = recoveredValue258[recoveredValue263];
                                          ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u252E__u2013_((com.spire.presentation.packages.sprsem)(recoveredValue271));
                                          int recoveredValue272 = (int)(recoveredValue270);
                                          int recoveredValue273 = (int)(recoveredValue270);
                                          recoveredValue263 = recoveredValue272;
                                          recoveredValue264 = recoveredValue273;
                                          continue looprecoveredValue265;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue274 = ((com.spire.presentation.packages.sprszm)(recoveredValue152)).spr_u2026__u222B_((int)(recoveredValue212));
                           com.spire.presentation.packages.sprigm recoveredValue275 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue274));
                           com.spire.presentation.packages.sprigm recoveredValue276 = recoveredValue275;
                           tryExitrecoveredValue277: {
                     try {
                              ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u25A7__u2013_((com.spire.presentation.packages.sprigm)(recoveredValue276));
                              ((com.spire.presentation.packages.spramg)(recoveredValue3)).spr_u25A5__u2013_((com.spire.presentation.packages.sprigm)(recoveredValue276));
                              
                              break tryExitrecoveredValue277;
                           } catch (com.spire.presentation.packages.sprzgg recoveredValue279) {
                              java.lang.String recoveredValue281;
                              java.lang.String recoveredValue282;
                              java.lang.String recoveredValue283;
                              java.lang.Object[] recoveredValue284;
                              com.spire.presentation.packages.sprckg recoveredValue286;
                              com.spire.presentation.packages.sprxlg recoveredValue287 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue281 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue282 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[\u0001d\u0010F\u0018]\u0001@\u0010P0Y\u0014]\u0019";
                                 recoveredValue283 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue282));
                                 recoveredValue284 = new java.lang.Object[1];
                                 recoveredValue286 = new com.spire.presentation.packages.sprckg((java.lang.Object)(recoveredValue276));
                                 ((java.lang.Object[])(recoveredValue284))[0] = recoveredValue286;
                                 yield (java.lang.String)(recoveredValue281);
                              } }), (java.lang.String)(recoveredValue283), (java.lang.Object[])(recoveredValue284));
                              com.spire.presentation.packages.sprxlg recoveredValue288 = recoveredValue287;
                              com.spire.presentation.packages.sprvig recoveredValue291 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue288), (java.lang.Throwable)(recoveredValue279), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue9));
                              throw recoveredValue291;
                           }
                           }
                           int recoveredValue292 = recoveredValue212 + (1);
                           int recoveredValue293 = (int)(recoveredValue292);
                           int recoveredValue294 = (int)(recoveredValue292);
                           recoveredValue212 = recoveredValue293;
                           recoveredValue213 = recoveredValue294;
                           continue looprecoveredValue214;
                        }
                     }
                  }
               }
            }
         }
      } catch (com.spire.presentation.packages.sprvig recoveredValue295) {
         com.spire.presentation.packages.sprxlg recoveredValue296 = ((com.spire.presentation.packages.sprvig)(recoveredValue295)).spr_u2525__u2021_();
         int recoveredValue297 = ((com.spire.presentation.packages.sprvig)(recoveredValue295)).spr_u250D__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue296), (int)(recoveredValue297));
         return;
      }
   }

   private void spr_u222C__u2021_() {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.String recoveredValue3;
      java.lang.String recoveredValue4;
      java.lang.String recoveredValue5;
      java.lang.Object[] recoveredValue6;
      com.spire.presentation.packages.sprefg recoveredValue9;
      com.spire.presentation.packages.sprefg recoveredValue12;
      com.spire.presentation.packages.sprxlg recoveredValue13 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
         recoveredValue3 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
         recoveredValue4 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016Q\u0007@%U\u0001\\#U\u0019]\u0011p\u0014@\u0010";
         recoveredValue5 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         recoveredValue6 = new java.lang.Object[2];
         recoveredValue9 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_)));
         ((java.lang.Object[])(recoveredValue6))[0] = recoveredValue9;
         recoveredValue12 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((com.spire.presentation.packages.sprvfg)(this)).spr_u201D_)));
         ((java.lang.Object[])(recoveredValue6))[1] = recoveredValue12;
         yield (java.lang.String)(recoveredValue3);
      } }), (java.lang.String)(recoveredValue5), (java.lang.Object[])(recoveredValue6));
      com.spire.presentation.packages.sprxlg recoveredValue14 = recoveredValue13;
      ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue14));
      java.security.cert.TrustAnchor recoveredValue15 = (java.security.cert.TrustAnchor)((java.security.cert.TrustAnchor)(recoveredValue0));
      java.security.cert.TrustAnchor recoveredValue748;
      java.security.cert.X509Certificate recoveredValue749;
      java.util.Collection recoveredValue750;
      java.security.PublicKey recoveredValue751;
      java.lang.Exception recoveredValue752;
      java.security.cert.TrustAnchor recoveredValue753;
      java.lang.Object recoveredValue754;
      java.lang.Object recoveredValue755;
      tryExitrecoveredValue16: {
tryExitrecoveredValue17: {
try {
         java.util.List recoveredValue18 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
         java.util.List recoveredValue19 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
         int recoveredValue20 = ((java.util.List)(recoveredValue19)).size();
         int recoveredValue21 = (recoveredValue20 - 1);
         java.lang.Object recoveredValue22 = ((java.util.List)(recoveredValue18)).get((int)(recoveredValue21));
         java.security.cert.X509Certificate recoveredValue23 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue22));
         java.security.cert.X509Certificate recoveredValue24 = recoveredValue23;
         java.security.cert.PKIXParameters recoveredValue25 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
         java.util.Set recoveredValue26 = ((java.security.cert.PKIXParameters)(recoveredValue25)).getTrustAnchors();
         java.util.Collection recoveredValue27 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2446__u201C_((java.security.cert.X509Certificate)(recoveredValue23), (java.util.Set)(recoveredValue26));
         java.util.Collection recoveredValue28 = recoveredValue27;
         int recoveredValue29 = ((java.util.Collection)(recoveredValue27)).size();
         if (recoveredValue29 <= 1) {
            boolean recoveredValue30 = ((java.util.Collection)(recoveredValue28)).isEmpty();
            if ((recoveredValue30 ? 1 : 0) == 0) {
               java.util.Iterator recoveredValue31 = ((java.util.Collection)(recoveredValue28)).iterator();
               java.lang.Object recoveredValue32 = ((java.util.Iterator)(recoveredValue31)).next();
               java.security.cert.TrustAnchor recoveredValue33 = (java.security.cert.TrustAnchor)((java.lang.Object)(recoveredValue32));
               java.security.cert.TrustAnchor recoveredValue34 = recoveredValue33;
               recoveredValue15 = (java.security.cert.TrustAnchor)(recoveredValue34);
               java.security.cert.X509Certificate recoveredValue35 = ((java.security.cert.TrustAnchor)(recoveredValue33)).getTrustedCert();
               java.security.PublicKey recoveredValue44;
               joinrecoveredValue36: {
         if (recoveredValue35 == null) {
                  java.security.PublicKey recoveredValue37 = ((java.security.cert.TrustAnchor)(recoveredValue34)).getCAPublicKey();
                  java.security.PublicKey recoveredValue38 = recoveredValue37;
                  recoveredValue44 = (java.security.PublicKey)(recoveredValue38);
                  break joinrecoveredValue36;
               } else {
                  java.security.cert.X509Certificate recoveredValue40 = ((java.security.cert.TrustAnchor)(recoveredValue34)).getTrustedCert();
                  java.security.PublicKey recoveredValue41 = ((java.security.cert.X509Certificate)(recoveredValue40)).getPublicKey();
                  java.security.PublicKey recoveredValue42 = recoveredValue41;
                  recoveredValue44 = (java.security.PublicKey)(recoveredValue42);
                  break joinrecoveredValue36;
               }
               }
               tryExitrecoveredValue45: {
         try {
                  java.security.cert.PKIXParameters recoveredValue46 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.lang.String recoveredValue47 = ((java.security.cert.PKIXParameters)(recoveredValue46)).getSigProvider();
                  com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue24), (java.security.PublicKey)(recoveredValue44), (java.lang.String)(recoveredValue47));
                  
                  break tryExitrecoveredValue45;
               } catch (java.security.SignatureException recoveredValue49) {
                  com.spire.presentation.packages.sprxlg recoveredValue54 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012RNSOR~SHoRP]JUB\u007fCNR"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue55 = recoveredValue54;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue55));
                  recoveredValue753 = (java.security.cert.TrustAnchor)(recoveredValue34);
recoveredValue754 = (java.lang.Object)(recoveredValue24);
recoveredValue755 = (java.lang.Object)(recoveredValue28);
                  break tryExitrecoveredValue17;
               } catch (java.lang.Exception recoveredValue57) {
                  recoveredValue748 = (java.security.cert.TrustAnchor)(recoveredValue34);
recoveredValue749 = (java.security.cert.X509Certificate)(recoveredValue24);
recoveredValue750 = (java.util.Collection)(recoveredValue28);
recoveredValue751 = (java.security.PublicKey)(recoveredValue44);
recoveredValue752 = (java.lang.Exception)(recoveredValue57);
                  break tryExitrecoveredValue16;
               }
               }
               recoveredValue753 = (java.security.cert.TrustAnchor)(recoveredValue34);
recoveredValue754 = (java.lang.Object)(recoveredValue24);
recoveredValue755 = (java.lang.Object)(recoveredValue28);
               break tryExitrecoveredValue17;
            } else {
               java.lang.String recoveredValue61;
               java.lang.String recoveredValue62;
               java.lang.String recoveredValue63;
               java.lang.Object[] recoveredValue64;
               com.spire.presentation.packages.sprckg recoveredValue67;
               java.security.cert.PKIXParameters recoveredValue68;
               java.util.Set recoveredValue69;
               int recoveredValue70;
               java.lang.Integer recoveredValue71;
               com.spire.presentation.packages.sprxlg recoveredValue72 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue61 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue62 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u001a`\u0007A\u0006@4Z\u0016\\\u001aF3[\u0000Z\u0011";
                  recoveredValue63 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                  recoveredValue64 = new java.lang.Object[2];
                  recoveredValue67 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue24)).getIssuerX500Principal())));
                  ((java.lang.Object[])(recoveredValue64))[0] = recoveredValue67;
                  recoveredValue68 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  recoveredValue69 = ((java.security.cert.PKIXParameters)(recoveredValue68)).getTrustAnchors();
                  recoveredValue70 = ((java.util.Set)(recoveredValue69)).size();
                  recoveredValue71 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue70));
                  ((java.lang.Object[])(recoveredValue64))[1] = recoveredValue71;
                  yield (java.lang.String)(recoveredValue61);
               } }), (java.lang.String)(recoveredValue63), (java.lang.Object[])(recoveredValue64));
               com.spire.presentation.packages.sprxlg recoveredValue73 = recoveredValue72;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue73));
               recoveredValue753 = (java.security.cert.TrustAnchor)((java.security.cert.TrustAnchor)(recoveredValue0));
recoveredValue754 = (java.lang.Object)(recoveredValue24);
recoveredValue755 = (java.lang.Object)(recoveredValue28);
               break tryExitrecoveredValue17;
            }
         } else {
            java.lang.String recoveredValue76;
            java.lang.String recoveredValue77;
            java.lang.String recoveredValue78;
            java.lang.Object[] recoveredValue79;
            int recoveredValue80;
            java.lang.Integer recoveredValue81;
            com.spire.presentation.packages.sprckg recoveredValue84;
            com.spire.presentation.packages.sprxlg recoveredValue85 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
               recoveredValue76 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
               recoveredValue77 = "\u007fCNRlGHNnCJOYQYT\u0012ESHZJUEHORAhTIUHgRETINU";
               recoveredValue78 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
               recoveredValue79 = new java.lang.Object[2];
               recoveredValue80 = ((java.util.Collection)(recoveredValue28)).size();
               recoveredValue81 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue80));
               ((java.lang.Object[])(recoveredValue79))[0] = recoveredValue81;
               recoveredValue84 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue24)).getIssuerX500Principal())));
               ((java.lang.Object[])(recoveredValue79))[1] = recoveredValue84;
               yield (java.lang.String)(recoveredValue76);
            } }), (java.lang.String)(recoveredValue78), (java.lang.Object[])(recoveredValue79));
            com.spire.presentation.packages.sprxlg recoveredValue86 = recoveredValue85;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue86));
            recoveredValue753 = (java.security.cert.TrustAnchor)((java.security.cert.TrustAnchor)(recoveredValue0));
recoveredValue754 = (java.lang.Object)(recoveredValue24);
recoveredValue755 = (java.lang.Object)(recoveredValue28);
            break tryExitrecoveredValue17;
         }
      } catch (com.spire.presentation.packages.sprvig recoveredValue88) {
         java.security.cert.TrustAnchor recoveredValue89 = recoveredValue15;
         com.spire.presentation.packages.sprxlg recoveredValue90 = ((com.spire.presentation.packages.sprvig)(recoveredValue88)).spr_u2525__u2021_();
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue90));
         javax.security.auth.x500.X500Principal recoveredValue163;
         java.lang.Object recoveredValue164;
         joinrecoveredValue91: {
   if (recoveredValue89 == null) {
            recoveredValue163 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
   recoveredValue164 = (java.lang.Object)(recoveredValue88);
            break joinrecoveredValue91;
         } else {
            java.security.cert.X509Certificate recoveredValue93 = ((java.security.cert.TrustAnchor)(recoveredValue89)).getTrustedCert();
            java.security.cert.X509Certificate recoveredValue94 = recoveredValue93;
            javax.security.auth.x500.X500Principal recoveredValue95 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
            javax.security.auth.x500.X500Principal recoveredValue119;
            javax.security.auth.x500.X500Principal recoveredValue120;
            tryExitrecoveredValue96: {
      tryExitrecoveredValue97: {
      try {
               if (recoveredValue94 == null) {
                  javax.security.auth.x500.X500Principal recoveredValue100 = new javax.security.auth.x500.X500Principal((java.lang.String)((((java.security.cert.TrustAnchor)(recoveredValue89)).getCAName())));
                  javax.security.auth.x500.X500Principal recoveredValue101 = recoveredValue100;
                  recoveredValue95 = (javax.security.auth.x500.X500Principal)(recoveredValue101);
                  recoveredValue119 = (javax.security.auth.x500.X500Principal)(recoveredValue101);
                  break tryExitrecoveredValue96;
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue103 = com.spire.presentation.packages.sprvfg.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue94));
                  javax.security.auth.x500.X500Principal recoveredValue104 = recoveredValue103;
                  recoveredValue95 = (javax.security.auth.x500.X500Principal)(recoveredValue104);
                  recoveredValue120 = (javax.security.auth.x500.X500Principal)(recoveredValue104);
                  break tryExitrecoveredValue97;
               }
            } catch (java.lang.IllegalArgumentException recoveredValue106) {
               javax.security.auth.x500.X500Principal recoveredValue107 = recoveredValue95;
               java.lang.String recoveredValue109;
               java.lang.String recoveredValue110;
               java.lang.String recoveredValue111;
               java.lang.Object[] recoveredValue112;
               com.spire.presentation.packages.sprckg recoveredValue115;
               com.spire.presentation.packages.sprxlg recoveredValue116 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue109 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue110 = "eYTHv]RTtYPUCKCN\bHTIUHbroRP]JUB";
                  recoveredValue111 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                  recoveredValue112 = new java.lang.Object[1];
                  recoveredValue115 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.security.cert.TrustAnchor)(recoveredValue89)).getCAName())));
                  ((java.lang.Object[])(recoveredValue112))[0] = recoveredValue115;
                  yield (java.lang.String)(recoveredValue109);
               } }), (java.lang.String)(recoveredValue111), (java.lang.Object[])(recoveredValue112));
               com.spire.presentation.packages.sprxlg recoveredValue117 = recoveredValue116;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue117));
               recoveredValue120 = (javax.security.auth.x500.X500Principal)(recoveredValue107);
               break tryExitrecoveredValue97;
            }
            }
            if (recoveredValue94 == null) {
               recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue120);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
               break joinrecoveredValue91;
            } else {
               boolean[] recoveredValue122 = ((java.security.cert.X509Certificate)(recoveredValue94)).getKeyUsage();
               boolean[] recoveredValue123 = recoveredValue122;
               if (recoveredValue122 == null) {
                  recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue120);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                  break joinrecoveredValue91;
               } else {
                  int recoveredValue125 = recoveredValue123.length;
                  if (recoveredValue125 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue130 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue131 = recoveredValue130;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue131));
                     recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue120);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                     break joinrecoveredValue91;
                  } else {
                     boolean recoveredValue133 = recoveredValue123[5];
                     if ((recoveredValue133 ? 1 : 0) != 0) {
                        recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue120);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                        break joinrecoveredValue91;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue139 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue140 = recoveredValue139;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue140));
                        recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue120);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                        break joinrecoveredValue91;
                     }
                  }
               }
            }
      
            }
            if (recoveredValue94 == null) {
               recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue119);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
               break joinrecoveredValue91;
            } else {
               boolean[] recoveredValue143 = ((java.security.cert.X509Certificate)(recoveredValue94)).getKeyUsage();
               boolean[] recoveredValue144 = recoveredValue143;
               if (recoveredValue143 == null) {
                  recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue119);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                  break joinrecoveredValue91;
               } else {
                  int recoveredValue146 = recoveredValue144.length;
                  if (recoveredValue146 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue151 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue152 = recoveredValue151;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue152));
                     recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue119);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                     break joinrecoveredValue91;
                  } else {
                     boolean recoveredValue154 = recoveredValue144[5];
                     if ((recoveredValue154 ? 1 : 0) != 0) {
                        recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue119);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                        break joinrecoveredValue91;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue160 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue161 = recoveredValue160;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue161));
                        recoveredValue163 = (javax.security.auth.x500.X500Principal)(recoveredValue119);
   recoveredValue164 = (java.lang.Object)(recoveredValue94);
                        break joinrecoveredValue91;
                     }
                  }
               }
            }
         }
         }
         java.lang.Object recoveredValue165 = null;
         javax.security.auth.x500.X500Principal recoveredValue166 = recoveredValue163;
         java.lang.Object recoveredValue167 = null;
         java.lang.Object recoveredValue168 = null;
         java.lang.Object recoveredValue169 = null;
         java.lang.Object recoveredValue170 = null;
         java.security.PublicKey recoveredValue205;
         java.security.cert.X509Certificate recoveredValue206;
         com.spire.presentation.packages.sprddm recoveredValue207;
         com.spire.presentation.packages.sprlem recoveredValue208;
         com.spire.presentation.packages.sprco recoveredValue209;
         joinrecoveredValue171: {
   if (recoveredValue89 == null) {
            recoveredValue205 = (java.security.PublicKey)((java.security.PublicKey)(recoveredValue165));
   recoveredValue206 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue167));
   recoveredValue207 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue168));
   recoveredValue208 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue169));
   recoveredValue209 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue170));
            break joinrecoveredValue171;
         } else {
            java.security.cert.X509Certificate recoveredValue173 = ((java.security.cert.TrustAnchor)(recoveredValue89)).getTrustedCert();
            java.security.cert.X509Certificate recoveredValue174 = recoveredValue173;
            java.security.PublicKey recoveredValue182;
            java.security.PublicKey recoveredValue183;
            joinrecoveredValue175: {
      if (recoveredValue173 == null) {
               java.security.PublicKey recoveredValue176 = ((java.security.cert.TrustAnchor)(recoveredValue89)).getCAPublicKey();
               java.security.PublicKey recoveredValue177 = recoveredValue176;
               recoveredValue182 = (java.security.PublicKey)(recoveredValue177);
      recoveredValue183 = (java.security.PublicKey)(recoveredValue177);
               break joinrecoveredValue175;
            } else {
               java.security.PublicKey recoveredValue179 = ((java.security.cert.X509Certificate)(recoveredValue174)).getPublicKey();
               java.security.PublicKey recoveredValue180 = recoveredValue179;
               recoveredValue182 = (java.security.PublicKey)(recoveredValue180);
      recoveredValue183 = (java.security.PublicKey)(recoveredValue179);
               break joinrecoveredValue175;
            }
            }
            com.spire.presentation.packages.sprddm recoveredValue201;
            com.spire.presentation.packages.sprlem recoveredValue202;
            com.spire.presentation.packages.sprco recoveredValue203;
            tryExitrecoveredValue184: {
      try {
               com.spire.presentation.packages.sprddm recoveredValue185 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue183));
               com.spire.presentation.packages.sprddm recoveredValue186 = recoveredValue185;
               com.spire.presentation.packages.sprlem recoveredValue187 = ((com.spire.presentation.packages.sprddm)(recoveredValue185)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue188 = recoveredValue187;
               com.spire.presentation.packages.sprco recoveredValue189 = ((com.spire.presentation.packages.sprddm)(recoveredValue185)).spr_u25D1_();
               com.spire.presentation.packages.sprco recoveredValue190 = recoveredValue189;
               recoveredValue201 = (com.spire.presentation.packages.sprddm)(recoveredValue186);
      recoveredValue202 = (com.spire.presentation.packages.sprlem)(recoveredValue188);
      recoveredValue203 = (com.spire.presentation.packages.sprco)(recoveredValue190);
               break tryExitrecoveredValue184;
            } catch (java.security.cert.CertPathValidatorException recoveredValue192) {
               com.spire.presentation.packages.sprxlg recoveredValue197 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bHTIUHvIDwCEcNTST"))))));
               com.spire.presentation.packages.sprxlg recoveredValue198 = recoveredValue197;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue198));
               java.lang.Object recoveredValue199 = null;
               recoveredValue201 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue199));
      recoveredValue202 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue169));
      recoveredValue203 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue170));
               break tryExitrecoveredValue184;
            }
            }
            recoveredValue205 = (java.security.PublicKey)(recoveredValue182);
   recoveredValue206 = (java.security.cert.X509Certificate)(recoveredValue174);
   recoveredValue207 = (com.spire.presentation.packages.sprddm)(recoveredValue201);
   recoveredValue208 = (com.spire.presentation.packages.sprlem)(recoveredValue202);
   recoveredValue209 = (com.spire.presentation.packages.sprco)(recoveredValue203);
            break joinrecoveredValue171;
         }
         }
         java.lang.Object recoveredValue210 = null;
         java.util.List recoveredValue211 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
         int recoveredValue212 = ((java.util.List)(recoveredValue211)).size();
         int recoveredValue213 = (recoveredValue212 - 1);
         int recoveredValue214 = recoveredValue213;
         java.security.PublicKey recoveredValue215 = (java.security.PublicKey)(recoveredValue205);
         javax.security.auth.x500.X500Principal recoveredValue216 = (javax.security.auth.x500.X500Principal)(recoveredValue166);
         java.security.cert.X509Certificate recoveredValue217 = (java.security.cert.X509Certificate)(recoveredValue206);
         int recoveredValue218 = (int)(recoveredValue214);
         int recoveredValue219 = (int)(recoveredValue213);
         looprecoveredValue220: while (true) {
            if (recoveredValue219 < 0) {
               ((com.spire.presentation.packages.sprvfg)(this)).spr_uFE3C_ = recoveredValue89;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u2026_ = recoveredValue215;
               return;
            } else {
               int recoveredValue221 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
               int recoveredValue222 = (recoveredValue221 - recoveredValue218);
               int recoveredValue223 = recoveredValue222;
               java.util.List recoveredValue224 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
               java.lang.Object recoveredValue225 = ((java.util.List)(recoveredValue224)).get((int)(recoveredValue218));
               java.security.cert.X509Certificate recoveredValue226 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue225));
               java.security.cert.X509Certificate recoveredValue227 = recoveredValue226;
               joinrecoveredValue228: {
         if (recoveredValue215 == null) {
                  boolean recoveredValue229 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue227));
                  if ((recoveredValue229 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprxlg recoveredValue234 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012hSoOUICNvIDPO_mY_"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue235 = recoveredValue234;
                     com.spire.presentation.packages.sprlem recoveredValue236 = com.spire.presentation.packages.sprrdm.spr_u203B_;
                     java.lang.String recoveredValue237 = ((com.spire.presentation.packages.sprlem)(recoveredValue236)).spr_u2539__u2018_();
                     byte[] recoveredValue238 = ((java.security.cert.X509Certificate)(recoveredValue227)).getExtensionValue((java.lang.String)(recoveredValue237));
                     byte[] recoveredValue239 = recoveredValue238;
                     joinrecoveredValue240: {
               if (recoveredValue238 == null) {
                        
                        break joinrecoveredValue240;
                     } else {
                        com.spire.presentation.packages.sproug recoveredValue242 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue239));
                        byte[] recoveredValue243 = ((com.spire.presentation.packages.sproug)(recoveredValue242)).spr_u222D__u21C6_();
                        com.spire.presentation.packages.sprzne recoveredValue244 = com.spire.presentation.packages.sprzne.spr_u2531__u201C_((java.lang.Object)(recoveredValue243));
                        com.spire.presentation.packages.sprzne recoveredValue245 = recoveredValue244;
                        com.spire.presentation.packages.spraem recoveredValue246 = ((com.spire.presentation.packages.sprzne)(recoveredValue244)).spr_u3020__u2019_();
                        com.spire.presentation.packages.spraem recoveredValue247 = recoveredValue246;
                        if (recoveredValue246 == null) {
                           
                           break joinrecoveredValue240;
                        } else {
                           com.spire.presentation.packages.sprigm[] recoveredValue249 = ((com.spire.presentation.packages.spraem)(recoveredValue247)).spr_u2542__u2019_();
                           com.spire.presentation.packages.sprigm recoveredValue250 = recoveredValue249[0];
                           com.spire.presentation.packages.sprigm recoveredValue251 = recoveredValue250;
                           java.math.BigInteger recoveredValue252 = ((com.spire.presentation.packages.sprzne)(recoveredValue245)).spr_u2122__u2019_();
                           java.math.BigInteger recoveredValue253 = recoveredValue252;
                           if (recoveredValue252 == null) {
                              
                              break joinrecoveredValue240;
                           } else {
                              java.lang.Object[] recoveredValue255 = new java.lang.Object[7];
                              com.spire.presentation.packages.sprpgg recoveredValue260 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("\u0018]\u0006G\u001cZ\u0012}\u0006G\u0000Q\u0007"))))));
                              ((java.lang.Object[])(recoveredValue255))[0] = recoveredValue260;
                              java.lang.String recoveredValue261 = "\u001c\u0004";
                              java.lang.String recoveredValue262 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue261));
                              ((java.lang.Object[])(recoveredValue255))[1] = recoveredValue262;
                              ((java.lang.Object[])(recoveredValue255))[2] = recoveredValue251;
                              java.lang.String recoveredValue263 = "\u0016U";
                              java.lang.String recoveredValue264 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue263));
                              ((java.lang.Object[])(recoveredValue255))[3] = recoveredValue264;
                              com.spire.presentation.packages.sprpgg recoveredValue269 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("KUUOORAoCNO]J"))))));
                              ((java.lang.Object[])(recoveredValue255))[4] = recoveredValue269;
                              java.lang.String recoveredValue270 = " ";
                              ((java.lang.Object[])(recoveredValue255))[5] = recoveredValue270;
                              ((java.lang.Object[])(recoveredValue255))[6] = recoveredValue253;
                              java.lang.Object[] recoveredValue271 = recoveredValue255;
                              ((com.spire.presentation.packages.sprxlg)(recoveredValue235)).spr_u21A1__u2022_((java.lang.Object[])(recoveredValue271));
                              
                              break joinrecoveredValue240;
                           }
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue235), (int)(recoveredValue218));
                     
                     break joinrecoveredValue228;
                  } else {
                     tryExitrecoveredValue274: {
               try {
                        java.security.PublicKey recoveredValue275 = ((java.security.cert.X509Certificate)(recoveredValue227)).getPublicKey();
                        java.security.cert.PKIXParameters recoveredValue276 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                        java.lang.String recoveredValue277 = ((java.security.cert.PKIXParameters)(recoveredValue276)).getSigProvider();
                        com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue227), (java.security.PublicKey)(recoveredValue275), (java.lang.String)(recoveredValue277));
                        com.spire.presentation.packages.sprxlg recoveredValue282 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bNISRwCEoOp]JUB~SHhSR}rNSOR}H_NST"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue283 = recoveredValue282;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue283), (int)(recoveredValue218));
                        
                        break tryExitrecoveredValue274;
                     } catch (java.security.GeneralSecurityException recoveredValue285) {
                        java.lang.String recoveredValue287;
                        java.lang.String recoveredValue288;
                        java.lang.String recoveredValue289;
                        java.lang.Object[] recoveredValue290;
                        java.lang.String recoveredValue291;
                        java.lang.Class recoveredValue292;
                        java.lang.String recoveredValue293;
                        com.spire.presentation.packages.sprxlg recoveredValue294 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue287 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue288 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                           recoveredValue289 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                           recoveredValue290 = new java.lang.Object[3];
                           recoveredValue291 = ((java.security.GeneralSecurityException)(recoveredValue285)).getMessage();
                           ((java.lang.Object[])(recoveredValue290))[0] = recoveredValue291;
                           ((java.lang.Object[])(recoveredValue290))[1] = recoveredValue285;
                           recoveredValue292 = ((java.lang.Object)(recoveredValue285)).getClass();
                           recoveredValue293 = ((java.lang.Class)(recoveredValue292)).getName();
                           ((java.lang.Object[])(recoveredValue290))[2] = recoveredValue293;
                           yield (java.lang.String)(recoveredValue287);
                        } }), (java.lang.String)(recoveredValue289), (java.lang.Object[])(recoveredValue290));
                        com.spire.presentation.packages.sprxlg recoveredValue295 = recoveredValue294;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue295), (int)(recoveredValue218));
                        
                        break tryExitrecoveredValue274;
                     }
                     }
                     
                     break joinrecoveredValue228;
                  }
               } else {
                  tryExitrecoveredValue298: {
            try {
                     java.security.cert.PKIXParameters recoveredValue299 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                     java.lang.String recoveredValue300 = ((java.security.cert.PKIXParameters)(recoveredValue299)).getSigProvider();
                     com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue227), (java.security.PublicKey)(recoveredValue215), (java.lang.String)(recoveredValue300));
                     
                     break tryExitrecoveredValue298;
                  } catch (java.security.GeneralSecurityException recoveredValue302) {
                     java.lang.String recoveredValue304;
                     java.lang.String recoveredValue305;
                     java.lang.String recoveredValue306;
                     java.lang.Object[] recoveredValue307;
                     java.lang.String recoveredValue308;
                     java.lang.Class recoveredValue309;
                     java.lang.String recoveredValue310;
                     com.spire.presentation.packages.sprxlg recoveredValue311 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue304 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue305 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                        recoveredValue306 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue305));
                        recoveredValue307 = new java.lang.Object[3];
                        recoveredValue308 = ((java.security.GeneralSecurityException)(recoveredValue302)).getMessage();
                        ((java.lang.Object[])(recoveredValue307))[0] = recoveredValue308;
                        ((java.lang.Object[])(recoveredValue307))[1] = recoveredValue302;
                        recoveredValue309 = ((java.lang.Object)(recoveredValue302)).getClass();
                        recoveredValue310 = ((java.lang.Class)(recoveredValue309)).getName();
                        ((java.lang.Object[])(recoveredValue307))[2] = recoveredValue310;
                        yield (java.lang.String)(recoveredValue304);
                     } }), (java.lang.String)(recoveredValue306), (java.lang.Object[])(recoveredValue307));
                     com.spire.presentation.packages.sprxlg recoveredValue312 = recoveredValue311;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue312), (int)(recoveredValue218));
                     
                     break tryExitrecoveredValue298;
                  }
                  }
                  
                  break joinrecoveredValue228;
               }
               }
               tryExitrecoveredValue315: {
         try {
                  java.util.Date recoveredValue316 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((java.security.cert.X509Certificate)(recoveredValue227)).checkValidity((java.util.Date)(recoveredValue316));
                  
                  break tryExitrecoveredValue315;
               } catch (java.security.cert.CertificateNotYetValidException recoveredValue318) {
                  java.lang.String recoveredValue320;
                  java.lang.String recoveredValue321;
                  java.lang.String recoveredValue322;
                  java.lang.Object[] recoveredValue323;
                  com.spire.presentation.packages.sprefg recoveredValue326;
                  com.spire.presentation.packages.sprxlg recoveredValue327 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue320 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue321 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0010F\u0001]\u0013]\u0016U\u0001Q;[\u0001m\u0010@#U\u0019]\u0011";
                     recoveredValue322 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue321));
                     recoveredValue323 = new java.lang.Object[1];
                     recoveredValue326 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue227)).getNotBefore())));
                     ((java.lang.Object[])(recoveredValue323))[0] = recoveredValue326;
                     yield (java.lang.String)(recoveredValue320);
                  } }), (java.lang.String)(recoveredValue322), (java.lang.Object[])(recoveredValue323));
                  com.spire.presentation.packages.sprxlg recoveredValue328 = recoveredValue327;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue328), (int)(recoveredValue218));
                  
                  break tryExitrecoveredValue315;
               } catch (java.security.cert.CertificateExpiredException recoveredValue330) {
                  java.lang.String recoveredValue332;
                  java.lang.String recoveredValue333;
                  java.lang.String recoveredValue334;
                  java.lang.Object[] recoveredValue335;
                  com.spire.presentation.packages.sprefg recoveredValue338;
                  com.spire.presentation.packages.sprxlg recoveredValue339 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue332 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue333 = "eYTHv]RTtYPUCKCN\b_CNRU@UE]RYcDVUTYB";
                     recoveredValue334 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue333));
                     recoveredValue335 = new java.lang.Object[1];
                     recoveredValue338 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue227)).getNotAfter())));
                     ((java.lang.Object[])(recoveredValue335))[0] = recoveredValue338;
                     yield (java.lang.String)(recoveredValue332);
                  } }), (java.lang.String)(recoveredValue334), (java.lang.Object[])(recoveredValue335));
                  com.spire.presentation.packages.sprxlg recoveredValue340 = recoveredValue339;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue340), (int)(recoveredValue218));
                  
                  break tryExitrecoveredValue315;
               }
               }
               java.security.cert.PKIXParameters recoveredValue342 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
               boolean recoveredValue343 = ((java.security.cert.PKIXParameters)(recoveredValue342)).isRevocationEnabled();
               joinrecoveredValue344: {
         if ((recoveredValue343 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue344;
               } else {
                  java.lang.Object recoveredValue346 = null;
                  java.lang.Object recoveredValue347 = (java.lang.Object)((java.lang.Object)(recoveredValue346));
                  com.spire.presentation.packages.sprvcm recoveredValue366;
                  com.spire.presentation.packages.sprxgf recoveredValue367;
                  com.spire.presentation.packages.sprvcm recoveredValue368;
                  java.lang.Object recoveredValue369;
                  tryExitrecoveredValue348: {
            tryExitrecoveredValue349: {
            try {
                     java.lang.String recoveredValue350 = com.spire.presentation.packages.sprvfg.spr_u2013_;
                     com.spire.presentation.packages.sprxgf recoveredValue351 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue227), (java.lang.String)(recoveredValue350));
                     com.spire.presentation.packages.sprxgf recoveredValue352 = recoveredValue351;
                     if (recoveredValue351 == null) {
                        recoveredValue368 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue346));
            recoveredValue369 = (java.lang.Object)(recoveredValue352);
                        break tryExitrecoveredValue349;
                     } else {
                        com.spire.presentation.packages.sprvcm recoveredValue354 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue352));
                        com.spire.presentation.packages.sprvcm recoveredValue355 = recoveredValue354;
                        recoveredValue347 = (java.lang.Object)(recoveredValue355);
                        recoveredValue366 = (com.spire.presentation.packages.sprvcm)(recoveredValue355);
            recoveredValue367 = (com.spire.presentation.packages.sprxgf)(recoveredValue352);
                        break tryExitrecoveredValue348;
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue357) {
                     java.lang.Object recoveredValue358 = recoveredValue347;
                     com.spire.presentation.packages.sprxlg recoveredValue363 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019p\u001cG\u0001d\u0001q\r@0F\u0007[\u0007"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue364 = recoveredValue363;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue364), (int)(recoveredValue218));
                     recoveredValue368 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue358));
            recoveredValue369 = (java.lang.Object)(recoveredValue357);
                     break tryExitrecoveredValue349;
                  }
                  }
                  java.lang.Object recoveredValue370 = null;
                  java.lang.Object recoveredValue371 = (java.lang.Object)((java.lang.Object)(recoveredValue370));
                  com.spire.presentation.packages.spream recoveredValue390;
                  com.spire.presentation.packages.sprxgf recoveredValue391;
                  com.spire.presentation.packages.spream recoveredValue392;
                  java.lang.Object recoveredValue393;
                  tryExitrecoveredValue372: {
            tryExitrecoveredValue373: {
            try {
                     java.lang.String recoveredValue374 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                     com.spire.presentation.packages.sprxgf recoveredValue375 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue227), (java.lang.String)(recoveredValue374));
                     com.spire.presentation.packages.sprxgf recoveredValue376 = recoveredValue375;
                     if (recoveredValue375 == null) {
                        recoveredValue392 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue370));
            recoveredValue393 = (java.lang.Object)(recoveredValue376);
                        break tryExitrecoveredValue373;
                     } else {
                        com.spire.presentation.packages.spream recoveredValue378 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue376));
                        com.spire.presentation.packages.spream recoveredValue379 = recoveredValue378;
                        recoveredValue371 = (java.lang.Object)(recoveredValue379);
                        recoveredValue390 = (com.spire.presentation.packages.spream)(recoveredValue379);
            recoveredValue391 = (com.spire.presentation.packages.sprxgf)(recoveredValue376);
                        break tryExitrecoveredValue372;
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue381) {
                     java.lang.Object recoveredValue382 = recoveredValue371;
                     com.spire.presentation.packages.sprxlg recoveredValue387 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue388 = recoveredValue387;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue388), (int)(recoveredValue218));
                     recoveredValue392 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue382));
            recoveredValue393 = (java.lang.Object)(recoveredValue381);
                     break tryExitrecoveredValue373;
                  }
                  }
                  java.util.Vector recoveredValue394 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue368));
                  java.util.Vector recoveredValue395 = recoveredValue394;
                  java.util.Vector recoveredValue396 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue392));
                  java.util.Vector recoveredValue397 = recoveredValue396;
                  java.util.Iterator recoveredValue398 = ((java.util.Vector)(recoveredValue395)).iterator();
                  java.util.Iterator recoveredValue399 = recoveredValue398;
                  java.util.Iterator recoveredValue400 = (java.util.Iterator)(recoveredValue398);
                  looprecoveredValue401: while (true) {
                     boolean recoveredValue402 = ((java.util.Iterator)(recoveredValue400)).hasNext();
                     if ((recoveredValue402 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue403 = ((java.util.Vector)(recoveredValue397)).iterator();
                        java.util.Iterator recoveredValue404 = recoveredValue403;
                        java.util.Iterator recoveredValue405 = (java.util.Iterator)(recoveredValue403);
                        looprecoveredValue406: while (true) {
                           boolean recoveredValue407 = ((java.util.Iterator)(recoveredValue405)).hasNext();
                           if ((recoveredValue407 ? 1 : 0) == 0) {
                              tryExitrecoveredValue408: {
                        try {
                                 java.security.cert.PKIXParameters recoveredValue409 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                                 java.util.Date recoveredValue410 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue409), (java.security.cert.X509Certificate)(recoveredValue227), (java.util.Date)(recoveredValue410), (java.security.cert.X509Certificate)(recoveredValue217), (java.security.PublicKey)(recoveredValue215), (java.util.Vector)(recoveredValue395), (java.util.Vector)(recoveredValue397), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue408;
                              } catch (com.spire.presentation.packages.sprvig recoveredValue412) {
                                 com.spire.presentation.packages.sprxlg recoveredValue413 = ((com.spire.presentation.packages.sprvig)(recoveredValue412)).spr_u2525__u2021_();
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue413), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue408;
                              }
                              }
                              
                              break joinrecoveredValue344;
                           } else {
                              java.lang.String recoveredValue417;
                              java.lang.String recoveredValue418;
                              java.lang.String recoveredValue419;
                              java.lang.Object[] recoveredValue420;
                              com.spire.presentation.packages.sprskg recoveredValue423;
                              com.spire.presentation.packages.sprxlg recoveredValue424 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue417 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue418 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                                 recoveredValue419 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue418));
                                 recoveredValue420 = new java.lang.Object[1];
                                 recoveredValue423 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue404)).next())));
                                 ((java.lang.Object[])(recoveredValue420))[0] = recoveredValue423;
                                 yield (java.lang.String)(recoveredValue417);
                              } }), (java.lang.String)(recoveredValue419), (java.lang.Object[])(recoveredValue420));
                              com.spire.presentation.packages.sprxlg recoveredValue425 = recoveredValue424;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue425), (int)(recoveredValue218));
                              java.util.Iterator recoveredValue426 = (java.util.Iterator)(recoveredValue404);
                              recoveredValue405 = recoveredValue426;
                              continue looprecoveredValue406;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue428;
                        java.lang.String recoveredValue429;
                        java.lang.String recoveredValue430;
                        java.lang.Object[] recoveredValue431;
                        com.spire.presentation.packages.sprskg recoveredValue434;
                        com.spire.presentation.packages.sprxlg recoveredValue435 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue428 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue429 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                           recoveredValue430 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue429));
                           recoveredValue431 = new java.lang.Object[1];
                           recoveredValue434 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue399)).next())));
                           ((java.lang.Object[])(recoveredValue431))[0] = recoveredValue434;
                           yield (java.lang.String)(recoveredValue428);
                        } }), (java.lang.String)(recoveredValue430), (java.lang.Object[])(recoveredValue431));
                        com.spire.presentation.packages.sprxlg recoveredValue436 = recoveredValue435;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue436), (int)(recoveredValue218));
                        java.util.Iterator recoveredValue437 = (java.util.Iterator)(recoveredValue399);
                        recoveredValue400 = recoveredValue437;
                        continue looprecoveredValue401;
                     }
                  }
            
                  }
                  java.util.Vector recoveredValue438 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue368));
                  java.util.Vector recoveredValue439 = recoveredValue438;
                  java.util.Vector recoveredValue440 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue390));
                  java.util.Vector recoveredValue441 = recoveredValue440;
                  java.util.Iterator recoveredValue442 = ((java.util.Vector)(recoveredValue439)).iterator();
                  java.util.Iterator recoveredValue443 = recoveredValue442;
                  java.util.Iterator recoveredValue444 = (java.util.Iterator)(recoveredValue442);
                  looprecoveredValue445: while (true) {
                     boolean recoveredValue446 = ((java.util.Iterator)(recoveredValue444)).hasNext();
                     if ((recoveredValue446 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue447 = ((java.util.Vector)(recoveredValue441)).iterator();
                        java.util.Iterator recoveredValue448 = recoveredValue447;
                        java.util.Iterator recoveredValue449 = (java.util.Iterator)(recoveredValue447);
                        looprecoveredValue450: while (true) {
                           boolean recoveredValue451 = ((java.util.Iterator)(recoveredValue449)).hasNext();
                           if ((recoveredValue451 ? 1 : 0) == 0) {
                              tryExitrecoveredValue452: {
                        try {
                                 java.security.cert.PKIXParameters recoveredValue453 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                                 java.util.Date recoveredValue454 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue453), (java.security.cert.X509Certificate)(recoveredValue227), (java.util.Date)(recoveredValue454), (java.security.cert.X509Certificate)(recoveredValue217), (java.security.PublicKey)(recoveredValue215), (java.util.Vector)(recoveredValue439), (java.util.Vector)(recoveredValue441), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue452;
                              } catch (com.spire.presentation.packages.sprvig recoveredValue456) {
                                 com.spire.presentation.packages.sprxlg recoveredValue457 = ((com.spire.presentation.packages.sprvig)(recoveredValue456)).spr_u2525__u2021_();
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue457), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue452;
                              }
                              }
                              
                              break joinrecoveredValue344;
                           } else {
                              java.lang.String recoveredValue461;
                              java.lang.String recoveredValue462;
                              java.lang.String recoveredValue463;
                              java.lang.Object[] recoveredValue464;
                              com.spire.presentation.packages.sprskg recoveredValue467;
                              com.spire.presentation.packages.sprxlg recoveredValue468 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue461 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue462 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                                 recoveredValue463 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue462));
                                 recoveredValue464 = new java.lang.Object[1];
                                 recoveredValue467 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue448)).next())));
                                 ((java.lang.Object[])(recoveredValue464))[0] = recoveredValue467;
                                 yield (java.lang.String)(recoveredValue461);
                              } }), (java.lang.String)(recoveredValue463), (java.lang.Object[])(recoveredValue464));
                              com.spire.presentation.packages.sprxlg recoveredValue469 = recoveredValue468;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue469), (int)(recoveredValue218));
                              java.util.Iterator recoveredValue470 = (java.util.Iterator)(recoveredValue448);
                              recoveredValue449 = recoveredValue470;
                              continue looprecoveredValue450;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue472;
                        java.lang.String recoveredValue473;
                        java.lang.String recoveredValue474;
                        java.lang.Object[] recoveredValue475;
                        com.spire.presentation.packages.sprskg recoveredValue478;
                        com.spire.presentation.packages.sprxlg recoveredValue479 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue472 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue473 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                           recoveredValue474 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue473));
                           recoveredValue475 = new java.lang.Object[1];
                           recoveredValue478 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue443)).next())));
                           ((java.lang.Object[])(recoveredValue475))[0] = recoveredValue478;
                           yield (java.lang.String)(recoveredValue472);
                        } }), (java.lang.String)(recoveredValue474), (java.lang.Object[])(recoveredValue475));
                        com.spire.presentation.packages.sprxlg recoveredValue480 = recoveredValue479;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue480), (int)(recoveredValue218));
                        java.util.Iterator recoveredValue481 = (java.util.Iterator)(recoveredValue443);
                        recoveredValue444 = recoveredValue481;
                        continue looprecoveredValue445;
                     }
                  }
            
            
                  }
                  java.lang.Object recoveredValue482 = null;
                  java.lang.Object recoveredValue483 = (java.lang.Object)((java.lang.Object)(recoveredValue482));
                  com.spire.presentation.packages.spream recoveredValue502;
                  com.spire.presentation.packages.sprxgf recoveredValue503;
                  com.spire.presentation.packages.spream recoveredValue504;
                  java.lang.Object recoveredValue505;
                  tryExitrecoveredValue484: {
            tryExitrecoveredValue485: {
            try {
                     java.lang.String recoveredValue486 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                     com.spire.presentation.packages.sprxgf recoveredValue487 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue227), (java.lang.String)(recoveredValue486));
                     com.spire.presentation.packages.sprxgf recoveredValue488 = recoveredValue487;
                     if (recoveredValue487 == null) {
                        recoveredValue504 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue482));
            recoveredValue505 = (java.lang.Object)(recoveredValue488);
                        break tryExitrecoveredValue485;
                     } else {
                        com.spire.presentation.packages.spream recoveredValue490 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue488));
                        com.spire.presentation.packages.spream recoveredValue491 = recoveredValue490;
                        recoveredValue483 = (java.lang.Object)(recoveredValue491);
                        recoveredValue502 = (com.spire.presentation.packages.spream)(recoveredValue491);
            recoveredValue503 = (com.spire.presentation.packages.sprxgf)(recoveredValue488);
                        break tryExitrecoveredValue484;
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue493) {
                     java.lang.Object recoveredValue494 = recoveredValue483;
                     com.spire.presentation.packages.sprxlg recoveredValue499 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue500 = recoveredValue499;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue500), (int)(recoveredValue218));
                     recoveredValue504 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue494));
            recoveredValue505 = (java.lang.Object)(recoveredValue493);
                     break tryExitrecoveredValue485;
                  }
                  }
                  java.util.Vector recoveredValue506 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue366));
                  java.util.Vector recoveredValue507 = recoveredValue506;
                  java.util.Vector recoveredValue508 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue504));
                  java.util.Vector recoveredValue509 = recoveredValue508;
                  java.util.Iterator recoveredValue510 = ((java.util.Vector)(recoveredValue507)).iterator();
                  java.util.Iterator recoveredValue511 = recoveredValue510;
                  java.util.Iterator recoveredValue512 = (java.util.Iterator)(recoveredValue510);
                  looprecoveredValue513: while (true) {
                     boolean recoveredValue514 = ((java.util.Iterator)(recoveredValue512)).hasNext();
                     if ((recoveredValue514 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue515 = ((java.util.Vector)(recoveredValue509)).iterator();
                        java.util.Iterator recoveredValue516 = recoveredValue515;
                        java.util.Iterator recoveredValue517 = (java.util.Iterator)(recoveredValue515);
                        looprecoveredValue518: while (true) {
                           boolean recoveredValue519 = ((java.util.Iterator)(recoveredValue517)).hasNext();
                           if ((recoveredValue519 ? 1 : 0) == 0) {
                              tryExitrecoveredValue520: {
                        try {
                                 java.security.cert.PKIXParameters recoveredValue521 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                                 java.util.Date recoveredValue522 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue521), (java.security.cert.X509Certificate)(recoveredValue227), (java.util.Date)(recoveredValue522), (java.security.cert.X509Certificate)(recoveredValue217), (java.security.PublicKey)(recoveredValue215), (java.util.Vector)(recoveredValue507), (java.util.Vector)(recoveredValue509), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue520;
                              } catch (com.spire.presentation.packages.sprvig recoveredValue524) {
                                 com.spire.presentation.packages.sprxlg recoveredValue525 = ((com.spire.presentation.packages.sprvig)(recoveredValue524)).spr_u2525__u2021_();
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue525), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue520;
                              }
                              }
                              
                              break joinrecoveredValue344;
                           } else {
                              java.lang.String recoveredValue529;
                              java.lang.String recoveredValue530;
                              java.lang.String recoveredValue531;
                              java.lang.Object[] recoveredValue532;
                              com.spire.presentation.packages.sprskg recoveredValue535;
                              com.spire.presentation.packages.sprxlg recoveredValue536 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue529 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue530 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                                 recoveredValue531 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue530));
                                 recoveredValue532 = new java.lang.Object[1];
                                 recoveredValue535 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue516)).next())));
                                 ((java.lang.Object[])(recoveredValue532))[0] = recoveredValue535;
                                 yield (java.lang.String)(recoveredValue529);
                              } }), (java.lang.String)(recoveredValue531), (java.lang.Object[])(recoveredValue532));
                              com.spire.presentation.packages.sprxlg recoveredValue537 = recoveredValue536;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue537), (int)(recoveredValue218));
                              java.util.Iterator recoveredValue538 = (java.util.Iterator)(recoveredValue516);
                              recoveredValue517 = recoveredValue538;
                              continue looprecoveredValue518;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue540;
                        java.lang.String recoveredValue541;
                        java.lang.String recoveredValue542;
                        java.lang.Object[] recoveredValue543;
                        com.spire.presentation.packages.sprskg recoveredValue546;
                        com.spire.presentation.packages.sprxlg recoveredValue547 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue540 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue541 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                           recoveredValue542 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue541));
                           recoveredValue543 = new java.lang.Object[1];
                           recoveredValue546 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue511)).next())));
                           ((java.lang.Object[])(recoveredValue543))[0] = recoveredValue546;
                           yield (java.lang.String)(recoveredValue540);
                        } }), (java.lang.String)(recoveredValue542), (java.lang.Object[])(recoveredValue543));
                        com.spire.presentation.packages.sprxlg recoveredValue548 = recoveredValue547;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue548), (int)(recoveredValue218));
                        java.util.Iterator recoveredValue549 = (java.util.Iterator)(recoveredValue511);
                        recoveredValue512 = recoveredValue549;
                        continue looprecoveredValue513;
                     }
                  }
            
                  }
                  java.util.Vector recoveredValue550 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue366));
                  java.util.Vector recoveredValue551 = recoveredValue550;
                  java.util.Vector recoveredValue552 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue502));
                  java.util.Vector recoveredValue553 = recoveredValue552;
                  java.util.Iterator recoveredValue554 = ((java.util.Vector)(recoveredValue551)).iterator();
                  java.util.Iterator recoveredValue555 = recoveredValue554;
                  java.util.Iterator recoveredValue556 = (java.util.Iterator)(recoveredValue554);
                  looprecoveredValue557: while (true) {
                     boolean recoveredValue558 = ((java.util.Iterator)(recoveredValue556)).hasNext();
                     if ((recoveredValue558 ? 1 : 0) == 0) {
                        java.util.Iterator recoveredValue559 = ((java.util.Vector)(recoveredValue553)).iterator();
                        java.util.Iterator recoveredValue560 = recoveredValue559;
                        java.util.Iterator recoveredValue561 = (java.util.Iterator)(recoveredValue559);
                        looprecoveredValue562: while (true) {
                           boolean recoveredValue563 = ((java.util.Iterator)(recoveredValue561)).hasNext();
                           if ((recoveredValue563 ? 1 : 0) == 0) {
                              tryExitrecoveredValue564: {
                        try {
                                 java.security.cert.PKIXParameters recoveredValue565 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                                 java.util.Date recoveredValue566 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue565), (java.security.cert.X509Certificate)(recoveredValue227), (java.util.Date)(recoveredValue566), (java.security.cert.X509Certificate)(recoveredValue217), (java.security.PublicKey)(recoveredValue215), (java.util.Vector)(recoveredValue551), (java.util.Vector)(recoveredValue553), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue564;
                              } catch (com.spire.presentation.packages.sprvig recoveredValue568) {
                                 com.spire.presentation.packages.sprxlg recoveredValue569 = ((com.spire.presentation.packages.sprvig)(recoveredValue568)).spr_u2525__u2021_();
                                 ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue569), (int)(recoveredValue218));
                                 
                                 break tryExitrecoveredValue564;
                              }
                              }
                              
                              break joinrecoveredValue344;
                           } else {
                              java.lang.String recoveredValue573;
                              java.lang.String recoveredValue574;
                              java.lang.String recoveredValue575;
                              java.lang.Object[] recoveredValue576;
                              com.spire.presentation.packages.sprskg recoveredValue579;
                              com.spire.presentation.packages.sprxlg recoveredValue580 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                                 recoveredValue573 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                                 recoveredValue574 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                                 recoveredValue575 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue574));
                                 recoveredValue576 = new java.lang.Object[1];
                                 recoveredValue579 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue560)).next())));
                                 ((java.lang.Object[])(recoveredValue576))[0] = recoveredValue579;
                                 yield (java.lang.String)(recoveredValue573);
                              } }), (java.lang.String)(recoveredValue575), (java.lang.Object[])(recoveredValue576));
                              com.spire.presentation.packages.sprxlg recoveredValue581 = recoveredValue580;
                              ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue581), (int)(recoveredValue218));
                              java.util.Iterator recoveredValue582 = (java.util.Iterator)(recoveredValue560);
                              recoveredValue561 = recoveredValue582;
                              continue looprecoveredValue562;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue584;
                        java.lang.String recoveredValue585;
                        java.lang.String recoveredValue586;
                        java.lang.Object[] recoveredValue587;
                        com.spire.presentation.packages.sprskg recoveredValue590;
                        com.spire.presentation.packages.sprxlg recoveredValue591 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                           recoveredValue584 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                           recoveredValue585 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                           recoveredValue586 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue585));
                           recoveredValue587 = new java.lang.Object[1];
                           recoveredValue590 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue555)).next())));
                           ((java.lang.Object[])(recoveredValue587))[0] = recoveredValue590;
                           yield (java.lang.String)(recoveredValue584);
                        } }), (java.lang.String)(recoveredValue586), (java.lang.Object[])(recoveredValue587));
                        com.spire.presentation.packages.sprxlg recoveredValue592 = recoveredValue591;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue592), (int)(recoveredValue218));
                        java.util.Iterator recoveredValue593 = (java.util.Iterator)(recoveredValue555);
                        recoveredValue556 = recoveredValue593;
                        continue looprecoveredValue557;
                     }
                  }
               }
               }
               joinrecoveredValue594: {
         if (recoveredValue216 == null) {
                  
                  break joinrecoveredValue594;
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue596 = ((java.security.cert.X509Certificate)(recoveredValue227)).getIssuerX500Principal();
                  boolean recoveredValue597 = ((javax.security.auth.x500.X500Principal)(recoveredValue596)).equals((java.lang.Object)(recoveredValue216));
                  if ((recoveredValue597 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue594;
                  } else {
                     java.lang.String recoveredValue600;
                     java.lang.String recoveredValue601;
                     java.lang.String recoveredValue602;
                     java.lang.Object[] recoveredValue603;
                     java.lang.String recoveredValue604;
                     javax.security.auth.x500.X500Principal recoveredValue605;
                     java.lang.String recoveredValue606;
                     com.spire.presentation.packages.sprxlg recoveredValue607 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue600 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue601 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016Q\u0007@\"F\u001aZ\u0012}\u0006G\u0000Q\u0007";
                        recoveredValue602 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue601));
                        recoveredValue603 = new java.lang.Object[2];
                        recoveredValue604 = ((javax.security.auth.x500.X500Principal)(recoveredValue216)).getName();
                        ((java.lang.Object[])(recoveredValue603))[0] = recoveredValue604;
                        recoveredValue605 = ((java.security.cert.X509Certificate)(recoveredValue227)).getIssuerX500Principal();
                        recoveredValue606 = ((javax.security.auth.x500.X500Principal)(recoveredValue605)).getName();
                        ((java.lang.Object[])(recoveredValue603))[1] = recoveredValue606;
                        yield (java.lang.String)(recoveredValue600);
                     } }), (java.lang.String)(recoveredValue602), (java.lang.Object[])(recoveredValue603));
                     com.spire.presentation.packages.sprxlg recoveredValue608 = recoveredValue607;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue608), (int)(recoveredValue218));
                     
                     break joinrecoveredValue594;
                  }
               }
               }
               int recoveredValue610 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
               joinrecoveredValue611: {
         if (recoveredValue223 == recoveredValue610) {
                  
                  break joinrecoveredValue611;
               } else {
                  joinrecoveredValue613: {
            if (recoveredValue227 == null) {
                     
                     break joinrecoveredValue613;
                  } else {
                     int recoveredValue615 = ((java.security.cert.X509Certificate)(recoveredValue227)).getVersion();
                     if (recoveredValue615 != 1) {
                        
                        break joinrecoveredValue613;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue621 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fg\u007fCNR"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue622 = recoveredValue621;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue622), (int)(recoveredValue218));
                        
                        break joinrecoveredValue613;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprbcm recoveredValue654;
                  com.spire.presentation.packages.sprxlg recoveredValue655;
                  tryExitrecoveredValue624: {
            tryExitrecoveredValue625: {
            try {
                     java.lang.String recoveredValue626 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                     com.spire.presentation.packages.sprxgf recoveredValue627 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue227), (java.lang.String)(recoveredValue626));
                     com.spire.presentation.packages.sprbcm recoveredValue628 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue627));
                     com.spire.presentation.packages.sprbcm recoveredValue629 = recoveredValue628;
                     if (recoveredValue628 == null) {
                        com.spire.presentation.packages.sprxlg recoveredValue634 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI~GOO_eSHORNGUHHU"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue635 = recoveredValue634;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue635), (int)(recoveredValue218));
                        recoveredValue654 = (com.spire.presentation.packages.sprbcm)(recoveredValue629);
            recoveredValue655 = (com.spire.presentation.packages.sprxlg)(recoveredValue635);
                        break tryExitrecoveredValue624;
                     } else {
                        boolean recoveredValue637 = ((com.spire.presentation.packages.sprbcm)(recoveredValue629)).spr_u2578__u21C7_();
                        if ((recoveredValue637 ? 1 : 0) != 0) {
                           
                           break tryExitrecoveredValue625;
                        } else {
                           com.spire.presentation.packages.sprxlg recoveredValue643 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u001aw4w\u0010F\u0001"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue644 = recoveredValue643;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue644), (int)(recoveredValue218));
                           
                           break tryExitrecoveredValue625;
                        }
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue646) {
                     com.spire.presentation.packages.sprxlg recoveredValue651 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Q\u0007F\u001aF%F\u001aW\u0010G\u001cZ\u0012v6"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue652 = recoveredValue651;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue652), (int)(recoveredValue218));
                     
                     break tryExitrecoveredValue625;
                  }
                  }
                  boolean[] recoveredValue656 = ((java.security.cert.X509Certificate)(recoveredValue227)).getKeyUsage();
                  boolean[] recoveredValue657 = recoveredValue656;
                  if (recoveredValue656 == null) {
                     
                     break joinrecoveredValue611;
                  } else {
                     int recoveredValue659 = recoveredValue657.length;
                     if (recoveredValue659 <= 5) {
                        com.spire.presentation.packages.sprxlg recoveredValue664 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue665 = recoveredValue664;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue665), (int)(recoveredValue218));
                        
                        break joinrecoveredValue611;
                     } else {
                        boolean recoveredValue667 = recoveredValue657[5];
                        if ((recoveredValue667 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue611;
                        } else {
                           com.spire.presentation.packages.sprxlg recoveredValue673 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue674 = recoveredValue673;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue674), (int)(recoveredValue218));
                           
                           break joinrecoveredValue611;
                        }
                     }
                  }
            
                  }
                  boolean[] recoveredValue676 = ((java.security.cert.X509Certificate)(recoveredValue227)).getKeyUsage();
                  boolean[] recoveredValue677 = recoveredValue676;
                  if (recoveredValue676 == null) {
                     
                     break joinrecoveredValue611;
                  } else {
                     int recoveredValue679 = recoveredValue677.length;
                     if (recoveredValue679 <= 5) {
                        com.spire.presentation.packages.sprxlg recoveredValue684 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue685 = recoveredValue684;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue685), (int)(recoveredValue218));
                        
                        break joinrecoveredValue611;
                     } else {
                        boolean recoveredValue687 = recoveredValue677[5];
                        if ((recoveredValue687 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue611;
                        } else {
                           com.spire.presentation.packages.sprxlg recoveredValue693 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                           com.spire.presentation.packages.sprxlg recoveredValue694 = recoveredValue693;
                           ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue694), (int)(recoveredValue218));
                           
                           break joinrecoveredValue611;
                        }
                     }
                  }
               }
               }
               java.security.cert.X509Certificate recoveredValue696 = recoveredValue227;
               javax.security.auth.x500.X500Principal recoveredValue697 = ((java.security.cert.X509Certificate)(recoveredValue227)).getSubjectX500Principal();
               javax.security.auth.x500.X500Principal recoveredValue698 = recoveredValue697;
               java.security.PublicKey recoveredValue699 = (java.security.PublicKey)(recoveredValue215);
               java.security.PublicKey recoveredValue723;
               com.spire.presentation.packages.sprddm recoveredValue724;
               com.spire.presentation.packages.sprlem recoveredValue725;
               com.spire.presentation.packages.sprco recoveredValue726;
               tryExitrecoveredValue700: {
         try {
                  java.util.List recoveredValue701 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
                  java.security.PublicKey recoveredValue702 = com.spire.presentation.packages.sprvfg.spr_u25D0__u2019_((java.util.List)(recoveredValue701), (int)(recoveredValue218));
                  java.security.PublicKey recoveredValue703 = recoveredValue702;
                  recoveredValue699 = (java.security.PublicKey)(recoveredValue703);
                  com.spire.presentation.packages.sprddm recoveredValue704 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue702));
                  com.spire.presentation.packages.sprddm recoveredValue705 = recoveredValue704;
                  com.spire.presentation.packages.sprlem recoveredValue706 = ((com.spire.presentation.packages.sprddm)(recoveredValue704)).spr_u250F_();
                  com.spire.presentation.packages.sprlem recoveredValue707 = recoveredValue706;
                  com.spire.presentation.packages.sprco recoveredValue708 = ((com.spire.presentation.packages.sprddm)(recoveredValue704)).spr_u25D1_();
                  com.spire.presentation.packages.sprco recoveredValue709 = recoveredValue708;
                  recoveredValue723 = (java.security.PublicKey)(recoveredValue703);
         recoveredValue724 = (com.spire.presentation.packages.sprddm)(recoveredValue705);
         recoveredValue725 = (com.spire.presentation.packages.sprlem)(recoveredValue707);
         recoveredValue726 = (com.spire.presentation.packages.sprco)(recoveredValue709);
                  break tryExitrecoveredValue700;
               } catch (java.security.cert.CertPathValidatorException recoveredValue711) {
                  java.security.PublicKey recoveredValue712 = recoveredValue699;
                  com.spire.presentation.packages.sprxlg recoveredValue717 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0005A\u0017\u007f\u0010M0F\u0007[\u0007"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue718 = recoveredValue717;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue718), (int)(recoveredValue218));
                  java.lang.Object recoveredValue719 = null;
                  java.lang.Object recoveredValue720 = null;
                  java.lang.Object recoveredValue721 = null;
                  recoveredValue723 = (java.security.PublicKey)(recoveredValue712);
         recoveredValue724 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue719));
         recoveredValue725 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue720));
         recoveredValue726 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue721));
                  break tryExitrecoveredValue700;
               }
               }
               int recoveredValue727 = recoveredValue218 + (-1);
               java.security.PublicKey recoveredValue728 = (java.security.PublicKey)(recoveredValue723);
               javax.security.auth.x500.X500Principal recoveredValue729 = (javax.security.auth.x500.X500Principal)(recoveredValue698);
               java.security.cert.X509Certificate recoveredValue730 = (java.security.cert.X509Certificate)(recoveredValue696);
               int recoveredValue731 = (int)(recoveredValue727);
               int recoveredValue732 = (int)(recoveredValue727);
               recoveredValue215 = recoveredValue728;
               recoveredValue216 = recoveredValue729;
               recoveredValue217 = recoveredValue730;
               recoveredValue218 = recoveredValue731;
               recoveredValue219 = recoveredValue732;
               continue looprecoveredValue220;
            }
         }
      } catch (java.lang.Throwable recoveredValue733) {
         java.security.cert.TrustAnchor recoveredValue734 = recoveredValue15;
         java.lang.String recoveredValue736;
         java.lang.String recoveredValue737;
         java.lang.String recoveredValue738;
         java.lang.Object[] recoveredValue739;
         com.spire.presentation.packages.sprckg recoveredValue742;
         com.spire.presentation.packages.sprckg recoveredValue744;
         com.spire.presentation.packages.sprxlg recoveredValue745 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
            recoveredValue736 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
            recoveredValue737 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0000Z\u001eZ\u001aC\u001b";
            recoveredValue738 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue737));
            recoveredValue739 = new java.lang.Object[2];
            recoveredValue742 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.lang.Throwable)(recoveredValue733)).getMessage())));
            ((java.lang.Object[])(recoveredValue739))[0] = recoveredValue742;
            recoveredValue744 = new com.spire.presentation.packages.sprckg((java.lang.Object)(recoveredValue733));
            ((java.lang.Object[])(recoveredValue739))[1] = recoveredValue744;
            yield (java.lang.String)(recoveredValue736);
         } }), (java.lang.String)(recoveredValue738), (java.lang.Object[])(recoveredValue739));
         com.spire.presentation.packages.sprxlg recoveredValue746 = recoveredValue745;
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue746));
         recoveredValue753 = (java.security.cert.TrustAnchor)(recoveredValue734);
recoveredValue754 = (java.lang.Object)(recoveredValue733);
recoveredValue755 = (java.lang.Object)(recoveredValue746);
         break tryExitrecoveredValue17;
      }
      }
      javax.security.auth.x500.X500Principal recoveredValue828;
      java.lang.Object recoveredValue829;
      joinrecoveredValue756: {
if (recoveredValue753 == null) {
         recoveredValue828 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
recoveredValue829 = (java.lang.Object)(recoveredValue754);
         break joinrecoveredValue756;
      } else {
         java.security.cert.X509Certificate recoveredValue758 = ((java.security.cert.TrustAnchor)(recoveredValue753)).getTrustedCert();
         java.security.cert.X509Certificate recoveredValue759 = recoveredValue758;
         javax.security.auth.x500.X500Principal recoveredValue760 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
         javax.security.auth.x500.X500Principal recoveredValue784;
         javax.security.auth.x500.X500Principal recoveredValue785;
         tryExitrecoveredValue761: {
   tryExitrecoveredValue762: {
   try {
            if (recoveredValue759 == null) {
               javax.security.auth.x500.X500Principal recoveredValue765 = new javax.security.auth.x500.X500Principal((java.lang.String)((((java.security.cert.TrustAnchor)(recoveredValue753)).getCAName())));
               javax.security.auth.x500.X500Principal recoveredValue766 = recoveredValue765;
               recoveredValue760 = (javax.security.auth.x500.X500Principal)(recoveredValue766);
               recoveredValue784 = (javax.security.auth.x500.X500Principal)(recoveredValue766);
               break tryExitrecoveredValue761;
            } else {
               javax.security.auth.x500.X500Principal recoveredValue768 = com.spire.presentation.packages.sprvfg.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue759));
               javax.security.auth.x500.X500Principal recoveredValue769 = recoveredValue768;
               recoveredValue760 = (javax.security.auth.x500.X500Principal)(recoveredValue769);
               recoveredValue785 = (javax.security.auth.x500.X500Principal)(recoveredValue769);
               break tryExitrecoveredValue762;
            }
         } catch (java.lang.IllegalArgumentException recoveredValue771) {
            javax.security.auth.x500.X500Principal recoveredValue772 = recoveredValue760;
            java.lang.String recoveredValue774;
            java.lang.String recoveredValue775;
            java.lang.String recoveredValue776;
            java.lang.Object[] recoveredValue777;
            com.spire.presentation.packages.sprckg recoveredValue780;
            com.spire.presentation.packages.sprxlg recoveredValue781 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
               recoveredValue774 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
               recoveredValue775 = "eYTHv]RTtYPUCKCN\bHTIUHbroRP]JUB";
               recoveredValue776 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue775));
               recoveredValue777 = new java.lang.Object[1];
               recoveredValue780 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.security.cert.TrustAnchor)(recoveredValue753)).getCAName())));
               ((java.lang.Object[])(recoveredValue777))[0] = recoveredValue780;
               yield (java.lang.String)(recoveredValue774);
            } }), (java.lang.String)(recoveredValue776), (java.lang.Object[])(recoveredValue777));
            com.spire.presentation.packages.sprxlg recoveredValue782 = recoveredValue781;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue782));
            recoveredValue785 = (javax.security.auth.x500.X500Principal)(recoveredValue772);
            break tryExitrecoveredValue762;
         }
         }
         if (recoveredValue759 == null) {
            recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue785);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
            break joinrecoveredValue756;
         } else {
            boolean[] recoveredValue787 = ((java.security.cert.X509Certificate)(recoveredValue759)).getKeyUsage();
            boolean[] recoveredValue788 = recoveredValue787;
            if (recoveredValue787 == null) {
               recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue785);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
               break joinrecoveredValue756;
            } else {
               int recoveredValue790 = recoveredValue788.length;
               if (recoveredValue790 <= 5) {
                  com.spire.presentation.packages.sprxlg recoveredValue795 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue796 = recoveredValue795;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue796));
                  recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue785);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                  break joinrecoveredValue756;
               } else {
                  boolean recoveredValue798 = recoveredValue788[5];
                  if ((recoveredValue798 ? 1 : 0) != 0) {
                     recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue785);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                     break joinrecoveredValue756;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue804 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue805 = recoveredValue804;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue805));
                     recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue785);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                     break joinrecoveredValue756;
                  }
               }
            }
         }
   
         }
         if (recoveredValue759 == null) {
            recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue784);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
            break joinrecoveredValue756;
         } else {
            boolean[] recoveredValue808 = ((java.security.cert.X509Certificate)(recoveredValue759)).getKeyUsage();
            boolean[] recoveredValue809 = recoveredValue808;
            if (recoveredValue808 == null) {
               recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue784);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
               break joinrecoveredValue756;
            } else {
               int recoveredValue811 = recoveredValue809.length;
               if (recoveredValue811 <= 5) {
                  com.spire.presentation.packages.sprxlg recoveredValue816 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue817 = recoveredValue816;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue817));
                  recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue784);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                  break joinrecoveredValue756;
               } else {
                  boolean recoveredValue819 = recoveredValue809[5];
                  if ((recoveredValue819 ? 1 : 0) != 0) {
                     recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue784);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                     break joinrecoveredValue756;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue825 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue826 = recoveredValue825;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue826));
                     recoveredValue828 = (javax.security.auth.x500.X500Principal)(recoveredValue784);
recoveredValue829 = (java.lang.Object)(recoveredValue759);
                     break joinrecoveredValue756;
                  }
               }
            }
         }
      }
      }
      java.lang.Object recoveredValue830 = null;
      javax.security.auth.x500.X500Principal recoveredValue831 = recoveredValue828;
      java.lang.Object recoveredValue832 = null;
      java.lang.Object recoveredValue833 = null;
      java.lang.Object recoveredValue834 = null;
      java.lang.Object recoveredValue835 = null;
      java.security.PublicKey recoveredValue870;
      java.security.cert.X509Certificate recoveredValue871;
      com.spire.presentation.packages.sprddm recoveredValue872;
      com.spire.presentation.packages.sprlem recoveredValue873;
      com.spire.presentation.packages.sprco recoveredValue874;
      joinrecoveredValue836: {
if (recoveredValue753 == null) {
         recoveredValue870 = (java.security.PublicKey)((java.security.PublicKey)(recoveredValue830));
recoveredValue871 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue832));
recoveredValue872 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue833));
recoveredValue873 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue834));
recoveredValue874 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue835));
         break joinrecoveredValue836;
      } else {
         java.security.cert.X509Certificate recoveredValue838 = ((java.security.cert.TrustAnchor)(recoveredValue753)).getTrustedCert();
         java.security.cert.X509Certificate recoveredValue839 = recoveredValue838;
         java.security.PublicKey recoveredValue847;
         java.security.PublicKey recoveredValue848;
         joinrecoveredValue840: {
   if (recoveredValue838 == null) {
            java.security.PublicKey recoveredValue841 = ((java.security.cert.TrustAnchor)(recoveredValue753)).getCAPublicKey();
            java.security.PublicKey recoveredValue842 = recoveredValue841;
            recoveredValue847 = (java.security.PublicKey)(recoveredValue842);
   recoveredValue848 = (java.security.PublicKey)(recoveredValue842);
            break joinrecoveredValue840;
         } else {
            java.security.PublicKey recoveredValue844 = ((java.security.cert.X509Certificate)(recoveredValue839)).getPublicKey();
            java.security.PublicKey recoveredValue845 = recoveredValue844;
            recoveredValue847 = (java.security.PublicKey)(recoveredValue845);
   recoveredValue848 = (java.security.PublicKey)(recoveredValue844);
            break joinrecoveredValue840;
         }
         }
         com.spire.presentation.packages.sprddm recoveredValue866;
         com.spire.presentation.packages.sprlem recoveredValue867;
         com.spire.presentation.packages.sprco recoveredValue868;
         tryExitrecoveredValue849: {
   try {
            com.spire.presentation.packages.sprddm recoveredValue850 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue848));
            com.spire.presentation.packages.sprddm recoveredValue851 = recoveredValue850;
            com.spire.presentation.packages.sprlem recoveredValue852 = ((com.spire.presentation.packages.sprddm)(recoveredValue850)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue853 = recoveredValue852;
            com.spire.presentation.packages.sprco recoveredValue854 = ((com.spire.presentation.packages.sprddm)(recoveredValue850)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue855 = recoveredValue854;
            recoveredValue866 = (com.spire.presentation.packages.sprddm)(recoveredValue851);
   recoveredValue867 = (com.spire.presentation.packages.sprlem)(recoveredValue853);
   recoveredValue868 = (com.spire.presentation.packages.sprco)(recoveredValue855);
            break tryExitrecoveredValue849;
         } catch (java.security.cert.CertPathValidatorException recoveredValue857) {
            com.spire.presentation.packages.sprxlg recoveredValue862 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bHTIUHvIDwCEcNTST"))))));
            com.spire.presentation.packages.sprxlg recoveredValue863 = recoveredValue862;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue863));
            java.lang.Object recoveredValue864 = null;
            recoveredValue866 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue864));
   recoveredValue867 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue834));
   recoveredValue868 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue835));
            break tryExitrecoveredValue849;
         }
         }
         recoveredValue870 = (java.security.PublicKey)(recoveredValue847);
recoveredValue871 = (java.security.cert.X509Certificate)(recoveredValue839);
recoveredValue872 = (com.spire.presentation.packages.sprddm)(recoveredValue866);
recoveredValue873 = (com.spire.presentation.packages.sprlem)(recoveredValue867);
recoveredValue874 = (com.spire.presentation.packages.sprco)(recoveredValue868);
         break joinrecoveredValue836;
      }
      }
      java.lang.Object recoveredValue875 = null;
      java.util.List recoveredValue876 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
      int recoveredValue877 = ((java.util.List)(recoveredValue876)).size();
      int recoveredValue878 = (recoveredValue877 - 1);
      int recoveredValue879 = recoveredValue878;
      java.security.PublicKey recoveredValue881 = (java.security.PublicKey)(recoveredValue870);
      javax.security.auth.x500.X500Principal recoveredValue882 = (javax.security.auth.x500.X500Principal)(recoveredValue831);
      java.security.cert.X509Certificate recoveredValue883 = (java.security.cert.X509Certificate)(recoveredValue871);
      int recoveredValue884 = (int)(recoveredValue879);
      int recoveredValue885 = (int)(recoveredValue878);
      java.security.PublicKey recoveredValue1416;
      javax.security.auth.x500.X500Principal recoveredValue1417;
      java.security.cert.X509Certificate recoveredValue1418;
      int recoveredValue1419;
      loopExitrecoveredValue880: {
looprecoveredValue886: while (true) {
         if (recoveredValue885 < 0) {
            recoveredValue1416 = (java.security.PublicKey)(recoveredValue881);
recoveredValue1417 = (javax.security.auth.x500.X500Principal)(recoveredValue882);
recoveredValue1418 = (java.security.cert.X509Certificate)(recoveredValue883);
recoveredValue1419 = (int)(recoveredValue884);
            break loopExitrecoveredValue880;
         } else {
            int recoveredValue888 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
            int recoveredValue889 = (recoveredValue888 - recoveredValue884);
            int recoveredValue890 = recoveredValue889;
            java.util.List recoveredValue891 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
            java.lang.Object recoveredValue892 = ((java.util.List)(recoveredValue891)).get((int)(recoveredValue884));
            java.security.cert.X509Certificate recoveredValue893 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue892));
            java.security.cert.X509Certificate recoveredValue894 = recoveredValue893;
            joinrecoveredValue895: {
      if (recoveredValue881 == null) {
               boolean recoveredValue896 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue894));
               if ((recoveredValue896 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxlg recoveredValue901 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012hSoOUICNvIDPO_mY_"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue902 = recoveredValue901;
                  com.spire.presentation.packages.sprlem recoveredValue903 = com.spire.presentation.packages.sprrdm.spr_u203B_;
                  java.lang.String recoveredValue904 = ((com.spire.presentation.packages.sprlem)(recoveredValue903)).spr_u2539__u2018_();
                  byte[] recoveredValue905 = ((java.security.cert.X509Certificate)(recoveredValue894)).getExtensionValue((java.lang.String)(recoveredValue904));
                  byte[] recoveredValue906 = recoveredValue905;
                  joinrecoveredValue907: {
            if (recoveredValue905 == null) {
                     
                     break joinrecoveredValue907;
                  } else {
                     com.spire.presentation.packages.sproug recoveredValue909 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue906));
                     byte[] recoveredValue910 = ((com.spire.presentation.packages.sproug)(recoveredValue909)).spr_u222D__u21C6_();
                     com.spire.presentation.packages.sprzne recoveredValue911 = com.spire.presentation.packages.sprzne.spr_u2531__u201C_((java.lang.Object)(recoveredValue910));
                     com.spire.presentation.packages.sprzne recoveredValue912 = recoveredValue911;
                     com.spire.presentation.packages.spraem recoveredValue913 = ((com.spire.presentation.packages.sprzne)(recoveredValue911)).spr_u3020__u2019_();
                     com.spire.presentation.packages.spraem recoveredValue914 = recoveredValue913;
                     if (recoveredValue913 == null) {
                        
                        break joinrecoveredValue907;
                     } else {
                        com.spire.presentation.packages.sprigm[] recoveredValue916 = ((com.spire.presentation.packages.spraem)(recoveredValue914)).spr_u2542__u2019_();
                        com.spire.presentation.packages.sprigm recoveredValue917 = recoveredValue916[0];
                        com.spire.presentation.packages.sprigm recoveredValue918 = recoveredValue917;
                        java.math.BigInteger recoveredValue919 = ((com.spire.presentation.packages.sprzne)(recoveredValue912)).spr_u2122__u2019_();
                        java.math.BigInteger recoveredValue920 = recoveredValue919;
                        if (recoveredValue919 == null) {
                           
                           break joinrecoveredValue907;
                        } else {
                           java.lang.Object[] recoveredValue922 = new java.lang.Object[7];
                           com.spire.presentation.packages.sprpgg recoveredValue927 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("\u0018]\u0006G\u001cZ\u0012}\u0006G\u0000Q\u0007"))))));
                           ((java.lang.Object[])(recoveredValue922))[0] = recoveredValue927;
                           java.lang.String recoveredValue928 = "\u001c\u0004";
                           java.lang.String recoveredValue929 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue928));
                           ((java.lang.Object[])(recoveredValue922))[1] = recoveredValue929;
                           ((java.lang.Object[])(recoveredValue922))[2] = recoveredValue918;
                           java.lang.String recoveredValue930 = "\u0016U";
                           java.lang.String recoveredValue931 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue930));
                           ((java.lang.Object[])(recoveredValue922))[3] = recoveredValue931;
                           com.spire.presentation.packages.sprpgg recoveredValue936 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("KUUOORAoCNO]J"))))));
                           ((java.lang.Object[])(recoveredValue922))[4] = recoveredValue936;
                           java.lang.String recoveredValue937 = " ";
                           ((java.lang.Object[])(recoveredValue922))[5] = recoveredValue937;
                           ((java.lang.Object[])(recoveredValue922))[6] = recoveredValue920;
                           java.lang.Object[] recoveredValue938 = recoveredValue922;
                           ((com.spire.presentation.packages.sprxlg)(recoveredValue902)).spr_u21A1__u2022_((java.lang.Object[])(recoveredValue938));
                           
                           break joinrecoveredValue907;
                        }
                     }
                  }
                  }
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue902), (int)(recoveredValue884));
                  
                  break joinrecoveredValue895;
               } else {
                  tryExitrecoveredValue941: {
            try {
                     java.security.PublicKey recoveredValue942 = ((java.security.cert.X509Certificate)(recoveredValue894)).getPublicKey();
                     java.security.cert.PKIXParameters recoveredValue943 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                     java.lang.String recoveredValue944 = ((java.security.cert.PKIXParameters)(recoveredValue943)).getSigProvider();
                     com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue894), (java.security.PublicKey)(recoveredValue942), (java.lang.String)(recoveredValue944));
                     com.spire.presentation.packages.sprxlg recoveredValue949 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bNISRwCEoOp]JUB~SHhSR}rNSOR}H_NST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue950 = recoveredValue949;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue950), (int)(recoveredValue884));
                     
                     break tryExitrecoveredValue941;
                  } catch (java.security.GeneralSecurityException recoveredValue952) {
                     java.lang.String recoveredValue954;
                     java.lang.String recoveredValue955;
                     java.lang.String recoveredValue956;
                     java.lang.Object[] recoveredValue957;
                     java.lang.String recoveredValue958;
                     java.lang.Class recoveredValue959;
                     java.lang.String recoveredValue960;
                     com.spire.presentation.packages.sprxlg recoveredValue961 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue954 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue955 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                        recoveredValue956 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue955));
                        recoveredValue957 = new java.lang.Object[3];
                        recoveredValue958 = ((java.security.GeneralSecurityException)(recoveredValue952)).getMessage();
                        ((java.lang.Object[])(recoveredValue957))[0] = recoveredValue958;
                        ((java.lang.Object[])(recoveredValue957))[1] = recoveredValue952;
                        recoveredValue959 = ((java.lang.Object)(recoveredValue952)).getClass();
                        recoveredValue960 = ((java.lang.Class)(recoveredValue959)).getName();
                        ((java.lang.Object[])(recoveredValue957))[2] = recoveredValue960;
                        yield (java.lang.String)(recoveredValue954);
                     } }), (java.lang.String)(recoveredValue956), (java.lang.Object[])(recoveredValue957));
                     com.spire.presentation.packages.sprxlg recoveredValue962 = recoveredValue961;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue962), (int)(recoveredValue884));
                     
                     break tryExitrecoveredValue941;
                  }
                  }
                  
                  break joinrecoveredValue895;
               }
            } else {
               tryExitrecoveredValue965: {
         try {
                  java.security.cert.PKIXParameters recoveredValue966 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.lang.String recoveredValue967 = ((java.security.cert.PKIXParameters)(recoveredValue966)).getSigProvider();
                  com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue894), (java.security.PublicKey)(recoveredValue881), (java.lang.String)(recoveredValue967));
                  
                  break tryExitrecoveredValue965;
               } catch (java.security.GeneralSecurityException recoveredValue969) {
                  java.lang.String recoveredValue971;
                  java.lang.String recoveredValue972;
                  java.lang.String recoveredValue973;
                  java.lang.Object[] recoveredValue974;
                  java.lang.String recoveredValue975;
                  java.lang.Class recoveredValue976;
                  java.lang.String recoveredValue977;
                  com.spire.presentation.packages.sprxlg recoveredValue978 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue971 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue972 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                     recoveredValue973 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue972));
                     recoveredValue974 = new java.lang.Object[3];
                     recoveredValue975 = ((java.security.GeneralSecurityException)(recoveredValue969)).getMessage();
                     ((java.lang.Object[])(recoveredValue974))[0] = recoveredValue975;
                     ((java.lang.Object[])(recoveredValue974))[1] = recoveredValue969;
                     recoveredValue976 = ((java.lang.Object)(recoveredValue969)).getClass();
                     recoveredValue977 = ((java.lang.Class)(recoveredValue976)).getName();
                     ((java.lang.Object[])(recoveredValue974))[2] = recoveredValue977;
                     yield (java.lang.String)(recoveredValue971);
                  } }), (java.lang.String)(recoveredValue973), (java.lang.Object[])(recoveredValue974));
                  com.spire.presentation.packages.sprxlg recoveredValue979 = recoveredValue978;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue979), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue965;
               }
               }
               
               break joinrecoveredValue895;
            }
            }
            tryExitrecoveredValue982: {
      try {
               java.util.Date recoveredValue983 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
               ((java.security.cert.X509Certificate)(recoveredValue894)).checkValidity((java.util.Date)(recoveredValue983));
               
               break tryExitrecoveredValue982;
            } catch (java.security.cert.CertificateNotYetValidException recoveredValue985) {
               java.lang.String recoveredValue987;
               java.lang.String recoveredValue988;
               java.lang.String recoveredValue989;
               java.lang.Object[] recoveredValue990;
               com.spire.presentation.packages.sprefg recoveredValue993;
               com.spire.presentation.packages.sprxlg recoveredValue994 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue987 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue988 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0010F\u0001]\u0013]\u0016U\u0001Q;[\u0001m\u0010@#U\u0019]\u0011";
                  recoveredValue989 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue988));
                  recoveredValue990 = new java.lang.Object[1];
                  recoveredValue993 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue894)).getNotBefore())));
                  ((java.lang.Object[])(recoveredValue990))[0] = recoveredValue993;
                  yield (java.lang.String)(recoveredValue987);
               } }), (java.lang.String)(recoveredValue989), (java.lang.Object[])(recoveredValue990));
               com.spire.presentation.packages.sprxlg recoveredValue995 = recoveredValue994;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue995), (int)(recoveredValue884));
               
               break tryExitrecoveredValue982;
            } catch (java.security.cert.CertificateExpiredException recoveredValue997) {
               java.lang.String recoveredValue999;
               java.lang.String recoveredValue1000;
               java.lang.String recoveredValue1001;
               java.lang.Object[] recoveredValue1002;
               com.spire.presentation.packages.sprefg recoveredValue1005;
               com.spire.presentation.packages.sprxlg recoveredValue1006 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue999 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue1000 = "eYTHv]RTtYPUCKCN\b_CNRU@UE]RYcDVUTYB";
                  recoveredValue1001 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1000));
                  recoveredValue1002 = new java.lang.Object[1];
                  recoveredValue1005 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue894)).getNotAfter())));
                  ((java.lang.Object[])(recoveredValue1002))[0] = recoveredValue1005;
                  yield (java.lang.String)(recoveredValue999);
               } }), (java.lang.String)(recoveredValue1001), (java.lang.Object[])(recoveredValue1002));
               com.spire.presentation.packages.sprxlg recoveredValue1007 = recoveredValue1006;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1007), (int)(recoveredValue884));
               
               break tryExitrecoveredValue982;
            }
            }
            java.security.cert.PKIXParameters recoveredValue1009 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
            boolean recoveredValue1010 = ((java.security.cert.PKIXParameters)(recoveredValue1009)).isRevocationEnabled();
            joinrecoveredValue1011: {
      if ((recoveredValue1010 ? 1 : 0) == 0) {
               
               break joinrecoveredValue1011;
            } else {
               java.lang.Object recoveredValue1013 = null;
               java.lang.Object recoveredValue1014 = (java.lang.Object)((java.lang.Object)(recoveredValue1013));
               com.spire.presentation.packages.sprvcm recoveredValue1033;
               com.spire.presentation.packages.sprxgf recoveredValue1034;
               com.spire.presentation.packages.sprvcm recoveredValue1035;
               java.lang.Object recoveredValue1036;
               tryExitrecoveredValue1015: {
         tryExitrecoveredValue1016: {
         try {
                  java.lang.String recoveredValue1017 = com.spire.presentation.packages.sprvfg.spr_u2013_;
                  com.spire.presentation.packages.sprxgf recoveredValue1018 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue894), (java.lang.String)(recoveredValue1017));
                  com.spire.presentation.packages.sprxgf recoveredValue1019 = recoveredValue1018;
                  if (recoveredValue1018 == null) {
                     recoveredValue1035 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue1013));
         recoveredValue1036 = (java.lang.Object)(recoveredValue1019);
                     break tryExitrecoveredValue1016;
                  } else {
                     com.spire.presentation.packages.sprvcm recoveredValue1021 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1019));
                     com.spire.presentation.packages.sprvcm recoveredValue1022 = recoveredValue1021;
                     recoveredValue1014 = (java.lang.Object)(recoveredValue1022);
                     recoveredValue1033 = (com.spire.presentation.packages.sprvcm)(recoveredValue1022);
         recoveredValue1034 = (com.spire.presentation.packages.sprxgf)(recoveredValue1019);
                     break tryExitrecoveredValue1015;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1024) {
                  java.lang.Object recoveredValue1025 = recoveredValue1014;
                  com.spire.presentation.packages.sprxlg recoveredValue1030 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019p\u001cG\u0001d\u0001q\r@0F\u0007[\u0007"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1031 = recoveredValue1030;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1031), (int)(recoveredValue884));
                  recoveredValue1035 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue1025));
         recoveredValue1036 = (java.lang.Object)(recoveredValue1024);
                  break tryExitrecoveredValue1016;
               }
               }
               java.lang.Object recoveredValue1037 = null;
               java.lang.Object recoveredValue1038 = (java.lang.Object)((java.lang.Object)(recoveredValue1037));
               com.spire.presentation.packages.spream recoveredValue1057;
               com.spire.presentation.packages.sprxgf recoveredValue1058;
               com.spire.presentation.packages.spream recoveredValue1059;
               java.lang.Object recoveredValue1060;
               tryExitrecoveredValue1039: {
         tryExitrecoveredValue1040: {
         try {
                  java.lang.String recoveredValue1041 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                  com.spire.presentation.packages.sprxgf recoveredValue1042 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue894), (java.lang.String)(recoveredValue1041));
                  com.spire.presentation.packages.sprxgf recoveredValue1043 = recoveredValue1042;
                  if (recoveredValue1042 == null) {
                     recoveredValue1059 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1037));
         recoveredValue1060 = (java.lang.Object)(recoveredValue1043);
                     break tryExitrecoveredValue1040;
                  } else {
                     com.spire.presentation.packages.spream recoveredValue1045 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue1043));
                     com.spire.presentation.packages.spream recoveredValue1046 = recoveredValue1045;
                     recoveredValue1038 = (java.lang.Object)(recoveredValue1046);
                     recoveredValue1057 = (com.spire.presentation.packages.spream)(recoveredValue1046);
         recoveredValue1058 = (com.spire.presentation.packages.sprxgf)(recoveredValue1043);
                     break tryExitrecoveredValue1039;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1048) {
                  java.lang.Object recoveredValue1049 = recoveredValue1038;
                  com.spire.presentation.packages.sprxlg recoveredValue1054 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1055 = recoveredValue1054;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1055), (int)(recoveredValue884));
                  recoveredValue1059 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1049));
         recoveredValue1060 = (java.lang.Object)(recoveredValue1048);
                  break tryExitrecoveredValue1040;
               }
               }
               java.util.Vector recoveredValue1061 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1035));
               java.util.Vector recoveredValue1062 = recoveredValue1061;
               java.util.Vector recoveredValue1063 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1059));
               java.util.Vector recoveredValue1064 = recoveredValue1063;
               java.util.Iterator recoveredValue1065 = ((java.util.Vector)(recoveredValue1062)).iterator();
               java.util.Iterator recoveredValue1066 = recoveredValue1065;
               java.util.Iterator recoveredValue1068 = (java.util.Iterator)(recoveredValue1065);
               loopExitrecoveredValue1067: {
         looprecoveredValue1069: while (true) {
                  boolean recoveredValue1070 = ((java.util.Iterator)(recoveredValue1068)).hasNext();
                  if ((recoveredValue1070 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1067;
                  } else {
                     java.lang.String recoveredValue1073;
                     java.lang.String recoveredValue1074;
                     java.lang.String recoveredValue1075;
                     java.lang.Object[] recoveredValue1076;
                     com.spire.presentation.packages.sprskg recoveredValue1079;
                     com.spire.presentation.packages.sprxlg recoveredValue1080 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1073 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1074 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1075 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1074));
                        recoveredValue1076 = new java.lang.Object[1];
                        recoveredValue1079 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1066)).next())));
                        ((java.lang.Object[])(recoveredValue1076))[0] = recoveredValue1079;
                        yield (java.lang.String)(recoveredValue1073);
                     } }), (java.lang.String)(recoveredValue1075), (java.lang.Object[])(recoveredValue1076));
                     com.spire.presentation.packages.sprxlg recoveredValue1081 = recoveredValue1080;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1081), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1082 = (java.util.Iterator)(recoveredValue1066);
                     recoveredValue1068 = recoveredValue1082;
                     continue looprecoveredValue1069;
                  }
               }
               }
               java.util.Iterator recoveredValue1083 = ((java.util.Vector)(recoveredValue1064)).iterator();
               java.util.Iterator recoveredValue1084 = recoveredValue1083;
               java.util.Iterator recoveredValue1086 = (java.util.Iterator)(recoveredValue1083);
               loopExitrecoveredValue1085: {
         looprecoveredValue1087: while (true) {
                  boolean recoveredValue1088 = ((java.util.Iterator)(recoveredValue1086)).hasNext();
                  if ((recoveredValue1088 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1085;
                  } else {
                     java.lang.String recoveredValue1091;
                     java.lang.String recoveredValue1092;
                     java.lang.String recoveredValue1093;
                     java.lang.Object[] recoveredValue1094;
                     com.spire.presentation.packages.sprskg recoveredValue1097;
                     com.spire.presentation.packages.sprxlg recoveredValue1098 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1091 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1092 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1093 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1092));
                        recoveredValue1094 = new java.lang.Object[1];
                        recoveredValue1097 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1084)).next())));
                        ((java.lang.Object[])(recoveredValue1094))[0] = recoveredValue1097;
                        yield (java.lang.String)(recoveredValue1091);
                     } }), (java.lang.String)(recoveredValue1093), (java.lang.Object[])(recoveredValue1094));
                     com.spire.presentation.packages.sprxlg recoveredValue1099 = recoveredValue1098;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1099), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1100 = (java.util.Iterator)(recoveredValue1084);
                     recoveredValue1086 = recoveredValue1100;
                     continue looprecoveredValue1087;
                  }
               }
               }
               tryExitrecoveredValue1101: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1102 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1103 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1102), (java.security.cert.X509Certificate)(recoveredValue894), (java.util.Date)(recoveredValue1103), (java.security.cert.X509Certificate)(recoveredValue883), (java.security.PublicKey)(recoveredValue881), (java.util.Vector)(recoveredValue1062), (java.util.Vector)(recoveredValue1064), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1101;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1105) {
                  com.spire.presentation.packages.sprxlg recoveredValue1106 = ((com.spire.presentation.packages.sprvig)(recoveredValue1105)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1106), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1101;
               }
               }
               
               break joinrecoveredValue1011;
         
               }
               java.util.Vector recoveredValue1109 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1035));
               java.util.Vector recoveredValue1110 = recoveredValue1109;
               java.util.Vector recoveredValue1111 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1057));
               java.util.Vector recoveredValue1112 = recoveredValue1111;
               java.util.Iterator recoveredValue1113 = ((java.util.Vector)(recoveredValue1110)).iterator();
               java.util.Iterator recoveredValue1114 = recoveredValue1113;
               java.util.Iterator recoveredValue1116 = (java.util.Iterator)(recoveredValue1113);
               loopExitrecoveredValue1115: {
         looprecoveredValue1117: while (true) {
                  boolean recoveredValue1118 = ((java.util.Iterator)(recoveredValue1116)).hasNext();
                  if ((recoveredValue1118 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1115;
                  } else {
                     java.lang.String recoveredValue1121;
                     java.lang.String recoveredValue1122;
                     java.lang.String recoveredValue1123;
                     java.lang.Object[] recoveredValue1124;
                     com.spire.presentation.packages.sprskg recoveredValue1127;
                     com.spire.presentation.packages.sprxlg recoveredValue1128 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1121 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1122 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1123 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1122));
                        recoveredValue1124 = new java.lang.Object[1];
                        recoveredValue1127 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1114)).next())));
                        ((java.lang.Object[])(recoveredValue1124))[0] = recoveredValue1127;
                        yield (java.lang.String)(recoveredValue1121);
                     } }), (java.lang.String)(recoveredValue1123), (java.lang.Object[])(recoveredValue1124));
                     com.spire.presentation.packages.sprxlg recoveredValue1129 = recoveredValue1128;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1129), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1130 = (java.util.Iterator)(recoveredValue1114);
                     recoveredValue1116 = recoveredValue1130;
                     continue looprecoveredValue1117;
                  }
               }
               }
               java.util.Iterator recoveredValue1131 = ((java.util.Vector)(recoveredValue1112)).iterator();
               java.util.Iterator recoveredValue1132 = recoveredValue1131;
               java.util.Iterator recoveredValue1134 = (java.util.Iterator)(recoveredValue1131);
               loopExitrecoveredValue1133: {
         looprecoveredValue1135: while (true) {
                  boolean recoveredValue1136 = ((java.util.Iterator)(recoveredValue1134)).hasNext();
                  if ((recoveredValue1136 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1133;
                  } else {
                     java.lang.String recoveredValue1139;
                     java.lang.String recoveredValue1140;
                     java.lang.String recoveredValue1141;
                     java.lang.Object[] recoveredValue1142;
                     com.spire.presentation.packages.sprskg recoveredValue1145;
                     com.spire.presentation.packages.sprxlg recoveredValue1146 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1139 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1140 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1141 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1140));
                        recoveredValue1142 = new java.lang.Object[1];
                        recoveredValue1145 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1132)).next())));
                        ((java.lang.Object[])(recoveredValue1142))[0] = recoveredValue1145;
                        yield (java.lang.String)(recoveredValue1139);
                     } }), (java.lang.String)(recoveredValue1141), (java.lang.Object[])(recoveredValue1142));
                     com.spire.presentation.packages.sprxlg recoveredValue1147 = recoveredValue1146;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1147), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1148 = (java.util.Iterator)(recoveredValue1132);
                     recoveredValue1134 = recoveredValue1148;
                     continue looprecoveredValue1135;
                  }
               }
               }
               tryExitrecoveredValue1149: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1150 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1151 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1150), (java.security.cert.X509Certificate)(recoveredValue894), (java.util.Date)(recoveredValue1151), (java.security.cert.X509Certificate)(recoveredValue883), (java.security.PublicKey)(recoveredValue881), (java.util.Vector)(recoveredValue1110), (java.util.Vector)(recoveredValue1112), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1149;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1153) {
                  com.spire.presentation.packages.sprxlg recoveredValue1154 = ((com.spire.presentation.packages.sprvig)(recoveredValue1153)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1154), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1149;
               }
               }
               
               break joinrecoveredValue1011;
         
         
               }
               java.lang.Object recoveredValue1157 = null;
               java.lang.Object recoveredValue1158 = (java.lang.Object)((java.lang.Object)(recoveredValue1157));
               com.spire.presentation.packages.spream recoveredValue1177;
               com.spire.presentation.packages.sprxgf recoveredValue1178;
               com.spire.presentation.packages.spream recoveredValue1179;
               java.lang.Object recoveredValue1180;
               tryExitrecoveredValue1159: {
         tryExitrecoveredValue1160: {
         try {
                  java.lang.String recoveredValue1161 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                  com.spire.presentation.packages.sprxgf recoveredValue1162 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue894), (java.lang.String)(recoveredValue1161));
                  com.spire.presentation.packages.sprxgf recoveredValue1163 = recoveredValue1162;
                  if (recoveredValue1162 == null) {
                     recoveredValue1179 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1157));
         recoveredValue1180 = (java.lang.Object)(recoveredValue1163);
                     break tryExitrecoveredValue1160;
                  } else {
                     com.spire.presentation.packages.spream recoveredValue1165 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue1163));
                     com.spire.presentation.packages.spream recoveredValue1166 = recoveredValue1165;
                     recoveredValue1158 = (java.lang.Object)(recoveredValue1166);
                     recoveredValue1177 = (com.spire.presentation.packages.spream)(recoveredValue1166);
         recoveredValue1178 = (com.spire.presentation.packages.sprxgf)(recoveredValue1163);
                     break tryExitrecoveredValue1159;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1168) {
                  java.lang.Object recoveredValue1169 = recoveredValue1158;
                  com.spire.presentation.packages.sprxlg recoveredValue1174 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1175 = recoveredValue1174;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1175), (int)(recoveredValue884));
                  recoveredValue1179 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1169));
         recoveredValue1180 = (java.lang.Object)(recoveredValue1168);
                  break tryExitrecoveredValue1160;
               }
               }
               java.util.Vector recoveredValue1181 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1033));
               java.util.Vector recoveredValue1182 = recoveredValue1181;
               java.util.Vector recoveredValue1183 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1179));
               java.util.Vector recoveredValue1184 = recoveredValue1183;
               java.util.Iterator recoveredValue1185 = ((java.util.Vector)(recoveredValue1182)).iterator();
               java.util.Iterator recoveredValue1186 = recoveredValue1185;
               java.util.Iterator recoveredValue1188 = (java.util.Iterator)(recoveredValue1185);
               loopExitrecoveredValue1187: {
         looprecoveredValue1189: while (true) {
                  boolean recoveredValue1190 = ((java.util.Iterator)(recoveredValue1188)).hasNext();
                  if ((recoveredValue1190 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1187;
                  } else {
                     java.lang.String recoveredValue1193;
                     java.lang.String recoveredValue1194;
                     java.lang.String recoveredValue1195;
                     java.lang.Object[] recoveredValue1196;
                     com.spire.presentation.packages.sprskg recoveredValue1199;
                     com.spire.presentation.packages.sprxlg recoveredValue1200 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1193 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1194 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1195 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1194));
                        recoveredValue1196 = new java.lang.Object[1];
                        recoveredValue1199 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1186)).next())));
                        ((java.lang.Object[])(recoveredValue1196))[0] = recoveredValue1199;
                        yield (java.lang.String)(recoveredValue1193);
                     } }), (java.lang.String)(recoveredValue1195), (java.lang.Object[])(recoveredValue1196));
                     com.spire.presentation.packages.sprxlg recoveredValue1201 = recoveredValue1200;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1201), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1202 = (java.util.Iterator)(recoveredValue1186);
                     recoveredValue1188 = recoveredValue1202;
                     continue looprecoveredValue1189;
                  }
               }
               }
               java.util.Iterator recoveredValue1203 = ((java.util.Vector)(recoveredValue1184)).iterator();
               java.util.Iterator recoveredValue1204 = recoveredValue1203;
               java.util.Iterator recoveredValue1206 = (java.util.Iterator)(recoveredValue1203);
               loopExitrecoveredValue1205: {
         looprecoveredValue1207: while (true) {
                  boolean recoveredValue1208 = ((java.util.Iterator)(recoveredValue1206)).hasNext();
                  if ((recoveredValue1208 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1205;
                  } else {
                     java.lang.String recoveredValue1211;
                     java.lang.String recoveredValue1212;
                     java.lang.String recoveredValue1213;
                     java.lang.Object[] recoveredValue1214;
                     com.spire.presentation.packages.sprskg recoveredValue1217;
                     com.spire.presentation.packages.sprxlg recoveredValue1218 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1211 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1212 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1213 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1212));
                        recoveredValue1214 = new java.lang.Object[1];
                        recoveredValue1217 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1204)).next())));
                        ((java.lang.Object[])(recoveredValue1214))[0] = recoveredValue1217;
                        yield (java.lang.String)(recoveredValue1211);
                     } }), (java.lang.String)(recoveredValue1213), (java.lang.Object[])(recoveredValue1214));
                     com.spire.presentation.packages.sprxlg recoveredValue1219 = recoveredValue1218;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1219), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1220 = (java.util.Iterator)(recoveredValue1204);
                     recoveredValue1206 = recoveredValue1220;
                     continue looprecoveredValue1207;
                  }
               }
               }
               tryExitrecoveredValue1221: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1222 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1223 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1222), (java.security.cert.X509Certificate)(recoveredValue894), (java.util.Date)(recoveredValue1223), (java.security.cert.X509Certificate)(recoveredValue883), (java.security.PublicKey)(recoveredValue881), (java.util.Vector)(recoveredValue1182), (java.util.Vector)(recoveredValue1184), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1221;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1225) {
                  com.spire.presentation.packages.sprxlg recoveredValue1226 = ((com.spire.presentation.packages.sprvig)(recoveredValue1225)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1226), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1221;
               }
               }
               
               break joinrecoveredValue1011;
         
               }
               java.util.Vector recoveredValue1229 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1033));
               java.util.Vector recoveredValue1230 = recoveredValue1229;
               java.util.Vector recoveredValue1231 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1177));
               java.util.Vector recoveredValue1232 = recoveredValue1231;
               java.util.Iterator recoveredValue1233 = ((java.util.Vector)(recoveredValue1230)).iterator();
               java.util.Iterator recoveredValue1234 = recoveredValue1233;
               java.util.Iterator recoveredValue1236 = (java.util.Iterator)(recoveredValue1233);
               loopExitrecoveredValue1235: {
         looprecoveredValue1237: while (true) {
                  boolean recoveredValue1238 = ((java.util.Iterator)(recoveredValue1236)).hasNext();
                  if ((recoveredValue1238 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1235;
                  } else {
                     java.lang.String recoveredValue1241;
                     java.lang.String recoveredValue1242;
                     java.lang.String recoveredValue1243;
                     java.lang.Object[] recoveredValue1244;
                     com.spire.presentation.packages.sprskg recoveredValue1247;
                     com.spire.presentation.packages.sprxlg recoveredValue1248 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1241 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1242 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1243 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1242));
                        recoveredValue1244 = new java.lang.Object[1];
                        recoveredValue1247 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1234)).next())));
                        ((java.lang.Object[])(recoveredValue1244))[0] = recoveredValue1247;
                        yield (java.lang.String)(recoveredValue1241);
                     } }), (java.lang.String)(recoveredValue1243), (java.lang.Object[])(recoveredValue1244));
                     com.spire.presentation.packages.sprxlg recoveredValue1249 = recoveredValue1248;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1249), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1250 = (java.util.Iterator)(recoveredValue1234);
                     recoveredValue1236 = recoveredValue1250;
                     continue looprecoveredValue1237;
                  }
               }
               }
               java.util.Iterator recoveredValue1251 = ((java.util.Vector)(recoveredValue1232)).iterator();
               java.util.Iterator recoveredValue1252 = recoveredValue1251;
               java.util.Iterator recoveredValue1254 = (java.util.Iterator)(recoveredValue1251);
               loopExitrecoveredValue1253: {
         looprecoveredValue1255: while (true) {
                  boolean recoveredValue1256 = ((java.util.Iterator)(recoveredValue1254)).hasNext();
                  if ((recoveredValue1256 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1253;
                  } else {
                     java.lang.String recoveredValue1259;
                     java.lang.String recoveredValue1260;
                     java.lang.String recoveredValue1261;
                     java.lang.Object[] recoveredValue1262;
                     com.spire.presentation.packages.sprskg recoveredValue1265;
                     com.spire.presentation.packages.sprxlg recoveredValue1266 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1259 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1260 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1261 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1260));
                        recoveredValue1262 = new java.lang.Object[1];
                        recoveredValue1265 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1252)).next())));
                        ((java.lang.Object[])(recoveredValue1262))[0] = recoveredValue1265;
                        yield (java.lang.String)(recoveredValue1259);
                     } }), (java.lang.String)(recoveredValue1261), (java.lang.Object[])(recoveredValue1262));
                     com.spire.presentation.packages.sprxlg recoveredValue1267 = recoveredValue1266;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1267), (int)(recoveredValue884));
                     java.util.Iterator recoveredValue1268 = (java.util.Iterator)(recoveredValue1252);
                     recoveredValue1254 = recoveredValue1268;
                     continue looprecoveredValue1255;
                  }
               }
               }
               tryExitrecoveredValue1269: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1270 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1271 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1270), (java.security.cert.X509Certificate)(recoveredValue894), (java.util.Date)(recoveredValue1271), (java.security.cert.X509Certificate)(recoveredValue883), (java.security.PublicKey)(recoveredValue881), (java.util.Vector)(recoveredValue1230), (java.util.Vector)(recoveredValue1232), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1269;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1273) {
                  com.spire.presentation.packages.sprxlg recoveredValue1274 = ((com.spire.presentation.packages.sprvig)(recoveredValue1273)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1274), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1269;
               }
               }
               
               break joinrecoveredValue1011;
            }
            }
            joinrecoveredValue1277: {
      if (recoveredValue882 == null) {
               
               break joinrecoveredValue1277;
            } else {
               javax.security.auth.x500.X500Principal recoveredValue1279 = ((java.security.cert.X509Certificate)(recoveredValue894)).getIssuerX500Principal();
               boolean recoveredValue1280 = ((javax.security.auth.x500.X500Principal)(recoveredValue1279)).equals((java.lang.Object)(recoveredValue882));
               if ((recoveredValue1280 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue1277;
               } else {
                  java.lang.String recoveredValue1283;
                  java.lang.String recoveredValue1284;
                  java.lang.String recoveredValue1285;
                  java.lang.Object[] recoveredValue1286;
                  java.lang.String recoveredValue1287;
                  javax.security.auth.x500.X500Principal recoveredValue1288;
                  java.lang.String recoveredValue1289;
                  com.spire.presentation.packages.sprxlg recoveredValue1290 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue1283 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue1284 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016Q\u0007@\"F\u001aZ\u0012}\u0006G\u0000Q\u0007";
                     recoveredValue1285 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1284));
                     recoveredValue1286 = new java.lang.Object[2];
                     recoveredValue1287 = ((javax.security.auth.x500.X500Principal)(recoveredValue882)).getName();
                     ((java.lang.Object[])(recoveredValue1286))[0] = recoveredValue1287;
                     recoveredValue1288 = ((java.security.cert.X509Certificate)(recoveredValue894)).getIssuerX500Principal();
                     recoveredValue1289 = ((javax.security.auth.x500.X500Principal)(recoveredValue1288)).getName();
                     ((java.lang.Object[])(recoveredValue1286))[1] = recoveredValue1289;
                     yield (java.lang.String)(recoveredValue1283);
                  } }), (java.lang.String)(recoveredValue1285), (java.lang.Object[])(recoveredValue1286));
                  com.spire.presentation.packages.sprxlg recoveredValue1291 = recoveredValue1290;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1291), (int)(recoveredValue884));
                  
                  break joinrecoveredValue1277;
               }
            }
            }
            int recoveredValue1293 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
            joinrecoveredValue1294: {
      if (recoveredValue890 == recoveredValue1293) {
               
               break joinrecoveredValue1294;
            } else {
               joinrecoveredValue1296: {
         if (recoveredValue894 == null) {
                  
                  break joinrecoveredValue1296;
               } else {
                  int recoveredValue1298 = ((java.security.cert.X509Certificate)(recoveredValue894)).getVersion();
                  if (recoveredValue1298 != 1) {
                     
                     break joinrecoveredValue1296;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue1304 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fg\u007fCNR"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1305 = recoveredValue1304;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1305), (int)(recoveredValue884));
                     
                     break joinrecoveredValue1296;
                  }
               }
               }
               com.spire.presentation.packages.sprbcm recoveredValue1337;
               com.spire.presentation.packages.sprxlg recoveredValue1338;
               tryExitrecoveredValue1307: {
         tryExitrecoveredValue1308: {
         try {
                  java.lang.String recoveredValue1309 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                  com.spire.presentation.packages.sprxgf recoveredValue1310 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue894), (java.lang.String)(recoveredValue1309));
                  com.spire.presentation.packages.sprbcm recoveredValue1311 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1310));
                  com.spire.presentation.packages.sprbcm recoveredValue1312 = recoveredValue1311;
                  if (recoveredValue1311 == null) {
                     com.spire.presentation.packages.sprxlg recoveredValue1317 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI~GOO_eSHORNGUHHU"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1318 = recoveredValue1317;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1318), (int)(recoveredValue884));
                     recoveredValue1337 = (com.spire.presentation.packages.sprbcm)(recoveredValue1312);
         recoveredValue1338 = (com.spire.presentation.packages.sprxlg)(recoveredValue1318);
                     break tryExitrecoveredValue1307;
                  } else {
                     boolean recoveredValue1320 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1312)).spr_u2578__u21C7_();
                     if ((recoveredValue1320 ? 1 : 0) != 0) {
                        
                        break tryExitrecoveredValue1308;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue1326 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u001aw4w\u0010F\u0001"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1327 = recoveredValue1326;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1327), (int)(recoveredValue884));
                        
                        break tryExitrecoveredValue1308;
                     }
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1329) {
                  com.spire.presentation.packages.sprxlg recoveredValue1334 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Q\u0007F\u001aF%F\u001aW\u0010G\u001cZ\u0012v6"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1335 = recoveredValue1334;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1335), (int)(recoveredValue884));
                  
                  break tryExitrecoveredValue1308;
               }
               }
               boolean[] recoveredValue1339 = ((java.security.cert.X509Certificate)(recoveredValue894)).getKeyUsage();
               boolean[] recoveredValue1340 = recoveredValue1339;
               if (recoveredValue1339 == null) {
                  
                  break joinrecoveredValue1294;
               } else {
                  int recoveredValue1342 = recoveredValue1340.length;
                  if (recoveredValue1342 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue1347 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1348 = recoveredValue1347;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1348), (int)(recoveredValue884));
                     
                     break joinrecoveredValue1294;
                  } else {
                     boolean recoveredValue1350 = recoveredValue1340[5];
                     if ((recoveredValue1350 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue1294;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue1356 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1357 = recoveredValue1356;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1357), (int)(recoveredValue884));
                        
                        break joinrecoveredValue1294;
                     }
                  }
               }
         
               }
               boolean[] recoveredValue1359 = ((java.security.cert.X509Certificate)(recoveredValue894)).getKeyUsage();
               boolean[] recoveredValue1360 = recoveredValue1359;
               if (recoveredValue1359 == null) {
                  
                  break joinrecoveredValue1294;
               } else {
                  int recoveredValue1362 = recoveredValue1360.length;
                  if (recoveredValue1362 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue1367 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1368 = recoveredValue1367;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1368), (int)(recoveredValue884));
                     
                     break joinrecoveredValue1294;
                  } else {
                     boolean recoveredValue1370 = recoveredValue1360[5];
                     if ((recoveredValue1370 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue1294;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue1376 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1377 = recoveredValue1376;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1377), (int)(recoveredValue884));
                        
                        break joinrecoveredValue1294;
                     }
                  }
               }
            }
            }
            java.security.cert.X509Certificate recoveredValue1379 = recoveredValue894;
            javax.security.auth.x500.X500Principal recoveredValue1380 = ((java.security.cert.X509Certificate)(recoveredValue894)).getSubjectX500Principal();
            javax.security.auth.x500.X500Principal recoveredValue1381 = recoveredValue1380;
            java.security.PublicKey recoveredValue1382 = (java.security.PublicKey)(recoveredValue881);
            java.security.PublicKey recoveredValue1406;
            com.spire.presentation.packages.sprddm recoveredValue1407;
            com.spire.presentation.packages.sprlem recoveredValue1408;
            com.spire.presentation.packages.sprco recoveredValue1409;
            tryExitrecoveredValue1383: {
      try {
               java.util.List recoveredValue1384 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
               java.security.PublicKey recoveredValue1385 = com.spire.presentation.packages.sprvfg.spr_u25D0__u2019_((java.util.List)(recoveredValue1384), (int)(recoveredValue884));
               java.security.PublicKey recoveredValue1386 = recoveredValue1385;
               recoveredValue1382 = (java.security.PublicKey)(recoveredValue1386);
               com.spire.presentation.packages.sprddm recoveredValue1387 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue1385));
               com.spire.presentation.packages.sprddm recoveredValue1388 = recoveredValue1387;
               com.spire.presentation.packages.sprlem recoveredValue1389 = ((com.spire.presentation.packages.sprddm)(recoveredValue1387)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue1390 = recoveredValue1389;
               com.spire.presentation.packages.sprco recoveredValue1391 = ((com.spire.presentation.packages.sprddm)(recoveredValue1387)).spr_u25D1_();
               com.spire.presentation.packages.sprco recoveredValue1392 = recoveredValue1391;
               recoveredValue1406 = (java.security.PublicKey)(recoveredValue1386);
      recoveredValue1407 = (com.spire.presentation.packages.sprddm)(recoveredValue1388);
      recoveredValue1408 = (com.spire.presentation.packages.sprlem)(recoveredValue1390);
      recoveredValue1409 = (com.spire.presentation.packages.sprco)(recoveredValue1392);
               break tryExitrecoveredValue1383;
            } catch (java.security.cert.CertPathValidatorException recoveredValue1394) {
               java.security.PublicKey recoveredValue1395 = recoveredValue1382;
               com.spire.presentation.packages.sprxlg recoveredValue1400 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0005A\u0017\u007f\u0010M0F\u0007[\u0007"))))));
               com.spire.presentation.packages.sprxlg recoveredValue1401 = recoveredValue1400;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1401), (int)(recoveredValue884));
               java.lang.Object recoveredValue1402 = null;
               java.lang.Object recoveredValue1403 = null;
               java.lang.Object recoveredValue1404 = null;
               recoveredValue1406 = (java.security.PublicKey)(recoveredValue1395);
      recoveredValue1407 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue1402));
      recoveredValue1408 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue1403));
      recoveredValue1409 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue1404));
               break tryExitrecoveredValue1383;
            }
            }
            int recoveredValue1410 = recoveredValue884 + (-1);
            java.security.PublicKey recoveredValue1411 = (java.security.PublicKey)(recoveredValue1406);
            javax.security.auth.x500.X500Principal recoveredValue1412 = (javax.security.auth.x500.X500Principal)(recoveredValue1381);
            java.security.cert.X509Certificate recoveredValue1413 = (java.security.cert.X509Certificate)(recoveredValue1379);
            int recoveredValue1414 = (int)(recoveredValue1410);
            int recoveredValue1415 = (int)(recoveredValue1410);
            recoveredValue881 = recoveredValue1411;
            recoveredValue882 = recoveredValue1412;
            recoveredValue883 = recoveredValue1413;
            recoveredValue884 = recoveredValue1414;
            recoveredValue885 = recoveredValue1415;
            continue looprecoveredValue886;
         }
      }
      }
      ((com.spire.presentation.packages.sprvfg)(this)).spr_uFE3C_ = recoveredValue753;
      ((com.spire.presentation.packages.sprvfg)(this)).spr_u2026_ = recoveredValue1416;
      return;

      }
      javax.security.auth.x500.X500Principal recoveredValue1492;
      java.lang.Object recoveredValue1493;
      joinrecoveredValue1420: {
if (recoveredValue748 == null) {
         recoveredValue1492 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
recoveredValue1493 = (java.lang.Object)(recoveredValue749);
         break joinrecoveredValue1420;
      } else {
         java.security.cert.X509Certificate recoveredValue1422 = ((java.security.cert.TrustAnchor)(recoveredValue748)).getTrustedCert();
         java.security.cert.X509Certificate recoveredValue1423 = recoveredValue1422;
         javax.security.auth.x500.X500Principal recoveredValue1424 = (javax.security.auth.x500.X500Principal)((javax.security.auth.x500.X500Principal)(recoveredValue1));
         javax.security.auth.x500.X500Principal recoveredValue1448;
         javax.security.auth.x500.X500Principal recoveredValue1449;
         tryExitrecoveredValue1425: {
   tryExitrecoveredValue1426: {
   try {
            if (recoveredValue1423 == null) {
               javax.security.auth.x500.X500Principal recoveredValue1429 = new javax.security.auth.x500.X500Principal((java.lang.String)((((java.security.cert.TrustAnchor)(recoveredValue748)).getCAName())));
               javax.security.auth.x500.X500Principal recoveredValue1430 = recoveredValue1429;
               recoveredValue1424 = (javax.security.auth.x500.X500Principal)(recoveredValue1430);
               recoveredValue1448 = (javax.security.auth.x500.X500Principal)(recoveredValue1430);
               break tryExitrecoveredValue1425;
            } else {
               javax.security.auth.x500.X500Principal recoveredValue1432 = com.spire.presentation.packages.sprvfg.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue1423));
               javax.security.auth.x500.X500Principal recoveredValue1433 = recoveredValue1432;
               recoveredValue1424 = (javax.security.auth.x500.X500Principal)(recoveredValue1433);
               recoveredValue1449 = (javax.security.auth.x500.X500Principal)(recoveredValue1433);
               break tryExitrecoveredValue1426;
            }
         } catch (java.lang.IllegalArgumentException recoveredValue1435) {
            javax.security.auth.x500.X500Principal recoveredValue1436 = recoveredValue1424;
            java.lang.String recoveredValue1438;
            java.lang.String recoveredValue1439;
            java.lang.String recoveredValue1440;
            java.lang.Object[] recoveredValue1441;
            com.spire.presentation.packages.sprckg recoveredValue1444;
            com.spire.presentation.packages.sprxlg recoveredValue1445 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
               recoveredValue1438 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
               recoveredValue1439 = "eYTHv]RTtYPUCKCN\bHTIUHbroRP]JUB";
               recoveredValue1440 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1439));
               recoveredValue1441 = new java.lang.Object[1];
               recoveredValue1444 = new com.spire.presentation.packages.sprckg((java.lang.Object)((((java.security.cert.TrustAnchor)(recoveredValue748)).getCAName())));
               ((java.lang.Object[])(recoveredValue1441))[0] = recoveredValue1444;
               yield (java.lang.String)(recoveredValue1438);
            } }), (java.lang.String)(recoveredValue1440), (java.lang.Object[])(recoveredValue1441));
            com.spire.presentation.packages.sprxlg recoveredValue1446 = recoveredValue1445;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue1446));
            recoveredValue1449 = (javax.security.auth.x500.X500Principal)(recoveredValue1436);
            break tryExitrecoveredValue1426;
         }
         }
         if (recoveredValue1423 == null) {
            recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1449);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
            break joinrecoveredValue1420;
         } else {
            boolean[] recoveredValue1451 = ((java.security.cert.X509Certificate)(recoveredValue1423)).getKeyUsage();
            boolean[] recoveredValue1452 = recoveredValue1451;
            if (recoveredValue1451 == null) {
               recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1449);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
               break joinrecoveredValue1420;
            } else {
               int recoveredValue1454 = recoveredValue1452.length;
               if (recoveredValue1454 <= 5) {
                  com.spire.presentation.packages.sprxlg recoveredValue1459 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1460 = recoveredValue1459;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue1460));
                  recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1449);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                  break joinrecoveredValue1420;
               } else {
                  boolean recoveredValue1462 = recoveredValue1452[5];
                  if ((recoveredValue1462 ? 1 : 0) != 0) {
                     recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1449);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                     break joinrecoveredValue1420;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue1468 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1469 = recoveredValue1468;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue1469));
                     recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1449);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                     break joinrecoveredValue1420;
                  }
               }
            }
         }
   
         }
         if (recoveredValue1423 == null) {
            recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1448);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
            break joinrecoveredValue1420;
         } else {
            boolean[] recoveredValue1472 = ((java.security.cert.X509Certificate)(recoveredValue1423)).getKeyUsage();
            boolean[] recoveredValue1473 = recoveredValue1472;
            if (recoveredValue1472 == null) {
               recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1448);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
               break joinrecoveredValue1420;
            } else {
               int recoveredValue1475 = recoveredValue1473.length;
               if (recoveredValue1475 <= 5) {
                  com.spire.presentation.packages.sprxlg recoveredValue1480 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1481 = recoveredValue1480;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue1481));
                  recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1448);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                  break joinrecoveredValue1420;
               } else {
                  boolean recoveredValue1483 = recoveredValue1473[5];
                  if ((recoveredValue1483 ? 1 : 0) != 0) {
                     recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1448);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                     break joinrecoveredValue1420;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue1489 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0001F\u0000G\u0001\u007f\u0010M G\u0014S\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1490 = recoveredValue1489;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A7__u2328_((com.spire.presentation.packages.sprxlg)(recoveredValue1490));
                     recoveredValue1492 = (javax.security.auth.x500.X500Principal)(recoveredValue1448);
recoveredValue1493 = (java.lang.Object)(recoveredValue1423);
                     break joinrecoveredValue1420;
                  }
               }
            }
         }
      }
      }
      java.lang.Object recoveredValue1494 = null;
      javax.security.auth.x500.X500Principal recoveredValue1495 = recoveredValue1492;
      java.lang.Object recoveredValue1496 = null;
      java.lang.Object recoveredValue1497 = null;
      java.lang.Object recoveredValue1498 = null;
      java.lang.Object recoveredValue1499 = null;
      java.security.PublicKey recoveredValue1534;
      java.security.cert.X509Certificate recoveredValue1535;
      com.spire.presentation.packages.sprddm recoveredValue1536;
      com.spire.presentation.packages.sprlem recoveredValue1537;
      com.spire.presentation.packages.sprco recoveredValue1538;
      joinrecoveredValue1500: {
if (recoveredValue748 == null) {
         recoveredValue1534 = (java.security.PublicKey)((java.security.PublicKey)(recoveredValue1494));
recoveredValue1535 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue1496));
recoveredValue1536 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue1497));
recoveredValue1537 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue1498));
recoveredValue1538 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue1499));
         break joinrecoveredValue1500;
      } else {
         java.security.cert.X509Certificate recoveredValue1502 = ((java.security.cert.TrustAnchor)(recoveredValue748)).getTrustedCert();
         java.security.cert.X509Certificate recoveredValue1503 = recoveredValue1502;
         java.security.PublicKey recoveredValue1511;
         java.security.PublicKey recoveredValue1512;
         joinrecoveredValue1504: {
   if (recoveredValue1502 == null) {
            java.security.PublicKey recoveredValue1505 = ((java.security.cert.TrustAnchor)(recoveredValue748)).getCAPublicKey();
            java.security.PublicKey recoveredValue1506 = recoveredValue1505;
            recoveredValue1511 = (java.security.PublicKey)(recoveredValue1506);
   recoveredValue1512 = (java.security.PublicKey)(recoveredValue1506);
            break joinrecoveredValue1504;
         } else {
            java.security.PublicKey recoveredValue1508 = ((java.security.cert.X509Certificate)(recoveredValue1503)).getPublicKey();
            java.security.PublicKey recoveredValue1509 = recoveredValue1508;
            recoveredValue1511 = (java.security.PublicKey)(recoveredValue1509);
   recoveredValue1512 = (java.security.PublicKey)(recoveredValue1508);
            break joinrecoveredValue1504;
         }
         }
         com.spire.presentation.packages.sprddm recoveredValue1530;
         com.spire.presentation.packages.sprlem recoveredValue1531;
         com.spire.presentation.packages.sprco recoveredValue1532;
         tryExitrecoveredValue1513: {
   try {
            com.spire.presentation.packages.sprddm recoveredValue1514 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue1512));
            com.spire.presentation.packages.sprddm recoveredValue1515 = recoveredValue1514;
            com.spire.presentation.packages.sprlem recoveredValue1516 = ((com.spire.presentation.packages.sprddm)(recoveredValue1514)).spr_u250F_();
            com.spire.presentation.packages.sprlem recoveredValue1517 = recoveredValue1516;
            com.spire.presentation.packages.sprco recoveredValue1518 = ((com.spire.presentation.packages.sprddm)(recoveredValue1514)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue1519 = recoveredValue1518;
            recoveredValue1530 = (com.spire.presentation.packages.sprddm)(recoveredValue1515);
   recoveredValue1531 = (com.spire.presentation.packages.sprlem)(recoveredValue1517);
   recoveredValue1532 = (com.spire.presentation.packages.sprco)(recoveredValue1519);
            break tryExitrecoveredValue1513;
         } catch (java.security.cert.CertPathValidatorException recoveredValue1521) {
            com.spire.presentation.packages.sprxlg recoveredValue1526 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bHTIUHvIDwCEcNTST"))))));
            com.spire.presentation.packages.sprxlg recoveredValue1527 = recoveredValue1526;
            ((com.spire.presentation.packages.sprvfg)(this)).spr_u222F__u2326_((com.spire.presentation.packages.sprxlg)(recoveredValue1527));
            java.lang.Object recoveredValue1528 = null;
            recoveredValue1530 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue1528));
   recoveredValue1531 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue1498));
   recoveredValue1532 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue1499));
            break tryExitrecoveredValue1513;
         }
         }
         recoveredValue1534 = (java.security.PublicKey)(recoveredValue1511);
recoveredValue1535 = (java.security.cert.X509Certificate)(recoveredValue1503);
recoveredValue1536 = (com.spire.presentation.packages.sprddm)(recoveredValue1530);
recoveredValue1537 = (com.spire.presentation.packages.sprlem)(recoveredValue1531);
recoveredValue1538 = (com.spire.presentation.packages.sprco)(recoveredValue1532);
         break joinrecoveredValue1500;
      }
      }
      java.lang.Object recoveredValue1539 = null;
      java.util.List recoveredValue1540 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
      int recoveredValue1541 = ((java.util.List)(recoveredValue1540)).size();
      int recoveredValue1542 = (recoveredValue1541 - 1);
      int recoveredValue1543 = recoveredValue1542;
      java.security.PublicKey recoveredValue1545 = (java.security.PublicKey)(recoveredValue1534);
      javax.security.auth.x500.X500Principal recoveredValue1546 = (javax.security.auth.x500.X500Principal)(recoveredValue1495);
      java.security.cert.X509Certificate recoveredValue1547 = (java.security.cert.X509Certificate)(recoveredValue1535);
      int recoveredValue1548 = (int)(recoveredValue1543);
      int recoveredValue1549 = (int)(recoveredValue1542);
      java.security.PublicKey recoveredValue2080;
      javax.security.auth.x500.X500Principal recoveredValue2081;
      java.security.cert.X509Certificate recoveredValue2082;
      int recoveredValue2083;
      loopExitrecoveredValue1544: {
looprecoveredValue1550: while (true) {
         if (recoveredValue1549 < 0) {
            recoveredValue2080 = (java.security.PublicKey)(recoveredValue1545);
recoveredValue2081 = (javax.security.auth.x500.X500Principal)(recoveredValue1546);
recoveredValue2082 = (java.security.cert.X509Certificate)(recoveredValue1547);
recoveredValue2083 = (int)(recoveredValue1548);
            break loopExitrecoveredValue1544;
         } else {
            int recoveredValue1552 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
            int recoveredValue1553 = (recoveredValue1552 - recoveredValue1548);
            int recoveredValue1554 = recoveredValue1553;
            java.util.List recoveredValue1555 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
            java.lang.Object recoveredValue1556 = ((java.util.List)(recoveredValue1555)).get((int)(recoveredValue1548));
            java.security.cert.X509Certificate recoveredValue1557 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue1556));
            java.security.cert.X509Certificate recoveredValue1558 = recoveredValue1557;
            joinrecoveredValue1559: {
      if (recoveredValue1545 == null) {
               boolean recoveredValue1560 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue1558));
               if ((recoveredValue1560 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxlg recoveredValue1565 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012hSoOUICNvIDPO_mY_"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1566 = recoveredValue1565;
                  com.spire.presentation.packages.sprlem recoveredValue1567 = com.spire.presentation.packages.sprrdm.spr_u203B_;
                  java.lang.String recoveredValue1568 = ((com.spire.presentation.packages.sprlem)(recoveredValue1567)).spr_u2539__u2018_();
                  byte[] recoveredValue1569 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getExtensionValue((java.lang.String)(recoveredValue1568));
                  byte[] recoveredValue1570 = recoveredValue1569;
                  joinrecoveredValue1571: {
            if (recoveredValue1569 == null) {
                     
                     break joinrecoveredValue1571;
                  } else {
                     com.spire.presentation.packages.sproug recoveredValue1573 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue1570));
                     byte[] recoveredValue1574 = ((com.spire.presentation.packages.sproug)(recoveredValue1573)).spr_u222D__u21C6_();
                     com.spire.presentation.packages.sprzne recoveredValue1575 = com.spire.presentation.packages.sprzne.spr_u2531__u201C_((java.lang.Object)(recoveredValue1574));
                     com.spire.presentation.packages.sprzne recoveredValue1576 = recoveredValue1575;
                     com.spire.presentation.packages.spraem recoveredValue1577 = ((com.spire.presentation.packages.sprzne)(recoveredValue1575)).spr_u3020__u2019_();
                     com.spire.presentation.packages.spraem recoveredValue1578 = recoveredValue1577;
                     if (recoveredValue1577 == null) {
                        
                        break joinrecoveredValue1571;
                     } else {
                        com.spire.presentation.packages.sprigm[] recoveredValue1580 = ((com.spire.presentation.packages.spraem)(recoveredValue1578)).spr_u2542__u2019_();
                        com.spire.presentation.packages.sprigm recoveredValue1581 = recoveredValue1580[0];
                        com.spire.presentation.packages.sprigm recoveredValue1582 = recoveredValue1581;
                        java.math.BigInteger recoveredValue1583 = ((com.spire.presentation.packages.sprzne)(recoveredValue1576)).spr_u2122__u2019_();
                        java.math.BigInteger recoveredValue1584 = recoveredValue1583;
                        if (recoveredValue1583 == null) {
                           
                           break joinrecoveredValue1571;
                        } else {
                           java.lang.Object[] recoveredValue1586 = new java.lang.Object[7];
                           com.spire.presentation.packages.sprpgg recoveredValue1591 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("\u0018]\u0006G\u001cZ\u0012}\u0006G\u0000Q\u0007"))))));
                           ((java.lang.Object[])(recoveredValue1586))[0] = recoveredValue1591;
                           java.lang.String recoveredValue1592 = "\u001c\u0004";
                           java.lang.String recoveredValue1593 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1592));
                           ((java.lang.Object[])(recoveredValue1586))[1] = recoveredValue1593;
                           ((java.lang.Object[])(recoveredValue1586))[2] = recoveredValue1582;
                           java.lang.String recoveredValue1594 = "\u0016U";
                           java.lang.String recoveredValue1595 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1594));
                           ((java.lang.Object[])(recoveredValue1586))[3] = recoveredValue1595;
                           com.spire.presentation.packages.sprpgg recoveredValue1600 = new com.spire.presentation.packages.sprpgg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("KUUOORAoCNO]J"))))));
                           ((java.lang.Object[])(recoveredValue1586))[4] = recoveredValue1600;
                           java.lang.String recoveredValue1601 = " ";
                           ((java.lang.Object[])(recoveredValue1586))[5] = recoveredValue1601;
                           ((java.lang.Object[])(recoveredValue1586))[6] = recoveredValue1584;
                           java.lang.Object[] recoveredValue1602 = recoveredValue1586;
                           ((com.spire.presentation.packages.sprxlg)(recoveredValue1566)).spr_u21A1__u2022_((java.lang.Object[])(recoveredValue1602));
                           
                           break joinrecoveredValue1571;
                        }
                     }
                  }
                  }
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1566), (int)(recoveredValue1548));
                  
                  break joinrecoveredValue1559;
               } else {
                  tryExitrecoveredValue1605: {
            try {
                     java.security.PublicKey recoveredValue1606 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getPublicKey();
                     java.security.cert.PKIXParameters recoveredValue1607 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                     java.lang.String recoveredValue1608 = ((java.security.cert.PKIXParameters)(recoveredValue1607)).getSigProvider();
                     com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue1558), (java.security.PublicKey)(recoveredValue1606), (java.lang.String)(recoveredValue1608));
                     com.spire.presentation.packages.sprxlg recoveredValue1613 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bNISRwCEoOp]JUB~SHhSR}rNSOR}H_NST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1614 = recoveredValue1613;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1614), (int)(recoveredValue1548));
                     
                     break tryExitrecoveredValue1605;
                  } catch (java.security.GeneralSecurityException recoveredValue1616) {
                     java.lang.String recoveredValue1618;
                     java.lang.String recoveredValue1619;
                     java.lang.String recoveredValue1620;
                     java.lang.Object[] recoveredValue1621;
                     java.lang.String recoveredValue1622;
                     java.lang.Class recoveredValue1623;
                     java.lang.String recoveredValue1624;
                     com.spire.presentation.packages.sprxlg recoveredValue1625 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1618 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1619 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                        recoveredValue1620 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1619));
                        recoveredValue1621 = new java.lang.Object[3];
                        recoveredValue1622 = ((java.security.GeneralSecurityException)(recoveredValue1616)).getMessage();
                        ((java.lang.Object[])(recoveredValue1621))[0] = recoveredValue1622;
                        ((java.lang.Object[])(recoveredValue1621))[1] = recoveredValue1616;
                        recoveredValue1623 = ((java.lang.Object)(recoveredValue1616)).getClass();
                        recoveredValue1624 = ((java.lang.Class)(recoveredValue1623)).getName();
                        ((java.lang.Object[])(recoveredValue1621))[2] = recoveredValue1624;
                        yield (java.lang.String)(recoveredValue1618);
                     } }), (java.lang.String)(recoveredValue1620), (java.lang.Object[])(recoveredValue1621));
                     com.spire.presentation.packages.sprxlg recoveredValue1626 = recoveredValue1625;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1626), (int)(recoveredValue1548));
                     
                     break tryExitrecoveredValue1605;
                  }
                  }
                  
                  break joinrecoveredValue1559;
               }
            } else {
               tryExitrecoveredValue1629: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1630 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.lang.String recoveredValue1631 = ((java.security.cert.PKIXParameters)(recoveredValue1630)).getSigProvider();
                  com.spire.presentation.packages.sprnjg.spr_u2511__u201C_((java.security.cert.X509Certificate)(recoveredValue1558), (java.security.PublicKey)(recoveredValue1545), (java.lang.String)(recoveredValue1631));
                  
                  break tryExitrecoveredValue1629;
               } catch (java.security.GeneralSecurityException recoveredValue1633) {
                  java.lang.String recoveredValue1635;
                  java.lang.String recoveredValue1636;
                  java.lang.String recoveredValue1637;
                  java.lang.Object[] recoveredValue1638;
                  java.lang.String recoveredValue1639;
                  java.lang.Class recoveredValue1640;
                  java.lang.String recoveredValue1641;
                  com.spire.presentation.packages.sprxlg recoveredValue1642 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue1635 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue1636 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[G\u001cS\u001bU\u0001A\u0007Q;[\u0001b\u0010F\u001cR\u001cQ\u0011";
                     recoveredValue1637 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1636));
                     recoveredValue1638 = new java.lang.Object[3];
                     recoveredValue1639 = ((java.security.GeneralSecurityException)(recoveredValue1633)).getMessage();
                     ((java.lang.Object[])(recoveredValue1638))[0] = recoveredValue1639;
                     ((java.lang.Object[])(recoveredValue1638))[1] = recoveredValue1633;
                     recoveredValue1640 = ((java.lang.Object)(recoveredValue1633)).getClass();
                     recoveredValue1641 = ((java.lang.Class)(recoveredValue1640)).getName();
                     ((java.lang.Object[])(recoveredValue1638))[2] = recoveredValue1641;
                     yield (java.lang.String)(recoveredValue1635);
                  } }), (java.lang.String)(recoveredValue1637), (java.lang.Object[])(recoveredValue1638));
                  com.spire.presentation.packages.sprxlg recoveredValue1643 = recoveredValue1642;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1643), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1629;
               }
               }
               
               break joinrecoveredValue1559;
            }
            }
            tryExitrecoveredValue1646: {
      try {
               java.util.Date recoveredValue1647 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
               ((java.security.cert.X509Certificate)(recoveredValue1558)).checkValidity((java.util.Date)(recoveredValue1647));
               
               break tryExitrecoveredValue1646;
            } catch (java.security.cert.CertificateNotYetValidException recoveredValue1649) {
               java.lang.String recoveredValue1651;
               java.lang.String recoveredValue1652;
               java.lang.String recoveredValue1653;
               java.lang.Object[] recoveredValue1654;
               com.spire.presentation.packages.sprefg recoveredValue1657;
               com.spire.presentation.packages.sprxlg recoveredValue1658 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue1651 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue1652 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0010F\u0001]\u0013]\u0016U\u0001Q;[\u0001m\u0010@#U\u0019]\u0011";
                  recoveredValue1653 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1652));
                  recoveredValue1654 = new java.lang.Object[1];
                  recoveredValue1657 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue1558)).getNotBefore())));
                  ((java.lang.Object[])(recoveredValue1654))[0] = recoveredValue1657;
                  yield (java.lang.String)(recoveredValue1651);
               } }), (java.lang.String)(recoveredValue1653), (java.lang.Object[])(recoveredValue1654));
               com.spire.presentation.packages.sprxlg recoveredValue1659 = recoveredValue1658;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1659), (int)(recoveredValue1548));
               
               break tryExitrecoveredValue1646;
            } catch (java.security.cert.CertificateExpiredException recoveredValue1661) {
               java.lang.String recoveredValue1663;
               java.lang.String recoveredValue1664;
               java.lang.String recoveredValue1665;
               java.lang.Object[] recoveredValue1666;
               com.spire.presentation.packages.sprefg recoveredValue1669;
               com.spire.presentation.packages.sprxlg recoveredValue1670 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                  recoveredValue1663 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                  recoveredValue1664 = "eYTHv]RTtYPUCKCN\b_CNRU@UE]RYcDVUTYB";
                  recoveredValue1665 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1664));
                  recoveredValue1666 = new java.lang.Object[1];
                  recoveredValue1669 = new com.spire.presentation.packages.sprefg((java.lang.Object)((((java.security.cert.X509Certificate)(recoveredValue1558)).getNotAfter())));
                  ((java.lang.Object[])(recoveredValue1666))[0] = recoveredValue1669;
                  yield (java.lang.String)(recoveredValue1663);
               } }), (java.lang.String)(recoveredValue1665), (java.lang.Object[])(recoveredValue1666));
               com.spire.presentation.packages.sprxlg recoveredValue1671 = recoveredValue1670;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1671), (int)(recoveredValue1548));
               
               break tryExitrecoveredValue1646;
            }
            }
            java.security.cert.PKIXParameters recoveredValue1673 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
            boolean recoveredValue1674 = ((java.security.cert.PKIXParameters)(recoveredValue1673)).isRevocationEnabled();
            joinrecoveredValue1675: {
      if ((recoveredValue1674 ? 1 : 0) == 0) {
               
               break joinrecoveredValue1675;
            } else {
               java.lang.Object recoveredValue1677 = null;
               java.lang.Object recoveredValue1678 = (java.lang.Object)((java.lang.Object)(recoveredValue1677));
               com.spire.presentation.packages.sprvcm recoveredValue1697;
               com.spire.presentation.packages.sprxgf recoveredValue1698;
               com.spire.presentation.packages.sprvcm recoveredValue1699;
               java.lang.Object recoveredValue1700;
               tryExitrecoveredValue1679: {
         tryExitrecoveredValue1680: {
         try {
                  java.lang.String recoveredValue1681 = com.spire.presentation.packages.sprvfg.spr_u2013_;
                  com.spire.presentation.packages.sprxgf recoveredValue1682 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1558), (java.lang.String)(recoveredValue1681));
                  com.spire.presentation.packages.sprxgf recoveredValue1683 = recoveredValue1682;
                  if (recoveredValue1682 == null) {
                     recoveredValue1699 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue1677));
         recoveredValue1700 = (java.lang.Object)(recoveredValue1683);
                     break tryExitrecoveredValue1680;
                  } else {
                     com.spire.presentation.packages.sprvcm recoveredValue1685 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1683));
                     com.spire.presentation.packages.sprvcm recoveredValue1686 = recoveredValue1685;
                     recoveredValue1678 = (java.lang.Object)(recoveredValue1686);
                     recoveredValue1697 = (com.spire.presentation.packages.sprvcm)(recoveredValue1686);
         recoveredValue1698 = (com.spire.presentation.packages.sprxgf)(recoveredValue1683);
                     break tryExitrecoveredValue1679;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1688) {
                  java.lang.Object recoveredValue1689 = recoveredValue1678;
                  com.spire.presentation.packages.sprxlg recoveredValue1694 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016F\u0019p\u001cG\u0001d\u0001q\r@0F\u0007[\u0007"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1695 = recoveredValue1694;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1695), (int)(recoveredValue1548));
                  recoveredValue1699 = (com.spire.presentation.packages.sprvcm)((com.spire.presentation.packages.sprvcm)(recoveredValue1689));
         recoveredValue1700 = (java.lang.Object)(recoveredValue1688);
                  break tryExitrecoveredValue1680;
               }
               }
               java.lang.Object recoveredValue1701 = null;
               java.lang.Object recoveredValue1702 = (java.lang.Object)((java.lang.Object)(recoveredValue1701));
               com.spire.presentation.packages.spream recoveredValue1721;
               com.spire.presentation.packages.sprxgf recoveredValue1722;
               com.spire.presentation.packages.spream recoveredValue1723;
               java.lang.Object recoveredValue1724;
               tryExitrecoveredValue1703: {
         tryExitrecoveredValue1704: {
         try {
                  java.lang.String recoveredValue1705 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                  com.spire.presentation.packages.sprxgf recoveredValue1706 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1558), (java.lang.String)(recoveredValue1705));
                  com.spire.presentation.packages.sprxgf recoveredValue1707 = recoveredValue1706;
                  if (recoveredValue1706 == null) {
                     recoveredValue1723 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1701));
         recoveredValue1724 = (java.lang.Object)(recoveredValue1707);
                     break tryExitrecoveredValue1704;
                  } else {
                     com.spire.presentation.packages.spream recoveredValue1709 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue1707));
                     com.spire.presentation.packages.spream recoveredValue1710 = recoveredValue1709;
                     recoveredValue1702 = (java.lang.Object)(recoveredValue1710);
                     recoveredValue1721 = (com.spire.presentation.packages.spream)(recoveredValue1710);
         recoveredValue1722 = (com.spire.presentation.packages.sprxgf)(recoveredValue1707);
                     break tryExitrecoveredValue1703;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1712) {
                  java.lang.Object recoveredValue1713 = recoveredValue1702;
                  com.spire.presentation.packages.sprxlg recoveredValue1718 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1719 = recoveredValue1718;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1719), (int)(recoveredValue1548));
                  recoveredValue1723 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1713));
         recoveredValue1724 = (java.lang.Object)(recoveredValue1712);
                  break tryExitrecoveredValue1704;
               }
               }
               java.util.Vector recoveredValue1725 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1699));
               java.util.Vector recoveredValue1726 = recoveredValue1725;
               java.util.Vector recoveredValue1727 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1723));
               java.util.Vector recoveredValue1728 = recoveredValue1727;
               java.util.Iterator recoveredValue1729 = ((java.util.Vector)(recoveredValue1726)).iterator();
               java.util.Iterator recoveredValue1730 = recoveredValue1729;
               java.util.Iterator recoveredValue1732 = (java.util.Iterator)(recoveredValue1729);
               loopExitrecoveredValue1731: {
         looprecoveredValue1733: while (true) {
                  boolean recoveredValue1734 = ((java.util.Iterator)(recoveredValue1732)).hasNext();
                  if ((recoveredValue1734 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1731;
                  } else {
                     java.lang.String recoveredValue1737;
                     java.lang.String recoveredValue1738;
                     java.lang.String recoveredValue1739;
                     java.lang.Object[] recoveredValue1740;
                     com.spire.presentation.packages.sprskg recoveredValue1743;
                     com.spire.presentation.packages.sprxlg recoveredValue1744 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1737 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1738 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1739 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1738));
                        recoveredValue1740 = new java.lang.Object[1];
                        recoveredValue1743 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1730)).next())));
                        ((java.lang.Object[])(recoveredValue1740))[0] = recoveredValue1743;
                        yield (java.lang.String)(recoveredValue1737);
                     } }), (java.lang.String)(recoveredValue1739), (java.lang.Object[])(recoveredValue1740));
                     com.spire.presentation.packages.sprxlg recoveredValue1745 = recoveredValue1744;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1745), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1746 = (java.util.Iterator)(recoveredValue1730);
                     recoveredValue1732 = recoveredValue1746;
                     continue looprecoveredValue1733;
                  }
               }
               }
               java.util.Iterator recoveredValue1747 = ((java.util.Vector)(recoveredValue1728)).iterator();
               java.util.Iterator recoveredValue1748 = recoveredValue1747;
               java.util.Iterator recoveredValue1750 = (java.util.Iterator)(recoveredValue1747);
               loopExitrecoveredValue1749: {
         looprecoveredValue1751: while (true) {
                  boolean recoveredValue1752 = ((java.util.Iterator)(recoveredValue1750)).hasNext();
                  if ((recoveredValue1752 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1749;
                  } else {
                     java.lang.String recoveredValue1755;
                     java.lang.String recoveredValue1756;
                     java.lang.String recoveredValue1757;
                     java.lang.Object[] recoveredValue1758;
                     com.spire.presentation.packages.sprskg recoveredValue1761;
                     com.spire.presentation.packages.sprxlg recoveredValue1762 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1755 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1756 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1757 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1756));
                        recoveredValue1758 = new java.lang.Object[1];
                        recoveredValue1761 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1748)).next())));
                        ((java.lang.Object[])(recoveredValue1758))[0] = recoveredValue1761;
                        yield (java.lang.String)(recoveredValue1755);
                     } }), (java.lang.String)(recoveredValue1757), (java.lang.Object[])(recoveredValue1758));
                     com.spire.presentation.packages.sprxlg recoveredValue1763 = recoveredValue1762;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1763), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1764 = (java.util.Iterator)(recoveredValue1748);
                     recoveredValue1750 = recoveredValue1764;
                     continue looprecoveredValue1751;
                  }
               }
               }
               tryExitrecoveredValue1765: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1766 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1767 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1766), (java.security.cert.X509Certificate)(recoveredValue1558), (java.util.Date)(recoveredValue1767), (java.security.cert.X509Certificate)(recoveredValue1547), (java.security.PublicKey)(recoveredValue1545), (java.util.Vector)(recoveredValue1726), (java.util.Vector)(recoveredValue1728), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1765;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1769) {
                  com.spire.presentation.packages.sprxlg recoveredValue1770 = ((com.spire.presentation.packages.sprvig)(recoveredValue1769)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1770), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1765;
               }
               }
               
               break joinrecoveredValue1675;
         
               }
               java.util.Vector recoveredValue1773 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1699));
               java.util.Vector recoveredValue1774 = recoveredValue1773;
               java.util.Vector recoveredValue1775 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1721));
               java.util.Vector recoveredValue1776 = recoveredValue1775;
               java.util.Iterator recoveredValue1777 = ((java.util.Vector)(recoveredValue1774)).iterator();
               java.util.Iterator recoveredValue1778 = recoveredValue1777;
               java.util.Iterator recoveredValue1780 = (java.util.Iterator)(recoveredValue1777);
               loopExitrecoveredValue1779: {
         looprecoveredValue1781: while (true) {
                  boolean recoveredValue1782 = ((java.util.Iterator)(recoveredValue1780)).hasNext();
                  if ((recoveredValue1782 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1779;
                  } else {
                     java.lang.String recoveredValue1785;
                     java.lang.String recoveredValue1786;
                     java.lang.String recoveredValue1787;
                     java.lang.Object[] recoveredValue1788;
                     com.spire.presentation.packages.sprskg recoveredValue1791;
                     com.spire.presentation.packages.sprxlg recoveredValue1792 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1785 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1786 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1787 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1786));
                        recoveredValue1788 = new java.lang.Object[1];
                        recoveredValue1791 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1778)).next())));
                        ((java.lang.Object[])(recoveredValue1788))[0] = recoveredValue1791;
                        yield (java.lang.String)(recoveredValue1785);
                     } }), (java.lang.String)(recoveredValue1787), (java.lang.Object[])(recoveredValue1788));
                     com.spire.presentation.packages.sprxlg recoveredValue1793 = recoveredValue1792;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1793), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1794 = (java.util.Iterator)(recoveredValue1778);
                     recoveredValue1780 = recoveredValue1794;
                     continue looprecoveredValue1781;
                  }
               }
               }
               java.util.Iterator recoveredValue1795 = ((java.util.Vector)(recoveredValue1776)).iterator();
               java.util.Iterator recoveredValue1796 = recoveredValue1795;
               java.util.Iterator recoveredValue1798 = (java.util.Iterator)(recoveredValue1795);
               loopExitrecoveredValue1797: {
         looprecoveredValue1799: while (true) {
                  boolean recoveredValue1800 = ((java.util.Iterator)(recoveredValue1798)).hasNext();
                  if ((recoveredValue1800 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1797;
                  } else {
                     java.lang.String recoveredValue1803;
                     java.lang.String recoveredValue1804;
                     java.lang.String recoveredValue1805;
                     java.lang.Object[] recoveredValue1806;
                     com.spire.presentation.packages.sprskg recoveredValue1809;
                     com.spire.presentation.packages.sprxlg recoveredValue1810 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1803 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1804 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1805 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1804));
                        recoveredValue1806 = new java.lang.Object[1];
                        recoveredValue1809 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1796)).next())));
                        ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1809;
                        yield (java.lang.String)(recoveredValue1803);
                     } }), (java.lang.String)(recoveredValue1805), (java.lang.Object[])(recoveredValue1806));
                     com.spire.presentation.packages.sprxlg recoveredValue1811 = recoveredValue1810;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1811), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1812 = (java.util.Iterator)(recoveredValue1796);
                     recoveredValue1798 = recoveredValue1812;
                     continue looprecoveredValue1799;
                  }
               }
               }
               tryExitrecoveredValue1813: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1814 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1815 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1814), (java.security.cert.X509Certificate)(recoveredValue1558), (java.util.Date)(recoveredValue1815), (java.security.cert.X509Certificate)(recoveredValue1547), (java.security.PublicKey)(recoveredValue1545), (java.util.Vector)(recoveredValue1774), (java.util.Vector)(recoveredValue1776), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1813;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1817) {
                  com.spire.presentation.packages.sprxlg recoveredValue1818 = ((com.spire.presentation.packages.sprvig)(recoveredValue1817)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1818), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1813;
               }
               }
               
               break joinrecoveredValue1675;
         
         
               }
               java.lang.Object recoveredValue1821 = null;
               java.lang.Object recoveredValue1822 = (java.lang.Object)((java.lang.Object)(recoveredValue1821));
               com.spire.presentation.packages.spream recoveredValue1841;
               com.spire.presentation.packages.sprxgf recoveredValue1842;
               com.spire.presentation.packages.spream recoveredValue1843;
               java.lang.Object recoveredValue1844;
               tryExitrecoveredValue1823: {
         tryExitrecoveredValue1824: {
         try {
                  java.lang.String recoveredValue1825 = com.spire.presentation.packages.sprvfg.spr_u00AE_;
                  com.spire.presentation.packages.sprxgf recoveredValue1826 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1558), (java.lang.String)(recoveredValue1825));
                  com.spire.presentation.packages.sprxgf recoveredValue1827 = recoveredValue1826;
                  if (recoveredValue1826 == null) {
                     recoveredValue1843 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1821));
         recoveredValue1844 = (java.lang.Object)(recoveredValue1827);
                     break tryExitrecoveredValue1824;
                  } else {
                     com.spire.presentation.packages.spream recoveredValue1829 = com.spire.presentation.packages.spream.spr_u2531__u201C_((java.lang.Object)(recoveredValue1827));
                     com.spire.presentation.packages.spream recoveredValue1830 = recoveredValue1829;
                     recoveredValue1822 = (java.lang.Object)(recoveredValue1830);
                     recoveredValue1841 = (com.spire.presentation.packages.spream)(recoveredValue1830);
         recoveredValue1842 = (com.spire.presentation.packages.sprxgf)(recoveredValue1827);
                     break tryExitrecoveredValue1823;
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1832) {
                  java.lang.Object recoveredValue1833 = recoveredValue1822;
                  com.spire.presentation.packages.sprxlg recoveredValue1838 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ENJ}SHNuHZI}E_cNTST"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1839 = recoveredValue1838;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1839), (int)(recoveredValue1548));
                  recoveredValue1843 = (com.spire.presentation.packages.spream)((com.spire.presentation.packages.spream)(recoveredValue1833));
         recoveredValue1844 = (java.lang.Object)(recoveredValue1832);
                  break tryExitrecoveredValue1824;
               }
               }
               java.util.Vector recoveredValue1845 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1697));
               java.util.Vector recoveredValue1846 = recoveredValue1845;
               java.util.Vector recoveredValue1847 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1843));
               java.util.Vector recoveredValue1848 = recoveredValue1847;
               java.util.Iterator recoveredValue1849 = ((java.util.Vector)(recoveredValue1846)).iterator();
               java.util.Iterator recoveredValue1850 = recoveredValue1849;
               java.util.Iterator recoveredValue1852 = (java.util.Iterator)(recoveredValue1849);
               loopExitrecoveredValue1851: {
         looprecoveredValue1853: while (true) {
                  boolean recoveredValue1854 = ((java.util.Iterator)(recoveredValue1852)).hasNext();
                  if ((recoveredValue1854 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1851;
                  } else {
                     java.lang.String recoveredValue1857;
                     java.lang.String recoveredValue1858;
                     java.lang.String recoveredValue1859;
                     java.lang.Object[] recoveredValue1860;
                     com.spire.presentation.packages.sprskg recoveredValue1863;
                     com.spire.presentation.packages.sprxlg recoveredValue1864 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1857 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1858 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1859 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1858));
                        recoveredValue1860 = new java.lang.Object[1];
                        recoveredValue1863 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1850)).next())));
                        ((java.lang.Object[])(recoveredValue1860))[0] = recoveredValue1863;
                        yield (java.lang.String)(recoveredValue1857);
                     } }), (java.lang.String)(recoveredValue1859), (java.lang.Object[])(recoveredValue1860));
                     com.spire.presentation.packages.sprxlg recoveredValue1865 = recoveredValue1864;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1865), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1866 = (java.util.Iterator)(recoveredValue1850);
                     recoveredValue1852 = recoveredValue1866;
                     continue looprecoveredValue1853;
                  }
               }
               }
               java.util.Iterator recoveredValue1867 = ((java.util.Vector)(recoveredValue1848)).iterator();
               java.util.Iterator recoveredValue1868 = recoveredValue1867;
               java.util.Iterator recoveredValue1870 = (java.util.Iterator)(recoveredValue1867);
               loopExitrecoveredValue1869: {
         looprecoveredValue1871: while (true) {
                  boolean recoveredValue1872 = ((java.util.Iterator)(recoveredValue1870)).hasNext();
                  if ((recoveredValue1872 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1869;
                  } else {
                     java.lang.String recoveredValue1875;
                     java.lang.String recoveredValue1876;
                     java.lang.String recoveredValue1877;
                     java.lang.Object[] recoveredValue1878;
                     com.spire.presentation.packages.sprskg recoveredValue1881;
                     com.spire.presentation.packages.sprxlg recoveredValue1882 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1875 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1876 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1877 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1876));
                        recoveredValue1878 = new java.lang.Object[1];
                        recoveredValue1881 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1868)).next())));
                        ((java.lang.Object[])(recoveredValue1878))[0] = recoveredValue1881;
                        yield (java.lang.String)(recoveredValue1875);
                     } }), (java.lang.String)(recoveredValue1877), (java.lang.Object[])(recoveredValue1878));
                     com.spire.presentation.packages.sprxlg recoveredValue1883 = recoveredValue1882;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1883), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1884 = (java.util.Iterator)(recoveredValue1868);
                     recoveredValue1870 = recoveredValue1884;
                     continue looprecoveredValue1871;
                  }
               }
               }
               tryExitrecoveredValue1885: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1886 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1887 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1886), (java.security.cert.X509Certificate)(recoveredValue1558), (java.util.Date)(recoveredValue1887), (java.security.cert.X509Certificate)(recoveredValue1547), (java.security.PublicKey)(recoveredValue1545), (java.util.Vector)(recoveredValue1846), (java.util.Vector)(recoveredValue1848), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1885;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1889) {
                  com.spire.presentation.packages.sprxlg recoveredValue1890 = ((com.spire.presentation.packages.sprvig)(recoveredValue1889)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1890), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1885;
               }
               }
               
               break joinrecoveredValue1675;
         
               }
               java.util.Vector recoveredValue1893 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u246B__u222C_((com.spire.presentation.packages.sprvcm)(recoveredValue1697));
               java.util.Vector recoveredValue1894 = recoveredValue1893;
               java.util.Vector recoveredValue1895 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C__u222D_((com.spire.presentation.packages.spream)(recoveredValue1841));
               java.util.Vector recoveredValue1896 = recoveredValue1895;
               java.util.Iterator recoveredValue1897 = ((java.util.Vector)(recoveredValue1894)).iterator();
               java.util.Iterator recoveredValue1898 = recoveredValue1897;
               java.util.Iterator recoveredValue1900 = (java.util.Iterator)(recoveredValue1897);
               loopExitrecoveredValue1899: {
         looprecoveredValue1901: while (true) {
                  boolean recoveredValue1902 = ((java.util.Iterator)(recoveredValue1900)).hasNext();
                  if ((recoveredValue1902 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1899;
                  } else {
                     java.lang.String recoveredValue1905;
                     java.lang.String recoveredValue1906;
                     java.lang.String recoveredValue1907;
                     java.lang.Object[] recoveredValue1908;
                     com.spire.presentation.packages.sprskg recoveredValue1911;
                     com.spire.presentation.packages.sprxlg recoveredValue1912 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1905 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1906 = "6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[W\u0007X1]\u0006@%[\u001cZ\u0001";
                        recoveredValue1907 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1906));
                        recoveredValue1908 = new java.lang.Object[1];
                        recoveredValue1911 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1898)).next())));
                        ((java.lang.Object[])(recoveredValue1908))[0] = recoveredValue1911;
                        yield (java.lang.String)(recoveredValue1905);
                     } }), (java.lang.String)(recoveredValue1907), (java.lang.Object[])(recoveredValue1908));
                     com.spire.presentation.packages.sprxlg recoveredValue1913 = recoveredValue1912;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1913), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1914 = (java.util.Iterator)(recoveredValue1898);
                     recoveredValue1900 = recoveredValue1914;
                     continue looprecoveredValue1901;
                  }
               }
               }
               java.util.Iterator recoveredValue1915 = ((java.util.Vector)(recoveredValue1896)).iterator();
               java.util.Iterator recoveredValue1916 = recoveredValue1915;
               java.util.Iterator recoveredValue1918 = (java.util.Iterator)(recoveredValue1915);
               loopExitrecoveredValue1917: {
         looprecoveredValue1919: while (true) {
                  boolean recoveredValue1920 = ((java.util.Iterator)(recoveredValue1918)).hasNext();
                  if ((recoveredValue1920 ? 1 : 0) == 0) {
                     
                     break loopExitrecoveredValue1917;
                  } else {
                     java.lang.String recoveredValue1923;
                     java.lang.String recoveredValue1924;
                     java.lang.String recoveredValue1925;
                     java.lang.Object[] recoveredValue1926;
                     com.spire.presentation.packages.sprskg recoveredValue1929;
                     com.spire.presentation.packages.sprxlg recoveredValue1930 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                        recoveredValue1923 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                        recoveredValue1924 = "eYTHv]RTtYPUCKCN\bSEOVpI_GHOSH";
                        recoveredValue1925 = com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(recoveredValue1924));
                        recoveredValue1926 = new java.lang.Object[1];
                        recoveredValue1929 = new com.spire.presentation.packages.sprskg((java.lang.Object)((((java.util.Iterator)(recoveredValue1916)).next())));
                        ((java.lang.Object[])(recoveredValue1926))[0] = recoveredValue1929;
                        yield (java.lang.String)(recoveredValue1923);
                     } }), (java.lang.String)(recoveredValue1925), (java.lang.Object[])(recoveredValue1926));
                     com.spire.presentation.packages.sprxlg recoveredValue1931 = recoveredValue1930;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u25A9__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1931), (int)(recoveredValue1548));
                     java.util.Iterator recoveredValue1932 = (java.util.Iterator)(recoveredValue1916);
                     recoveredValue1918 = recoveredValue1932;
                     continue looprecoveredValue1919;
                  }
               }
               }
               tryExitrecoveredValue1933: {
         try {
                  java.security.cert.PKIXParameters recoveredValue1934 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
                  java.util.Date recoveredValue1935 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2122_;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u222B__u2021_((java.security.cert.PKIXParameters)(recoveredValue1934), (java.security.cert.X509Certificate)(recoveredValue1558), (java.util.Date)(recoveredValue1935), (java.security.cert.X509Certificate)(recoveredValue1547), (java.security.PublicKey)(recoveredValue1545), (java.util.Vector)(recoveredValue1894), (java.util.Vector)(recoveredValue1896), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1933;
               } catch (com.spire.presentation.packages.sprvig recoveredValue1937) {
                  com.spire.presentation.packages.sprxlg recoveredValue1938 = ((com.spire.presentation.packages.sprvig)(recoveredValue1937)).spr_u2525__u2021_();
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1938), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1933;
               }
               }
               
               break joinrecoveredValue1675;
            }
            }
            joinrecoveredValue1941: {
      if (recoveredValue1546 == null) {
               
               break joinrecoveredValue1941;
            } else {
               javax.security.auth.x500.X500Principal recoveredValue1943 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getIssuerX500Principal();
               boolean recoveredValue1944 = ((javax.security.auth.x500.X500Principal)(recoveredValue1943)).equals((java.lang.Object)(recoveredValue1546));
               if ((recoveredValue1944 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue1941;
               } else {
                  java.lang.String recoveredValue1947;
                  java.lang.String recoveredValue1948;
                  java.lang.String recoveredValue1949;
                  java.lang.Object[] recoveredValue1950;
                  java.lang.String recoveredValue1951;
                  javax.security.auth.x500.X500Principal recoveredValue1952;
                  java.lang.String recoveredValue1953;
                  com.spire.presentation.packages.sprxlg recoveredValue1954 = new com.spire.presentation.packages.sprxlg((switch (0) { default -> {
                     recoveredValue1947 = "com.spire.psmodel.security.pkix.CertPathReviewerMessages";
                     recoveredValue1948 = "w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0016Q\u0007@\"F\u001aZ\u0012}\u0006G\u0000Q\u0007";
                     recoveredValue1949 = com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1948));
                     recoveredValue1950 = new java.lang.Object[2];
                     recoveredValue1951 = ((javax.security.auth.x500.X500Principal)(recoveredValue1546)).getName();
                     ((java.lang.Object[])(recoveredValue1950))[0] = recoveredValue1951;
                     recoveredValue1952 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getIssuerX500Principal();
                     recoveredValue1953 = ((javax.security.auth.x500.X500Principal)(recoveredValue1952)).getName();
                     ((java.lang.Object[])(recoveredValue1950))[1] = recoveredValue1953;
                     yield (java.lang.String)(recoveredValue1947);
                  } }), (java.lang.String)(recoveredValue1949), (java.lang.Object[])(recoveredValue1950));
                  com.spire.presentation.packages.sprxlg recoveredValue1955 = recoveredValue1954;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1955), (int)(recoveredValue1548));
                  
                  break joinrecoveredValue1941;
               }
            }
            }
            int recoveredValue1957 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
            joinrecoveredValue1958: {
      if (recoveredValue1554 == recoveredValue1957) {
               
               break joinrecoveredValue1958;
            } else {
               joinrecoveredValue1960: {
         if (recoveredValue1558 == null) {
                  
                  break joinrecoveredValue1960;
               } else {
                  int recoveredValue1962 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getVersion();
                  if (recoveredValue1962 != 1) {
                     
                     break joinrecoveredValue1960;
                  } else {
                     com.spire.presentation.packages.sprxlg recoveredValue1968 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fg\u007fCNR"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1969 = recoveredValue1968;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1969), (int)(recoveredValue1548));
                     
                     break joinrecoveredValue1960;
                  }
               }
               }
               com.spire.presentation.packages.sprbcm recoveredValue2001;
               com.spire.presentation.packages.sprxlg recoveredValue2002;
               tryExitrecoveredValue1971: {
         tryExitrecoveredValue1972: {
         try {
                  java.lang.String recoveredValue1973 = com.spire.presentation.packages.sprnjg.spr_u00B6_;
                  com.spire.presentation.packages.sprxgf recoveredValue1974 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1558), (java.lang.String)(recoveredValue1973));
                  com.spire.presentation.packages.sprbcm recoveredValue1975 = com.spire.presentation.packages.sprbcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1974));
                  com.spire.presentation.packages.sprbcm recoveredValue1976 = recoveredValue1975;
                  if (recoveredValue1975 == null) {
                     com.spire.presentation.packages.sprxlg recoveredValue1981 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI~GOO_eSHORNGUHHU"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1982 = recoveredValue1981;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1982), (int)(recoveredValue1548));
                     recoveredValue2001 = (com.spire.presentation.packages.sprbcm)(recoveredValue1976);
         recoveredValue2002 = (com.spire.presentation.packages.sprxlg)(recoveredValue1982);
                     break tryExitrecoveredValue1971;
                  } else {
                     boolean recoveredValue1984 = ((com.spire.presentation.packages.sprbcm)(recoveredValue1976)).spr_u2578__u21C7_();
                     if ((recoveredValue1984 ? 1 : 0) != 0) {
                        
                        break tryExitrecoveredValue1972;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue1990 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Z\u001aw4w\u0010F\u0001"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1991 = recoveredValue1990;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1991), (int)(recoveredValue1548));
                        
                        break tryExitrecoveredValue1972;
                     }
                  }
               } catch (com.spire.presentation.packages.sprglg recoveredValue1993) {
                  com.spire.presentation.packages.sprxlg recoveredValue1998 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Q\u0007F\u001aF%F\u001aW\u0010G\u001cZ\u0012v6"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1999 = recoveredValue1998;
                  ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1999), (int)(recoveredValue1548));
                  
                  break tryExitrecoveredValue1972;
               }
               }
               boolean[] recoveredValue2003 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getKeyUsage();
               boolean[] recoveredValue2004 = recoveredValue2003;
               if (recoveredValue2003 == null) {
                  
                  break joinrecoveredValue1958;
               } else {
                  int recoveredValue2006 = recoveredValue2004.length;
                  if (recoveredValue2006 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue2011 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue2012 = recoveredValue2011;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2012), (int)(recoveredValue1548));
                     
                     break joinrecoveredValue1958;
                  } else {
                     boolean recoveredValue2014 = recoveredValue2004[5];
                     if ((recoveredValue2014 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue1958;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue2020 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue2021 = recoveredValue2020;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2021), (int)(recoveredValue1548));
                        
                        break joinrecoveredValue1958;
                     }
                  }
               }
         
               }
               boolean[] recoveredValue2023 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getKeyUsage();
               boolean[] recoveredValue2024 = recoveredValue2023;
               if (recoveredValue2023 == null) {
                  
                  break joinrecoveredValue1958;
               } else {
                  int recoveredValue2026 = recoveredValue2024.length;
                  if (recoveredValue2026 <= 5) {
                     com.spire.presentation.packages.sprxlg recoveredValue2031 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue2032 = recoveredValue2031;
                     ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2032), (int)(recoveredValue1548));
                     
                     break joinrecoveredValue1958;
                  } else {
                     boolean recoveredValue2034 = recoveredValue2024[5];
                     if ((recoveredValue2034 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue1958;
                     } else {
                        com.spire.presentation.packages.sprxlg recoveredValue2040 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bRI\u007fCNRoO[H"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue2041 = recoveredValue2040;
                        ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2041), (int)(recoveredValue1548));
                        
                        break joinrecoveredValue1958;
                     }
                  }
               }
            }
            }
            java.security.cert.X509Certificate recoveredValue2043 = recoveredValue1558;
            javax.security.auth.x500.X500Principal recoveredValue2044 = ((java.security.cert.X509Certificate)(recoveredValue1558)).getSubjectX500Principal();
            javax.security.auth.x500.X500Principal recoveredValue2045 = recoveredValue2044;
            java.security.PublicKey recoveredValue2046 = (java.security.PublicKey)(recoveredValue1545);
            java.security.PublicKey recoveredValue2070;
            com.spire.presentation.packages.sprddm recoveredValue2071;
            com.spire.presentation.packages.sprlem recoveredValue2072;
            com.spire.presentation.packages.sprco recoveredValue2073;
            tryExitrecoveredValue2047: {
      try {
               java.util.List recoveredValue2048 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
               java.security.PublicKey recoveredValue2049 = com.spire.presentation.packages.sprvfg.spr_u25D0__u2019_((java.util.List)(recoveredValue2048), (int)(recoveredValue1548));
               java.security.PublicKey recoveredValue2050 = recoveredValue2049;
               recoveredValue2046 = (java.security.PublicKey)(recoveredValue2050);
               com.spire.presentation.packages.sprddm recoveredValue2051 = com.spire.presentation.packages.sprvfg.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue2049));
               com.spire.presentation.packages.sprddm recoveredValue2052 = recoveredValue2051;
               com.spire.presentation.packages.sprlem recoveredValue2053 = ((com.spire.presentation.packages.sprddm)(recoveredValue2051)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue2054 = recoveredValue2053;
               com.spire.presentation.packages.sprco recoveredValue2055 = ((com.spire.presentation.packages.sprddm)(recoveredValue2051)).spr_u25D1_();
               com.spire.presentation.packages.sprco recoveredValue2056 = recoveredValue2055;
               recoveredValue2070 = (java.security.PublicKey)(recoveredValue2050);
      recoveredValue2071 = (com.spire.presentation.packages.sprddm)(recoveredValue2052);
      recoveredValue2072 = (com.spire.presentation.packages.sprlem)(recoveredValue2054);
      recoveredValue2073 = (com.spire.presentation.packages.sprco)(recoveredValue2056);
               break tryExitrecoveredValue2047;
            } catch (java.security.cert.CertPathValidatorException recoveredValue2058) {
               java.security.PublicKey recoveredValue2059 = recoveredValue2046;
               com.spire.presentation.packages.sprxlg recoveredValue2064 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0005A\u0017\u007f\u0010M0F\u0007[\u0007"))))));
               com.spire.presentation.packages.sprxlg recoveredValue2065 = recoveredValue2064;
               ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue2065), (int)(recoveredValue1548));
               java.lang.Object recoveredValue2066 = null;
               java.lang.Object recoveredValue2067 = null;
               java.lang.Object recoveredValue2068 = null;
               recoveredValue2070 = (java.security.PublicKey)(recoveredValue2059);
      recoveredValue2071 = (com.spire.presentation.packages.sprddm)((com.spire.presentation.packages.sprddm)(recoveredValue2066));
      recoveredValue2072 = (com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprlem)(recoveredValue2067));
      recoveredValue2073 = (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprco)(recoveredValue2068));
               break tryExitrecoveredValue2047;
            }
            }
            int recoveredValue2074 = recoveredValue1548 + (-1);
            java.security.PublicKey recoveredValue2075 = (java.security.PublicKey)(recoveredValue2070);
            javax.security.auth.x500.X500Principal recoveredValue2076 = (javax.security.auth.x500.X500Principal)(recoveredValue2045);
            java.security.cert.X509Certificate recoveredValue2077 = (java.security.cert.X509Certificate)(recoveredValue2043);
            int recoveredValue2078 = (int)(recoveredValue2074);
            int recoveredValue2079 = (int)(recoveredValue2074);
            recoveredValue1545 = recoveredValue2075;
            recoveredValue1546 = recoveredValue2076;
            recoveredValue1547 = recoveredValue2077;
            recoveredValue1548 = recoveredValue2078;
            recoveredValue1549 = recoveredValue2079;
            continue looprecoveredValue1550;
         }
      }
      }
      ((com.spire.presentation.packages.sprvfg)(this)).spr_uFE3C_ = recoveredValue748;
      ((com.spire.presentation.packages.sprvfg)(this)).spr_u2026_ = recoveredValue2080;
      return;

   }

   private void spr_u258B__u2019_() {
      java.security.cert.PKIXParameters recoveredValue0 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
      java.util.Set recoveredValue1 = ((java.security.cert.PKIXParameters)(recoveredValue0)).getInitialPolicies();
      java.util.Set recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
      int recoveredValue4 = (recoveredValue3 + 1);
      java.util.ArrayList[] recoveredValue5 = new java.util.ArrayList[recoveredValue4];
      java.util.ArrayList[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      int recoveredValue19;
      loopExitrecoveredValue8: {
looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue6.length;
         if (recoveredValue10 >= recoveredValue12) {
            recoveredValue19 = (int)(recoveredValue9);
            break loopExitrecoveredValue8;
         } else {
            java.util.ArrayList recoveredValue15 = new java.util.ArrayList();
            int recoveredValue16 = recoveredValue9 + (1);
            ((java.lang.Object[])(recoveredValue6))[recoveredValue9] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue9 = recoveredValue17;
            recoveredValue10 = recoveredValue18;
            continue looprecoveredValue11;
         }
      }
      }
      java.util.HashSet recoveredValue21 = new java.util.HashSet();
      java.util.HashSet recoveredValue22 = recoveredValue21;
      java.lang.String recoveredValue23 = "2.5.29.32.0";
      boolean recoveredValue24 = ((java.util.Set)(recoveredValue21)).add((java.lang.Object)(recoveredValue23));
      com.spire.presentation.packages.spreog recoveredValue31 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(0), (java.util.Set)(recoveredValue22), (java.security.cert.PolicyNode)(null), (java.util.Set)((new java.util.HashSet())), (java.lang.String)(("2.5.29.32.0")), (boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.spreog recoveredValue32 = recoveredValue31;
      java.util.ArrayList recoveredValue33 = recoveredValue6[0];
      boolean recoveredValue34 = ((java.util.List)(recoveredValue33)).add((java.lang.Object)(recoveredValue32));
      java.security.cert.PKIXParameters recoveredValue35 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
      boolean recoveredValue36 = ((java.security.cert.PKIXParameters)(recoveredValue35)).isExplicitPolicyRequired();
      int recoveredValue44;
      joinrecoveredValue37: {
if ((recoveredValue36 ? 1 : 0) == 0) {
         int recoveredValue38 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
         int recoveredValue39 = (recoveredValue38 + 1);
         int recoveredValue40 = recoveredValue39;
         recoveredValue44 = (int)(recoveredValue40);
         break joinrecoveredValue37;
      } else {
         int recoveredValue42 = 0;
         recoveredValue44 = (int)(recoveredValue42);
         break joinrecoveredValue37;
      }
      }
      java.security.cert.PKIXParameters recoveredValue45 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
      boolean recoveredValue46 = ((java.security.cert.PKIXParameters)(recoveredValue45)).isAnyPolicyInhibited();
      int recoveredValue54;
      joinrecoveredValue47: {
if ((recoveredValue46 ? 1 : 0) == 0) {
         int recoveredValue48 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
         int recoveredValue49 = (recoveredValue48 + 1);
         int recoveredValue50 = recoveredValue49;
         recoveredValue54 = (int)(recoveredValue50);
         break joinrecoveredValue47;
      } else {
         int recoveredValue52 = 0;
         recoveredValue54 = (int)(recoveredValue52);
         break joinrecoveredValue47;
      }
      }
      java.security.cert.PKIXParameters recoveredValue55 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
      boolean recoveredValue56 = ((java.security.cert.PKIXParameters)(recoveredValue55)).isPolicyMappingInhibited();
      int recoveredValue64;
      joinrecoveredValue57: {
if ((recoveredValue56 ? 1 : 0) == 0) {
         int recoveredValue58 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
         int recoveredValue59 = (recoveredValue58 + 1);
         int recoveredValue60 = recoveredValue59;
         recoveredValue64 = (int)(recoveredValue60);
         break joinrecoveredValue57;
      } else {
         int recoveredValue62 = 0;
         recoveredValue64 = (int)(recoveredValue62);
         break joinrecoveredValue57;
      }
      }
      java.lang.Object recoveredValue65 = null;
      java.lang.Object recoveredValue66 = null;
      try {
         java.util.List recoveredValue67 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
         int recoveredValue68 = ((java.util.List)(recoveredValue67)).size();
         int recoveredValue69 = (recoveredValue68 - 1);
         int recoveredValue70 = recoveredValue69;
         com.spire.presentation.packages.spreog recoveredValue72 = (com.spire.presentation.packages.spreog)(recoveredValue32);
         int recoveredValue73 = (int)(recoveredValue44);
         int recoveredValue74 = (int)(recoveredValue54);
         int recoveredValue75 = (int)(recoveredValue64);
         java.util.HashSet recoveredValue76 = (java.util.HashSet)((java.util.HashSet)(recoveredValue65));
         java.security.cert.X509Certificate recoveredValue77 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue66));
         int recoveredValue78 = (int)(recoveredValue70);
         int recoveredValue79 = (int)(recoveredValue69);
         com.spire.presentation.packages.spreog recoveredValue1285;
         int recoveredValue1286;
         int recoveredValue1287;
         int recoveredValue1288;
         java.util.HashSet recoveredValue1289;
         java.security.cert.X509Certificate recoveredValue1290;
         int recoveredValue1291;
         loopExitrecoveredValue71: {
   looprecoveredValue80: while (true) {
            if (recoveredValue79 < 0) {
               recoveredValue1285 = (com.spire.presentation.packages.spreog)(recoveredValue72);
   recoveredValue1286 = (int)(recoveredValue73);
   recoveredValue1287 = (int)(recoveredValue74);
   recoveredValue1288 = (int)(recoveredValue75);
   recoveredValue1289 = (java.util.HashSet)(recoveredValue76);
   recoveredValue1290 = (java.security.cert.X509Certificate)(recoveredValue77);
   recoveredValue1291 = (int)(recoveredValue78);
               break loopExitrecoveredValue71;
            } else {
               int recoveredValue82 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
               int recoveredValue83 = (recoveredValue82 - recoveredValue78);
               int recoveredValue84 = recoveredValue83;
               java.util.List recoveredValue85 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2046_;
               java.lang.Object recoveredValue86 = ((java.util.List)(recoveredValue85)).get((int)(recoveredValue78));
               java.security.cert.X509Certificate recoveredValue87 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue86));
               java.security.cert.X509Certificate recoveredValue88 = recoveredValue87;
               com.spire.presentation.packages.sprszm recoveredValue105;
               tryExitrecoveredValue89: {
         try {
                  java.lang.String recoveredValue90 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                  com.spire.presentation.packages.sprxgf recoveredValue91 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue88), (java.lang.String)(recoveredValue90));
                  com.spire.presentation.packages.sprszm recoveredValue92 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue91));
                  com.spire.presentation.packages.sprszm recoveredValue93 = recoveredValue92;
                  recoveredValue105 = (com.spire.presentation.packages.sprszm)(recoveredValue93);
                  break tryExitrecoveredValue89;
               } catch (com.spire.presentation.packages.sprglg recoveredValue95) {
                  com.spire.presentation.packages.sprxlg recoveredValue100 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bLIPO__y^HcNTST"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue101 = recoveredValue100;
                  com.spire.presentation.packages.sprvig recoveredValue104 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue101), (java.lang.Throwable)(recoveredValue95), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                  throw recoveredValue104;
               }
               }
               com.spire.presentation.packages.spreog recoveredValue997;
               java.util.HashSet recoveredValue998;
               joinrecoveredValue106: {
         if (recoveredValue105 == null) {
                  recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue72);
         recoveredValue998 = (java.util.HashSet)(recoveredValue76);
                  break joinrecoveredValue106;
               } else {
                  if (recoveredValue72 == null) {
                     recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue72);
         recoveredValue998 = (java.util.HashSet)(recoveredValue76);
                     break joinrecoveredValue106;
                  } else {
                     java.util.Enumeration recoveredValue109 = ((com.spire.presentation.packages.sprszm)(recoveredValue105)).spr_u2532__u222B_();
                     java.util.Enumeration recoveredValue110 = recoveredValue109;
                     java.util.HashSet recoveredValue112 = new java.util.HashSet();
                     java.util.HashSet recoveredValue113 = recoveredValue112;
                     loopExitrecoveredValue114: {
               looprecoveredValue115: while (true) {
                        boolean recoveredValue116 = ((java.util.Enumeration)(recoveredValue110)).hasMoreElements();
                        if ((recoveredValue116 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue114;
                        } else {
                           java.lang.Object recoveredValue118 = ((java.util.Enumeration)(recoveredValue110)).nextElement();
                           com.spire.presentation.packages.sprdcm recoveredValue119 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue118));
                           com.spire.presentation.packages.sprdcm recoveredValue120 = recoveredValue119;
                           com.spire.presentation.packages.sprlem recoveredValue121 = ((com.spire.presentation.packages.sprdcm)(recoveredValue119)).spr_u222B__u21C7_();
                           com.spire.presentation.packages.sprlem recoveredValue122 = recoveredValue121;
                           java.lang.String recoveredValue123 = "2.5.29.32.0";
                           java.lang.String recoveredValue124 = ((com.spire.presentation.packages.sprlem)(recoveredValue122)).spr_u2539__u2018_();
                           boolean recoveredValue125 = ((java.util.Set)(recoveredValue113)).add((java.lang.Object)(recoveredValue124));
                           java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprlem)(recoveredValue122)).spr_u2539__u2018_();
                           boolean recoveredValue127 = ((java.lang.String)(recoveredValue123)).equals((java.lang.Object)(recoveredValue126));
                           if ((recoveredValue127 ? 1 : 0) != 0) {
                              continue looprecoveredValue115;
                           } else {
                              java.util.Set recoveredValue143;
                              tryExitrecoveredValue128: {
                        try {
                                 com.spire.presentation.packages.sprszm recoveredValue129 = ((com.spire.presentation.packages.sprdcm)(recoveredValue120)).spr_u2527__u21AE_();
                                 java.util.Set recoveredValue130 = com.spire.presentation.packages.sprvfg.spr_u2505__u222C_((com.spire.presentation.packages.sprszm)(recoveredValue129));
                                 java.util.Set recoveredValue131 = recoveredValue130;
                                 recoveredValue143 = (java.util.Set)(recoveredValue131);
                                 break tryExitrecoveredValue128;
                              } catch (java.security.cert.CertPathValidatorException recoveredValue133) {
                                 com.spire.presentation.packages.sprxlg recoveredValue138 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[D\u001aX\u001cW\fe\u0000U\u0019]\u0013]\u0010F0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue139 = recoveredValue138;
                                 com.spire.presentation.packages.sprvig recoveredValue142 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue139), (java.lang.Throwable)(recoveredValue133), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                 throw recoveredValue142;
                              }
                              }
                              boolean recoveredValue144 = com.spire.presentation.packages.sprvfg.spr_u2505__u222D_((int)(recoveredValue84), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.sprlem)(recoveredValue122), (java.util.Set)(recoveredValue143));
                              boolean recoveredValue145 = recoveredValue144;
                              if ((recoveredValue144 ? 1 : 0) != 0) {
                                 continue looprecoveredValue115;
                              } else {
                                 com.spire.presentation.packages.sprvfg.spr_u252A__u222C_((int)(recoveredValue84), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.sprlem)(recoveredValue122), (java.util.Set)(recoveredValue143));
                                 continue looprecoveredValue115;
                              }
                           }
                        }
                     }
                     }
                     joinrecoveredValue146: {
               if (recoveredValue76 == null) {
                        
                        break joinrecoveredValue146;
                     } else {
                        java.lang.String recoveredValue148 = "2.5.29.32.0";
                        boolean recoveredValue149 = ((java.util.Set)(recoveredValue76)).contains((java.lang.Object)(recoveredValue148));
                        if ((recoveredValue149 ? 1 : 0) == 0) {
                           java.util.Iterator recoveredValue150 = ((java.util.Set)(recoveredValue76)).iterator();
                           java.util.Iterator recoveredValue151 = recoveredValue150;
                           java.util.HashSet recoveredValue153 = new java.util.HashSet();
                           java.util.HashSet recoveredValue154 = recoveredValue153;
                           looprecoveredValue155: while (true) {
                              boolean recoveredValue156 = ((java.util.Iterator)(recoveredValue151)).hasNext();
                              if ((recoveredValue156 ? 1 : 0) == 0) {
                                 java.util.HashSet recoveredValue157 = recoveredValue154;
                                 if (recoveredValue74 > 0) {
                                    java.util.Enumeration recoveredValue158 = ((com.spire.presentation.packages.sprszm)(recoveredValue105)).spr_u2532__u222B_();
                                    java.util.Enumeration recoveredValue159 = recoveredValue158;
                                    looprecoveredValue160: while (true) {
                                       boolean recoveredValue161 = ((java.util.Enumeration)(recoveredValue159)).hasMoreElements();
                                       if ((recoveredValue161 ? 1 : 0) == 0) {
                                          int recoveredValue162 = (recoveredValue84 - 1);
                                          int recoveredValue163 = recoveredValue162;
                                          com.spire.presentation.packages.spreog recoveredValue164 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                          int recoveredValue165 = (int)(recoveredValue163);
                                          int recoveredValue166 = (int)(recoveredValue162);
                                          looprecoveredValue167: while (true) {
                                             if (recoveredValue166 < 0) {
                                                java.util.Set recoveredValue168 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                                java.util.Set recoveredValue169 = recoveredValue168;
                                                if (recoveredValue168 == null) {
                                                   recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue164);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                   break joinrecoveredValue106;
                                                } else {
                                                   java.lang.String recoveredValue171 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                   boolean recoveredValue172 = ((java.util.Set)(recoveredValue169)).contains((java.lang.Object)(recoveredValue171));
                                                   boolean recoveredValue173 = recoveredValue172;
                                                   java.util.ArrayList recoveredValue174 = recoveredValue6[recoveredValue84];
                                                   java.util.ArrayList recoveredValue175 = recoveredValue174;
                                                   int recoveredValue176 = 0;
                                                   int recoveredValue177 = (int)(recoveredValue176);
                                                   int recoveredValue178 = (int)(0);
                                                   looprecoveredValue179: while (true) {
                                                      int recoveredValue180 = ((java.util.List)(recoveredValue175)).size();
                                                      if (recoveredValue178 >= recoveredValue180) {
                                                         recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue164);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                         break joinrecoveredValue106;
                                                      } else {
                                                         java.lang.Object recoveredValue182 = ((java.util.List)(recoveredValue175)).get((int)(recoveredValue177));
                                                         com.spire.presentation.packages.spreog recoveredValue183 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue182));
                                                         int recoveredValue184 = recoveredValue177 + (1);
                                                         com.spire.presentation.packages.spreog recoveredValue185 = recoveredValue183;
                                                         ((com.spire.presentation.packages.spreog)(recoveredValue183)).spr_u251E__u2031_((boolean)(recoveredValue173));
                                                         int recoveredValue186 = (int)(recoveredValue184);
                                                         int recoveredValue187 = (int)(recoveredValue184);
                                                         recoveredValue177 = recoveredValue186;
                                                         recoveredValue178 = recoveredValue187;
                                                         continue looprecoveredValue179;
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.util.ArrayList recoveredValue188 = recoveredValue6[recoveredValue165];
                                                java.util.ArrayList recoveredValue189 = recoveredValue188;
                                                int recoveredValue190 = 0;
                                                com.spire.presentation.packages.spreog recoveredValue191 = (com.spire.presentation.packages.spreog)(recoveredValue164);
                                                int recoveredValue192 = (int)(recoveredValue190);
                                                int recoveredValue193 = (int)(0);
                                                looprecoveredValue194: while (true) {
                                                   int recoveredValue195 = ((java.util.List)(recoveredValue189)).size();
                                                   if (recoveredValue193 >= recoveredValue195) {
                                                      int recoveredValue196 = recoveredValue165 + (-1);
                                                      com.spire.presentation.packages.spreog recoveredValue197 = (com.spire.presentation.packages.spreog)(recoveredValue191);
                                                      int recoveredValue198 = (int)(recoveredValue196);
                                                      int recoveredValue199 = (int)(recoveredValue196);
                                                      recoveredValue164 = recoveredValue197;
                                                      recoveredValue165 = recoveredValue198;
                                                      recoveredValue166 = recoveredValue199;
                                                      continue looprecoveredValue167;
                                                   } else {
                                                      java.lang.Object recoveredValue200 = ((java.util.List)(recoveredValue189)).get((int)(recoveredValue192));
                                                      com.spire.presentation.packages.spreog recoveredValue201 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue200));
                                                      com.spire.presentation.packages.spreog recoveredValue202 = recoveredValue201;
                                                      boolean recoveredValue203 = ((com.spire.presentation.packages.spreog)(recoveredValue201)).spr_u224B__u2030_();
                                                      if ((recoveredValue203 ? 1 : 0) != 0) {
                                                         int recoveredValue204 = recoveredValue192 + (1);
                                                         com.spire.presentation.packages.spreog recoveredValue205 = (com.spire.presentation.packages.spreog)(recoveredValue191);
                                                         int recoveredValue206 = (int)(recoveredValue204);
                                                         int recoveredValue207 = (int)(recoveredValue204);
                                                         recoveredValue191 = recoveredValue205;
                                                         recoveredValue192 = recoveredValue206;
                                                         recoveredValue193 = recoveredValue207;
                                                         continue looprecoveredValue194;
                                                      } else {
                                                         com.spire.presentation.packages.spreog recoveredValue208 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue191), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue202));
                                                         com.spire.presentation.packages.spreog recoveredValue209 = recoveredValue208;
                                                         if (recoveredValue208 != null) {
                                                            int recoveredValue210 = recoveredValue192 + (1);
                                                            com.spire.presentation.packages.spreog recoveredValue211 = (com.spire.presentation.packages.spreog)(recoveredValue209);
                                                            int recoveredValue212 = (int)(recoveredValue210);
                                                            int recoveredValue213 = (int)(recoveredValue210);
                                                            recoveredValue191 = recoveredValue211;
                                                            recoveredValue192 = recoveredValue212;
                                                            recoveredValue193 = recoveredValue213;
                                                            continue looprecoveredValue194;
                                                         } else {
                                                            int recoveredValue214 = recoveredValue165 + (-1);
                                                            com.spire.presentation.packages.spreog recoveredValue215 = (com.spire.presentation.packages.spreog)(recoveredValue209);
                                                            int recoveredValue216 = (int)(recoveredValue214);
                                                            int recoveredValue217 = (int)(recoveredValue214);
                                                            recoveredValue164 = recoveredValue215;
                                                            recoveredValue165 = recoveredValue216;
                                                            recoveredValue166 = recoveredValue217;
                                                            continue looprecoveredValue167;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          java.lang.Object recoveredValue218 = ((java.util.Enumeration)(recoveredValue159)).nextElement();
                                          com.spire.presentation.packages.sprdcm recoveredValue219 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue218));
                                          com.spire.presentation.packages.sprdcm recoveredValue220 = recoveredValue219;
                                          java.lang.String recoveredValue221 = "2.5.29.32.0";
                                          com.spire.presentation.packages.sprlem recoveredValue222 = ((com.spire.presentation.packages.sprdcm)(recoveredValue220)).spr_u222B__u21C7_();
                                          java.lang.String recoveredValue223 = ((com.spire.presentation.packages.sprlem)(recoveredValue222)).spr_u2539__u2018_();
                                          boolean recoveredValue224 = ((java.lang.String)(recoveredValue221)).equals((java.lang.Object)(recoveredValue223));
                                          if ((recoveredValue224 ? 1 : 0) == 0) {
                                             continue looprecoveredValue160;
                                          } else {
                                             java.util.Set recoveredValue240;
                                             tryExitrecoveredValue225: {
                                       try {
                                                com.spire.presentation.packages.sprszm recoveredValue226 = ((com.spire.presentation.packages.sprdcm)(recoveredValue220)).spr_u2527__u21AE_();
                                                java.util.Set recoveredValue227 = com.spire.presentation.packages.sprvfg.spr_u2505__u222C_((com.spire.presentation.packages.sprszm)(recoveredValue226));
                                                java.util.Set recoveredValue228 = recoveredValue227;
                                                recoveredValue240 = (java.util.Set)(recoveredValue228);
                                                break tryExitrecoveredValue225;
                                             } catch (java.security.cert.CertPathValidatorException recoveredValue230) {
                                                com.spire.presentation.packages.sprxlg recoveredValue235 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bLIPO__mS]JU@UCNcNTST"))))));
                                                com.spire.presentation.packages.sprxlg recoveredValue236 = recoveredValue235;
                                                com.spire.presentation.packages.sprvig recoveredValue239 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue236), (java.lang.Throwable)(recoveredValue230), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                                throw recoveredValue239;
                                             }
                                             }
                                             int recoveredValue241 = (recoveredValue84 - 1);
                                             java.util.ArrayList recoveredValue242 = recoveredValue6[recoveredValue241];
                                             java.util.ArrayList recoveredValue243 = recoveredValue242;
                                             int recoveredValue244 = 0;
                                             int recoveredValue245 = (int)(recoveredValue244);
                                             int recoveredValue246 = (int)(0);
                                             looprecoveredValue247: while (true) {
                                                int recoveredValue248 = ((java.util.List)(recoveredValue243)).size();
                                                if (recoveredValue246 >= recoveredValue248) {
                                                   int recoveredValue249 = (recoveredValue84 - 1);
                                                   int recoveredValue250 = recoveredValue249;
                                                   com.spire.presentation.packages.spreog recoveredValue251 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                                   int recoveredValue252 = (int)(recoveredValue250);
                                                   int recoveredValue253 = (int)(recoveredValue249);
                                                   looprecoveredValue254: while (true) {
                                                      if (recoveredValue253 < 0) {
                                                         java.util.Set recoveredValue255 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                                         java.util.Set recoveredValue256 = recoveredValue255;
                                                         if (recoveredValue255 == null) {
                                                            recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue251);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                            break joinrecoveredValue106;
                                                         } else {
                                                            java.lang.String recoveredValue258 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                            boolean recoveredValue259 = ((java.util.Set)(recoveredValue256)).contains((java.lang.Object)(recoveredValue258));
                                                            boolean recoveredValue260 = recoveredValue259;
                                                            java.util.ArrayList recoveredValue261 = recoveredValue6[recoveredValue84];
                                                            java.util.ArrayList recoveredValue262 = recoveredValue261;
                                                            int recoveredValue263 = 0;
                                                            int recoveredValue264 = (int)(recoveredValue263);
                                                            int recoveredValue265 = (int)(0);
                                                            looprecoveredValue266: while (true) {
                                                               int recoveredValue267 = ((java.util.List)(recoveredValue262)).size();
                                                               if (recoveredValue265 >= recoveredValue267) {
                                                                  recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue251);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                                  break joinrecoveredValue106;
                                                               } else {
                                                                  java.lang.Object recoveredValue269 = ((java.util.List)(recoveredValue262)).get((int)(recoveredValue264));
                                                                  com.spire.presentation.packages.spreog recoveredValue270 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue269));
                                                                  int recoveredValue271 = recoveredValue264 + (1);
                                                                  com.spire.presentation.packages.spreog recoveredValue272 = recoveredValue270;
                                                                  ((com.spire.presentation.packages.spreog)(recoveredValue270)).spr_u251E__u2031_((boolean)(recoveredValue260));
                                                                  int recoveredValue273 = (int)(recoveredValue271);
                                                                  int recoveredValue274 = (int)(recoveredValue271);
                                                                  recoveredValue264 = recoveredValue273;
                                                                  recoveredValue265 = recoveredValue274;
                                                                  continue looprecoveredValue266;
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         java.util.ArrayList recoveredValue275 = recoveredValue6[recoveredValue252];
                                                         java.util.ArrayList recoveredValue276 = recoveredValue275;
                                                         int recoveredValue277 = 0;
                                                         com.spire.presentation.packages.spreog recoveredValue278 = (com.spire.presentation.packages.spreog)(recoveredValue251);
                                                         int recoveredValue279 = (int)(recoveredValue277);
                                                         int recoveredValue280 = (int)(0);
                                                         looprecoveredValue281: while (true) {
                                                            int recoveredValue282 = ((java.util.List)(recoveredValue276)).size();
                                                            if (recoveredValue280 >= recoveredValue282) {
                                                               int recoveredValue283 = recoveredValue252 + (-1);
                                                               com.spire.presentation.packages.spreog recoveredValue284 = (com.spire.presentation.packages.spreog)(recoveredValue278);
                                                               int recoveredValue285 = (int)(recoveredValue283);
                                                               int recoveredValue286 = (int)(recoveredValue283);
                                                               recoveredValue251 = recoveredValue284;
                                                               recoveredValue252 = recoveredValue285;
                                                               recoveredValue253 = recoveredValue286;
                                                               continue looprecoveredValue254;
                                                            } else {
                                                               java.lang.Object recoveredValue287 = ((java.util.List)(recoveredValue276)).get((int)(recoveredValue279));
                                                               com.spire.presentation.packages.spreog recoveredValue288 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue287));
                                                               com.spire.presentation.packages.spreog recoveredValue289 = recoveredValue288;
                                                               boolean recoveredValue290 = ((com.spire.presentation.packages.spreog)(recoveredValue288)).spr_u224B__u2030_();
                                                               if ((recoveredValue290 ? 1 : 0) != 0) {
                                                                  int recoveredValue291 = recoveredValue279 + (1);
                                                                  com.spire.presentation.packages.spreog recoveredValue292 = (com.spire.presentation.packages.spreog)(recoveredValue278);
                                                                  int recoveredValue293 = (int)(recoveredValue291);
                                                                  int recoveredValue294 = (int)(recoveredValue291);
                                                                  recoveredValue278 = recoveredValue292;
                                                                  recoveredValue279 = recoveredValue293;
                                                                  recoveredValue280 = recoveredValue294;
                                                                  continue looprecoveredValue281;
                                                               } else {
                                                                  com.spire.presentation.packages.spreog recoveredValue295 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue278), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue289));
                                                                  com.spire.presentation.packages.spreog recoveredValue296 = recoveredValue295;
                                                                  if (recoveredValue295 != null) {
                                                                     int recoveredValue297 = recoveredValue279 + (1);
                                                                     com.spire.presentation.packages.spreog recoveredValue298 = (com.spire.presentation.packages.spreog)(recoveredValue296);
                                                                     int recoveredValue299 = (int)(recoveredValue297);
                                                                     int recoveredValue300 = (int)(recoveredValue297);
                                                                     recoveredValue278 = recoveredValue298;
                                                                     recoveredValue279 = recoveredValue299;
                                                                     recoveredValue280 = recoveredValue300;
                                                                     continue looprecoveredValue281;
                                                                  } else {
                                                                     int recoveredValue301 = recoveredValue252 + (-1);
                                                                     com.spire.presentation.packages.spreog recoveredValue302 = (com.spire.presentation.packages.spreog)(recoveredValue296);
                                                                     int recoveredValue303 = (int)(recoveredValue301);
                                                                     int recoveredValue304 = (int)(recoveredValue301);
                                                                     recoveredValue251 = recoveredValue302;
                                                                     recoveredValue252 = recoveredValue303;
                                                                     recoveredValue253 = recoveredValue304;
                                                                     continue looprecoveredValue254;
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   java.lang.Object recoveredValue305 = ((java.util.List)(recoveredValue243)).get((int)(recoveredValue245));
                                                   com.spire.presentation.packages.spreog recoveredValue306 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue305));
                                                   com.spire.presentation.packages.spreog recoveredValue307 = recoveredValue306;
                                                   java.util.Set recoveredValue308 = ((com.spire.presentation.packages.spreog)(recoveredValue306)).getExpectedPolicies();
                                                   java.util.Iterator recoveredValue309 = ((java.util.Set)(recoveredValue308)).iterator();
                                                   java.util.Iterator recoveredValue310 = recoveredValue309;
                                                   looprecoveredValue311: while (true) {
                                                      boolean recoveredValue312 = ((java.util.Iterator)(recoveredValue310)).hasNext();
                                                      if ((recoveredValue312 ? 1 : 0) == 0) {
                                                         int recoveredValue313 = recoveredValue245 + (1);
                                                         int recoveredValue314 = (int)(recoveredValue313);
                                                         int recoveredValue315 = (int)(recoveredValue313);
                                                         recoveredValue245 = recoveredValue314;
                                                         recoveredValue246 = recoveredValue315;
                                                         continue looprecoveredValue247;
                                                      } else {
                                                         java.lang.Object recoveredValue316 = ((java.util.Iterator)(recoveredValue310)).next();
                                                         java.lang.Object recoveredValue317 = recoveredValue316;
                                                         boolean recoveredValue318 = ((java.lang.Object)(recoveredValue316) instanceof java.lang.String);
                                                         if ((recoveredValue318 ? 1 : 0) == 0) {
                                                            boolean recoveredValue319 = ((java.lang.Object)(recoveredValue317) instanceof com.spire.presentation.packages.sprlem);
                                                            if ((recoveredValue319 ? 1 : 0) == 0) {
                                                               continue looprecoveredValue311;
                                                            } else {
                                                               com.spire.presentation.packages.sprlem recoveredValue320 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue317));
                                                               java.lang.String recoveredValue321 = ((com.spire.presentation.packages.sprlem)(recoveredValue320)).spr_u2539__u2018_();
                                                               java.lang.String recoveredValue322 = recoveredValue321;
                                                               int recoveredValue323 = 0;
                                                               java.util.Iterator recoveredValue324 = ((com.spire.presentation.packages.spreog)(recoveredValue307)).getChildren();
                                                               java.util.Iterator recoveredValue325 = recoveredValue324;
                                                               int recoveredValue326 = (int)(recoveredValue323);
                                                               looprecoveredValue327: while (true) {
                                                                  boolean recoveredValue328 = ((java.util.Iterator)(recoveredValue325)).hasNext();
                                                                  if ((recoveredValue328 ? 1 : 0) == 0) {
                                                                     if (recoveredValue326 != 0) {
                                                                        continue looprecoveredValue311;
                                                                     } else {
                                                                        java.util.HashSet recoveredValue330 = new java.util.HashSet();
                                                                        java.util.HashSet recoveredValue331 = recoveredValue330;
                                                                        boolean recoveredValue332 = ((java.util.Set)(recoveredValue330)).add((java.lang.Object)(recoveredValue322));
                                                                        com.spire.presentation.packages.spreog recoveredValue336 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue331), (java.security.cert.PolicyNode)(recoveredValue307), (java.util.Set)(recoveredValue240), (java.lang.String)(recoveredValue322), (boolean)(((0 & 1) != 0)));
                                                                        com.spire.presentation.packages.spreog recoveredValue337 = recoveredValue336;
                                                                        ((com.spire.presentation.packages.spreog)(recoveredValue307)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue337));
                                                                        java.util.ArrayList recoveredValue338 = recoveredValue6[recoveredValue84];
                                                                        boolean recoveredValue339 = ((java.util.List)(recoveredValue338)).add((java.lang.Object)(recoveredValue337));
                                                                        continue looprecoveredValue311;
                                                                     }
                                                                  } else {
                                                                     java.lang.Object recoveredValue340 = ((java.util.Iterator)(recoveredValue325)).next();
                                                                     com.spire.presentation.packages.spreog recoveredValue341 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue340));
                                                                     com.spire.presentation.packages.spreog recoveredValue342 = recoveredValue341;
                                                                     java.lang.String recoveredValue343 = ((com.spire.presentation.packages.spreog)(recoveredValue342)).getValidPolicy();
                                                                     boolean recoveredValue344 = ((java.lang.String)(recoveredValue322)).equals((java.lang.Object)(recoveredValue343));
                                                                     if ((recoveredValue344 ? 1 : 0) == 0) {
                                                                        int recoveredValue345 = (int)(recoveredValue326);
                                                                        recoveredValue326 = recoveredValue345;
                                                                        continue looprecoveredValue327;
                                                                     } else {
                                                                        int recoveredValue346 = 1;
                                                                        int recoveredValue347 = (int)(recoveredValue346);
                                                                        recoveredValue326 = recoveredValue347;
                                                                        continue looprecoveredValue327;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            java.lang.String recoveredValue348 = (java.lang.String)((java.lang.Object)(recoveredValue317));
                                                            java.lang.String recoveredValue349 = recoveredValue348;
                                                            int recoveredValue350 = 0;
                                                            java.util.Iterator recoveredValue351 = ((com.spire.presentation.packages.spreog)(recoveredValue307)).getChildren();
                                                            java.util.Iterator recoveredValue352 = recoveredValue351;
                                                            int recoveredValue353 = (int)(recoveredValue350);
                                                            looprecoveredValue354: while (true) {
                                                               boolean recoveredValue355 = ((java.util.Iterator)(recoveredValue352)).hasNext();
                                                               if ((recoveredValue355 ? 1 : 0) == 0) {
                                                                  if (recoveredValue353 != 0) {
                                                                     continue looprecoveredValue311;
                                                                  } else {
                                                                     java.util.HashSet recoveredValue357 = new java.util.HashSet();
                                                                     java.util.HashSet recoveredValue358 = recoveredValue357;
                                                                     boolean recoveredValue359 = ((java.util.Set)(recoveredValue357)).add((java.lang.Object)(recoveredValue349));
                                                                     com.spire.presentation.packages.spreog recoveredValue363 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue358), (java.security.cert.PolicyNode)(recoveredValue307), (java.util.Set)(recoveredValue240), (java.lang.String)(recoveredValue349), (boolean)(((0 & 1) != 0)));
                                                                     com.spire.presentation.packages.spreog recoveredValue364 = recoveredValue363;
                                                                     ((com.spire.presentation.packages.spreog)(recoveredValue307)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue364));
                                                                     java.util.ArrayList recoveredValue365 = recoveredValue6[recoveredValue84];
                                                                     boolean recoveredValue366 = ((java.util.List)(recoveredValue365)).add((java.lang.Object)(recoveredValue364));
                                                                     continue looprecoveredValue311;
                                                                  }
                                                               } else {
                                                                  java.lang.Object recoveredValue367 = ((java.util.Iterator)(recoveredValue352)).next();
                                                                  com.spire.presentation.packages.spreog recoveredValue368 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue367));
                                                                  com.spire.presentation.packages.spreog recoveredValue369 = recoveredValue368;
                                                                  java.lang.String recoveredValue370 = ((com.spire.presentation.packages.spreog)(recoveredValue369)).getValidPolicy();
                                                                  boolean recoveredValue371 = ((java.lang.String)(recoveredValue349)).equals((java.lang.Object)(recoveredValue370));
                                                                  if ((recoveredValue371 ? 1 : 0) == 0) {
                                                                     int recoveredValue372 = (int)(recoveredValue353);
                                                                     recoveredValue353 = recoveredValue372;
                                                                     continue looprecoveredValue354;
                                                                  } else {
                                                                     int recoveredValue373 = 1;
                                                                     int recoveredValue374 = (int)(recoveredValue373);
                                                                     recoveredValue353 = recoveredValue374;
                                                                     continue looprecoveredValue354;
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue375 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
                                    if (recoveredValue84 >= recoveredValue375) {
                                       int recoveredValue376 = (recoveredValue84 - 1);
                                       int recoveredValue377 = recoveredValue376;
                                       com.spire.presentation.packages.spreog recoveredValue378 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                       int recoveredValue379 = (int)(recoveredValue377);
                                       int recoveredValue380 = (int)(recoveredValue376);
                                       looprecoveredValue381: while (true) {
                                          if (recoveredValue380 < 0) {
                                             java.util.Set recoveredValue382 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                             java.util.Set recoveredValue383 = recoveredValue382;
                                             if (recoveredValue382 == null) {
                                                recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue378);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                break joinrecoveredValue106;
                                             } else {
                                                java.lang.String recoveredValue385 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                boolean recoveredValue386 = ((java.util.Set)(recoveredValue383)).contains((java.lang.Object)(recoveredValue385));
                                                boolean recoveredValue387 = recoveredValue386;
                                                java.util.ArrayList recoveredValue388 = recoveredValue6[recoveredValue84];
                                                java.util.ArrayList recoveredValue389 = recoveredValue388;
                                                int recoveredValue390 = 0;
                                                int recoveredValue391 = (int)(recoveredValue390);
                                                int recoveredValue392 = (int)(0);
                                                looprecoveredValue393: while (true) {
                                                   int recoveredValue394 = ((java.util.List)(recoveredValue389)).size();
                                                   if (recoveredValue392 >= recoveredValue394) {
                                                      recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue378);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                      break joinrecoveredValue106;
                                                   } else {
                                                      java.lang.Object recoveredValue396 = ((java.util.List)(recoveredValue389)).get((int)(recoveredValue391));
                                                      com.spire.presentation.packages.spreog recoveredValue397 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue396));
                                                      int recoveredValue398 = recoveredValue391 + (1);
                                                      com.spire.presentation.packages.spreog recoveredValue399 = recoveredValue397;
                                                      ((com.spire.presentation.packages.spreog)(recoveredValue397)).spr_u251E__u2031_((boolean)(recoveredValue387));
                                                      int recoveredValue400 = (int)(recoveredValue398);
                                                      int recoveredValue401 = (int)(recoveredValue398);
                                                      recoveredValue391 = recoveredValue400;
                                                      recoveredValue392 = recoveredValue401;
                                                      continue looprecoveredValue393;
                                                   }
                                                }
                                             }
                                          } else {
                                             java.util.ArrayList recoveredValue402 = recoveredValue6[recoveredValue379];
                                             java.util.ArrayList recoveredValue403 = recoveredValue402;
                                             int recoveredValue404 = 0;
                                             com.spire.presentation.packages.spreog recoveredValue405 = (com.spire.presentation.packages.spreog)(recoveredValue378);
                                             int recoveredValue406 = (int)(recoveredValue404);
                                             int recoveredValue407 = (int)(0);
                                             looprecoveredValue408: while (true) {
                                                int recoveredValue409 = ((java.util.List)(recoveredValue403)).size();
                                                if (recoveredValue407 >= recoveredValue409) {
                                                   int recoveredValue410 = recoveredValue379 + (-1);
                                                   com.spire.presentation.packages.spreog recoveredValue411 = (com.spire.presentation.packages.spreog)(recoveredValue405);
                                                   int recoveredValue412 = (int)(recoveredValue410);
                                                   int recoveredValue413 = (int)(recoveredValue410);
                                                   recoveredValue378 = recoveredValue411;
                                                   recoveredValue379 = recoveredValue412;
                                                   recoveredValue380 = recoveredValue413;
                                                   continue looprecoveredValue381;
                                                } else {
                                                   java.lang.Object recoveredValue414 = ((java.util.List)(recoveredValue403)).get((int)(recoveredValue406));
                                                   com.spire.presentation.packages.spreog recoveredValue415 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue414));
                                                   com.spire.presentation.packages.spreog recoveredValue416 = recoveredValue415;
                                                   boolean recoveredValue417 = ((com.spire.presentation.packages.spreog)(recoveredValue415)).spr_u224B__u2030_();
                                                   if ((recoveredValue417 ? 1 : 0) != 0) {
                                                      int recoveredValue418 = recoveredValue406 + (1);
                                                      com.spire.presentation.packages.spreog recoveredValue419 = (com.spire.presentation.packages.spreog)(recoveredValue405);
                                                      int recoveredValue420 = (int)(recoveredValue418);
                                                      int recoveredValue421 = (int)(recoveredValue418);
                                                      recoveredValue405 = recoveredValue419;
                                                      recoveredValue406 = recoveredValue420;
                                                      recoveredValue407 = recoveredValue421;
                                                      continue looprecoveredValue408;
                                                   } else {
                                                      com.spire.presentation.packages.spreog recoveredValue422 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue405), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue416));
                                                      com.spire.presentation.packages.spreog recoveredValue423 = recoveredValue422;
                                                      if (recoveredValue422 != null) {
                                                         int recoveredValue424 = recoveredValue406 + (1);
                                                         com.spire.presentation.packages.spreog recoveredValue425 = (com.spire.presentation.packages.spreog)(recoveredValue423);
                                                         int recoveredValue426 = (int)(recoveredValue424);
                                                         int recoveredValue427 = (int)(recoveredValue424);
                                                         recoveredValue405 = recoveredValue425;
                                                         recoveredValue406 = recoveredValue426;
                                                         recoveredValue407 = recoveredValue427;
                                                         continue looprecoveredValue408;
                                                      } else {
                                                         int recoveredValue428 = recoveredValue379 + (-1);
                                                         com.spire.presentation.packages.spreog recoveredValue429 = (com.spire.presentation.packages.spreog)(recoveredValue423);
                                                         int recoveredValue430 = (int)(recoveredValue428);
                                                         int recoveredValue431 = (int)(recoveredValue428);
                                                         recoveredValue378 = recoveredValue429;
                                                         recoveredValue379 = recoveredValue430;
                                                         recoveredValue380 = recoveredValue431;
                                                         continue looprecoveredValue381;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       boolean recoveredValue432 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue88));
                                       if ((recoveredValue432 ? 1 : 0) == 0) {
                                          int recoveredValue433 = (recoveredValue84 - 1);
                                          int recoveredValue434 = recoveredValue433;
                                          com.spire.presentation.packages.spreog recoveredValue435 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                          int recoveredValue436 = (int)(recoveredValue434);
                                          int recoveredValue437 = (int)(recoveredValue433);
                                          looprecoveredValue438: while (true) {
                                             if (recoveredValue437 < 0) {
                                                java.util.Set recoveredValue439 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                                java.util.Set recoveredValue440 = recoveredValue439;
                                                if (recoveredValue439 == null) {
                                                   recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue435);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                   break joinrecoveredValue106;
                                                } else {
                                                   java.lang.String recoveredValue442 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                   boolean recoveredValue443 = ((java.util.Set)(recoveredValue440)).contains((java.lang.Object)(recoveredValue442));
                                                   boolean recoveredValue444 = recoveredValue443;
                                                   java.util.ArrayList recoveredValue445 = recoveredValue6[recoveredValue84];
                                                   java.util.ArrayList recoveredValue446 = recoveredValue445;
                                                   int recoveredValue447 = 0;
                                                   int recoveredValue448 = (int)(recoveredValue447);
                                                   int recoveredValue449 = (int)(0);
                                                   looprecoveredValue450: while (true) {
                                                      int recoveredValue451 = ((java.util.List)(recoveredValue446)).size();
                                                      if (recoveredValue449 >= recoveredValue451) {
                                                         recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue435);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                         break joinrecoveredValue106;
                                                      } else {
                                                         java.lang.Object recoveredValue453 = ((java.util.List)(recoveredValue446)).get((int)(recoveredValue448));
                                                         com.spire.presentation.packages.spreog recoveredValue454 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue453));
                                                         int recoveredValue455 = recoveredValue448 + (1);
                                                         com.spire.presentation.packages.spreog recoveredValue456 = recoveredValue454;
                                                         ((com.spire.presentation.packages.spreog)(recoveredValue454)).spr_u251E__u2031_((boolean)(recoveredValue444));
                                                         int recoveredValue457 = (int)(recoveredValue455);
                                                         int recoveredValue458 = (int)(recoveredValue455);
                                                         recoveredValue448 = recoveredValue457;
                                                         recoveredValue449 = recoveredValue458;
                                                         continue looprecoveredValue450;
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.util.ArrayList recoveredValue459 = recoveredValue6[recoveredValue436];
                                                java.util.ArrayList recoveredValue460 = recoveredValue459;
                                                int recoveredValue461 = 0;
                                                com.spire.presentation.packages.spreog recoveredValue462 = (com.spire.presentation.packages.spreog)(recoveredValue435);
                                                int recoveredValue463 = (int)(recoveredValue461);
                                                int recoveredValue464 = (int)(0);
                                                looprecoveredValue465: while (true) {
                                                   int recoveredValue466 = ((java.util.List)(recoveredValue460)).size();
                                                   if (recoveredValue464 >= recoveredValue466) {
                                                      int recoveredValue467 = recoveredValue436 + (-1);
                                                      com.spire.presentation.packages.spreog recoveredValue468 = (com.spire.presentation.packages.spreog)(recoveredValue462);
                                                      int recoveredValue469 = (int)(recoveredValue467);
                                                      int recoveredValue470 = (int)(recoveredValue467);
                                                      recoveredValue435 = recoveredValue468;
                                                      recoveredValue436 = recoveredValue469;
                                                      recoveredValue437 = recoveredValue470;
                                                      continue looprecoveredValue438;
                                                   } else {
                                                      java.lang.Object recoveredValue471 = ((java.util.List)(recoveredValue460)).get((int)(recoveredValue463));
                                                      com.spire.presentation.packages.spreog recoveredValue472 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue471));
                                                      com.spire.presentation.packages.spreog recoveredValue473 = recoveredValue472;
                                                      boolean recoveredValue474 = ((com.spire.presentation.packages.spreog)(recoveredValue472)).spr_u224B__u2030_();
                                                      if ((recoveredValue474 ? 1 : 0) != 0) {
                                                         int recoveredValue475 = recoveredValue463 + (1);
                                                         com.spire.presentation.packages.spreog recoveredValue476 = (com.spire.presentation.packages.spreog)(recoveredValue462);
                                                         int recoveredValue477 = (int)(recoveredValue475);
                                                         int recoveredValue478 = (int)(recoveredValue475);
                                                         recoveredValue462 = recoveredValue476;
                                                         recoveredValue463 = recoveredValue477;
                                                         recoveredValue464 = recoveredValue478;
                                                         continue looprecoveredValue465;
                                                      } else {
                                                         com.spire.presentation.packages.spreog recoveredValue479 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue462), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue473));
                                                         com.spire.presentation.packages.spreog recoveredValue480 = recoveredValue479;
                                                         if (recoveredValue479 != null) {
                                                            int recoveredValue481 = recoveredValue463 + (1);
                                                            com.spire.presentation.packages.spreog recoveredValue482 = (com.spire.presentation.packages.spreog)(recoveredValue480);
                                                            int recoveredValue483 = (int)(recoveredValue481);
                                                            int recoveredValue484 = (int)(recoveredValue481);
                                                            recoveredValue462 = recoveredValue482;
                                                            recoveredValue463 = recoveredValue483;
                                                            recoveredValue464 = recoveredValue484;
                                                            continue looprecoveredValue465;
                                                         } else {
                                                            int recoveredValue485 = recoveredValue436 + (-1);
                                                            com.spire.presentation.packages.spreog recoveredValue486 = (com.spire.presentation.packages.spreog)(recoveredValue480);
                                                            int recoveredValue487 = (int)(recoveredValue485);
                                                            int recoveredValue488 = (int)(recoveredValue485);
                                                            recoveredValue435 = recoveredValue486;
                                                            recoveredValue436 = recoveredValue487;
                                                            recoveredValue437 = recoveredValue488;
                                                            continue looprecoveredValue438;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          java.util.Enumeration recoveredValue489 = ((com.spire.presentation.packages.sprszm)(recoveredValue105)).spr_u2532__u222B_();
                                          java.util.Enumeration recoveredValue490 = recoveredValue489;
                                          looprecoveredValue491: while (true) {
                                             boolean recoveredValue492 = ((java.util.Enumeration)(recoveredValue490)).hasMoreElements();
                                             if ((recoveredValue492 ? 1 : 0) == 0) {
                                                int recoveredValue493 = (recoveredValue84 - 1);
                                                int recoveredValue494 = recoveredValue493;
                                                com.spire.presentation.packages.spreog recoveredValue495 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                                int recoveredValue496 = (int)(recoveredValue494);
                                                int recoveredValue497 = (int)(recoveredValue493);
                                                looprecoveredValue498: while (true) {
                                                   if (recoveredValue497 < 0) {
                                                      java.util.Set recoveredValue499 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                                      java.util.Set recoveredValue500 = recoveredValue499;
                                                      if (recoveredValue499 == null) {
                                                         recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue495);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                         break joinrecoveredValue106;
                                                      } else {
                                                         java.lang.String recoveredValue502 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                         boolean recoveredValue503 = ((java.util.Set)(recoveredValue500)).contains((java.lang.Object)(recoveredValue502));
                                                         boolean recoveredValue504 = recoveredValue503;
                                                         java.util.ArrayList recoveredValue505 = recoveredValue6[recoveredValue84];
                                                         java.util.ArrayList recoveredValue506 = recoveredValue505;
                                                         int recoveredValue507 = 0;
                                                         int recoveredValue508 = (int)(recoveredValue507);
                                                         int recoveredValue509 = (int)(0);
                                                         looprecoveredValue510: while (true) {
                                                            int recoveredValue511 = ((java.util.List)(recoveredValue506)).size();
                                                            if (recoveredValue509 >= recoveredValue511) {
                                                               recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue495);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                               break joinrecoveredValue106;
                                                            } else {
                                                               java.lang.Object recoveredValue513 = ((java.util.List)(recoveredValue506)).get((int)(recoveredValue508));
                                                               com.spire.presentation.packages.spreog recoveredValue514 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue513));
                                                               int recoveredValue515 = recoveredValue508 + (1);
                                                               com.spire.presentation.packages.spreog recoveredValue516 = recoveredValue514;
                                                               ((com.spire.presentation.packages.spreog)(recoveredValue514)).spr_u251E__u2031_((boolean)(recoveredValue504));
                                                               int recoveredValue517 = (int)(recoveredValue515);
                                                               int recoveredValue518 = (int)(recoveredValue515);
                                                               recoveredValue508 = recoveredValue517;
                                                               recoveredValue509 = recoveredValue518;
                                                               continue looprecoveredValue510;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      java.util.ArrayList recoveredValue519 = recoveredValue6[recoveredValue496];
                                                      java.util.ArrayList recoveredValue520 = recoveredValue519;
                                                      int recoveredValue521 = 0;
                                                      com.spire.presentation.packages.spreog recoveredValue522 = (com.spire.presentation.packages.spreog)(recoveredValue495);
                                                      int recoveredValue523 = (int)(recoveredValue521);
                                                      int recoveredValue524 = (int)(0);
                                                      looprecoveredValue525: while (true) {
                                                         int recoveredValue526 = ((java.util.List)(recoveredValue520)).size();
                                                         if (recoveredValue524 >= recoveredValue526) {
                                                            int recoveredValue527 = recoveredValue496 + (-1);
                                                            com.spire.presentation.packages.spreog recoveredValue528 = (com.spire.presentation.packages.spreog)(recoveredValue522);
                                                            int recoveredValue529 = (int)(recoveredValue527);
                                                            int recoveredValue530 = (int)(recoveredValue527);
                                                            recoveredValue495 = recoveredValue528;
                                                            recoveredValue496 = recoveredValue529;
                                                            recoveredValue497 = recoveredValue530;
                                                            continue looprecoveredValue498;
                                                         } else {
                                                            java.lang.Object recoveredValue531 = ((java.util.List)(recoveredValue520)).get((int)(recoveredValue523));
                                                            com.spire.presentation.packages.spreog recoveredValue532 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue531));
                                                            com.spire.presentation.packages.spreog recoveredValue533 = recoveredValue532;
                                                            boolean recoveredValue534 = ((com.spire.presentation.packages.spreog)(recoveredValue532)).spr_u224B__u2030_();
                                                            if ((recoveredValue534 ? 1 : 0) != 0) {
                                                               int recoveredValue535 = recoveredValue523 + (1);
                                                               com.spire.presentation.packages.spreog recoveredValue536 = (com.spire.presentation.packages.spreog)(recoveredValue522);
                                                               int recoveredValue537 = (int)(recoveredValue535);
                                                               int recoveredValue538 = (int)(recoveredValue535);
                                                               recoveredValue522 = recoveredValue536;
                                                               recoveredValue523 = recoveredValue537;
                                                               recoveredValue524 = recoveredValue538;
                                                               continue looprecoveredValue525;
                                                            } else {
                                                               com.spire.presentation.packages.spreog recoveredValue539 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue522), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue533));
                                                               com.spire.presentation.packages.spreog recoveredValue540 = recoveredValue539;
                                                               if (recoveredValue539 != null) {
                                                                  int recoveredValue541 = recoveredValue523 + (1);
                                                                  com.spire.presentation.packages.spreog recoveredValue542 = (com.spire.presentation.packages.spreog)(recoveredValue540);
                                                                  int recoveredValue543 = (int)(recoveredValue541);
                                                                  int recoveredValue544 = (int)(recoveredValue541);
                                                                  recoveredValue522 = recoveredValue542;
                                                                  recoveredValue523 = recoveredValue543;
                                                                  recoveredValue524 = recoveredValue544;
                                                                  continue looprecoveredValue525;
                                                               } else {
                                                                  int recoveredValue545 = recoveredValue496 + (-1);
                                                                  com.spire.presentation.packages.spreog recoveredValue546 = (com.spire.presentation.packages.spreog)(recoveredValue540);
                                                                  int recoveredValue547 = (int)(recoveredValue545);
                                                                  int recoveredValue548 = (int)(recoveredValue545);
                                                                  recoveredValue495 = recoveredValue546;
                                                                  recoveredValue496 = recoveredValue547;
                                                                  recoveredValue497 = recoveredValue548;
                                                                  continue looprecoveredValue498;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.lang.Object recoveredValue549 = ((java.util.Enumeration)(recoveredValue490)).nextElement();
                                                com.spire.presentation.packages.sprdcm recoveredValue550 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue549));
                                                com.spire.presentation.packages.sprdcm recoveredValue551 = recoveredValue550;
                                                java.lang.String recoveredValue552 = "2.5.29.32.0";
                                                com.spire.presentation.packages.sprlem recoveredValue553 = ((com.spire.presentation.packages.sprdcm)(recoveredValue551)).spr_u222B__u21C7_();
                                                java.lang.String recoveredValue554 = ((com.spire.presentation.packages.sprlem)(recoveredValue553)).spr_u2539__u2018_();
                                                boolean recoveredValue555 = ((java.lang.String)(recoveredValue552)).equals((java.lang.Object)(recoveredValue554));
                                                if ((recoveredValue555 ? 1 : 0) == 0) {
                                                   continue looprecoveredValue491;
                                                } else {
                                                   java.util.Set recoveredValue571;
                                                   tryExitrecoveredValue556: {
                                             try {
                                                      com.spire.presentation.packages.sprszm recoveredValue557 = ((com.spire.presentation.packages.sprdcm)(recoveredValue551)).spr_u2527__u21AE_();
                                                      java.util.Set recoveredValue558 = com.spire.presentation.packages.sprvfg.spr_u2505__u222C_((com.spire.presentation.packages.sprszm)(recoveredValue557));
                                                      java.util.Set recoveredValue559 = recoveredValue558;
                                                      recoveredValue571 = (java.util.Set)(recoveredValue559);
                                                      break tryExitrecoveredValue556;
                                                   } catch (java.security.cert.CertPathValidatorException recoveredValue561) {
                                                      com.spire.presentation.packages.sprxlg recoveredValue566 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bLIPO__mS]JU@UCNcNTST"))))));
                                                      com.spire.presentation.packages.sprxlg recoveredValue567 = recoveredValue566;
                                                      com.spire.presentation.packages.sprvig recoveredValue570 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue567), (java.lang.Throwable)(recoveredValue561), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                                      throw recoveredValue570;
                                                   }
                                                   }
                                                   int recoveredValue572 = (recoveredValue84 - 1);
                                                   java.util.ArrayList recoveredValue573 = recoveredValue6[recoveredValue572];
                                                   java.util.ArrayList recoveredValue574 = recoveredValue573;
                                                   int recoveredValue575 = 0;
                                                   int recoveredValue576 = (int)(recoveredValue575);
                                                   int recoveredValue577 = (int)(0);
                                                   looprecoveredValue578: while (true) {
                                                      int recoveredValue579 = ((java.util.List)(recoveredValue574)).size();
                                                      if (recoveredValue577 >= recoveredValue579) {
                                                         int recoveredValue580 = (recoveredValue84 - 1);
                                                         int recoveredValue581 = recoveredValue580;
                                                         com.spire.presentation.packages.spreog recoveredValue582 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                                                         int recoveredValue583 = (int)(recoveredValue581);
                                                         int recoveredValue584 = (int)(recoveredValue580);
                                                         looprecoveredValue585: while (true) {
                                                            if (recoveredValue584 < 0) {
                                                               java.util.Set recoveredValue586 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                                               java.util.Set recoveredValue587 = recoveredValue586;
                                                               if (recoveredValue586 == null) {
                                                                  recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue582);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                                  break joinrecoveredValue106;
                                                               } else {
                                                                  java.lang.String recoveredValue589 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                                                  boolean recoveredValue590 = ((java.util.Set)(recoveredValue587)).contains((java.lang.Object)(recoveredValue589));
                                                                  boolean recoveredValue591 = recoveredValue590;
                                                                  java.util.ArrayList recoveredValue592 = recoveredValue6[recoveredValue84];
                                                                  java.util.ArrayList recoveredValue593 = recoveredValue592;
                                                                  int recoveredValue594 = 0;
                                                                  int recoveredValue595 = (int)(recoveredValue594);
                                                                  int recoveredValue596 = (int)(0);
                                                                  looprecoveredValue597: while (true) {
                                                                     int recoveredValue598 = ((java.util.List)(recoveredValue593)).size();
                                                                     if (recoveredValue596 >= recoveredValue598) {
                                                                        recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue582);
         recoveredValue998 = (java.util.HashSet)(recoveredValue157);
                                                                        break joinrecoveredValue106;
                                                                     } else {
                                                                        java.lang.Object recoveredValue600 = ((java.util.List)(recoveredValue593)).get((int)(recoveredValue595));
                                                                        com.spire.presentation.packages.spreog recoveredValue601 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue600));
                                                                        int recoveredValue602 = recoveredValue595 + (1);
                                                                        com.spire.presentation.packages.spreog recoveredValue603 = recoveredValue601;
                                                                        ((com.spire.presentation.packages.spreog)(recoveredValue601)).spr_u251E__u2031_((boolean)(recoveredValue591));
                                                                        int recoveredValue604 = (int)(recoveredValue602);
                                                                        int recoveredValue605 = (int)(recoveredValue602);
                                                                        recoveredValue595 = recoveredValue604;
                                                                        recoveredValue596 = recoveredValue605;
                                                                        continue looprecoveredValue597;
                                                                     }
                                                                  }
                                                               }
                                                            } else {
                                                               java.util.ArrayList recoveredValue606 = recoveredValue6[recoveredValue583];
                                                               java.util.ArrayList recoveredValue607 = recoveredValue606;
                                                               int recoveredValue608 = 0;
                                                               com.spire.presentation.packages.spreog recoveredValue609 = (com.spire.presentation.packages.spreog)(recoveredValue582);
                                                               int recoveredValue610 = (int)(recoveredValue608);
                                                               int recoveredValue611 = (int)(0);
                                                               looprecoveredValue612: while (true) {
                                                                  int recoveredValue613 = ((java.util.List)(recoveredValue607)).size();
                                                                  if (recoveredValue611 >= recoveredValue613) {
                                                                     int recoveredValue614 = recoveredValue583 + (-1);
                                                                     com.spire.presentation.packages.spreog recoveredValue615 = (com.spire.presentation.packages.spreog)(recoveredValue609);
                                                                     int recoveredValue616 = (int)(recoveredValue614);
                                                                     int recoveredValue617 = (int)(recoveredValue614);
                                                                     recoveredValue582 = recoveredValue615;
                                                                     recoveredValue583 = recoveredValue616;
                                                                     recoveredValue584 = recoveredValue617;
                                                                     continue looprecoveredValue585;
                                                                  } else {
                                                                     java.lang.Object recoveredValue618 = ((java.util.List)(recoveredValue607)).get((int)(recoveredValue610));
                                                                     com.spire.presentation.packages.spreog recoveredValue619 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue618));
                                                                     com.spire.presentation.packages.spreog recoveredValue620 = recoveredValue619;
                                                                     boolean recoveredValue621 = ((com.spire.presentation.packages.spreog)(recoveredValue619)).spr_u224B__u2030_();
                                                                     if ((recoveredValue621 ? 1 : 0) != 0) {
                                                                        int recoveredValue622 = recoveredValue610 + (1);
                                                                        com.spire.presentation.packages.spreog recoveredValue623 = (com.spire.presentation.packages.spreog)(recoveredValue609);
                                                                        int recoveredValue624 = (int)(recoveredValue622);
                                                                        int recoveredValue625 = (int)(recoveredValue622);
                                                                        recoveredValue609 = recoveredValue623;
                                                                        recoveredValue610 = recoveredValue624;
                                                                        recoveredValue611 = recoveredValue625;
                                                                        continue looprecoveredValue612;
                                                                     } else {
                                                                        com.spire.presentation.packages.spreog recoveredValue626 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue609), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue620));
                                                                        com.spire.presentation.packages.spreog recoveredValue627 = recoveredValue626;
                                                                        if (recoveredValue626 != null) {
                                                                           int recoveredValue628 = recoveredValue610 + (1);
                                                                           com.spire.presentation.packages.spreog recoveredValue629 = (com.spire.presentation.packages.spreog)(recoveredValue627);
                                                                           int recoveredValue630 = (int)(recoveredValue628);
                                                                           int recoveredValue631 = (int)(recoveredValue628);
                                                                           recoveredValue609 = recoveredValue629;
                                                                           recoveredValue610 = recoveredValue630;
                                                                           recoveredValue611 = recoveredValue631;
                                                                           continue looprecoveredValue612;
                                                                        } else {
                                                                           int recoveredValue632 = recoveredValue583 + (-1);
                                                                           com.spire.presentation.packages.spreog recoveredValue633 = (com.spire.presentation.packages.spreog)(recoveredValue627);
                                                                           int recoveredValue634 = (int)(recoveredValue632);
                                                                           int recoveredValue635 = (int)(recoveredValue632);
                                                                           recoveredValue582 = recoveredValue633;
                                                                           recoveredValue583 = recoveredValue634;
                                                                           recoveredValue584 = recoveredValue635;
                                                                           continue looprecoveredValue585;
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         java.lang.Object recoveredValue636 = ((java.util.List)(recoveredValue574)).get((int)(recoveredValue576));
                                                         com.spire.presentation.packages.spreog recoveredValue637 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue636));
                                                         com.spire.presentation.packages.spreog recoveredValue638 = recoveredValue637;
                                                         java.util.Set recoveredValue639 = ((com.spire.presentation.packages.spreog)(recoveredValue637)).getExpectedPolicies();
                                                         java.util.Iterator recoveredValue640 = ((java.util.Set)(recoveredValue639)).iterator();
                                                         java.util.Iterator recoveredValue641 = recoveredValue640;
                                                         looprecoveredValue642: while (true) {
                                                            boolean recoveredValue643 = ((java.util.Iterator)(recoveredValue641)).hasNext();
                                                            if ((recoveredValue643 ? 1 : 0) == 0) {
                                                               int recoveredValue644 = recoveredValue576 + (1);
                                                               int recoveredValue645 = (int)(recoveredValue644);
                                                               int recoveredValue646 = (int)(recoveredValue644);
                                                               recoveredValue576 = recoveredValue645;
                                                               recoveredValue577 = recoveredValue646;
                                                               continue looprecoveredValue578;
                                                            } else {
                                                               java.lang.Object recoveredValue647 = ((java.util.Iterator)(recoveredValue641)).next();
                                                               java.lang.Object recoveredValue648 = recoveredValue647;
                                                               boolean recoveredValue649 = ((java.lang.Object)(recoveredValue647) instanceof java.lang.String);
                                                               if ((recoveredValue649 ? 1 : 0) == 0) {
                                                                  boolean recoveredValue650 = ((java.lang.Object)(recoveredValue648) instanceof com.spire.presentation.packages.sprlem);
                                                                  if ((recoveredValue650 ? 1 : 0) == 0) {
                                                                     continue looprecoveredValue642;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprlem recoveredValue651 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue648));
                                                                     java.lang.String recoveredValue652 = ((com.spire.presentation.packages.sprlem)(recoveredValue651)).spr_u2539__u2018_();
                                                                     java.lang.String recoveredValue653 = recoveredValue652;
                                                                     int recoveredValue654 = 0;
                                                                     java.util.Iterator recoveredValue655 = ((com.spire.presentation.packages.spreog)(recoveredValue638)).getChildren();
                                                                     java.util.Iterator recoveredValue656 = recoveredValue655;
                                                                     int recoveredValue657 = (int)(recoveredValue654);
                                                                     looprecoveredValue658: while (true) {
                                                                        boolean recoveredValue659 = ((java.util.Iterator)(recoveredValue656)).hasNext();
                                                                        if ((recoveredValue659 ? 1 : 0) == 0) {
                                                                           if (recoveredValue657 != 0) {
                                                                              continue looprecoveredValue642;
                                                                           } else {
                                                                              java.util.HashSet recoveredValue661 = new java.util.HashSet();
                                                                              java.util.HashSet recoveredValue662 = recoveredValue661;
                                                                              boolean recoveredValue663 = ((java.util.Set)(recoveredValue661)).add((java.lang.Object)(recoveredValue653));
                                                                              com.spire.presentation.packages.spreog recoveredValue667 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue662), (java.security.cert.PolicyNode)(recoveredValue638), (java.util.Set)(recoveredValue571), (java.lang.String)(recoveredValue653), (boolean)(((0 & 1) != 0)));
                                                                              com.spire.presentation.packages.spreog recoveredValue668 = recoveredValue667;
                                                                              ((com.spire.presentation.packages.spreog)(recoveredValue638)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue668));
                                                                              java.util.ArrayList recoveredValue669 = recoveredValue6[recoveredValue84];
                                                                              boolean recoveredValue670 = ((java.util.List)(recoveredValue669)).add((java.lang.Object)(recoveredValue668));
                                                                              continue looprecoveredValue642;
                                                                           }
                                                                        } else {
                                                                           java.lang.Object recoveredValue671 = ((java.util.Iterator)(recoveredValue656)).next();
                                                                           com.spire.presentation.packages.spreog recoveredValue672 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue671));
                                                                           com.spire.presentation.packages.spreog recoveredValue673 = recoveredValue672;
                                                                           java.lang.String recoveredValue674 = ((com.spire.presentation.packages.spreog)(recoveredValue673)).getValidPolicy();
                                                                           boolean recoveredValue675 = ((java.lang.String)(recoveredValue653)).equals((java.lang.Object)(recoveredValue674));
                                                                           if ((recoveredValue675 ? 1 : 0) == 0) {
                                                                              int recoveredValue676 = (int)(recoveredValue657);
                                                                              recoveredValue657 = recoveredValue676;
                                                                              continue looprecoveredValue658;
                                                                           } else {
                                                                              int recoveredValue677 = 1;
                                                                              int recoveredValue678 = (int)(recoveredValue677);
                                                                              recoveredValue657 = recoveredValue678;
                                                                              continue looprecoveredValue658;
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               } else {
                                                                  java.lang.String recoveredValue679 = (java.lang.String)((java.lang.Object)(recoveredValue648));
                                                                  java.lang.String recoveredValue680 = recoveredValue679;
                                                                  int recoveredValue681 = 0;
                                                                  java.util.Iterator recoveredValue682 = ((com.spire.presentation.packages.spreog)(recoveredValue638)).getChildren();
                                                                  java.util.Iterator recoveredValue683 = recoveredValue682;
                                                                  int recoveredValue684 = (int)(recoveredValue681);
                                                                  looprecoveredValue685: while (true) {
                                                                     boolean recoveredValue686 = ((java.util.Iterator)(recoveredValue683)).hasNext();
                                                                     if ((recoveredValue686 ? 1 : 0) == 0) {
                                                                        if (recoveredValue684 != 0) {
                                                                           continue looprecoveredValue642;
                                                                        } else {
                                                                           java.util.HashSet recoveredValue688 = new java.util.HashSet();
                                                                           java.util.HashSet recoveredValue689 = recoveredValue688;
                                                                           boolean recoveredValue690 = ((java.util.Set)(recoveredValue688)).add((java.lang.Object)(recoveredValue680));
                                                                           com.spire.presentation.packages.spreog recoveredValue694 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue689), (java.security.cert.PolicyNode)(recoveredValue638), (java.util.Set)(recoveredValue571), (java.lang.String)(recoveredValue680), (boolean)(((0 & 1) != 0)));
                                                                           com.spire.presentation.packages.spreog recoveredValue695 = recoveredValue694;
                                                                           ((com.spire.presentation.packages.spreog)(recoveredValue638)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue695));
                                                                           java.util.ArrayList recoveredValue696 = recoveredValue6[recoveredValue84];
                                                                           boolean recoveredValue697 = ((java.util.List)(recoveredValue696)).add((java.lang.Object)(recoveredValue695));
                                                                           continue looprecoveredValue642;
                                                                        }
                                                                     } else {
                                                                        java.lang.Object recoveredValue698 = ((java.util.Iterator)(recoveredValue683)).next();
                                                                        com.spire.presentation.packages.spreog recoveredValue699 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue698));
                                                                        com.spire.presentation.packages.spreog recoveredValue700 = recoveredValue699;
                                                                        java.lang.String recoveredValue701 = ((com.spire.presentation.packages.spreog)(recoveredValue700)).getValidPolicy();
                                                                        boolean recoveredValue702 = ((java.lang.String)(recoveredValue680)).equals((java.lang.Object)(recoveredValue701));
                                                                        if ((recoveredValue702 ? 1 : 0) == 0) {
                                                                           int recoveredValue703 = (int)(recoveredValue684);
                                                                           recoveredValue684 = recoveredValue703;
                                                                           continue looprecoveredValue685;
                                                                        } else {
                                                                           int recoveredValue704 = 1;
                                                                           int recoveredValue705 = (int)(recoveredValue704);
                                                                           recoveredValue684 = recoveredValue705;
                                                                           continue looprecoveredValue685;
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.Object recoveredValue706 = ((java.util.Iterator)(recoveredValue151)).next();
                                 java.lang.Object recoveredValue707 = recoveredValue706;
                                 boolean recoveredValue708 = ((java.util.Set)(recoveredValue113)).contains((java.lang.Object)(recoveredValue707));
                                 if ((recoveredValue708 ? 1 : 0) == 0) {
                                    continue looprecoveredValue155;
                                 } else {
                                    boolean recoveredValue709 = ((java.util.Set)(recoveredValue154)).add((java.lang.Object)(recoveredValue707));
                                    continue looprecoveredValue155;
                                 }
                              }
                           }
                        } else {
                           
                           break joinrecoveredValue146;
                        }
                     }
                     }
                     java.util.HashSet recoveredValue711 = recoveredValue113;
                     joinrecoveredValue712: {
               if (recoveredValue74 > 0) {
                        
                        break joinrecoveredValue712;
                     } else {
                        int recoveredValue714 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
                        if (recoveredValue84 >= recoveredValue714) {
                           int recoveredValue715 = (recoveredValue84 - 1);
                           int recoveredValue716 = recoveredValue715;
                           com.spire.presentation.packages.spreog recoveredValue717 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                           int recoveredValue718 = (int)(recoveredValue716);
                           int recoveredValue719 = (int)(recoveredValue715);
                           looprecoveredValue720: while (true) {
                              if (recoveredValue719 < 0) {
                                 java.util.Set recoveredValue721 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue722 = recoveredValue721;
                                 if (recoveredValue721 == null) {
                                    recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue717);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                                    break joinrecoveredValue106;
                                 } else {
                                    java.lang.String recoveredValue724 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                    boolean recoveredValue725 = ((java.util.Set)(recoveredValue722)).contains((java.lang.Object)(recoveredValue724));
                                    boolean recoveredValue726 = recoveredValue725;
                                    java.util.ArrayList recoveredValue727 = recoveredValue6[recoveredValue84];
                                    java.util.ArrayList recoveredValue728 = recoveredValue727;
                                    int recoveredValue729 = 0;
                                    int recoveredValue730 = (int)(recoveredValue729);
                                    int recoveredValue731 = (int)(0);
                                    looprecoveredValue732: while (true) {
                                       int recoveredValue733 = ((java.util.List)(recoveredValue728)).size();
                                       if (recoveredValue731 >= recoveredValue733) {
                                          recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue717);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                                          break joinrecoveredValue106;
                                       } else {
                                          java.lang.Object recoveredValue735 = ((java.util.List)(recoveredValue728)).get((int)(recoveredValue730));
                                          com.spire.presentation.packages.spreog recoveredValue736 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue735));
                                          int recoveredValue737 = recoveredValue730 + (1);
                                          com.spire.presentation.packages.spreog recoveredValue738 = recoveredValue736;
                                          ((com.spire.presentation.packages.spreog)(recoveredValue736)).spr_u251E__u2031_((boolean)(recoveredValue726));
                                          int recoveredValue739 = (int)(recoveredValue737);
                                          int recoveredValue740 = (int)(recoveredValue737);
                                          recoveredValue730 = recoveredValue739;
                                          recoveredValue731 = recoveredValue740;
                                          continue looprecoveredValue732;
                                       }
                                    }
                                 }
                              } else {
                                 java.util.ArrayList recoveredValue741 = recoveredValue6[recoveredValue718];
                                 java.util.ArrayList recoveredValue742 = recoveredValue741;
                                 int recoveredValue743 = 0;
                                 com.spire.presentation.packages.spreog recoveredValue744 = (com.spire.presentation.packages.spreog)(recoveredValue717);
                                 int recoveredValue745 = (int)(recoveredValue743);
                                 int recoveredValue746 = (int)(0);
                                 looprecoveredValue747: while (true) {
                                    int recoveredValue748 = ((java.util.List)(recoveredValue742)).size();
                                    if (recoveredValue746 >= recoveredValue748) {
                                       int recoveredValue749 = recoveredValue718 + (-1);
                                       com.spire.presentation.packages.spreog recoveredValue750 = (com.spire.presentation.packages.spreog)(recoveredValue744);
                                       int recoveredValue751 = (int)(recoveredValue749);
                                       int recoveredValue752 = (int)(recoveredValue749);
                                       recoveredValue717 = recoveredValue750;
                                       recoveredValue718 = recoveredValue751;
                                       recoveredValue719 = recoveredValue752;
                                       continue looprecoveredValue720;
                                    } else {
                                       java.lang.Object recoveredValue753 = ((java.util.List)(recoveredValue742)).get((int)(recoveredValue745));
                                       com.spire.presentation.packages.spreog recoveredValue754 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue753));
                                       com.spire.presentation.packages.spreog recoveredValue755 = recoveredValue754;
                                       boolean recoveredValue756 = ((com.spire.presentation.packages.spreog)(recoveredValue754)).spr_u224B__u2030_();
                                       if ((recoveredValue756 ? 1 : 0) != 0) {
                                          int recoveredValue757 = recoveredValue745 + (1);
                                          com.spire.presentation.packages.spreog recoveredValue758 = (com.spire.presentation.packages.spreog)(recoveredValue744);
                                          int recoveredValue759 = (int)(recoveredValue757);
                                          int recoveredValue760 = (int)(recoveredValue757);
                                          recoveredValue744 = recoveredValue758;
                                          recoveredValue745 = recoveredValue759;
                                          recoveredValue746 = recoveredValue760;
                                          continue looprecoveredValue747;
                                       } else {
                                          com.spire.presentation.packages.spreog recoveredValue761 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue744), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue755));
                                          com.spire.presentation.packages.spreog recoveredValue762 = recoveredValue761;
                                          if (recoveredValue761 != null) {
                                             int recoveredValue763 = recoveredValue745 + (1);
                                             com.spire.presentation.packages.spreog recoveredValue764 = (com.spire.presentation.packages.spreog)(recoveredValue762);
                                             int recoveredValue765 = (int)(recoveredValue763);
                                             int recoveredValue766 = (int)(recoveredValue763);
                                             recoveredValue744 = recoveredValue764;
                                             recoveredValue745 = recoveredValue765;
                                             recoveredValue746 = recoveredValue766;
                                             continue looprecoveredValue747;
                                          } else {
                                             int recoveredValue767 = recoveredValue718 + (-1);
                                             com.spire.presentation.packages.spreog recoveredValue768 = (com.spire.presentation.packages.spreog)(recoveredValue762);
                                             int recoveredValue769 = (int)(recoveredValue767);
                                             int recoveredValue770 = (int)(recoveredValue767);
                                             recoveredValue717 = recoveredValue768;
                                             recoveredValue718 = recoveredValue769;
                                             recoveredValue719 = recoveredValue770;
                                             continue looprecoveredValue720;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           boolean recoveredValue771 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue88));
                           if ((recoveredValue771 ? 1 : 0) == 0) {
                              int recoveredValue772 = (recoveredValue84 - 1);
                              int recoveredValue773 = recoveredValue772;
                              com.spire.presentation.packages.spreog recoveredValue774 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                              int recoveredValue775 = (int)(recoveredValue773);
                              int recoveredValue776 = (int)(recoveredValue772);
                              looprecoveredValue777: while (true) {
                                 if (recoveredValue776 < 0) {
                                    java.util.Set recoveredValue778 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                                    java.util.Set recoveredValue779 = recoveredValue778;
                                    if (recoveredValue778 == null) {
                                       recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue774);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                                       break joinrecoveredValue106;
                                    } else {
                                       java.lang.String recoveredValue781 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                                       boolean recoveredValue782 = ((java.util.Set)(recoveredValue779)).contains((java.lang.Object)(recoveredValue781));
                                       boolean recoveredValue783 = recoveredValue782;
                                       java.util.ArrayList recoveredValue784 = recoveredValue6[recoveredValue84];
                                       java.util.ArrayList recoveredValue785 = recoveredValue784;
                                       int recoveredValue786 = 0;
                                       int recoveredValue787 = (int)(recoveredValue786);
                                       int recoveredValue788 = (int)(0);
                                       looprecoveredValue789: while (true) {
                                          int recoveredValue790 = ((java.util.List)(recoveredValue785)).size();
                                          if (recoveredValue788 >= recoveredValue790) {
                                             recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue774);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                                             break joinrecoveredValue106;
                                          } else {
                                             java.lang.Object recoveredValue792 = ((java.util.List)(recoveredValue785)).get((int)(recoveredValue787));
                                             com.spire.presentation.packages.spreog recoveredValue793 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue792));
                                             int recoveredValue794 = recoveredValue787 + (1);
                                             com.spire.presentation.packages.spreog recoveredValue795 = recoveredValue793;
                                             ((com.spire.presentation.packages.spreog)(recoveredValue793)).spr_u251E__u2031_((boolean)(recoveredValue783));
                                             int recoveredValue796 = (int)(recoveredValue794);
                                             int recoveredValue797 = (int)(recoveredValue794);
                                             recoveredValue787 = recoveredValue796;
                                             recoveredValue788 = recoveredValue797;
                                             continue looprecoveredValue789;
                                          }
                                       }
                                    }
                                 } else {
                                    java.util.ArrayList recoveredValue798 = recoveredValue6[recoveredValue775];
                                    java.util.ArrayList recoveredValue799 = recoveredValue798;
                                    int recoveredValue800 = 0;
                                    com.spire.presentation.packages.spreog recoveredValue801 = (com.spire.presentation.packages.spreog)(recoveredValue774);
                                    int recoveredValue802 = (int)(recoveredValue800);
                                    int recoveredValue803 = (int)(0);
                                    looprecoveredValue804: while (true) {
                                       int recoveredValue805 = ((java.util.List)(recoveredValue799)).size();
                                       if (recoveredValue803 >= recoveredValue805) {
                                          int recoveredValue806 = recoveredValue775 + (-1);
                                          com.spire.presentation.packages.spreog recoveredValue807 = (com.spire.presentation.packages.spreog)(recoveredValue801);
                                          int recoveredValue808 = (int)(recoveredValue806);
                                          int recoveredValue809 = (int)(recoveredValue806);
                                          recoveredValue774 = recoveredValue807;
                                          recoveredValue775 = recoveredValue808;
                                          recoveredValue776 = recoveredValue809;
                                          continue looprecoveredValue777;
                                       } else {
                                          java.lang.Object recoveredValue810 = ((java.util.List)(recoveredValue799)).get((int)(recoveredValue802));
                                          com.spire.presentation.packages.spreog recoveredValue811 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue810));
                                          com.spire.presentation.packages.spreog recoveredValue812 = recoveredValue811;
                                          boolean recoveredValue813 = ((com.spire.presentation.packages.spreog)(recoveredValue811)).spr_u224B__u2030_();
                                          if ((recoveredValue813 ? 1 : 0) != 0) {
                                             int recoveredValue814 = recoveredValue802 + (1);
                                             com.spire.presentation.packages.spreog recoveredValue815 = (com.spire.presentation.packages.spreog)(recoveredValue801);
                                             int recoveredValue816 = (int)(recoveredValue814);
                                             int recoveredValue817 = (int)(recoveredValue814);
                                             recoveredValue801 = recoveredValue815;
                                             recoveredValue802 = recoveredValue816;
                                             recoveredValue803 = recoveredValue817;
                                             continue looprecoveredValue804;
                                          } else {
                                             com.spire.presentation.packages.spreog recoveredValue818 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue801), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue812));
                                             com.spire.presentation.packages.spreog recoveredValue819 = recoveredValue818;
                                             if (recoveredValue818 != null) {
                                                int recoveredValue820 = recoveredValue802 + (1);
                                                com.spire.presentation.packages.spreog recoveredValue821 = (com.spire.presentation.packages.spreog)(recoveredValue819);
                                                int recoveredValue822 = (int)(recoveredValue820);
                                                int recoveredValue823 = (int)(recoveredValue820);
                                                recoveredValue801 = recoveredValue821;
                                                recoveredValue802 = recoveredValue822;
                                                recoveredValue803 = recoveredValue823;
                                                continue looprecoveredValue804;
                                             } else {
                                                int recoveredValue824 = recoveredValue775 + (-1);
                                                com.spire.presentation.packages.spreog recoveredValue825 = (com.spire.presentation.packages.spreog)(recoveredValue819);
                                                int recoveredValue826 = (int)(recoveredValue824);
                                                int recoveredValue827 = (int)(recoveredValue824);
                                                recoveredValue774 = recoveredValue825;
                                                recoveredValue775 = recoveredValue826;
                                                recoveredValue776 = recoveredValue827;
                                                continue looprecoveredValue777;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              
                              break joinrecoveredValue712;
                           }
                        }
                     }
                     }
                     java.util.Enumeration recoveredValue829 = ((com.spire.presentation.packages.sprszm)(recoveredValue105)).spr_u2532__u222B_();
                     java.util.Enumeration recoveredValue830 = recoveredValue829;
                     loopExitrecoveredValue831: {
               looprecoveredValue832: while (true) {
                        boolean recoveredValue833 = ((java.util.Enumeration)(recoveredValue830)).hasMoreElements();
                        if ((recoveredValue833 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue831;
                        } else {
                           java.lang.Object recoveredValue835 = ((java.util.Enumeration)(recoveredValue830)).nextElement();
                           com.spire.presentation.packages.sprdcm recoveredValue836 = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_((java.lang.Object)(recoveredValue835));
                           com.spire.presentation.packages.sprdcm recoveredValue837 = recoveredValue836;
                           java.lang.String recoveredValue838 = "2.5.29.32.0";
                           com.spire.presentation.packages.sprlem recoveredValue839 = ((com.spire.presentation.packages.sprdcm)(recoveredValue837)).spr_u222B__u21C7_();
                           java.lang.String recoveredValue840 = ((com.spire.presentation.packages.sprlem)(recoveredValue839)).spr_u2539__u2018_();
                           boolean recoveredValue841 = ((java.lang.String)(recoveredValue838)).equals((java.lang.Object)(recoveredValue840));
                           if ((recoveredValue841 ? 1 : 0) == 0) {
                              continue looprecoveredValue832;
                           } else {
                              java.util.Set recoveredValue857;
                              tryExitrecoveredValue842: {
                        try {
                                 com.spire.presentation.packages.sprszm recoveredValue843 = ((com.spire.presentation.packages.sprdcm)(recoveredValue837)).spr_u2527__u21AE_();
                                 java.util.Set recoveredValue844 = com.spire.presentation.packages.sprvfg.spr_u2505__u222C_((com.spire.presentation.packages.sprszm)(recoveredValue843));
                                 java.util.Set recoveredValue845 = recoveredValue844;
                                 recoveredValue857 = (java.util.Set)(recoveredValue845);
                                 break tryExitrecoveredValue842;
                              } catch (java.security.cert.CertPathValidatorException recoveredValue847) {
                                 com.spire.presentation.packages.sprxlg recoveredValue852 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bLIPO__mS]JU@UCNcNTST"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue853 = recoveredValue852;
                                 com.spire.presentation.packages.sprvig recoveredValue856 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue853), (java.lang.Throwable)(recoveredValue847), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                 throw recoveredValue856;
                              }
                              }
                              int recoveredValue858 = (recoveredValue84 - 1);
                              java.util.ArrayList recoveredValue859 = recoveredValue6[recoveredValue858];
                              java.util.ArrayList recoveredValue860 = recoveredValue859;
                              int recoveredValue861 = 0;
                              int recoveredValue862 = (int)(recoveredValue861);
                              int recoveredValue863 = (int)(0);
                              looprecoveredValue864: while (true) {
                                 int recoveredValue865 = ((java.util.List)(recoveredValue860)).size();
                                 if (recoveredValue863 >= recoveredValue865) {
                                    
                                    break loopExitrecoveredValue831;
                                 } else {
                                    java.lang.Object recoveredValue867 = ((java.util.List)(recoveredValue860)).get((int)(recoveredValue862));
                                    com.spire.presentation.packages.spreog recoveredValue868 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue867));
                                    com.spire.presentation.packages.spreog recoveredValue869 = recoveredValue868;
                                    java.util.Set recoveredValue870 = ((com.spire.presentation.packages.spreog)(recoveredValue868)).getExpectedPolicies();
                                    java.util.Iterator recoveredValue871 = ((java.util.Set)(recoveredValue870)).iterator();
                                    java.util.Iterator recoveredValue872 = recoveredValue871;
                                    looprecoveredValue873: while (true) {
                                       boolean recoveredValue874 = ((java.util.Iterator)(recoveredValue872)).hasNext();
                                       if ((recoveredValue874 ? 1 : 0) == 0) {
                                          int recoveredValue875 = recoveredValue862 + (1);
                                          int recoveredValue876 = (int)(recoveredValue875);
                                          int recoveredValue877 = (int)(recoveredValue875);
                                          recoveredValue862 = recoveredValue876;
                                          recoveredValue863 = recoveredValue877;
                                          continue looprecoveredValue864;
                                       } else {
                                          java.lang.Object recoveredValue878 = ((java.util.Iterator)(recoveredValue872)).next();
                                          java.lang.Object recoveredValue879 = recoveredValue878;
                                          boolean recoveredValue880 = ((java.lang.Object)(recoveredValue878) instanceof java.lang.String);
                                          if ((recoveredValue880 ? 1 : 0) == 0) {
                                             boolean recoveredValue881 = ((java.lang.Object)(recoveredValue879) instanceof com.spire.presentation.packages.sprlem);
                                             if ((recoveredValue881 ? 1 : 0) == 0) {
                                                continue looprecoveredValue873;
                                             } else {
                                                com.spire.presentation.packages.sprlem recoveredValue882 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue879));
                                                java.lang.String recoveredValue883 = ((com.spire.presentation.packages.sprlem)(recoveredValue882)).spr_u2539__u2018_();
                                                java.lang.String recoveredValue884 = recoveredValue883;
                                                int recoveredValue885 = 0;
                                                java.util.Iterator recoveredValue886 = ((com.spire.presentation.packages.spreog)(recoveredValue869)).getChildren();
                                                java.util.Iterator recoveredValue887 = recoveredValue886;
                                                int recoveredValue888 = (int)(recoveredValue885);
                                                looprecoveredValue889: while (true) {
                                                   boolean recoveredValue890 = ((java.util.Iterator)(recoveredValue887)).hasNext();
                                                   if ((recoveredValue890 ? 1 : 0) == 0) {
                                                      if (recoveredValue888 != 0) {
                                                         continue looprecoveredValue873;
                                                      } else {
                                                         java.util.HashSet recoveredValue892 = new java.util.HashSet();
                                                         java.util.HashSet recoveredValue893 = recoveredValue892;
                                                         boolean recoveredValue894 = ((java.util.Set)(recoveredValue892)).add((java.lang.Object)(recoveredValue884));
                                                         com.spire.presentation.packages.spreog recoveredValue898 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue893), (java.security.cert.PolicyNode)(recoveredValue869), (java.util.Set)(recoveredValue857), (java.lang.String)(recoveredValue884), (boolean)(((0 & 1) != 0)));
                                                         com.spire.presentation.packages.spreog recoveredValue899 = recoveredValue898;
                                                         ((com.spire.presentation.packages.spreog)(recoveredValue869)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue899));
                                                         java.util.ArrayList recoveredValue900 = recoveredValue6[recoveredValue84];
                                                         boolean recoveredValue901 = ((java.util.List)(recoveredValue900)).add((java.lang.Object)(recoveredValue899));
                                                         continue looprecoveredValue873;
                                                      }
                                                   } else {
                                                      java.lang.Object recoveredValue902 = ((java.util.Iterator)(recoveredValue887)).next();
                                                      com.spire.presentation.packages.spreog recoveredValue903 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue902));
                                                      com.spire.presentation.packages.spreog recoveredValue904 = recoveredValue903;
                                                      java.lang.String recoveredValue905 = ((com.spire.presentation.packages.spreog)(recoveredValue904)).getValidPolicy();
                                                      boolean recoveredValue906 = ((java.lang.String)(recoveredValue884)).equals((java.lang.Object)(recoveredValue905));
                                                      if ((recoveredValue906 ? 1 : 0) == 0) {
                                                         int recoveredValue907 = (int)(recoveredValue888);
                                                         recoveredValue888 = recoveredValue907;
                                                         continue looprecoveredValue889;
                                                      } else {
                                                         int recoveredValue908 = 1;
                                                         int recoveredValue909 = (int)(recoveredValue908);
                                                         recoveredValue888 = recoveredValue909;
                                                         continue looprecoveredValue889;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             java.lang.String recoveredValue910 = (java.lang.String)((java.lang.Object)(recoveredValue879));
                                             java.lang.String recoveredValue911 = recoveredValue910;
                                             int recoveredValue912 = 0;
                                             java.util.Iterator recoveredValue913 = ((com.spire.presentation.packages.spreog)(recoveredValue869)).getChildren();
                                             java.util.Iterator recoveredValue914 = recoveredValue913;
                                             int recoveredValue915 = (int)(recoveredValue912);
                                             looprecoveredValue916: while (true) {
                                                boolean recoveredValue917 = ((java.util.Iterator)(recoveredValue914)).hasNext();
                                                if ((recoveredValue917 ? 1 : 0) == 0) {
                                                   if (recoveredValue915 != 0) {
                                                      continue looprecoveredValue873;
                                                   } else {
                                                      java.util.HashSet recoveredValue919 = new java.util.HashSet();
                                                      java.util.HashSet recoveredValue920 = recoveredValue919;
                                                      boolean recoveredValue921 = ((java.util.Set)(recoveredValue919)).add((java.lang.Object)(recoveredValue911));
                                                      com.spire.presentation.packages.spreog recoveredValue925 = new com.spire.presentation.packages.spreog((java.util.List)((new java.util.ArrayList())), (int)(recoveredValue84), (java.util.Set)(recoveredValue920), (java.security.cert.PolicyNode)(recoveredValue869), (java.util.Set)(recoveredValue857), (java.lang.String)(recoveredValue911), (boolean)(((0 & 1) != 0)));
                                                      com.spire.presentation.packages.spreog recoveredValue926 = recoveredValue925;
                                                      ((com.spire.presentation.packages.spreog)(recoveredValue869)).spr_u2155__u2328_((com.spire.presentation.packages.spreog)(recoveredValue926));
                                                      java.util.ArrayList recoveredValue927 = recoveredValue6[recoveredValue84];
                                                      boolean recoveredValue928 = ((java.util.List)(recoveredValue927)).add((java.lang.Object)(recoveredValue926));
                                                      continue looprecoveredValue873;
                                                   }
                                                } else {
                                                   java.lang.Object recoveredValue929 = ((java.util.Iterator)(recoveredValue914)).next();
                                                   com.spire.presentation.packages.spreog recoveredValue930 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue929));
                                                   com.spire.presentation.packages.spreog recoveredValue931 = recoveredValue930;
                                                   java.lang.String recoveredValue932 = ((com.spire.presentation.packages.spreog)(recoveredValue931)).getValidPolicy();
                                                   boolean recoveredValue933 = ((java.lang.String)(recoveredValue911)).equals((java.lang.Object)(recoveredValue932));
                                                   if ((recoveredValue933 ? 1 : 0) == 0) {
                                                      int recoveredValue934 = (int)(recoveredValue915);
                                                      recoveredValue915 = recoveredValue934;
                                                      continue looprecoveredValue916;
                                                   } else {
                                                      int recoveredValue935 = 1;
                                                      int recoveredValue936 = (int)(recoveredValue935);
                                                      recoveredValue915 = recoveredValue936;
                                                      continue looprecoveredValue916;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue937 = (recoveredValue84 - 1);
                     int recoveredValue938 = recoveredValue937;
                     com.spire.presentation.packages.spreog recoveredValue940 = (com.spire.presentation.packages.spreog)(recoveredValue72);
                     int recoveredValue941 = (int)(recoveredValue938);
                     int recoveredValue942 = (int)(recoveredValue937);
                     com.spire.presentation.packages.spreog recoveredValue975;
                     int recoveredValue976;
                     loopExitrecoveredValue939: {
               looprecoveredValue943: while (true) {
                        if (recoveredValue942 < 0) {
                           recoveredValue975 = (com.spire.presentation.packages.spreog)(recoveredValue940);
               recoveredValue976 = (int)(recoveredValue941);
                           break loopExitrecoveredValue939;
                        } else {
                           java.util.ArrayList recoveredValue945 = recoveredValue6[recoveredValue941];
                           java.util.ArrayList recoveredValue946 = recoveredValue945;
                           int recoveredValue947 = 0;
                           com.spire.presentation.packages.spreog recoveredValue948 = (com.spire.presentation.packages.spreog)(recoveredValue940);
                           int recoveredValue949 = (int)(recoveredValue947);
                           int recoveredValue950 = (int)(0);
                           looprecoveredValue951: while (true) {
                              int recoveredValue952 = ((java.util.List)(recoveredValue946)).size();
                              if (recoveredValue950 >= recoveredValue952) {
                                 int recoveredValue953 = recoveredValue941 + (-1);
                                 com.spire.presentation.packages.spreog recoveredValue954 = (com.spire.presentation.packages.spreog)(recoveredValue948);
                                 int recoveredValue955 = (int)(recoveredValue953);
                                 int recoveredValue956 = (int)(recoveredValue953);
                                 recoveredValue940 = recoveredValue954;
                                 recoveredValue941 = recoveredValue955;
                                 recoveredValue942 = recoveredValue956;
                                 continue looprecoveredValue943;
                              } else {
                                 java.lang.Object recoveredValue957 = ((java.util.List)(recoveredValue946)).get((int)(recoveredValue949));
                                 com.spire.presentation.packages.spreog recoveredValue958 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue957));
                                 com.spire.presentation.packages.spreog recoveredValue959 = recoveredValue958;
                                 boolean recoveredValue960 = ((com.spire.presentation.packages.spreog)(recoveredValue958)).spr_u224B__u2030_();
                                 if ((recoveredValue960 ? 1 : 0) != 0) {
                                    int recoveredValue961 = recoveredValue949 + (1);
                                    com.spire.presentation.packages.spreog recoveredValue962 = (com.spire.presentation.packages.spreog)(recoveredValue948);
                                    int recoveredValue963 = (int)(recoveredValue961);
                                    int recoveredValue964 = (int)(recoveredValue961);
                                    recoveredValue948 = recoveredValue962;
                                    recoveredValue949 = recoveredValue963;
                                    recoveredValue950 = recoveredValue964;
                                    continue looprecoveredValue951;
                                 } else {
                                    com.spire.presentation.packages.spreog recoveredValue965 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue948), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue959));
                                    com.spire.presentation.packages.spreog recoveredValue966 = recoveredValue965;
                                    if (recoveredValue965 != null) {
                                       int recoveredValue967 = recoveredValue949 + (1);
                                       com.spire.presentation.packages.spreog recoveredValue968 = (com.spire.presentation.packages.spreog)(recoveredValue966);
                                       int recoveredValue969 = (int)(recoveredValue967);
                                       int recoveredValue970 = (int)(recoveredValue967);
                                       recoveredValue948 = recoveredValue968;
                                       recoveredValue949 = recoveredValue969;
                                       recoveredValue950 = recoveredValue970;
                                       continue looprecoveredValue951;
                                    } else {
                                       int recoveredValue971 = recoveredValue941 + (-1);
                                       com.spire.presentation.packages.spreog recoveredValue972 = (com.spire.presentation.packages.spreog)(recoveredValue966);
                                       int recoveredValue973 = (int)(recoveredValue971);
                                       int recoveredValue974 = (int)(recoveredValue971);
                                       recoveredValue940 = recoveredValue972;
                                       recoveredValue941 = recoveredValue973;
                                       recoveredValue942 = recoveredValue974;
                                       continue looprecoveredValue943;
                                    }
                                 }
                              }
                           }
                        }
                     }
                     }
                     java.util.Set recoveredValue977 = ((java.security.cert.X509Certificate)(recoveredValue88)).getCriticalExtensionOIDs();
                     java.util.Set recoveredValue978 = recoveredValue977;
                     if (recoveredValue977 == null) {
                        recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue975);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                        break joinrecoveredValue106;
                     } else {
                        java.lang.String recoveredValue980 = com.spire.presentation.packages.sprnjg.spr_u201C_;
                        boolean recoveredValue981 = ((java.util.Set)(recoveredValue978)).contains((java.lang.Object)(recoveredValue980));
                        boolean recoveredValue982 = recoveredValue981;
                        java.util.ArrayList recoveredValue983 = recoveredValue6[recoveredValue84];
                        java.util.ArrayList recoveredValue984 = recoveredValue983;
                        int recoveredValue985 = 0;
                        int recoveredValue986 = (int)(recoveredValue985);
                        int recoveredValue987 = (int)(0);
                        looprecoveredValue988: while (true) {
                           int recoveredValue989 = ((java.util.List)(recoveredValue984)).size();
                           if (recoveredValue987 >= recoveredValue989) {
                              recoveredValue997 = (com.spire.presentation.packages.spreog)(recoveredValue975);
         recoveredValue998 = (java.util.HashSet)(recoveredValue711);
                              break joinrecoveredValue106;
                           } else {
                              java.lang.Object recoveredValue991 = ((java.util.List)(recoveredValue984)).get((int)(recoveredValue986));
                              com.spire.presentation.packages.spreog recoveredValue992 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue991));
                              int recoveredValue993 = recoveredValue986 + (1);
                              com.spire.presentation.packages.spreog recoveredValue994 = recoveredValue992;
                              ((com.spire.presentation.packages.spreog)(recoveredValue992)).spr_u251E__u2031_((boolean)(recoveredValue982));
                              int recoveredValue995 = (int)(recoveredValue993);
                              int recoveredValue996 = (int)(recoveredValue993);
                              recoveredValue986 = recoveredValue995;
                              recoveredValue987 = recoveredValue996;
                              continue looprecoveredValue988;
                           }
                        }
                     }
                  }
               }
               }
               com.spire.presentation.packages.spreog recoveredValue1003;
               joinrecoveredValue999: {
         if (recoveredValue105 != null) {
                  recoveredValue1003 = (com.spire.presentation.packages.spreog)(recoveredValue997);
                  break joinrecoveredValue999;
               } else {
                  java.lang.Object recoveredValue1001 = null;
                  recoveredValue1003 = (com.spire.presentation.packages.spreog)((com.spire.presentation.packages.spreog)(recoveredValue1001));
                  break joinrecoveredValue999;
               }
               }
               joinrecoveredValue1004: {
         if (recoveredValue73 > 0) {
                  
                  break joinrecoveredValue1004;
               } else {
                  if (!(recoveredValue1003 != null)) {
                     com.spire.presentation.packages.sprxlg recoveredValue1010 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u001b[#U\u0019]\u0011d\u001aX\u001cW\f`\u0007Q\u0010"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1011 = recoveredValue1010;
                     com.spire.presentation.packages.sprvig recoveredValue1013 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1011));
                     throw recoveredValue1013;
                  }
                  
                  break joinrecoveredValue1004;
               }
               }
               int recoveredValue1015 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
               com.spire.presentation.packages.spreog recoveredValue1272;
               int recoveredValue1273;
               int recoveredValue1274;
               int recoveredValue1275;
               joinrecoveredValue1016: {
         if (recoveredValue84 == recoveredValue1015) {
                  recoveredValue1272 = (com.spire.presentation.packages.spreog)(recoveredValue1003);
         recoveredValue1273 = (int)(recoveredValue73);
         recoveredValue1274 = (int)(recoveredValue74);
         recoveredValue1275 = (int)(recoveredValue75);
                  break joinrecoveredValue1016;
               } else {
                  com.spire.presentation.packages.sprxgf recoveredValue1033;
                  tryExitrecoveredValue1018: {
            try {
                     java.lang.String recoveredValue1019 = com.spire.presentation.packages.sprnjg.spr_u203C_;
                     com.spire.presentation.packages.sprxgf recoveredValue1020 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue88), (java.lang.String)(recoveredValue1019));
                     com.spire.presentation.packages.sprxgf recoveredValue1021 = recoveredValue1020;
                     recoveredValue1033 = (com.spire.presentation.packages.sprxgf)(recoveredValue1021);
                     break tryExitrecoveredValue1018;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1023) {
                     com.spire.presentation.packages.sprxlg recoveredValue1028 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012VSJUEEk]Vy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1029 = recoveredValue1028;
                     com.spire.presentation.packages.sprvig recoveredValue1032 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1029), (java.lang.Throwable)(recoveredValue1023), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                     throw recoveredValue1032;
                  }
                  }
                  joinrecoveredValue1034: {
            if (recoveredValue1033 == null) {
                     
                     break joinrecoveredValue1034;
                  } else {
                     com.spire.presentation.packages.sprszm recoveredValue1036 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1033));
                     com.spire.presentation.packages.sprszm recoveredValue1037 = recoveredValue1036;
                     int recoveredValue1038 = 0;
                     int recoveredValue1039 = (int)(recoveredValue1038);
                     int recoveredValue1040 = (int)(0);
                     looprecoveredValue1041: while (true) {
                        int recoveredValue1042 = ((com.spire.presentation.packages.sprszm)(recoveredValue1037)).spr_u2339_();
                        if (recoveredValue1040 >= recoveredValue1042) {
                           
                           break joinrecoveredValue1034;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue1044 = ((com.spire.presentation.packages.sprszm)(recoveredValue1037)).spr_u2026__u222B_((int)(recoveredValue1039));
                           com.spire.presentation.packages.sprszm recoveredValue1045 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1044));
                           com.spire.presentation.packages.sprszm recoveredValue1046 = recoveredValue1045;
                           com.spire.presentation.packages.sprco recoveredValue1047 = ((com.spire.presentation.packages.sprszm)(recoveredValue1045)).spr_u2026__u222B_((int)(0));
                           com.spire.presentation.packages.sprlem recoveredValue1048 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1047));
                           com.spire.presentation.packages.sprlem recoveredValue1049 = recoveredValue1048;
                           com.spire.presentation.packages.sprco recoveredValue1050 = ((com.spire.presentation.packages.sprszm)(recoveredValue1046)).spr_u2026__u222B_((int)(1));
                           com.spire.presentation.packages.sprlem recoveredValue1051 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1050));
                           com.spire.presentation.packages.sprlem recoveredValue1052 = recoveredValue1051;
                           java.lang.String recoveredValue1053 = "2.5.29.32.0";
                           java.lang.String recoveredValue1054 = ((com.spire.presentation.packages.sprlem)(recoveredValue1049)).spr_u2539__u2018_();
                           boolean recoveredValue1055 = ((java.lang.String)(recoveredValue1053)).equals((java.lang.Object)(recoveredValue1054));
                           if (!((recoveredValue1055 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue1060 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[]\u001bB\u0014X\u001cP%[\u0019]\u0016M8U\u0005D\u001cZ\u0012"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1061 = recoveredValue1060;
                              com.spire.presentation.packages.sprvig recoveredValue1064 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1061), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                              throw recoveredValue1064;
                           }
                           java.lang.String recoveredValue1065 = "2.5.29.32.0";
                           java.lang.String recoveredValue1066 = ((com.spire.presentation.packages.sprlem)(recoveredValue1052)).spr_u2539__u2018_();
                           boolean recoveredValue1067 = ((java.lang.String)(recoveredValue1065)).equals((java.lang.Object)(recoveredValue1066));
                           if (!((recoveredValue1067 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprxlg recoveredValue1072 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bUHJGPOXvSJUEEk]VLORA"))))));
                              com.spire.presentation.packages.sprxlg recoveredValue1073 = recoveredValue1072;
                              com.spire.presentation.packages.sprvig recoveredValue1076 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1073), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                              throw recoveredValue1076;
                           }
                           int recoveredValue1077 = recoveredValue1039 + (1);
                           int recoveredValue1078 = (int)(recoveredValue1077);
                           int recoveredValue1079 = (int)(recoveredValue1077);
                           recoveredValue1039 = recoveredValue1078;
                           recoveredValue1040 = recoveredValue1079;
                           continue looprecoveredValue1041;
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.spreog recoveredValue1166;
                  joinrecoveredValue1080: {
            if (recoveredValue1033 == null) {
                     recoveredValue1166 = (com.spire.presentation.packages.spreog)(recoveredValue1003);
                     break joinrecoveredValue1080;
                  } else {
                     com.spire.presentation.packages.sprszm recoveredValue1082 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1033));
                     com.spire.presentation.packages.sprszm recoveredValue1083 = recoveredValue1082;
                     java.util.HashMap recoveredValue1085 = new java.util.HashMap();
                     java.util.HashMap recoveredValue1086 = recoveredValue1085;
                     java.util.HashSet recoveredValue1088 = new java.util.HashSet();
                     java.util.HashSet recoveredValue1089 = recoveredValue1088;
                     int recoveredValue1090 = 0;
                     int recoveredValue1092 = (int)(recoveredValue1090);
                     int recoveredValue1093 = (int)(0);
                     int recoveredValue1126;
                     loopExitrecoveredValue1091: {
               looprecoveredValue1094: while (true) {
                        int recoveredValue1095 = ((com.spire.presentation.packages.sprszm)(recoveredValue1083)).spr_u2339_();
                        if (recoveredValue1093 >= recoveredValue1095) {
                           recoveredValue1126 = (int)(recoveredValue1092);
                           break loopExitrecoveredValue1091;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue1097 = ((com.spire.presentation.packages.sprszm)(recoveredValue1083)).spr_u2026__u222B_((int)(recoveredValue1092));
                           com.spire.presentation.packages.sprszm recoveredValue1098 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1097));
                           com.spire.presentation.packages.sprszm recoveredValue1099 = recoveredValue1098;
                           com.spire.presentation.packages.sprco recoveredValue1100 = ((com.spire.presentation.packages.sprszm)(recoveredValue1098)).spr_u2026__u222B_((int)(0));
                           com.spire.presentation.packages.sprlem recoveredValue1101 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1100));
                           java.lang.String recoveredValue1102 = ((com.spire.presentation.packages.sprlem)(recoveredValue1101)).spr_u2539__u2018_();
                           java.lang.String recoveredValue1103 = recoveredValue1102;
                           com.spire.presentation.packages.sprco recoveredValue1104 = ((com.spire.presentation.packages.sprszm)(recoveredValue1099)).spr_u2026__u222B_((int)(1));
                           com.spire.presentation.packages.sprlem recoveredValue1105 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1104));
                           java.lang.String recoveredValue1106 = ((com.spire.presentation.packages.sprlem)(recoveredValue1105)).spr_u2539__u2018_();
                           java.lang.String recoveredValue1107 = recoveredValue1106;
                           boolean recoveredValue1108 = ((java.util.Map)(recoveredValue1086)).containsKey((java.lang.Object)(recoveredValue1103));
                           java.util.Set recoveredValue1122;
                           joinrecoveredValue1109: {
                     if ((recoveredValue1108 ? 1 : 0) != 0) {
                              java.lang.Object recoveredValue1110 = ((java.util.Map)(recoveredValue1086)).get((java.lang.Object)(recoveredValue1103));
                              java.util.Set recoveredValue1111 = (java.util.Set)((java.lang.Object)(recoveredValue1110));
                              java.util.Set recoveredValue1112 = recoveredValue1111;
                              boolean recoveredValue1113 = ((java.util.Set)(recoveredValue1111)).add((java.lang.Object)(recoveredValue1107));
                              recoveredValue1122 = (java.util.Set)(recoveredValue1112);
                              break joinrecoveredValue1109;
                           } else {
                              java.util.HashSet recoveredValue1116 = new java.util.HashSet();
                              java.util.HashSet recoveredValue1117 = recoveredValue1116;
                              boolean recoveredValue1118 = ((java.util.Set)(recoveredValue1116)).add((java.lang.Object)(recoveredValue1107));
                              java.lang.Object recoveredValue1119 = ((java.util.Map)(recoveredValue1086)).put((java.lang.Object)(recoveredValue1103), (java.lang.Object)(recoveredValue1117));
                              boolean recoveredValue1120 = ((java.util.Set)(recoveredValue1089)).add((java.lang.Object)(recoveredValue1103));
                              recoveredValue1122 = (java.util.Set)(recoveredValue1117);
                              break joinrecoveredValue1109;
                           }
                           }
                           int recoveredValue1123 = recoveredValue1092 + (1);
                           int recoveredValue1124 = (int)(recoveredValue1123);
                           int recoveredValue1125 = (int)(recoveredValue1123);
                           recoveredValue1092 = recoveredValue1124;
                           recoveredValue1093 = recoveredValue1125;
                           continue looprecoveredValue1094;
                        }
                     }
                     }
                     java.util.Iterator recoveredValue1127 = ((java.util.Set)(recoveredValue1089)).iterator();
                     java.util.Iterator recoveredValue1128 = recoveredValue1127;
                     com.spire.presentation.packages.spreog recoveredValue1130 = (com.spire.presentation.packages.spreog)(recoveredValue1003);
                     com.spire.presentation.packages.spreog recoveredValue1164;
                     loopExitrecoveredValue1129: {
               looprecoveredValue1131: while (true) {
                        boolean recoveredValue1132 = ((java.util.Iterator)(recoveredValue1128)).hasNext();
                        if ((recoveredValue1132 ? 1 : 0) == 0) {
                           recoveredValue1164 = (com.spire.presentation.packages.spreog)(recoveredValue1130);
                           break loopExitrecoveredValue1129;
                        } else {
                           java.lang.Object recoveredValue1134 = ((java.util.Iterator)(recoveredValue1128)).next();
                           java.lang.String recoveredValue1135 = (java.lang.String)((java.lang.Object)(recoveredValue1134));
                           java.lang.String recoveredValue1136 = recoveredValue1135;
                           if (recoveredValue75 <= 0) {
                              if (recoveredValue75 > 0) {
                                 com.spire.presentation.packages.spreog recoveredValue1137 = (com.spire.presentation.packages.spreog)(recoveredValue1130);
                                 recoveredValue1130 = recoveredValue1137;
                                 continue looprecoveredValue1131;
                              } else {
                                 com.spire.presentation.packages.spreog recoveredValue1138 = com.spire.presentation.packages.sprvfg.spr_u3027__u2327_((int)(recoveredValue84), (java.util.List[])(recoveredValue6), (java.lang.String)(recoveredValue1136), (com.spire.presentation.packages.spreog)(recoveredValue1130));
                                 com.spire.presentation.packages.spreog recoveredValue1139 = recoveredValue1138;
                                 com.spire.presentation.packages.spreog recoveredValue1140 = (com.spire.presentation.packages.spreog)(recoveredValue1139);
                                 recoveredValue1130 = recoveredValue1140;
                                 continue looprecoveredValue1131;
                              }
                           } else {
                              tryExitrecoveredValue1141: {
                        try {
                                 com.spire.presentation.packages.sprvfg.spr_u2584__u201C_((int)(recoveredValue84), (java.util.List[])(recoveredValue6), (java.lang.String)(recoveredValue1136), (java.util.Map)(recoveredValue1086), (java.security.cert.X509Certificate)(recoveredValue88));
                                 
                                 break tryExitrecoveredValue1141;
                              } catch (com.spire.presentation.packages.sprglg recoveredValue1143) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1148 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[D\u001aX\u001cW\fq\r@0F\u0007[\u0007"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1149 = recoveredValue1148;
                                 com.spire.presentation.packages.sprvig recoveredValue1152 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1149), (java.lang.Throwable)(recoveredValue1143), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                 throw recoveredValue1152;
                              } catch (java.security.cert.CertPathValidatorException recoveredValue1153) {
                                 com.spire.presentation.packages.sprxlg recoveredValue1158 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bLIPO__mS]JU@UCNcNTST"))))));
                                 com.spire.presentation.packages.sprxlg recoveredValue1159 = recoveredValue1158;
                                 com.spire.presentation.packages.sprvig recoveredValue1162 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1159), (java.lang.Throwable)(recoveredValue1153), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                                 throw recoveredValue1162;
                              }
                              }
                              com.spire.presentation.packages.spreog recoveredValue1163 = (com.spire.presentation.packages.spreog)(recoveredValue1130);
                              recoveredValue1130 = recoveredValue1163;
                              continue looprecoveredValue1131;
                           }
                        }
                     }
                     }
                     recoveredValue1166 = (com.spire.presentation.packages.spreog)(recoveredValue1164);
                     break joinrecoveredValue1080;
                  }
                  }
                  boolean recoveredValue1167 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue88));
                  int recoveredValue1183;
                  int recoveredValue1184;
                  int recoveredValue1185;
                  joinrecoveredValue1168: {
            if ((recoveredValue1167 ? 1 : 0) != 0) {
                     recoveredValue1183 = (int)(recoveredValue73);
            recoveredValue1184 = (int)(recoveredValue74);
            recoveredValue1185 = (int)(recoveredValue75);
                     break joinrecoveredValue1168;
                  } else {
                     int recoveredValue1174;
                     joinrecoveredValue1170: {
               if (recoveredValue73 == 0) {
                        recoveredValue1174 = (int)(recoveredValue73);
                        break joinrecoveredValue1170;
                     } else {
                        int recoveredValue1172 = recoveredValue73 + (-1);
                        recoveredValue1174 = (int)(recoveredValue1172);
                        break joinrecoveredValue1170;
                     }
                     }
                     int recoveredValue1179;
                     joinrecoveredValue1175: {
               if (recoveredValue75 == 0) {
                        recoveredValue1179 = (int)(recoveredValue75);
                        break joinrecoveredValue1175;
                     } else {
                        int recoveredValue1177 = recoveredValue75 + (-1);
                        recoveredValue1179 = (int)(recoveredValue1177);
                        break joinrecoveredValue1175;
                     }
                     }
                     if (recoveredValue74 == 0) {
                        recoveredValue1183 = (int)(recoveredValue1174);
            recoveredValue1184 = (int)(recoveredValue74);
            recoveredValue1185 = (int)(recoveredValue1179);
                        break joinrecoveredValue1168;
                     } else {
                        int recoveredValue1181 = recoveredValue74 + (-1);
                        recoveredValue1183 = (int)(recoveredValue1174);
            recoveredValue1184 = (int)(recoveredValue1181);
            recoveredValue1185 = (int)(recoveredValue1179);
                        break joinrecoveredValue1168;
                     }
                  }
                  }
                  int recoveredValue1242;
                  int recoveredValue1243;
                  com.spire.presentation.packages.sprszm recoveredValue1244;
                  tryExitrecoveredValue1186: {
            try {
                     java.lang.String recoveredValue1187 = com.spire.presentation.packages.sprnjg.spr_u2018_;
                     com.spire.presentation.packages.sprxgf recoveredValue1188 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue88), (java.lang.String)(recoveredValue1187));
                     com.spire.presentation.packages.sprszm recoveredValue1189 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1188));
                     com.spire.presentation.packages.sprszm recoveredValue1190 = recoveredValue1189;
                     if (recoveredValue1189 == null) {
                        recoveredValue1242 = (int)(recoveredValue1183);
            recoveredValue1243 = (int)(recoveredValue1185);
            recoveredValue1244 = (com.spire.presentation.packages.sprszm)(recoveredValue1190);
                        break tryExitrecoveredValue1186;
                     } else {
                        java.util.Enumeration recoveredValue1192 = ((com.spire.presentation.packages.sprszm)(recoveredValue1190)).spr_u2532__u222B_();
                        java.util.Enumeration recoveredValue1193 = recoveredValue1192;
                        int recoveredValue1195 = (int)(recoveredValue1183);
                        int recoveredValue1196 = (int)(recoveredValue1185);
                        int recoveredValue1229;
                        int recoveredValue1230;
                        loopExitrecoveredValue1194: {
                  looprecoveredValue1197: while (true) {
                           boolean recoveredValue1198 = ((java.util.Enumeration)(recoveredValue1193)).hasMoreElements();
                           if ((recoveredValue1198 ? 1 : 0) == 0) {
                              recoveredValue1229 = (int)(recoveredValue1195);
                  recoveredValue1230 = (int)(recoveredValue1196);
                              break loopExitrecoveredValue1194;
                           } else {
                              java.lang.Object recoveredValue1200 = ((java.util.Enumeration)(recoveredValue1193)).nextElement();
                              com.spire.presentation.packages.sprnvm recoveredValue1201 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue1200));
                              com.spire.presentation.packages.sprnvm recoveredValue1202 = recoveredValue1201;
                              int recoveredValue1203 = ((com.spire.presentation.packages.sprnvm)(recoveredValue1201)).spr_u2502__uFEFF__u2014_();
                              int recoveredValue1226;
                              joinrecoveredValue1204: {
                        switch ((int)(recoveredValue1203)) {
                                 case 0: {
                                 int recoveredValue1205 = (int)(recoveredValue1195);
                                 com.spire.presentation.packages.sprnvm recoveredValue1206 = (com.spire.presentation.packages.sprnvm)(recoveredValue1202);
                                 looprecoveredValue1207: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue1208 = (int)(recoveredValue1205);
                                       com.spire.presentation.packages.sprnvm recoveredValue1209 = (com.spire.presentation.packages.sprnvm)(recoveredValue1206);
                                       recoveredValue1205 = recoveredValue1208;
                                       recoveredValue1206 = recoveredValue1209;
                                       continue looprecoveredValue1207;
                                    } else {
                                       com.spire.presentation.packages.sprktm recoveredValue1210 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue1206), (boolean)(((0 & 1) != 0)));
                                       int recoveredValue1211 = ((com.spire.presentation.packages.sprktm)(recoveredValue1210)).spr_u2122__u232E_();
                                       int recoveredValue1212 = recoveredValue1211;
                                       if (recoveredValue1211 >= recoveredValue1205) {
                                          int recoveredValue1213 = (int)(recoveredValue1205);
                                          int recoveredValue1214 = (int)(recoveredValue1196);
                                          recoveredValue1195 = recoveredValue1213;
                                          recoveredValue1196 = recoveredValue1214;
                                          continue looprecoveredValue1197;
                                       } else {
                                          int recoveredValue1215 = recoveredValue1212;
                                          int recoveredValue1216 = (int)(recoveredValue1215);
                                          int recoveredValue1217 = (int)(recoveredValue1196);
                                          recoveredValue1195 = recoveredValue1216;
                                          recoveredValue1196 = recoveredValue1217;
                                          continue looprecoveredValue1197;
                                       }
                                    }
                                 }
                                 }
                                 case 1: {
                                 com.spire.presentation.packages.sprktm recoveredValue1218 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue1202), (boolean)(((0 & 1) != 0)));
                                 int recoveredValue1219 = ((com.spire.presentation.packages.sprktm)(recoveredValue1218)).spr_u2122__u232E_();
                                 int recoveredValue1220 = recoveredValue1219;
                                 if (recoveredValue1219 >= recoveredValue1196) {
                                    int recoveredValue1221 = (int)(recoveredValue1195);
                                    int recoveredValue1222 = (int)(recoveredValue1196);
                                    recoveredValue1195 = recoveredValue1221;
                                    recoveredValue1196 = recoveredValue1222;
                                    continue looprecoveredValue1197;
                                 } else {
                                    int recoveredValue1223 = recoveredValue1220;
                                    recoveredValue1226 = (int)(recoveredValue1223);
                                    break joinrecoveredValue1204;
                                 }
                                 }
                                 default: {
                                 recoveredValue1226 = (int)(recoveredValue1196);
                                 break joinrecoveredValue1204;
                                 }
                              }
                              }
                              int recoveredValue1227 = (int)(recoveredValue1195);
                              int recoveredValue1228 = (int)(recoveredValue1226);
                              recoveredValue1195 = recoveredValue1227;
                              recoveredValue1196 = recoveredValue1228;
                              continue looprecoveredValue1197;
                           }
                        }
                        }
                        recoveredValue1242 = (int)(recoveredValue1229);
            recoveredValue1243 = (int)(recoveredValue1230);
            recoveredValue1244 = (com.spire.presentation.packages.sprszm)(recoveredValue1190);
                        break tryExitrecoveredValue1186;
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1232) {
                     com.spire.presentation.packages.sprxlg recoveredValue1237 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0005[\u0019]\u0016M6[\u001bG\u0001q\r@0F\u0007[\u0007"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1238 = recoveredValue1237;
                     com.spire.presentation.packages.sprvig recoveredValue1241 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1238), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                     throw recoveredValue1241;
                  }
                  }
                  int recoveredValue1267;
                  com.spire.presentation.packages.sprktm recoveredValue1268;
                  int recoveredValue1269;
                  tryExitrecoveredValue1245: {
            tryExitrecoveredValue1246: {
            try {
                     java.lang.String recoveredValue1247 = com.spire.presentation.packages.sprnjg.spr_u2022_;
                     com.spire.presentation.packages.sprxgf recoveredValue1248 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue88), (java.lang.String)(recoveredValue1247));
                     com.spire.presentation.packages.sprktm recoveredValue1249 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1248));
                     com.spire.presentation.packages.sprktm recoveredValue1250 = recoveredValue1249;
                     if (recoveredValue1249 == null) {
                        
                        break tryExitrecoveredValue1246;
                     } else {
                        int recoveredValue1252 = ((com.spire.presentation.packages.sprktm)(recoveredValue1250)).spr_u2122__u232E_();
                        int recoveredValue1253 = recoveredValue1252;
                        if (recoveredValue1252 >= recoveredValue1184) {
                           
                           break tryExitrecoveredValue1246;
                        } else {
                           int recoveredValue1255 = recoveredValue1253;
                           recoveredValue1267 = (int)(recoveredValue1255);
            recoveredValue1268 = (com.spire.presentation.packages.sprktm)(recoveredValue1250);
            recoveredValue1269 = (int)(recoveredValue1253);
                           break tryExitrecoveredValue1245;
                        }
                     }
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1257) {
                     com.spire.presentation.packages.sprxlg recoveredValue1262 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012VSJUEEoRNUDURy^HcNTST"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1263 = recoveredValue1262;
                     com.spire.presentation.packages.sprvig recoveredValue1266 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1263), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue78));
                     throw recoveredValue1266;
                  }
                  }
                  recoveredValue1272 = (com.spire.presentation.packages.spreog)(recoveredValue1166);
         recoveredValue1273 = (int)(recoveredValue1242);
         recoveredValue1274 = (int)(recoveredValue1184);
         recoveredValue1275 = (int)(recoveredValue1243);
                  break joinrecoveredValue1016;
            
                  }
                  recoveredValue1272 = (com.spire.presentation.packages.spreog)(recoveredValue1166);
         recoveredValue1273 = (int)(recoveredValue1242);
         recoveredValue1274 = (int)(recoveredValue1267);
         recoveredValue1275 = (int)(recoveredValue1243);
                  break joinrecoveredValue1016;
               }
               }
               int recoveredValue1276 = recoveredValue78 + (-1);
               com.spire.presentation.packages.spreog recoveredValue1277 = (com.spire.presentation.packages.spreog)(recoveredValue1272);
               int recoveredValue1278 = (int)(recoveredValue1273);
               int recoveredValue1279 = (int)(recoveredValue1274);
               int recoveredValue1280 = (int)(recoveredValue1275);
               java.util.HashSet recoveredValue1281 = (java.util.HashSet)(recoveredValue998);
               java.security.cert.X509Certificate recoveredValue1282 = (java.security.cert.X509Certificate)(recoveredValue88);
               int recoveredValue1283 = (int)(recoveredValue1276);
               int recoveredValue1284 = (int)(recoveredValue1276);
               recoveredValue72 = recoveredValue1277;
               recoveredValue73 = recoveredValue1278;
               recoveredValue74 = recoveredValue1279;
               recoveredValue75 = recoveredValue1280;
               recoveredValue76 = recoveredValue1281;
               recoveredValue77 = recoveredValue1282;
               recoveredValue78 = recoveredValue1283;
               recoveredValue79 = recoveredValue1284;
               continue looprecoveredValue80;
            }
         }
         }
         boolean recoveredValue1292 = com.spire.presentation.packages.sprvfg.spr_u2588__u2019_((java.security.cert.X509Certificate)(recoveredValue1290));
         int recoveredValue1298;
         joinrecoveredValue1293: {
   if ((recoveredValue1292 ? 1 : 0) != 0) {
            recoveredValue1298 = (int)(recoveredValue1286);
            break joinrecoveredValue1293;
         } else {
            if (recoveredValue1286 <= 0) {
               recoveredValue1298 = (int)(recoveredValue1286);
               break joinrecoveredValue1293;
            } else {
               int recoveredValue1296 = recoveredValue1286 + (-1);
               recoveredValue1298 = (int)(recoveredValue1296);
               break joinrecoveredValue1293;
            }
         }
         }
         int recoveredValue1335;
         com.spire.presentation.packages.sprszm recoveredValue1336;
         tryExitrecoveredValue1299: {
   try {
            java.lang.String recoveredValue1300 = com.spire.presentation.packages.sprnjg.spr_u2018_;
            com.spire.presentation.packages.sprxgf recoveredValue1301 = com.spire.presentation.packages.sprvfg.spr_u2156__u2019_((java.security.cert.X509Extension)(recoveredValue1290), (java.lang.String)(recoveredValue1300));
            com.spire.presentation.packages.sprszm recoveredValue1302 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue1301));
            com.spire.presentation.packages.sprszm recoveredValue1303 = recoveredValue1302;
            if (recoveredValue1302 == null) {
               recoveredValue1335 = (int)(recoveredValue1298);
   recoveredValue1336 = (com.spire.presentation.packages.sprszm)(recoveredValue1303);
               break tryExitrecoveredValue1299;
            } else {
               java.util.Enumeration recoveredValue1305 = ((com.spire.presentation.packages.sprszm)(recoveredValue1303)).spr_u2532__u222B_();
               java.util.Enumeration recoveredValue1306 = recoveredValue1305;
               int recoveredValue1307 = (int)(recoveredValue1298);
               looprecoveredValue1308: while (true) {
                  boolean recoveredValue1309 = ((java.util.Enumeration)(recoveredValue1306)).hasMoreElements();
                  if ((recoveredValue1309 ? 1 : 0) == 0) {
                     recoveredValue1335 = (int)(recoveredValue1307);
   recoveredValue1336 = (com.spire.presentation.packages.sprszm)(recoveredValue1303);
                     break tryExitrecoveredValue1299;
                  } else {
                     java.lang.Object recoveredValue1311 = ((java.util.Enumeration)(recoveredValue1306)).nextElement();
                     com.spire.presentation.packages.sprnvm recoveredValue1312 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue1311));
                     com.spire.presentation.packages.sprnvm recoveredValue1313 = recoveredValue1312;
                     int recoveredValue1314 = ((com.spire.presentation.packages.sprnvm)(recoveredValue1312)).spr_u2502__uFEFF__u2014_();
                     switch ((int)(recoveredValue1314)) {
                        case 0: {
                        com.spire.presentation.packages.sprnvm recoveredValue1315 = (com.spire.presentation.packages.sprnvm)(recoveredValue1313);
                        looprecoveredValue1316: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprnvm recoveredValue1317 = (com.spire.presentation.packages.sprnvm)(recoveredValue1315);
                              recoveredValue1315 = recoveredValue1317;
                              continue looprecoveredValue1316;
                           } else {
                              com.spire.presentation.packages.sprktm recoveredValue1318 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue1315), (boolean)(((0 & 1) != 0)));
                              int recoveredValue1319 = ((com.spire.presentation.packages.sprktm)(recoveredValue1318)).spr_u2122__u232E_();
                              int recoveredValue1320 = recoveredValue1319;
                              if (recoveredValue1319 != 0) {
                                 int recoveredValue1321 = (int)(recoveredValue1307);
                                 recoveredValue1307 = recoveredValue1321;
                                 continue looprecoveredValue1308;
                              } else {
                                 int recoveredValue1322 = 0;
                                 int recoveredValue1323 = (int)(recoveredValue1322);
                                 recoveredValue1307 = recoveredValue1323;
                                 continue looprecoveredValue1308;
                              }
                           }
                        }
                        }
                        default: {
                        int recoveredValue1324 = (int)(recoveredValue1307);
                        recoveredValue1307 = recoveredValue1324;
                        continue looprecoveredValue1308;
                        }
                     }
                  }
               }
            }
         } catch (com.spire.presentation.packages.sprglg recoveredValue1325) {
            com.spire.presentation.packages.sprxlg recoveredValue1330 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("w\u0010F\u0001d\u0014@\u001df\u0010B\u001cQ\u0002Q\u0007\u001a\u0005[\u0019]\u0016M6[\u001bG\u0001q\r@0F\u0007[\u0007"))))));
            com.spire.presentation.packages.sprxlg recoveredValue1331 = recoveredValue1330;
            com.spire.presentation.packages.sprvig recoveredValue1334 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1331), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue1291));
            throw recoveredValue1334;
         }
         }
         if (recoveredValue1285 != null) {
            boolean recoveredValue1337 = com.spire.presentation.packages.sprvfg.spr_u2514__u201C_((java.util.Set)(recoveredValue2));
            if ((recoveredValue1337 ? 1 : 0) == 0) {
               java.util.HashSet recoveredValue1339 = new java.util.HashSet();
               java.util.HashSet recoveredValue1340 = recoveredValue1339;
               int recoveredValue1341 = 0;
               int recoveredValue1342 = (int)(recoveredValue1341);
               int recoveredValue1343 = (int)(0);
               looprecoveredValue1344: while (true) {
                  int recoveredValue1345 = recoveredValue6.length;
                  if (recoveredValue1343 >= recoveredValue1345) {
                     java.util.Iterator recoveredValue1346 = ((java.util.Set)(recoveredValue1340)).iterator();
                     java.util.Iterator recoveredValue1347 = recoveredValue1346;
                     com.spire.presentation.packages.spreog recoveredValue1348 = (com.spire.presentation.packages.spreog)(recoveredValue1285);
                     looprecoveredValue1349: while (true) {
                        boolean recoveredValue1350 = ((java.util.Iterator)(recoveredValue1347)).hasNext();
                        if ((recoveredValue1350 ? 1 : 0) == 0) {
                           if (recoveredValue1348 == null) {
                              com.spire.presentation.packages.spreog recoveredValue1351 = recoveredValue1348;
                              if (recoveredValue1335 > 0) {
                                 com.spire.presentation.packages.spreog recoveredValue1352 = recoveredValue1351;
                                 return;
                              } else {
                                 if (!(recoveredValue1351 != null)) {
                                    com.spire.presentation.packages.sprxlg recoveredValue1357 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                                    com.spire.presentation.packages.sprxlg recoveredValue1358 = recoveredValue1357;
                                    com.spire.presentation.packages.sprvig recoveredValue1360 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1358));
                                    throw recoveredValue1360;
                                 }
                                 com.spire.presentation.packages.spreog recoveredValue1361 = recoveredValue1351;
                                 return;
                              }
                           } else {
                              int recoveredValue1362 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
                              int recoveredValue1363 = (recoveredValue1362 - 1);
                              int recoveredValue1364 = recoveredValue1363;
                              com.spire.presentation.packages.spreog recoveredValue1365 = (com.spire.presentation.packages.spreog)(recoveredValue1348);
                              int recoveredValue1366 = (int)(recoveredValue1364);
                              int recoveredValue1367 = (int)(recoveredValue1363);
                              looprecoveredValue1368: while (true) {
                                 if (recoveredValue1367 < 0) {
                                    com.spire.presentation.packages.spreog recoveredValue1369 = recoveredValue1365;
                                    if (recoveredValue1335 > 0) {
                                       com.spire.presentation.packages.spreog recoveredValue1370 = recoveredValue1369;
                                       return;
                                    } else {
                                       if (!(recoveredValue1369 != null)) {
                                          com.spire.presentation.packages.sprxlg recoveredValue1375 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                                          com.spire.presentation.packages.sprxlg recoveredValue1376 = recoveredValue1375;
                                          com.spire.presentation.packages.sprvig recoveredValue1378 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1376));
                                          throw recoveredValue1378;
                                       }
                                       com.spire.presentation.packages.spreog recoveredValue1379 = recoveredValue1369;
                                       return;
                                    }
                                 } else {
                                    java.util.ArrayList recoveredValue1380 = recoveredValue6[recoveredValue1366];
                                    java.util.ArrayList recoveredValue1381 = recoveredValue1380;
                                    int recoveredValue1382 = 0;
                                    com.spire.presentation.packages.spreog recoveredValue1383 = (com.spire.presentation.packages.spreog)(recoveredValue1365);
                                    int recoveredValue1384 = (int)(recoveredValue1382);
                                    int recoveredValue1385 = (int)(0);
                                    looprecoveredValue1386: while (true) {
                                       int recoveredValue1387 = ((java.util.List)(recoveredValue1381)).size();
                                       if (recoveredValue1385 >= recoveredValue1387) {
                                          int recoveredValue1388 = recoveredValue1366 + (-1);
                                          com.spire.presentation.packages.spreog recoveredValue1389 = (com.spire.presentation.packages.spreog)(recoveredValue1383);
                                          int recoveredValue1390 = (int)(recoveredValue1388);
                                          int recoveredValue1391 = (int)(recoveredValue1388);
                                          recoveredValue1365 = recoveredValue1389;
                                          recoveredValue1366 = recoveredValue1390;
                                          recoveredValue1367 = recoveredValue1391;
                                          continue looprecoveredValue1368;
                                       } else {
                                          java.lang.Object recoveredValue1392 = ((java.util.List)(recoveredValue1381)).get((int)(recoveredValue1384));
                                          com.spire.presentation.packages.spreog recoveredValue1393 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1392));
                                          com.spire.presentation.packages.spreog recoveredValue1394 = recoveredValue1393;
                                          boolean recoveredValue1395 = ((com.spire.presentation.packages.spreog)(recoveredValue1393)).spr_u224B__u2030_();
                                          com.spire.presentation.packages.spreog recoveredValue1401;
                                          joinrecoveredValue1396: {
                                    if ((recoveredValue1395 ? 1 : 0) != 0) {
                                             recoveredValue1401 = (com.spire.presentation.packages.spreog)(recoveredValue1383);
                                             break joinrecoveredValue1396;
                                          } else {
                                             com.spire.presentation.packages.spreog recoveredValue1398 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue1383), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue1394));
                                             com.spire.presentation.packages.spreog recoveredValue1399 = recoveredValue1398;
                                             recoveredValue1401 = (com.spire.presentation.packages.spreog)(recoveredValue1399);
                                             break joinrecoveredValue1396;
                                          }
                                          }
                                          int recoveredValue1402 = recoveredValue1384 + (1);
                                          com.spire.presentation.packages.spreog recoveredValue1403 = (com.spire.presentation.packages.spreog)(recoveredValue1401);
                                          int recoveredValue1404 = (int)(recoveredValue1402);
                                          int recoveredValue1405 = (int)(recoveredValue1402);
                                          recoveredValue1383 = recoveredValue1403;
                                          recoveredValue1384 = recoveredValue1404;
                                          recoveredValue1385 = recoveredValue1405;
                                          continue looprecoveredValue1386;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue1406 = ((java.util.Iterator)(recoveredValue1347)).next();
                           com.spire.presentation.packages.spreog recoveredValue1407 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1406));
                           com.spire.presentation.packages.spreog recoveredValue1408 = recoveredValue1407;
                           java.lang.String recoveredValue1409 = ((com.spire.presentation.packages.spreog)(recoveredValue1407)).getValidPolicy();
                           java.lang.String recoveredValue1410 = recoveredValue1409;
                           boolean recoveredValue1411 = ((java.util.Set)(recoveredValue2)).contains((java.lang.Object)(recoveredValue1410));
                           if ((recoveredValue1411 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.spreog recoveredValue1412 = (com.spire.presentation.packages.spreog)(recoveredValue1348);
                              recoveredValue1348 = recoveredValue1412;
                              continue looprecoveredValue1349;
                           } else {
                              com.spire.presentation.packages.spreog recoveredValue1413 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue1348), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue1408));
                              com.spire.presentation.packages.spreog recoveredValue1414 = recoveredValue1413;
                              com.spire.presentation.packages.spreog recoveredValue1415 = (com.spire.presentation.packages.spreog)(recoveredValue1414);
                              recoveredValue1348 = recoveredValue1415;
                              continue looprecoveredValue1349;
                           }
                        }
                     }
                  } else {
                     java.util.ArrayList recoveredValue1416 = recoveredValue6[recoveredValue1342];
                     java.util.ArrayList recoveredValue1417 = recoveredValue1416;
                     int recoveredValue1418 = 0;
                     int recoveredValue1419 = (int)(recoveredValue1418);
                     int recoveredValue1420 = (int)(0);
                     looprecoveredValue1421: while (true) {
                        int recoveredValue1422 = ((java.util.List)(recoveredValue1417)).size();
                        if (recoveredValue1420 >= recoveredValue1422) {
                           int recoveredValue1423 = recoveredValue1342 + (1);
                           int recoveredValue1424 = (int)(recoveredValue1423);
                           int recoveredValue1425 = (int)(recoveredValue1423);
                           recoveredValue1342 = recoveredValue1424;
                           recoveredValue1343 = recoveredValue1425;
                           continue looprecoveredValue1344;
                        } else {
                           java.lang.Object recoveredValue1426 = ((java.util.List)(recoveredValue1417)).get((int)(recoveredValue1419));
                           com.spire.presentation.packages.spreog recoveredValue1427 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1426));
                           com.spire.presentation.packages.spreog recoveredValue1428 = recoveredValue1427;
                           java.lang.String recoveredValue1429 = "2.5.29.32.0";
                           java.lang.String recoveredValue1430 = ((com.spire.presentation.packages.spreog)(recoveredValue1428)).getValidPolicy();
                           boolean recoveredValue1431 = ((java.lang.String)(recoveredValue1429)).equals((java.lang.Object)(recoveredValue1430));
                           if ((recoveredValue1431 ? 1 : 0) == 0) {
                              int recoveredValue1432 = recoveredValue1419 + (1);
                              int recoveredValue1433 = (int)(recoveredValue1432);
                              int recoveredValue1434 = (int)(recoveredValue1432);
                              recoveredValue1419 = recoveredValue1433;
                              recoveredValue1420 = recoveredValue1434;
                              continue looprecoveredValue1421;
                           } else {
                              java.util.Iterator recoveredValue1435 = ((com.spire.presentation.packages.spreog)(recoveredValue1428)).getChildren();
                              java.util.Iterator recoveredValue1436 = recoveredValue1435;
                              looprecoveredValue1437: while (true) {
                                 boolean recoveredValue1438 = ((java.util.Iterator)(recoveredValue1436)).hasNext();
                                 if ((recoveredValue1438 ? 1 : 0) == 0) {
                                    int recoveredValue1439 = recoveredValue1419 + (1);
                                    int recoveredValue1440 = (int)(recoveredValue1439);
                                    int recoveredValue1441 = (int)(recoveredValue1439);
                                    recoveredValue1419 = recoveredValue1440;
                                    recoveredValue1420 = recoveredValue1441;
                                    continue looprecoveredValue1421;
                                 } else {
                                    java.lang.Object recoveredValue1442 = ((java.util.Iterator)(recoveredValue1436)).next();
                                    com.spire.presentation.packages.spreog recoveredValue1443 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1442));
                                    com.spire.presentation.packages.spreog recoveredValue1444 = recoveredValue1443;
                                    java.lang.String recoveredValue1445 = "2.5.29.32.0";
                                    java.lang.String recoveredValue1446 = ((com.spire.presentation.packages.spreog)(recoveredValue1444)).getValidPolicy();
                                    boolean recoveredValue1447 = ((java.lang.String)(recoveredValue1445)).equals((java.lang.Object)(recoveredValue1446));
                                    if ((recoveredValue1447 ? 1 : 0) != 0) {
                                       continue looprecoveredValue1437;
                                    } else {
                                       boolean recoveredValue1448 = ((java.util.Set)(recoveredValue1340)).add((java.lang.Object)(recoveredValue1444));
                                       continue looprecoveredValue1437;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.security.cert.PKIXParameters recoveredValue1449 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
               boolean recoveredValue1450 = ((java.security.cert.PKIXParameters)(recoveredValue1449)).isExplicitPolicyRequired();
               if ((recoveredValue1450 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spreog recoveredValue1451 = recoveredValue1285;
                  if (recoveredValue1335 > 0) {
                     com.spire.presentation.packages.spreog recoveredValue1452 = recoveredValue1451;
                     return;
                  } else {
                     if (!(recoveredValue1451 != null)) {
                        com.spire.presentation.packages.sprxlg recoveredValue1457 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                        com.spire.presentation.packages.sprxlg recoveredValue1458 = recoveredValue1457;
                        com.spire.presentation.packages.sprvig recoveredValue1460 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1458));
                        throw recoveredValue1460;
                     }
                     com.spire.presentation.packages.spreog recoveredValue1461 = recoveredValue1451;
                     return;
                  }
               } else {
                  boolean recoveredValue1462 = ((java.util.Set)(recoveredValue1289)).isEmpty();
                  if (!((recoveredValue1462 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprxlg recoveredValue1467 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("6Q\u0007@%U\u0001\\'Q\u0003]\u0010C\u0010F[Q\rD\u0019]\u0016]\u0001d\u001aX\u001cW\f"))))));
                     com.spire.presentation.packages.sprxlg recoveredValue1468 = recoveredValue1467;
                     com.spire.presentation.packages.sprvig recoveredValue1471 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1468), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue1291));
                     throw recoveredValue1471;
                  }
                  java.util.HashSet recoveredValue1473 = new java.util.HashSet();
                  java.util.HashSet recoveredValue1474 = recoveredValue1473;
                  int recoveredValue1475 = 0;
                  int recoveredValue1476 = (int)(recoveredValue1475);
                  int recoveredValue1477 = (int)(0);
                  looprecoveredValue1478: while (true) {
                     int recoveredValue1479 = recoveredValue6.length;
                     if (recoveredValue1477 >= recoveredValue1479) {
                        java.util.Iterator recoveredValue1480 = ((java.util.Set)(recoveredValue1474)).iterator();
                        java.util.Iterator recoveredValue1481 = recoveredValue1480;
                        looprecoveredValue1482: while (true) {
                           boolean recoveredValue1483 = ((java.util.Iterator)(recoveredValue1481)).hasNext();
                           if ((recoveredValue1483 ? 1 : 0) == 0) {
                              if (recoveredValue1285 == null) {
                                 com.spire.presentation.packages.spreog recoveredValue1484 = recoveredValue1285;
                                 if (recoveredValue1335 > 0) {
                                    com.spire.presentation.packages.spreog recoveredValue1485 = recoveredValue1484;
                                    return;
                                 } else {
                                    if (!(recoveredValue1484 != null)) {
                                       com.spire.presentation.packages.sprxlg recoveredValue1490 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                                       com.spire.presentation.packages.sprxlg recoveredValue1491 = recoveredValue1490;
                                       com.spire.presentation.packages.sprvig recoveredValue1493 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1491));
                                       throw recoveredValue1493;
                                    }
                                    com.spire.presentation.packages.spreog recoveredValue1494 = recoveredValue1484;
                                    return;
                                 }
                              } else {
                                 int recoveredValue1495 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u2031_;
                                 int recoveredValue1496 = (recoveredValue1495 - 1);
                                 int recoveredValue1497 = recoveredValue1496;
                                 com.spire.presentation.packages.spreog recoveredValue1498 = (com.spire.presentation.packages.spreog)(recoveredValue1285);
                                 int recoveredValue1499 = (int)(recoveredValue1497);
                                 int recoveredValue1500 = (int)(recoveredValue1496);
                                 looprecoveredValue1501: while (true) {
                                    if (recoveredValue1500 < 0) {
                                       com.spire.presentation.packages.spreog recoveredValue1502 = recoveredValue1498;
                                       if (recoveredValue1335 > 0) {
                                          com.spire.presentation.packages.spreog recoveredValue1503 = recoveredValue1502;
                                          return;
                                       } else {
                                          if (!(recoveredValue1502 != null)) {
                                             com.spire.presentation.packages.sprxlg recoveredValue1508 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                                             com.spire.presentation.packages.sprxlg recoveredValue1509 = recoveredValue1508;
                                             com.spire.presentation.packages.sprvig recoveredValue1511 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1509));
                                             throw recoveredValue1511;
                                          }
                                          com.spire.presentation.packages.spreog recoveredValue1512 = recoveredValue1502;
                                          return;
                                       }
                                    } else {
                                       java.util.ArrayList recoveredValue1513 = recoveredValue6[recoveredValue1499];
                                       java.util.ArrayList recoveredValue1514 = recoveredValue1513;
                                       int recoveredValue1515 = 0;
                                       com.spire.presentation.packages.spreog recoveredValue1516 = (com.spire.presentation.packages.spreog)(recoveredValue1498);
                                       int recoveredValue1517 = (int)(recoveredValue1515);
                                       int recoveredValue1518 = (int)(0);
                                       looprecoveredValue1519: while (true) {
                                          int recoveredValue1520 = ((java.util.List)(recoveredValue1514)).size();
                                          if (recoveredValue1518 >= recoveredValue1520) {
                                             int recoveredValue1521 = recoveredValue1499 + (-1);
                                             com.spire.presentation.packages.spreog recoveredValue1522 = (com.spire.presentation.packages.spreog)(recoveredValue1516);
                                             int recoveredValue1523 = (int)(recoveredValue1521);
                                             int recoveredValue1524 = (int)(recoveredValue1521);
                                             recoveredValue1498 = recoveredValue1522;
                                             recoveredValue1499 = recoveredValue1523;
                                             recoveredValue1500 = recoveredValue1524;
                                             continue looprecoveredValue1501;
                                          } else {
                                             java.lang.Object recoveredValue1525 = ((java.util.List)(recoveredValue1514)).get((int)(recoveredValue1517));
                                             com.spire.presentation.packages.spreog recoveredValue1526 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1525));
                                             com.spire.presentation.packages.spreog recoveredValue1527 = recoveredValue1526;
                                             boolean recoveredValue1528 = ((com.spire.presentation.packages.spreog)(recoveredValue1526)).spr_u224B__u2030_();
                                             com.spire.presentation.packages.spreog recoveredValue1534;
                                             joinrecoveredValue1529: {
                                       if ((recoveredValue1528 ? 1 : 0) != 0) {
                                                recoveredValue1534 = (com.spire.presentation.packages.spreog)(recoveredValue1516);
                                                break joinrecoveredValue1529;
                                             } else {
                                                com.spire.presentation.packages.spreog recoveredValue1531 = com.spire.presentation.packages.sprvfg.spr_u21AE__u2326_((com.spire.presentation.packages.spreog)(recoveredValue1516), (java.util.List[])(recoveredValue6), (com.spire.presentation.packages.spreog)(recoveredValue1527));
                                                com.spire.presentation.packages.spreog recoveredValue1532 = recoveredValue1531;
                                                recoveredValue1534 = (com.spire.presentation.packages.spreog)(recoveredValue1532);
                                                break joinrecoveredValue1529;
                                             }
                                             }
                                             int recoveredValue1535 = recoveredValue1517 + (1);
                                             com.spire.presentation.packages.spreog recoveredValue1536 = (com.spire.presentation.packages.spreog)(recoveredValue1534);
                                             int recoveredValue1537 = (int)(recoveredValue1535);
                                             int recoveredValue1538 = (int)(recoveredValue1535);
                                             recoveredValue1516 = recoveredValue1536;
                                             recoveredValue1517 = recoveredValue1537;
                                             recoveredValue1518 = recoveredValue1538;
                                             continue looprecoveredValue1519;
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue1539 = ((java.util.Iterator)(recoveredValue1481)).next();
                              com.spire.presentation.packages.spreog recoveredValue1540 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1539));
                              com.spire.presentation.packages.spreog recoveredValue1541 = recoveredValue1540;
                              java.lang.String recoveredValue1542 = ((com.spire.presentation.packages.spreog)(recoveredValue1540)).getValidPolicy();
                              java.lang.String recoveredValue1543 = recoveredValue1542;
                              boolean recoveredValue1544 = ((java.util.Set)(recoveredValue1289)).contains((java.lang.Object)(recoveredValue1543));
                              if ((recoveredValue1544 ? 1 : 0) != 0) {
                                 continue looprecoveredValue1482;
                              } else {
                                 continue looprecoveredValue1482;
                              }
                           }
                        }
                     } else {
                        java.util.ArrayList recoveredValue1545 = recoveredValue6[recoveredValue1476];
                        java.util.ArrayList recoveredValue1546 = recoveredValue1545;
                        int recoveredValue1547 = 0;
                        int recoveredValue1548 = (int)(recoveredValue1547);
                        int recoveredValue1549 = (int)(0);
                        looprecoveredValue1550: while (true) {
                           int recoveredValue1551 = ((java.util.List)(recoveredValue1546)).size();
                           if (recoveredValue1549 >= recoveredValue1551) {
                              int recoveredValue1552 = recoveredValue1476 + (1);
                              int recoveredValue1553 = (int)(recoveredValue1552);
                              int recoveredValue1554 = (int)(recoveredValue1552);
                              recoveredValue1476 = recoveredValue1553;
                              recoveredValue1477 = recoveredValue1554;
                              continue looprecoveredValue1478;
                           } else {
                              java.lang.Object recoveredValue1555 = ((java.util.List)(recoveredValue1546)).get((int)(recoveredValue1548));
                              com.spire.presentation.packages.spreog recoveredValue1556 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue1555));
                              com.spire.presentation.packages.spreog recoveredValue1557 = recoveredValue1556;
                              java.lang.String recoveredValue1558 = "2.5.29.32.0";
                              java.lang.String recoveredValue1559 = ((com.spire.presentation.packages.spreog)(recoveredValue1557)).getValidPolicy();
                              boolean recoveredValue1560 = ((java.lang.String)(recoveredValue1558)).equals((java.lang.Object)(recoveredValue1559));
                              if ((recoveredValue1560 ? 1 : 0) == 0) {
                                 int recoveredValue1561 = recoveredValue1548 + (1);
                                 int recoveredValue1562 = (int)(recoveredValue1561);
                                 int recoveredValue1563 = (int)(recoveredValue1561);
                                 recoveredValue1548 = recoveredValue1562;
                                 recoveredValue1549 = recoveredValue1563;
                                 continue looprecoveredValue1550;
                              } else {
                                 java.util.Iterator recoveredValue1564 = ((com.spire.presentation.packages.spreog)(recoveredValue1557)).getChildren();
                                 java.util.Iterator recoveredValue1565 = recoveredValue1564;
                                 java.util.Iterator recoveredValue1566 = (java.util.Iterator)(recoveredValue1564);
                                 looprecoveredValue1567: while (true) {
                                    boolean recoveredValue1568 = ((java.util.Iterator)(recoveredValue1566)).hasNext();
                                    if ((recoveredValue1568 ? 1 : 0) == 0) {
                                       int recoveredValue1569 = recoveredValue1548 + (1);
                                       int recoveredValue1570 = (int)(recoveredValue1569);
                                       int recoveredValue1571 = (int)(recoveredValue1569);
                                       recoveredValue1548 = recoveredValue1570;
                                       recoveredValue1549 = recoveredValue1571;
                                       continue looprecoveredValue1550;
                                    } else {
                                       java.lang.Object recoveredValue1572 = ((java.util.Iterator)(recoveredValue1565)).next();
                                       boolean recoveredValue1573 = ((java.util.Set)(recoveredValue1474)).add((java.lang.Object)(recoveredValue1572));
                                       java.util.Iterator recoveredValue1574 = (java.util.Iterator)(recoveredValue1565);
                                       recoveredValue1566 = recoveredValue1574;
                                       continue looprecoveredValue1567;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.security.cert.PKIXParameters recoveredValue1575 = ((com.spire.presentation.packages.sprvfg)(this)).spr_u203C_;
            boolean recoveredValue1576 = ((java.security.cert.PKIXParameters)(recoveredValue1575)).isExplicitPolicyRequired();
            if (!((recoveredValue1576 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprxlg recoveredValue1581 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("eYTHv]RTtYPUCKCN\bY^LJUEURlIPO__"))))));
               com.spire.presentation.packages.sprxlg recoveredValue1582 = recoveredValue1581;
               com.spire.presentation.packages.sprvig recoveredValue1585 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1582), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprvfg)(this)).spr_u2030_)), (int)(recoveredValue1291));
               throw recoveredValue1585;
            }
            java.lang.Object recoveredValue1586 = null;
            if (recoveredValue1335 > 0) {
               java.lang.Object recoveredValue1587 = recoveredValue1586;
               return;
            } else {
               if (!(recoveredValue1586 != null)) {
                  com.spire.presentation.packages.sprxlg recoveredValue1592 = new com.spire.presentation.packages.sprxlg((java.lang.String)(("com.spire.psmodel.security.pkix.CertPathReviewerMessages")), (java.lang.String)((com.spire.presentation.packages.sprmaca.spr_u2156__u201C_((java.lang.String)(("\u007fCNRlGHNnCJOYQYT\u0012ORP]JUBlIPO__"))))));
                  com.spire.presentation.packages.sprxlg recoveredValue1593 = recoveredValue1592;
                  com.spire.presentation.packages.sprvig recoveredValue1595 = new com.spire.presentation.packages.sprvig((com.spire.presentation.packages.sprxlg)(recoveredValue1593));
                  throw recoveredValue1595;
               }
               java.lang.Object recoveredValue1596 = recoveredValue1586;
               return;
            }
         }
      } catch (com.spire.presentation.packages.sprvig recoveredValue1597) {
         com.spire.presentation.packages.sprxlg recoveredValue1598 = ((com.spire.presentation.packages.sprvig)(recoveredValue1597)).spr_u2525__u2021_();
         int recoveredValue1599 = ((com.spire.presentation.packages.sprvig)(recoveredValue1597)).spr_u250D__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprvfg)(this)).spr_u250D__u2327_((com.spire.presentation.packages.sprxlg)(recoveredValue1598), (int)(recoveredValue1599));
         java.lang.Object recoveredValue1600 = null;
         return;
      }
   }

   private java.lang.String spr_u257C__u201C_(byte[] arg0) {
      try {
         java.net.InetAddress recoveredValue0 = java.net.InetAddress.getByAddress((byte[])(arg0));
         java.lang.String recoveredValue1 = ((java.net.InetAddress)(recoveredValue0)).getHostAddress();
         java.lang.String recoveredValue2 = recoveredValue1;
         return (java.lang.String)(recoveredValue2);
      } catch (java.lang.Exception recoveredValue3) {
         java.lang.StringBuffer recoveredValue5 = new java.lang.StringBuffer();
         java.lang.StringBuffer recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = arg0.length;
            if (recoveredValue9 == recoveredValue11) {
               java.lang.String recoveredValue12 = ((java.lang.StringBuffer)(recoveredValue6)).toString();
               java.lang.String recoveredValue13 = recoveredValue12;
               return (java.lang.String)(recoveredValue12);
            } else {
               byte recoveredValue14 = arg0[recoveredValue8];
               int recoveredValue15 = (recoveredValue14 & 255);
               java.lang.String recoveredValue16 = java.lang.Integer.toHexString((int)(recoveredValue15));
               java.lang.StringBuffer recoveredValue17 = ((java.lang.StringBuffer)(recoveredValue6)).append((java.lang.String)(recoveredValue16));
               int recoveredValue18 = recoveredValue8 + (1);
               java.lang.StringBuffer recoveredValue19 = ((java.lang.StringBuffer)(recoveredValue6)).append((char)((char)(32)));
               int recoveredValue20 = (int)(recoveredValue18);
               int recoveredValue21 = (int)(recoveredValue18);
               recoveredValue8 = recoveredValue20;
               recoveredValue9 = recoveredValue21;
               continue looprecoveredValue10;
            }
         }
      }
   }
}
