package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRL;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.security.auth.x500.X500Principal;

public class sprzhg extends PKIXCertPathChecker {
   private final long spr_u00AC_;
   private Date spr_uFE3B_;
   private final sprrr spr_u203B_;
   private final Set<TrustAnchor> spr_u00A7_;
   private final Date spr_u2046_;
   private X509Certificate spr_u2122_;
   private final int spr_u2021_;
   private final boolean spr_u2022_;
   private final List<CertStore> spr_u00AE_;
   private final boolean spr_u00A9_;
   private X500Principal spr_u2019_;
   public static final String[] spr_u00B6_;
   private static Logger spr_u201C_ = Logger.getLogger(sprzhg.class.getName());
   private final Map<X500Principal, Long> spr_u2018_ ;
   private PublicKey spr_u2020_;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   private final List<sprug<CRL>> spr_u201D_;
   private final long spr_u2031_;

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("F]@CVPZUZVW");
      astring[1] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*,8\n.$1;.$(:$");
      astring[2] = sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Prp\\^CA\\^Z@V");
      astring[3] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("('/(%((5 .'\u0002! '&,%");
      astring[4] = sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("@FCVA@VWVW");
      astring[5] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*$:2(5 .'\u000e/\u000e9$; =(&/");
      astring[6] = sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("PVAGZUZPRGV{\\_W");
      astring[7] = "unknown";
      astring[8] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("3,,&7,\u0007;.$\u0002\u001b\r");
      astring[9] = sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("CAZEZ_VTVdZG[WARD]");
      astring[10] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0000\n.$1;.$(:$");
      spr_u00B6_ = astring;
   }

   @Override
   public Object clone() {
      return this;
   }

   public static List<sprkl> spr_u21A0__u2326_/* $VF was: spr↠⌦ */(sprvcm sprvcm, Map<sprigm, sprkl> map) throws sprglg {
      if (sprvcm == null) {
         return Collections.emptyList();
      }

      sprjgm[] asprjgm;
      try {
         asprjgm = sprvcm.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
      } catch (Exception exception) {
         throw new sprglg(
            sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\\F_W\u0013]\\G\u0013AVRW\u0013WZ@GAZQFGZ\\]\u0013C\\Z]G@\u0013P\\F_W\u0013]\\G\u0013QV\u0013AVRW"), exception
         );
      }

      ArrayList arraylist = new ArrayList();

      int i;
      for (int l = i = 0; l < asprjgm.length; l = ++i) {
         sprhhm sprhhm;
         if ((sprhhm = asprjgm[i].spr_u3181__u21A0_/* $VF was: sprㆁ↠ */()) != null && sprhhm.spr_u2583_/* $VF was: spr▃ */() == 0) {
            sprigm[] asprigm = spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprhhm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2542__u2019_/* $VF was: spr╂’ */();

            int j;
            for (int k = j = 0; k < asprigm.length; k = ++j) {
               sprkl sprkl;
               if ((sprkl = (sprkl)map.get(asprigm[j])) != null) {
                  arraylist.add(sprkl);
               }
            }
         }
      }

      return arraylist;
   }

   @Override
   public void check(java.security.cert.Certificate arg0, java.util.Collection<java.lang.String> arg1) throws java.security.cert.CertPathValidatorException {
      java.security.cert.X509Certificate recoveredValue0 = (java.security.cert.X509Certificate)((java.lang.Object)(arg0));
      java.security.cert.X509Certificate recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2022_;
      joinrecoveredValue3: {
if ((recoveredValue2 ? 1 : 0) == 0) {
         
         break joinrecoveredValue3;
      } else {
         int recoveredValue5 = ((java.security.cert.X509Certificate)(recoveredValue1)).getBasicConstraints();
         if (!(recoveredValue5 == -1)) {
            javax.security.auth.x500.X500Principal recoveredValue6 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue6;
            java.security.PublicKey recoveredValue7 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue7;
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
            return;
         }
         
         break joinrecoveredValue3;
      }
      }
      java.lang.Object recoveredValue9 = null;
      javax.security.auth.x500.X500Principal recoveredValue10 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_;
      if (recoveredValue10 != null) {
         java.util.ArrayList recoveredValue12 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprmdk recoveredValue58;
         java.security.cert.PKIXParameters recoveredValue59;
         int recoveredValue60;
         tryExitrecoveredValue14: {
   try {
            java.security.cert.PKIXParameters recoveredValue17 = new java.security.cert.PKIXParameters((java.util.Set)((((com.spire.presentation.packages.sprzhg)(this)).spr_u00A7_)));
            java.security.cert.PKIXParameters recoveredValue18 = recoveredValue17;
            ((java.security.cert.PKIXParameters)(recoveredValue18)).setRevocationEnabled((boolean)(((0 & 1) != 0)));
            java.util.Date recoveredValue19 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
            ((java.security.cert.PKIXParameters)(recoveredValue18)).setDate((java.util.Date)(recoveredValue19));
            int recoveredValue20 = 0;
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               java.util.List recoveredValue24 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
               int recoveredValue25 = ((java.util.List)(recoveredValue24)).size();
               if (recoveredValue22 == recoveredValue25) {
                  com.spire.presentation.packages.sprmdk recoveredValue27 = new com.spire.presentation.packages.sprmdk((java.security.cert.PKIXParameters)(recoveredValue18));
                  com.spire.presentation.packages.sprmdk recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2021_;
                  com.spire.presentation.packages.sprmdk recoveredValue30 = ((com.spire.presentation.packages.sprmdk)(recoveredValue27)).spr_u2506__u2021_((int)(recoveredValue29));
                  recoveredValue58 = (com.spire.presentation.packages.sprmdk)(recoveredValue28);
   recoveredValue59 = (java.security.cert.PKIXParameters)(recoveredValue18);
   recoveredValue60 = (int)(recoveredValue21);
                  break tryExitrecoveredValue14;
               } else {
                  java.util.logging.Logger recoveredValue32 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                  java.util.logging.Level recoveredValue33 = java.util.logging.Level.INFO;
                  boolean recoveredValue34 = ((java.util.logging.Logger)(recoveredValue32)).isLoggable((java.util.logging.Level)(recoveredValue33));
                  joinrecoveredValue35: {
            if ((recoveredValue34 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue35;
                  } else {
                     java.util.List recoveredValue37 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
                     java.lang.Object recoveredValue38 = ((java.util.List)(recoveredValue37)).get((int)(recoveredValue21));
                     java.security.cert.CertStore recoveredValue39 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue38));
                     this.spr_u2154__u2328_((java.util.List<javax.security.auth.x500.X500Principal>)(recoveredValue13), (java.security.cert.CertStore)(recoveredValue39));
                     
                     break joinrecoveredValue35;
                  }
                  }
                  java.util.List recoveredValue41 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
                  int recoveredValue42 = recoveredValue21 + (1);
                  java.lang.Object recoveredValue43 = ((java.util.List)(recoveredValue41)).get((int)(recoveredValue21));
                  java.security.cert.CertStore recoveredValue44 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue43));
                  ((java.security.cert.PKIXParameters)(recoveredValue18)).addCertStore((java.security.cert.CertStore)(recoveredValue44));
                  int recoveredValue45 = (int)(recoveredValue42);
                  int recoveredValue46 = (int)(recoveredValue42);
                  recoveredValue21 = recoveredValue45;
                  recoveredValue22 = recoveredValue46;
                  continue looprecoveredValue23;
               }
            }
         } catch (java.security.GeneralSecurityException recoveredValue47) {
            java.lang.RuntimeException recoveredValue57 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(("VAA\\A\u0013@VGGZ]T\u0013FC\u0013QR@VcRAR^@\t\u0013"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue47)).getMessage())))))).toString())));
            throw recoveredValue57;
         }
         }
         int recoveredValue61 = 0;
         int recoveredValue63 = (int)(recoveredValue61);
         int recoveredValue64 = (int)(0);
         int recoveredValue87;
         loopExitrecoveredValue62: {
   looprecoveredValue65: while (true) {
            java.util.List recoveredValue66 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
            int recoveredValue67 = ((java.util.List)(recoveredValue66)).size();
            if (recoveredValue64 == recoveredValue67) {
               recoveredValue87 = (int)(recoveredValue63);
               break loopExitrecoveredValue62;
            } else {
               java.util.logging.Logger recoveredValue69 = com.spire.presentation.packages.sprzhg.spr_u201C_;
               java.util.logging.Level recoveredValue70 = java.util.logging.Level.INFO;
               boolean recoveredValue71 = ((java.util.logging.Logger)(recoveredValue69)).isLoggable((java.util.logging.Level)(recoveredValue70));
               joinrecoveredValue72: {
         if ((recoveredValue71 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue72;
               } else {
                  java.util.List recoveredValue74 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
                  java.lang.Object recoveredValue75 = ((java.util.List)(recoveredValue74)).get((int)(recoveredValue63));
                  com.spire.presentation.packages.sprug recoveredValue76 = (com.spire.presentation.packages.sprug)((java.lang.Object)(recoveredValue75));
                  this.spr_u00A7__u2326_((java.util.List<javax.security.auth.x500.X500Principal>)(recoveredValue13), (com.spire.presentation.packages.sprug<java.security.cert.CRL>)(recoveredValue76));
                  
                  break joinrecoveredValue72;
               }
               }
               java.util.List recoveredValue79;
               java.lang.Object recoveredValue80;
               int recoveredValue81;
               com.spire.presentation.packages.sprug recoveredValue82;
               com.spire.presentation.packages.sprkgg recoveredValue83 = new com.spire.presentation.packages.sprkgg((switch (0) { default -> {
                  recoveredValue79 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
                  recoveredValue80 = ((java.util.List)(recoveredValue79)).get((int)(recoveredValue63));
                  recoveredValue81 = recoveredValue63 + (1);
                  recoveredValue82 = (com.spire.presentation.packages.sprug)((java.lang.Object)(recoveredValue80));
                  yield (com.spire.presentation.packages.sprug)(recoveredValue82);
               } }));
               com.spire.presentation.packages.sprmdk recoveredValue84 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue83));
               int recoveredValue85 = (int)(recoveredValue81);
               int recoveredValue86 = (int)(recoveredValue81);
               recoveredValue63 = recoveredValue85;
               recoveredValue64 = recoveredValue86;
               continue looprecoveredValue65;
            }
         }
         }
         boolean recoveredValue88 = ((java.util.List)(recoveredValue13)).isEmpty();
         if ((recoveredValue88 ? 1 : 0) == 0) {
            java.util.logging.Logger recoveredValue89 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue90 = java.util.logging.Level.FINE;
            boolean recoveredValue91 = ((java.util.logging.Logger)(recoveredValue89)).isLoggable((java.util.logging.Level)(recoveredValue90));
            if ((recoveredValue91 ? 1 : 0) == 0) {
               java.util.logging.Logger recoveredValue92 = com.spire.presentation.packages.sprzhg.spr_u201C_;
               java.util.logging.Level recoveredValue93 = java.util.logging.Level.INFO;
               java.lang.StringBuilder recoveredValue95 = new java.lang.StringBuilder();
               java.lang.String recoveredValue96 = "P\\]UZTFAVW\u0013DZG[\u0013";
               java.lang.String recoveredValue97 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue96));
               java.lang.StringBuilder recoveredValue98 = ((java.lang.StringBuilder)(recoveredValue95)).insert((int)(0), (java.lang.String)(recoveredValue97));
               int recoveredValue99 = ((java.util.List)(recoveredValue13)).size();
               java.lang.StringBuilder recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue98)).append((int)(recoveredValue99));
               java.lang.String recoveredValue101 = "i1;$d-& -$-a\n\u0013\u00052";
               java.lang.String recoveredValue102 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
               java.lang.StringBuilder recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue100)).append((java.lang.String)(recoveredValue102));
               java.lang.String recoveredValue104 = ((java.lang.StringBuilder)(recoveredValue103)).toString();
               ((java.util.logging.Logger)(recoveredValue92)).log((java.util.logging.Level)(recoveredValue93), (java.lang.String)(recoveredValue104));
               com.spire.presentation.packages.sprgak recoveredValue105 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue106 = recoveredValue105;
               java.util.Date recoveredValue107 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
               java.util.Date recoveredValue108 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue105), (java.util.Date)(recoveredValue107));
               java.util.Date recoveredValue109 = recoveredValue108;
               tryExitrecoveredValue110: {
         try {
                  java.util.Date recoveredValue111 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                  java.security.cert.X509Certificate recoveredValue112 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                  java.security.PublicKey recoveredValue113 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                  java.util.ArrayList recoveredValue115 = new java.util.ArrayList();
                  com.spire.presentation.packages.sprrr recoveredValue116 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue106), (java.util.Date)(recoveredValue111), (java.util.Date)(recoveredValue109), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue112), (java.security.PublicKey)(recoveredValue113), (java.util.List)(recoveredValue115), (com.spire.presentation.packages.sprrr)(recoveredValue116));
                  
                  break tryExitrecoveredValue110;
               } catch (com.spire.presentation.packages.sprglg recoveredValue118) {
                  java.security.cert.CertPathValidatorException recoveredValue122 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue118)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue118)).getCause())));
                  throw recoveredValue122;
               } catch (com.spire.presentation.packages.sprmmg recoveredValue123) {
                  com.spire.presentation.packages.sprlem recoveredValue124 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                  java.lang.String recoveredValue125 = ((com.spire.presentation.packages.sprlem)(recoveredValue124)).spr_u2539__u2018_();
                  byte[] recoveredValue126 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue125));
                  if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue126)))) {
                     throw recoveredValue123;
                  }
                  java.util.Set recoveredValue140;
                  tryExitrecoveredValue127: {
            try {
                     javax.security.auth.x500.X500Principal recoveredValue128 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                     com.spire.presentation.packages.sprlem recoveredValue129 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                     com.spire.presentation.packages.sprxgf recoveredValue130 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue129));
                     com.spire.presentation.packages.sprrr recoveredValue131 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                     java.util.Set recoveredValue132 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue128), (java.util.Date)(recoveredValue109), (com.spire.presentation.packages.sprxgf)(recoveredValue130), (com.spire.presentation.packages.sprrr)(recoveredValue131));
                     java.util.Set recoveredValue133 = recoveredValue132;
                     recoveredValue140 = (java.util.Set)(recoveredValue133);
                     break tryExitrecoveredValue127;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue135) {
                     java.security.cert.CertPathValidatorException recoveredValue139 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue135)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue135)).getCause())));
                     throw recoveredValue139;
                  }
                  }
                  boolean recoveredValue141 = ((java.util.Set)(recoveredValue140)).isEmpty();
                  if ((recoveredValue141 ? 1 : 0) != 0) {
                     boolean recoveredValue142 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                     if (!((recoveredValue142 ? 1 : 0) != 0)) {
                        throw recoveredValue123;
                     }
                     javax.security.auth.x500.X500Principal recoveredValue143 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                     javax.security.auth.x500.X500Principal recoveredValue144 = recoveredValue143;
                     java.util.Map recoveredValue145 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                     java.lang.Object recoveredValue146 = ((java.util.Map)(recoveredValue145)).get((java.lang.Object)(recoveredValue144));
                     java.lang.Long recoveredValue147 = (java.lang.Long)((java.lang.Object)(recoveredValue146));
                     java.lang.Long recoveredValue148 = recoveredValue147;
                     if (recoveredValue147 == null) {
                        java.util.Map recoveredValue149 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                        long recoveredValue150 = java.lang.System.currentTimeMillis();
                        java.lang.Long recoveredValue151 = java.lang.Long.valueOf((long)(recoveredValue150));
                        java.lang.Object recoveredValue152 = ((java.util.Map)(recoveredValue149)).put((java.lang.Object)(recoveredValue144), (java.lang.Object)(recoveredValue151));
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                        java.security.PublicKey recoveredValue153 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue153;
                        javax.security.auth.x500.X500Principal recoveredValue154 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue154;
                        return;
                     } else {
                        long recoveredValue155 = java.lang.System.currentTimeMillis();
                        long recoveredValue156 = ((java.lang.Long)(recoveredValue148)).longValue();
                        long recoveredValue157 = (recoveredValue155 - recoveredValue156);
                        long recoveredValue158 = recoveredValue157;
                        long recoveredValue159 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                        int recoveredValue160 = (recoveredValue159 > -1L ? 1 : recoveredValue159 == -1L ? 0 : -1);
                        if (recoveredValue160 == 0) {
                           long recoveredValue161 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                           int recoveredValue162 = (recoveredValue158 > recoveredValue161 ? 1 : recoveredValue158 == recoveredValue161 ? 0 : -1);
                           if (recoveredValue162 >= 0) {
                              java.util.logging.Logger recoveredValue163 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue164 = java.util.logging.Level.SEVERE;
                              java.lang.StringBuilder recoveredValue166 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue167 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue168 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue167));
                              java.lang.StringBuilder recoveredValue169 = ((java.lang.StringBuilder)(recoveredValue166)).insert((int)(0), (java.lang.String)(recoveredValue168));
                              java.lang.StringBuilder recoveredValue170 = ((java.lang.StringBuilder)(recoveredValue169)).append((java.lang.Object)(recoveredValue144));
                              java.lang.String recoveredValue171 = "c";
                              java.lang.String recoveredValue172 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
                              java.lang.StringBuilder recoveredValue173 = ((java.lang.StringBuilder)(recoveredValue170)).append((java.lang.String)(recoveredValue172));
                              java.lang.String recoveredValue174 = ((java.lang.StringBuilder)(recoveredValue173)).toString();
                              ((java.util.logging.Logger)(recoveredValue163)).log((java.util.logging.Level)(recoveredValue164), (java.lang.String)(recoveredValue174));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue175 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue175;
                              javax.security.auth.x500.X500Principal recoveredValue176 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue176;
                              return;
                           } else {
                              java.util.logging.Logger recoveredValue177 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue178 = java.util.logging.Level.WARNING;
                              java.lang.StringBuilder recoveredValue180 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue181 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue182 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue181));
                              java.lang.StringBuilder recoveredValue183 = ((java.lang.StringBuilder)(recoveredValue180)).insert((int)(0), (java.lang.String)(recoveredValue182));
                              java.lang.StringBuilder recoveredValue184 = ((java.lang.StringBuilder)(recoveredValue183)).append((java.lang.Object)(recoveredValue144));
                              java.lang.String recoveredValue185 = "c";
                              java.lang.String recoveredValue186 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue185));
                              java.lang.StringBuilder recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue184)).append((java.lang.String)(recoveredValue186));
                              java.lang.String recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue187)).toString();
                              ((java.util.logging.Logger)(recoveredValue177)).log((java.util.logging.Level)(recoveredValue178), (java.lang.String)(recoveredValue188));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue189 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue189;
                              javax.security.auth.x500.X500Principal recoveredValue190 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue190;
                              return;
                           }
                        } else {
                           long recoveredValue191 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                           int recoveredValue192 = (recoveredValue191 > recoveredValue158 ? 1 : recoveredValue191 == recoveredValue158 ? 0 : -1);
                           if (!(recoveredValue192 >= 0)) {
                              throw recoveredValue123;
                           }
                           long recoveredValue193 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                           int recoveredValue194 = (recoveredValue158 > recoveredValue193 ? 1 : recoveredValue158 == recoveredValue193 ? 0 : -1);
                           if (recoveredValue194 >= 0) {
                              java.util.logging.Logger recoveredValue195 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue196 = java.util.logging.Level.SEVERE;
                              java.lang.StringBuilder recoveredValue198 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue199 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue200 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue199));
                              java.lang.StringBuilder recoveredValue201 = ((java.lang.StringBuilder)(recoveredValue198)).insert((int)(0), (java.lang.String)(recoveredValue200));
                              java.lang.StringBuilder recoveredValue202 = ((java.lang.StringBuilder)(recoveredValue201)).append((java.lang.Object)(recoveredValue144));
                              java.lang.String recoveredValue203 = "c";
                              java.lang.String recoveredValue204 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue203));
                              java.lang.StringBuilder recoveredValue205 = ((java.lang.StringBuilder)(recoveredValue202)).append((java.lang.String)(recoveredValue204));
                              java.lang.String recoveredValue206 = ((java.lang.StringBuilder)(recoveredValue205)).toString();
                              ((java.util.logging.Logger)(recoveredValue195)).log((java.util.logging.Level)(recoveredValue196), (java.lang.String)(recoveredValue206));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue207 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue207;
                              javax.security.auth.x500.X500Principal recoveredValue208 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue208;
                              return;
                           } else {
                              java.util.logging.Logger recoveredValue209 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue210 = java.util.logging.Level.WARNING;
                              java.lang.StringBuilder recoveredValue212 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue213 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue214 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue213));
                              java.lang.StringBuilder recoveredValue215 = ((java.lang.StringBuilder)(recoveredValue212)).insert((int)(0), (java.lang.String)(recoveredValue214));
                              java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue215)).append((java.lang.Object)(recoveredValue144));
                              java.lang.String recoveredValue217 = "c";
                              java.lang.String recoveredValue218 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
                              java.lang.StringBuilder recoveredValue219 = ((java.lang.StringBuilder)(recoveredValue216)).append((java.lang.String)(recoveredValue218));
                              java.lang.String recoveredValue220 = ((java.lang.StringBuilder)(recoveredValue219)).toString();
                              ((java.util.logging.Logger)(recoveredValue209)).log((java.util.logging.Level)(recoveredValue210), (java.lang.String)(recoveredValue220));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue221 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue221;
                              javax.security.auth.x500.X500Principal recoveredValue222 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue222;
                              return;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprgak recoveredValue246;
                     java.util.Date recoveredValue247;
                     tryExitrecoveredValue223: {
               try {
                        com.spire.presentation.packages.sprkgg recoveredValue227 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue140)))));
                        com.spire.presentation.packages.sprmdk recoveredValue228 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue227));
                        com.spire.presentation.packages.sprgak recoveredValue229 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
                        com.spire.presentation.packages.sprgak recoveredValue230 = recoveredValue229;
                        java.util.Date recoveredValue231 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                        java.util.Date recoveredValue232 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue229), (java.util.Date)(recoveredValue231));
                        java.util.Date recoveredValue233 = recoveredValue232;
                        java.util.Date recoveredValue234 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                        java.security.cert.X509Certificate recoveredValue235 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                        java.security.PublicKey recoveredValue236 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                        java.util.ArrayList recoveredValue238 = new java.util.ArrayList();
                        com.spire.presentation.packages.sprrr recoveredValue239 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue230), (java.util.Date)(recoveredValue234), (java.util.Date)(recoveredValue233), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue235), (java.security.PublicKey)(recoveredValue236), (java.util.List)(recoveredValue238), (com.spire.presentation.packages.sprrr)(recoveredValue239));
                        recoveredValue246 = (com.spire.presentation.packages.sprgak)(recoveredValue230);
               recoveredValue247 = (java.util.Date)(recoveredValue233);
                        break tryExitrecoveredValue223;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue241) {
                        java.security.cert.CertPathValidatorException recoveredValue245 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue241)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue241)).getCause())));
                        throw recoveredValue245;
                     }
                     }
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue248 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue248;
                     javax.security.auth.x500.X500Principal recoveredValue249 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue249;
                     return;
                  }
               }
               }
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
               java.security.PublicKey recoveredValue250 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue250;
               javax.security.auth.x500.X500Principal recoveredValue251 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue251;
               return;
            } else {
               int recoveredValue252 = 0;
               int recoveredValue253 = (int)(recoveredValue252);
               int recoveredValue254 = (int)(0);
               looprecoveredValue255: while (true) {
                  int recoveredValue256 = ((java.util.List)(recoveredValue13)).size();
                  if (recoveredValue254 == recoveredValue256) {
                     com.spire.presentation.packages.sprgak recoveredValue257 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
                     com.spire.presentation.packages.sprgak recoveredValue258 = recoveredValue257;
                     java.util.Date recoveredValue259 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                     java.util.Date recoveredValue260 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue257), (java.util.Date)(recoveredValue259));
                     java.util.Date recoveredValue261 = recoveredValue260;
                     tryExitrecoveredValue262: {
               try {
                        java.util.Date recoveredValue263 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                        java.security.cert.X509Certificate recoveredValue264 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                        java.security.PublicKey recoveredValue265 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                        java.util.ArrayList recoveredValue267 = new java.util.ArrayList();
                        com.spire.presentation.packages.sprrr recoveredValue268 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue258), (java.util.Date)(recoveredValue263), (java.util.Date)(recoveredValue261), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue264), (java.security.PublicKey)(recoveredValue265), (java.util.List)(recoveredValue267), (com.spire.presentation.packages.sprrr)(recoveredValue268));
                        
                        break tryExitrecoveredValue262;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue270) {
                        java.security.cert.CertPathValidatorException recoveredValue274 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue270)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue270)).getCause())));
                        throw recoveredValue274;
                     } catch (com.spire.presentation.packages.sprmmg recoveredValue275) {
                        com.spire.presentation.packages.sprlem recoveredValue276 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                        java.lang.String recoveredValue277 = ((com.spire.presentation.packages.sprlem)(recoveredValue276)).spr_u2539__u2018_();
                        byte[] recoveredValue278 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue277));
                        if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue278)))) {
                           throw recoveredValue275;
                        }
                        java.util.Set recoveredValue292;
                        tryExitrecoveredValue279: {
                  try {
                           javax.security.auth.x500.X500Principal recoveredValue280 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                           com.spire.presentation.packages.sprlem recoveredValue281 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                           com.spire.presentation.packages.sprxgf recoveredValue282 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue281));
                           com.spire.presentation.packages.sprrr recoveredValue283 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                           java.util.Set recoveredValue284 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue280), (java.util.Date)(recoveredValue261), (com.spire.presentation.packages.sprxgf)(recoveredValue282), (com.spire.presentation.packages.sprrr)(recoveredValue283));
                           java.util.Set recoveredValue285 = recoveredValue284;
                           recoveredValue292 = (java.util.Set)(recoveredValue285);
                           break tryExitrecoveredValue279;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue287) {
                           java.security.cert.CertPathValidatorException recoveredValue291 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue287)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue287)).getCause())));
                           throw recoveredValue291;
                        }
                        }
                        boolean recoveredValue293 = ((java.util.Set)(recoveredValue292)).isEmpty();
                        if ((recoveredValue293 ? 1 : 0) != 0) {
                           boolean recoveredValue294 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                           if (!((recoveredValue294 ? 1 : 0) != 0)) {
                              throw recoveredValue275;
                           }
                           javax.security.auth.x500.X500Principal recoveredValue295 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                           javax.security.auth.x500.X500Principal recoveredValue296 = recoveredValue295;
                           java.util.Map recoveredValue297 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                           java.lang.Object recoveredValue298 = ((java.util.Map)(recoveredValue297)).get((java.lang.Object)(recoveredValue296));
                           java.lang.Long recoveredValue299 = (java.lang.Long)((java.lang.Object)(recoveredValue298));
                           java.lang.Long recoveredValue300 = recoveredValue299;
                           if (recoveredValue299 == null) {
                              java.util.Map recoveredValue301 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                              long recoveredValue302 = java.lang.System.currentTimeMillis();
                              java.lang.Long recoveredValue303 = java.lang.Long.valueOf((long)(recoveredValue302));
                              java.lang.Object recoveredValue304 = ((java.util.Map)(recoveredValue301)).put((java.lang.Object)(recoveredValue296), (java.lang.Object)(recoveredValue303));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue305 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue305;
                              javax.security.auth.x500.X500Principal recoveredValue306 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue306;
                              return;
                           } else {
                              long recoveredValue307 = java.lang.System.currentTimeMillis();
                              long recoveredValue308 = ((java.lang.Long)(recoveredValue300)).longValue();
                              long recoveredValue309 = (recoveredValue307 - recoveredValue308);
                              long recoveredValue310 = recoveredValue309;
                              long recoveredValue311 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                              int recoveredValue312 = (recoveredValue311 > -1L ? 1 : recoveredValue311 == -1L ? 0 : -1);
                              if (recoveredValue312 == 0) {
                                 long recoveredValue313 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                                 int recoveredValue314 = (recoveredValue310 > recoveredValue313 ? 1 : recoveredValue310 == recoveredValue313 ? 0 : -1);
                                 if (recoveredValue314 >= 0) {
                                    java.util.logging.Logger recoveredValue315 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue316 = java.util.logging.Level.SEVERE;
                                    java.lang.StringBuilder recoveredValue318 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue319 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue320 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue319));
                                    java.lang.StringBuilder recoveredValue321 = ((java.lang.StringBuilder)(recoveredValue318)).insert((int)(0), (java.lang.String)(recoveredValue320));
                                    java.lang.StringBuilder recoveredValue322 = ((java.lang.StringBuilder)(recoveredValue321)).append((java.lang.Object)(recoveredValue296));
                                    java.lang.String recoveredValue323 = "c";
                                    java.lang.String recoveredValue324 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue323));
                                    java.lang.StringBuilder recoveredValue325 = ((java.lang.StringBuilder)(recoveredValue322)).append((java.lang.String)(recoveredValue324));
                                    java.lang.String recoveredValue326 = ((java.lang.StringBuilder)(recoveredValue325)).toString();
                                    ((java.util.logging.Logger)(recoveredValue315)).log((java.util.logging.Level)(recoveredValue316), (java.lang.String)(recoveredValue326));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue327 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue327;
                                    javax.security.auth.x500.X500Principal recoveredValue328 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue328;
                                    return;
                                 } else {
                                    java.util.logging.Logger recoveredValue329 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue330 = java.util.logging.Level.WARNING;
                                    java.lang.StringBuilder recoveredValue332 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue333 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue334 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue333));
                                    java.lang.StringBuilder recoveredValue335 = ((java.lang.StringBuilder)(recoveredValue332)).insert((int)(0), (java.lang.String)(recoveredValue334));
                                    java.lang.StringBuilder recoveredValue336 = ((java.lang.StringBuilder)(recoveredValue335)).append((java.lang.Object)(recoveredValue296));
                                    java.lang.String recoveredValue337 = "c";
                                    java.lang.String recoveredValue338 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue337));
                                    java.lang.StringBuilder recoveredValue339 = ((java.lang.StringBuilder)(recoveredValue336)).append((java.lang.String)(recoveredValue338));
                                    java.lang.String recoveredValue340 = ((java.lang.StringBuilder)(recoveredValue339)).toString();
                                    ((java.util.logging.Logger)(recoveredValue329)).log((java.util.logging.Level)(recoveredValue330), (java.lang.String)(recoveredValue340));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue341 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue341;
                                    javax.security.auth.x500.X500Principal recoveredValue342 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue342;
                                    return;
                                 }
                              } else {
                                 long recoveredValue343 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                                 int recoveredValue344 = (recoveredValue343 > recoveredValue310 ? 1 : recoveredValue343 == recoveredValue310 ? 0 : -1);
                                 if (!(recoveredValue344 >= 0)) {
                                    throw recoveredValue275;
                                 }
                                 long recoveredValue345 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                                 int recoveredValue346 = (recoveredValue310 > recoveredValue345 ? 1 : recoveredValue310 == recoveredValue345 ? 0 : -1);
                                 if (recoveredValue346 >= 0) {
                                    java.util.logging.Logger recoveredValue347 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue348 = java.util.logging.Level.SEVERE;
                                    java.lang.StringBuilder recoveredValue350 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue351 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue352 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue351));
                                    java.lang.StringBuilder recoveredValue353 = ((java.lang.StringBuilder)(recoveredValue350)).insert((int)(0), (java.lang.String)(recoveredValue352));
                                    java.lang.StringBuilder recoveredValue354 = ((java.lang.StringBuilder)(recoveredValue353)).append((java.lang.Object)(recoveredValue296));
                                    java.lang.String recoveredValue355 = "c";
                                    java.lang.String recoveredValue356 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue355));
                                    java.lang.StringBuilder recoveredValue357 = ((java.lang.StringBuilder)(recoveredValue354)).append((java.lang.String)(recoveredValue356));
                                    java.lang.String recoveredValue358 = ((java.lang.StringBuilder)(recoveredValue357)).toString();
                                    ((java.util.logging.Logger)(recoveredValue347)).log((java.util.logging.Level)(recoveredValue348), (java.lang.String)(recoveredValue358));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue359 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue359;
                                    javax.security.auth.x500.X500Principal recoveredValue360 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue360;
                                    return;
                                 } else {
                                    java.util.logging.Logger recoveredValue361 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue362 = java.util.logging.Level.WARNING;
                                    java.lang.StringBuilder recoveredValue364 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue365 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue366 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue365));
                                    java.lang.StringBuilder recoveredValue367 = ((java.lang.StringBuilder)(recoveredValue364)).insert((int)(0), (java.lang.String)(recoveredValue366));
                                    java.lang.StringBuilder recoveredValue368 = ((java.lang.StringBuilder)(recoveredValue367)).append((java.lang.Object)(recoveredValue296));
                                    java.lang.String recoveredValue369 = "c";
                                    java.lang.String recoveredValue370 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue369));
                                    java.lang.StringBuilder recoveredValue371 = ((java.lang.StringBuilder)(recoveredValue368)).append((java.lang.String)(recoveredValue370));
                                    java.lang.String recoveredValue372 = ((java.lang.StringBuilder)(recoveredValue371)).toString();
                                    ((java.util.logging.Logger)(recoveredValue361)).log((java.util.logging.Level)(recoveredValue362), (java.lang.String)(recoveredValue372));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue373 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue373;
                                    javax.security.auth.x500.X500Principal recoveredValue374 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue374;
                                    return;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprgak recoveredValue398;
                           java.util.Date recoveredValue399;
                           tryExitrecoveredValue375: {
                     try {
                              com.spire.presentation.packages.sprkgg recoveredValue379 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue292)))));
                              com.spire.presentation.packages.sprmdk recoveredValue380 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue379));
                              com.spire.presentation.packages.sprgak recoveredValue381 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
                              com.spire.presentation.packages.sprgak recoveredValue382 = recoveredValue381;
                              java.util.Date recoveredValue383 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                              java.util.Date recoveredValue384 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue381), (java.util.Date)(recoveredValue383));
                              java.util.Date recoveredValue385 = recoveredValue384;
                              java.util.Date recoveredValue386 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                              java.security.cert.X509Certificate recoveredValue387 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                              java.security.PublicKey recoveredValue388 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                              java.util.ArrayList recoveredValue390 = new java.util.ArrayList();
                              com.spire.presentation.packages.sprrr recoveredValue391 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue382), (java.util.Date)(recoveredValue386), (java.util.Date)(recoveredValue385), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue387), (java.security.PublicKey)(recoveredValue388), (java.util.List)(recoveredValue390), (com.spire.presentation.packages.sprrr)(recoveredValue391));
                              recoveredValue398 = (com.spire.presentation.packages.sprgak)(recoveredValue382);
                     recoveredValue399 = (java.util.Date)(recoveredValue385);
                              break tryExitrecoveredValue375;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue393) {
                              java.security.cert.CertPathValidatorException recoveredValue397 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue393)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue393)).getCause())));
                              throw recoveredValue397;
                           }
                           }
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue400 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue400;
                           javax.security.auth.x500.X500Principal recoveredValue401 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue401;
                           return;
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue402 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue402;
                     javax.security.auth.x500.X500Principal recoveredValue403 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue403;
                     return;
                  } else {
                     java.util.logging.Logger recoveredValue404 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                     java.util.logging.Level recoveredValue405 = java.util.logging.Level.FINE;
                     java.lang.StringBuilder recoveredValue407 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue408 = "P\\]UZTFAZ]T\u0013DZG[\u0013pa\u007f\u0013U\\A\u0013Z@@FVA\u0013\u0011";
                     java.lang.String recoveredValue409 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue408));
                     java.lang.StringBuilder recoveredValue410 = ((java.lang.StringBuilder)(recoveredValue407)).insert((int)(0), (java.lang.String)(recoveredValue409));
                     java.lang.Object recoveredValue411 = ((java.util.List)(recoveredValue13)).get((int)(recoveredValue253));
                     java.lang.StringBuilder recoveredValue412 = ((java.lang.StringBuilder)(recoveredValue410)).append((java.lang.Object)(recoveredValue411));
                     java.lang.String recoveredValue413 = "c";
                     java.lang.String recoveredValue414 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue413));
                     int recoveredValue415 = recoveredValue253 + (1);
                     java.lang.StringBuilder recoveredValue416 = ((java.lang.StringBuilder)(recoveredValue412)).append((java.lang.String)(recoveredValue414));
                     java.lang.String recoveredValue417 = ((java.lang.StringBuilder)(recoveredValue416)).toString();
                     ((java.util.logging.Logger)(recoveredValue404)).log((java.util.logging.Level)(recoveredValue405), (java.lang.String)(recoveredValue417));
                     int recoveredValue418 = (int)(recoveredValue415);
                     int recoveredValue419 = (int)(recoveredValue415);
                     recoveredValue253 = recoveredValue418;
                     recoveredValue254 = recoveredValue419;
                     continue looprecoveredValue255;
                  }
               }
            }
         } else {
            java.util.logging.Logger recoveredValue420 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue421 = java.util.logging.Level.INFO;
            java.lang.String recoveredValue422 = "\"&//(.4;$-a>(=)iqi1;$d-& -$-a\n\u0013\u00052";
            java.lang.String recoveredValue423 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue422));
            ((java.util.logging.Logger)(recoveredValue420)).log((java.util.logging.Level)(recoveredValue421), (java.lang.String)(recoveredValue423));
            com.spire.presentation.packages.sprgak recoveredValue424 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprgak recoveredValue425 = recoveredValue424;
            java.util.Date recoveredValue426 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
            java.util.Date recoveredValue427 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue424), (java.util.Date)(recoveredValue426));
            java.util.Date recoveredValue428 = recoveredValue427;
            tryExitrecoveredValue429: {
      try {
               java.util.Date recoveredValue430 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
               java.security.cert.X509Certificate recoveredValue431 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
               java.security.PublicKey recoveredValue432 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
               java.util.ArrayList recoveredValue434 = new java.util.ArrayList();
               com.spire.presentation.packages.sprrr recoveredValue435 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue425), (java.util.Date)(recoveredValue430), (java.util.Date)(recoveredValue428), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue431), (java.security.PublicKey)(recoveredValue432), (java.util.List)(recoveredValue434), (com.spire.presentation.packages.sprrr)(recoveredValue435));
               
               break tryExitrecoveredValue429;
            } catch (com.spire.presentation.packages.sprglg recoveredValue437) {
               java.security.cert.CertPathValidatorException recoveredValue441 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue437)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue437)).getCause())));
               throw recoveredValue441;
            } catch (com.spire.presentation.packages.sprmmg recoveredValue442) {
               com.spire.presentation.packages.sprlem recoveredValue443 = com.spire.presentation.packages.sprrdm.spr_u2046_;
               java.lang.String recoveredValue444 = ((com.spire.presentation.packages.sprlem)(recoveredValue443)).spr_u2539__u2018_();
               byte[] recoveredValue445 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue444));
               if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue445)))) {
                  throw recoveredValue442;
               }
               java.util.Set recoveredValue459;
               tryExitrecoveredValue446: {
         try {
                  javax.security.auth.x500.X500Principal recoveredValue447 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                  com.spire.presentation.packages.sprlem recoveredValue448 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                  com.spire.presentation.packages.sprxgf recoveredValue449 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue448));
                  com.spire.presentation.packages.sprrr recoveredValue450 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                  java.util.Set recoveredValue451 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue447), (java.util.Date)(recoveredValue428), (com.spire.presentation.packages.sprxgf)(recoveredValue449), (com.spire.presentation.packages.sprrr)(recoveredValue450));
                  java.util.Set recoveredValue452 = recoveredValue451;
                  recoveredValue459 = (java.util.Set)(recoveredValue452);
                  break tryExitrecoveredValue446;
               } catch (com.spire.presentation.packages.sprglg recoveredValue454) {
                  java.security.cert.CertPathValidatorException recoveredValue458 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue454)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue454)).getCause())));
                  throw recoveredValue458;
               }
               }
               boolean recoveredValue460 = ((java.util.Set)(recoveredValue459)).isEmpty();
               if ((recoveredValue460 ? 1 : 0) != 0) {
                  boolean recoveredValue461 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                  if (!((recoveredValue461 ? 1 : 0) != 0)) {
                     throw recoveredValue442;
                  }
                  javax.security.auth.x500.X500Principal recoveredValue462 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                  javax.security.auth.x500.X500Principal recoveredValue463 = recoveredValue462;
                  java.util.Map recoveredValue464 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                  java.lang.Object recoveredValue465 = ((java.util.Map)(recoveredValue464)).get((java.lang.Object)(recoveredValue463));
                  java.lang.Long recoveredValue466 = (java.lang.Long)((java.lang.Object)(recoveredValue465));
                  java.lang.Long recoveredValue467 = recoveredValue466;
                  if (recoveredValue466 == null) {
                     java.util.Map recoveredValue468 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                     long recoveredValue469 = java.lang.System.currentTimeMillis();
                     java.lang.Long recoveredValue470 = java.lang.Long.valueOf((long)(recoveredValue469));
                     java.lang.Object recoveredValue471 = ((java.util.Map)(recoveredValue468)).put((java.lang.Object)(recoveredValue463), (java.lang.Object)(recoveredValue470));
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue472 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue472;
                     javax.security.auth.x500.X500Principal recoveredValue473 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue473;
                     return;
                  } else {
                     long recoveredValue474 = java.lang.System.currentTimeMillis();
                     long recoveredValue475 = ((java.lang.Long)(recoveredValue467)).longValue();
                     long recoveredValue476 = (recoveredValue474 - recoveredValue475);
                     long recoveredValue477 = recoveredValue476;
                     long recoveredValue478 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                     int recoveredValue479 = (recoveredValue478 > -1L ? 1 : recoveredValue478 == -1L ? 0 : -1);
                     if (recoveredValue479 == 0) {
                        long recoveredValue480 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                        int recoveredValue481 = (recoveredValue477 > recoveredValue480 ? 1 : recoveredValue477 == recoveredValue480 ? 0 : -1);
                        if (recoveredValue481 >= 0) {
                           java.util.logging.Logger recoveredValue482 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue483 = java.util.logging.Level.SEVERE;
                           java.lang.StringBuilder recoveredValue485 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue486 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue487 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue486));
                           java.lang.StringBuilder recoveredValue488 = ((java.lang.StringBuilder)(recoveredValue485)).insert((int)(0), (java.lang.String)(recoveredValue487));
                           java.lang.StringBuilder recoveredValue489 = ((java.lang.StringBuilder)(recoveredValue488)).append((java.lang.Object)(recoveredValue463));
                           java.lang.String recoveredValue490 = "c";
                           java.lang.String recoveredValue491 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue490));
                           java.lang.StringBuilder recoveredValue492 = ((java.lang.StringBuilder)(recoveredValue489)).append((java.lang.String)(recoveredValue491));
                           java.lang.String recoveredValue493 = ((java.lang.StringBuilder)(recoveredValue492)).toString();
                           ((java.util.logging.Logger)(recoveredValue482)).log((java.util.logging.Level)(recoveredValue483), (java.lang.String)(recoveredValue493));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue494 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue494;
                           javax.security.auth.x500.X500Principal recoveredValue495 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue495;
                           return;
                        } else {
                           java.util.logging.Logger recoveredValue496 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue497 = java.util.logging.Level.WARNING;
                           java.lang.StringBuilder recoveredValue499 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue500 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue501 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue500));
                           java.lang.StringBuilder recoveredValue502 = ((java.lang.StringBuilder)(recoveredValue499)).insert((int)(0), (java.lang.String)(recoveredValue501));
                           java.lang.StringBuilder recoveredValue503 = ((java.lang.StringBuilder)(recoveredValue502)).append((java.lang.Object)(recoveredValue463));
                           java.lang.String recoveredValue504 = "c";
                           java.lang.String recoveredValue505 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue504));
                           java.lang.StringBuilder recoveredValue506 = ((java.lang.StringBuilder)(recoveredValue503)).append((java.lang.String)(recoveredValue505));
                           java.lang.String recoveredValue507 = ((java.lang.StringBuilder)(recoveredValue506)).toString();
                           ((java.util.logging.Logger)(recoveredValue496)).log((java.util.logging.Level)(recoveredValue497), (java.lang.String)(recoveredValue507));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue508 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue508;
                           javax.security.auth.x500.X500Principal recoveredValue509 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue509;
                           return;
                        }
                     } else {
                        long recoveredValue510 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                        int recoveredValue511 = (recoveredValue510 > recoveredValue477 ? 1 : recoveredValue510 == recoveredValue477 ? 0 : -1);
                        if (!(recoveredValue511 >= 0)) {
                           throw recoveredValue442;
                        }
                        long recoveredValue512 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                        int recoveredValue513 = (recoveredValue477 > recoveredValue512 ? 1 : recoveredValue477 == recoveredValue512 ? 0 : -1);
                        if (recoveredValue513 >= 0) {
                           java.util.logging.Logger recoveredValue514 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue515 = java.util.logging.Level.SEVERE;
                           java.lang.StringBuilder recoveredValue517 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue518 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue519 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue518));
                           java.lang.StringBuilder recoveredValue520 = ((java.lang.StringBuilder)(recoveredValue517)).insert((int)(0), (java.lang.String)(recoveredValue519));
                           java.lang.StringBuilder recoveredValue521 = ((java.lang.StringBuilder)(recoveredValue520)).append((java.lang.Object)(recoveredValue463));
                           java.lang.String recoveredValue522 = "c";
                           java.lang.String recoveredValue523 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue522));
                           java.lang.StringBuilder recoveredValue524 = ((java.lang.StringBuilder)(recoveredValue521)).append((java.lang.String)(recoveredValue523));
                           java.lang.String recoveredValue525 = ((java.lang.StringBuilder)(recoveredValue524)).toString();
                           ((java.util.logging.Logger)(recoveredValue514)).log((java.util.logging.Level)(recoveredValue515), (java.lang.String)(recoveredValue525));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue526 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue526;
                           javax.security.auth.x500.X500Principal recoveredValue527 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue527;
                           return;
                        } else {
                           java.util.logging.Logger recoveredValue528 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue529 = java.util.logging.Level.WARNING;
                           java.lang.StringBuilder recoveredValue531 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue532 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue533 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue532));
                           java.lang.StringBuilder recoveredValue534 = ((java.lang.StringBuilder)(recoveredValue531)).insert((int)(0), (java.lang.String)(recoveredValue533));
                           java.lang.StringBuilder recoveredValue535 = ((java.lang.StringBuilder)(recoveredValue534)).append((java.lang.Object)(recoveredValue463));
                           java.lang.String recoveredValue536 = "c";
                           java.lang.String recoveredValue537 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue536));
                           java.lang.StringBuilder recoveredValue538 = ((java.lang.StringBuilder)(recoveredValue535)).append((java.lang.String)(recoveredValue537));
                           java.lang.String recoveredValue539 = ((java.lang.StringBuilder)(recoveredValue538)).toString();
                           ((java.util.logging.Logger)(recoveredValue528)).log((java.util.logging.Level)(recoveredValue529), (java.lang.String)(recoveredValue539));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue540 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue540;
                           javax.security.auth.x500.X500Principal recoveredValue541 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue541;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprgak recoveredValue565;
                  java.util.Date recoveredValue566;
                  tryExitrecoveredValue542: {
            try {
                     com.spire.presentation.packages.sprkgg recoveredValue546 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue459)))));
                     com.spire.presentation.packages.sprmdk recoveredValue547 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue546));
                     com.spire.presentation.packages.sprgak recoveredValue548 = ((com.spire.presentation.packages.sprmdk)(recoveredValue58)).spr_u2535__u2013_();
                     com.spire.presentation.packages.sprgak recoveredValue549 = recoveredValue548;
                     java.util.Date recoveredValue550 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                     java.util.Date recoveredValue551 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue548), (java.util.Date)(recoveredValue550));
                     java.util.Date recoveredValue552 = recoveredValue551;
                     java.util.Date recoveredValue553 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                     java.security.cert.X509Certificate recoveredValue554 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                     java.security.PublicKey recoveredValue555 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                     java.util.ArrayList recoveredValue557 = new java.util.ArrayList();
                     com.spire.presentation.packages.sprrr recoveredValue558 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue549), (java.util.Date)(recoveredValue553), (java.util.Date)(recoveredValue552), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue554), (java.security.PublicKey)(recoveredValue555), (java.util.List)(recoveredValue557), (com.spire.presentation.packages.sprrr)(recoveredValue558));
                     recoveredValue565 = (com.spire.presentation.packages.sprgak)(recoveredValue549);
            recoveredValue566 = (java.util.Date)(recoveredValue552);
                     break tryExitrecoveredValue542;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue560) {
                     java.security.cert.CertPathValidatorException recoveredValue564 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue560)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue560)).getCause())));
                     throw recoveredValue564;
                  }
                  }
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                  java.security.PublicKey recoveredValue567 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue567;
                  javax.security.auth.x500.X500Principal recoveredValue568 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue568;
                  return;
               }
            }
            }
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
            java.security.PublicKey recoveredValue569 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue569;
            javax.security.auth.x500.X500Principal recoveredValue570 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue570;
            return;
         }
      } else {
         javax.security.auth.x500.X500Principal recoveredValue571 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
         ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue571;
         java.util.Set recoveredValue572 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A7_;
         java.util.Iterator recoveredValue573 = ((java.util.Set)(recoveredValue572)).iterator();
         java.util.Iterator recoveredValue574 = recoveredValue573;
         java.security.cert.TrustAnchor recoveredValue576 = (java.security.cert.TrustAnchor)((java.security.cert.TrustAnchor)(recoveredValue9));
         java.security.cert.TrustAnchor recoveredValue595;
         loopExitrecoveredValue575: {
   looprecoveredValue577: while (true) {
            boolean recoveredValue578 = ((java.util.Iterator)(recoveredValue574)).hasNext();
            if ((recoveredValue578 ? 1 : 0) == 0) {
               recoveredValue595 = (java.security.cert.TrustAnchor)(recoveredValue576);
               break loopExitrecoveredValue575;
            } else {
               java.lang.Object recoveredValue580 = ((java.util.Iterator)(recoveredValue574)).next();
               java.security.cert.TrustAnchor recoveredValue581 = (java.security.cert.TrustAnchor)((java.lang.Object)(recoveredValue580));
               java.security.cert.TrustAnchor recoveredValue582 = recoveredValue581;
               javax.security.auth.x500.X500Principal recoveredValue583 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_;
               javax.security.auth.x500.X500Principal recoveredValue584 = ((java.security.cert.TrustAnchor)(recoveredValue582)).getCA();
               boolean recoveredValue585 = ((javax.security.auth.x500.X500Principal)(recoveredValue583)).equals((java.lang.Object)(recoveredValue584));
               if ((recoveredValue585 ? 1 : 0) != 0) {
                  java.security.cert.TrustAnchor recoveredValue586 = recoveredValue582;
                  java.security.cert.TrustAnchor recoveredValue587 = (java.security.cert.TrustAnchor)(recoveredValue586);
                  recoveredValue576 = recoveredValue587;
                  continue looprecoveredValue577;
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue588 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_;
                  java.security.cert.X509Certificate recoveredValue589 = ((java.security.cert.TrustAnchor)(recoveredValue582)).getTrustedCert();
                  javax.security.auth.x500.X500Principal recoveredValue590 = ((java.security.cert.X509Certificate)(recoveredValue589)).getSubjectX500Principal();
                  boolean recoveredValue591 = ((javax.security.auth.x500.X500Principal)(recoveredValue588)).equals((java.lang.Object)(recoveredValue590));
                  if ((recoveredValue591 ? 1 : 0) == 0) {
                     java.security.cert.TrustAnchor recoveredValue592 = (java.security.cert.TrustAnchor)(recoveredValue576);
                     recoveredValue576 = recoveredValue592;
                     continue looprecoveredValue577;
                  } else {
                     java.security.cert.TrustAnchor recoveredValue593 = recoveredValue582;
                     java.security.cert.TrustAnchor recoveredValue594 = (java.security.cert.TrustAnchor)(recoveredValue593);
                     recoveredValue576 = recoveredValue594;
                     continue looprecoveredValue577;
                  }
               }
            }
         }
         }
         if (!(recoveredValue595 != null)) {
            java.security.cert.CertPathValidatorException recoveredValue605 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(("'.i5;4:5i '\"!.;a/.</-a/.;a"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_)))))).toString())));
            throw recoveredValue605;
         }
         java.security.cert.X509Certificate recoveredValue606 = ((java.security.cert.TrustAnchor)(recoveredValue595)).getTrustedCert();
         ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue606;
         java.security.cert.X509Certificate recoveredValue607 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
         java.security.PublicKey recoveredValue608 = ((java.security.cert.X509Certificate)(recoveredValue607)).getPublicKey();
         ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue608;
         java.util.ArrayList recoveredValue610 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue611 = recoveredValue610;
         com.spire.presentation.packages.sprmdk recoveredValue656;
         java.security.cert.PKIXParameters recoveredValue657;
         int recoveredValue658;
         tryExitrecoveredValue612: {
   try {
            java.security.cert.PKIXParameters recoveredValue615 = new java.security.cert.PKIXParameters((java.util.Set)((((com.spire.presentation.packages.sprzhg)(this)).spr_u00A7_)));
            java.security.cert.PKIXParameters recoveredValue616 = recoveredValue615;
            ((java.security.cert.PKIXParameters)(recoveredValue616)).setRevocationEnabled((boolean)(((0 & 1) != 0)));
            java.util.Date recoveredValue617 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
            ((java.security.cert.PKIXParameters)(recoveredValue616)).setDate((java.util.Date)(recoveredValue617));
            int recoveredValue618 = 0;
            int recoveredValue619 = (int)(recoveredValue618);
            int recoveredValue620 = (int)(0);
            looprecoveredValue621: while (true) {
               java.util.List recoveredValue622 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
               int recoveredValue623 = ((java.util.List)(recoveredValue622)).size();
               if (recoveredValue620 == recoveredValue623) {
                  com.spire.presentation.packages.sprmdk recoveredValue625 = new com.spire.presentation.packages.sprmdk((java.security.cert.PKIXParameters)(recoveredValue616));
                  com.spire.presentation.packages.sprmdk recoveredValue626 = recoveredValue625;
                  int recoveredValue627 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2021_;
                  com.spire.presentation.packages.sprmdk recoveredValue628 = ((com.spire.presentation.packages.sprmdk)(recoveredValue625)).spr_u2506__u2021_((int)(recoveredValue627));
                  recoveredValue656 = (com.spire.presentation.packages.sprmdk)(recoveredValue626);
   recoveredValue657 = (java.security.cert.PKIXParameters)(recoveredValue616);
   recoveredValue658 = (int)(recoveredValue619);
                  break tryExitrecoveredValue612;
               } else {
                  java.util.logging.Logger recoveredValue630 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                  java.util.logging.Level recoveredValue631 = java.util.logging.Level.INFO;
                  boolean recoveredValue632 = ((java.util.logging.Logger)(recoveredValue630)).isLoggable((java.util.logging.Level)(recoveredValue631));
                  joinrecoveredValue633: {
            if ((recoveredValue632 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue633;
                  } else {
                     java.util.List recoveredValue635 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
                     java.lang.Object recoveredValue636 = ((java.util.List)(recoveredValue635)).get((int)(recoveredValue619));
                     java.security.cert.CertStore recoveredValue637 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue636));
                     this.spr_u2154__u2328_((java.util.List<javax.security.auth.x500.X500Principal>)(recoveredValue611), (java.security.cert.CertStore)(recoveredValue637));
                     
                     break joinrecoveredValue633;
                  }
                  }
                  java.util.List recoveredValue639 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AE_;
                  int recoveredValue640 = recoveredValue619 + (1);
                  java.lang.Object recoveredValue641 = ((java.util.List)(recoveredValue639)).get((int)(recoveredValue619));
                  java.security.cert.CertStore recoveredValue642 = (java.security.cert.CertStore)((java.lang.Object)(recoveredValue641));
                  ((java.security.cert.PKIXParameters)(recoveredValue616)).addCertStore((java.security.cert.CertStore)(recoveredValue642));
                  int recoveredValue643 = (int)(recoveredValue640);
                  int recoveredValue644 = (int)(recoveredValue640);
                  recoveredValue619 = recoveredValue643;
                  recoveredValue620 = recoveredValue644;
                  continue looprecoveredValue621;
               }
            }
         } catch (java.security.GeneralSecurityException recoveredValue645) {
            java.lang.RuntimeException recoveredValue655 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(("VAA\\A\u0013@VGGZ]T\u0013FC\u0013QR@VcRAR^@\t\u0013"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue645)).getMessage())))))).toString())));
            throw recoveredValue655;
         }
         }
         int recoveredValue659 = 0;
         int recoveredValue661 = (int)(recoveredValue659);
         int recoveredValue662 = (int)(0);
         int recoveredValue685;
         loopExitrecoveredValue660: {
   looprecoveredValue663: while (true) {
            java.util.List recoveredValue664 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
            int recoveredValue665 = ((java.util.List)(recoveredValue664)).size();
            if (recoveredValue662 == recoveredValue665) {
               recoveredValue685 = (int)(recoveredValue661);
               break loopExitrecoveredValue660;
            } else {
               java.util.logging.Logger recoveredValue667 = com.spire.presentation.packages.sprzhg.spr_u201C_;
               java.util.logging.Level recoveredValue668 = java.util.logging.Level.INFO;
               boolean recoveredValue669 = ((java.util.logging.Logger)(recoveredValue667)).isLoggable((java.util.logging.Level)(recoveredValue668));
               joinrecoveredValue670: {
         if ((recoveredValue669 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue670;
               } else {
                  java.util.List recoveredValue672 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
                  java.lang.Object recoveredValue673 = ((java.util.List)(recoveredValue672)).get((int)(recoveredValue661));
                  com.spire.presentation.packages.sprug recoveredValue674 = (com.spire.presentation.packages.sprug)((java.lang.Object)(recoveredValue673));
                  this.spr_u00A7__u2326_((java.util.List<javax.security.auth.x500.X500Principal>)(recoveredValue611), (com.spire.presentation.packages.sprug<java.security.cert.CRL>)(recoveredValue674));
                  
                  break joinrecoveredValue670;
               }
               }
               java.util.List recoveredValue677;
               java.lang.Object recoveredValue678;
               int recoveredValue679;
               com.spire.presentation.packages.sprug recoveredValue680;
               com.spire.presentation.packages.sprkgg recoveredValue681 = new com.spire.presentation.packages.sprkgg((switch (0) { default -> {
                  recoveredValue677 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u201D_;
                  recoveredValue678 = ((java.util.List)(recoveredValue677)).get((int)(recoveredValue661));
                  recoveredValue679 = recoveredValue661 + (1);
                  recoveredValue680 = (com.spire.presentation.packages.sprug)((java.lang.Object)(recoveredValue678));
                  yield (com.spire.presentation.packages.sprug)(recoveredValue680);
               } }));
               com.spire.presentation.packages.sprmdk recoveredValue682 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue681));
               int recoveredValue683 = (int)(recoveredValue679);
               int recoveredValue684 = (int)(recoveredValue679);
               recoveredValue661 = recoveredValue683;
               recoveredValue662 = recoveredValue684;
               continue looprecoveredValue663;
            }
         }
         }
         boolean recoveredValue686 = ((java.util.List)(recoveredValue611)).isEmpty();
         if ((recoveredValue686 ? 1 : 0) == 0) {
            java.util.logging.Logger recoveredValue687 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue688 = java.util.logging.Level.FINE;
            boolean recoveredValue689 = ((java.util.logging.Logger)(recoveredValue687)).isLoggable((java.util.logging.Level)(recoveredValue688));
            if ((recoveredValue689 ? 1 : 0) == 0) {
               java.util.logging.Logger recoveredValue690 = com.spire.presentation.packages.sprzhg.spr_u201C_;
               java.util.logging.Level recoveredValue691 = java.util.logging.Level.INFO;
               java.lang.StringBuilder recoveredValue693 = new java.lang.StringBuilder();
               java.lang.String recoveredValue694 = "P\\]UZTFAVW\u0013DZG[\u0013";
               java.lang.String recoveredValue695 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue694));
               java.lang.StringBuilder recoveredValue696 = ((java.lang.StringBuilder)(recoveredValue693)).insert((int)(0), (java.lang.String)(recoveredValue695));
               int recoveredValue697 = ((java.util.List)(recoveredValue611)).size();
               java.lang.StringBuilder recoveredValue698 = ((java.lang.StringBuilder)(recoveredValue696)).append((int)(recoveredValue697));
               java.lang.String recoveredValue699 = "i1;$d-& -$-a\n\u0013\u00052";
               java.lang.String recoveredValue700 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue699));
               java.lang.StringBuilder recoveredValue701 = ((java.lang.StringBuilder)(recoveredValue698)).append((java.lang.String)(recoveredValue700));
               java.lang.String recoveredValue702 = ((java.lang.StringBuilder)(recoveredValue701)).toString();
               ((java.util.logging.Logger)(recoveredValue690)).log((java.util.logging.Level)(recoveredValue691), (java.lang.String)(recoveredValue702));
               com.spire.presentation.packages.sprgak recoveredValue703 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue704 = recoveredValue703;
               java.util.Date recoveredValue705 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
               java.util.Date recoveredValue706 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue703), (java.util.Date)(recoveredValue705));
               java.util.Date recoveredValue707 = recoveredValue706;
               tryExitrecoveredValue708: {
         try {
                  java.util.Date recoveredValue709 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                  java.security.cert.X509Certificate recoveredValue710 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                  java.security.PublicKey recoveredValue711 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                  java.util.ArrayList recoveredValue713 = new java.util.ArrayList();
                  com.spire.presentation.packages.sprrr recoveredValue714 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue704), (java.util.Date)(recoveredValue709), (java.util.Date)(recoveredValue707), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue710), (java.security.PublicKey)(recoveredValue711), (java.util.List)(recoveredValue713), (com.spire.presentation.packages.sprrr)(recoveredValue714));
                  
                  break tryExitrecoveredValue708;
               } catch (com.spire.presentation.packages.sprglg recoveredValue716) {
                  java.security.cert.CertPathValidatorException recoveredValue720 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue716)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue716)).getCause())));
                  throw recoveredValue720;
               } catch (com.spire.presentation.packages.sprmmg recoveredValue721) {
                  com.spire.presentation.packages.sprlem recoveredValue722 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                  java.lang.String recoveredValue723 = ((com.spire.presentation.packages.sprlem)(recoveredValue722)).spr_u2539__u2018_();
                  byte[] recoveredValue724 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue723));
                  if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue724)))) {
                     throw recoveredValue721;
                  }
                  java.util.Set recoveredValue738;
                  tryExitrecoveredValue725: {
            try {
                     javax.security.auth.x500.X500Principal recoveredValue726 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                     com.spire.presentation.packages.sprlem recoveredValue727 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                     com.spire.presentation.packages.sprxgf recoveredValue728 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue727));
                     com.spire.presentation.packages.sprrr recoveredValue729 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                     java.util.Set recoveredValue730 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue726), (java.util.Date)(recoveredValue707), (com.spire.presentation.packages.sprxgf)(recoveredValue728), (com.spire.presentation.packages.sprrr)(recoveredValue729));
                     java.util.Set recoveredValue731 = recoveredValue730;
                     recoveredValue738 = (java.util.Set)(recoveredValue731);
                     break tryExitrecoveredValue725;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue733) {
                     java.security.cert.CertPathValidatorException recoveredValue737 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue733)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue733)).getCause())));
                     throw recoveredValue737;
                  }
                  }
                  boolean recoveredValue739 = ((java.util.Set)(recoveredValue738)).isEmpty();
                  if ((recoveredValue739 ? 1 : 0) != 0) {
                     boolean recoveredValue740 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                     if (!((recoveredValue740 ? 1 : 0) != 0)) {
                        throw recoveredValue721;
                     }
                     javax.security.auth.x500.X500Principal recoveredValue741 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                     javax.security.auth.x500.X500Principal recoveredValue742 = recoveredValue741;
                     java.util.Map recoveredValue743 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                     java.lang.Object recoveredValue744 = ((java.util.Map)(recoveredValue743)).get((java.lang.Object)(recoveredValue742));
                     java.lang.Long recoveredValue745 = (java.lang.Long)((java.lang.Object)(recoveredValue744));
                     java.lang.Long recoveredValue746 = recoveredValue745;
                     if (recoveredValue745 == null) {
                        java.util.Map recoveredValue747 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                        long recoveredValue748 = java.lang.System.currentTimeMillis();
                        java.lang.Long recoveredValue749 = java.lang.Long.valueOf((long)(recoveredValue748));
                        java.lang.Object recoveredValue750 = ((java.util.Map)(recoveredValue747)).put((java.lang.Object)(recoveredValue742), (java.lang.Object)(recoveredValue749));
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                        java.security.PublicKey recoveredValue751 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue751;
                        javax.security.auth.x500.X500Principal recoveredValue752 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue752;
                        return;
                     } else {
                        long recoveredValue753 = java.lang.System.currentTimeMillis();
                        long recoveredValue754 = ((java.lang.Long)(recoveredValue746)).longValue();
                        long recoveredValue755 = (recoveredValue753 - recoveredValue754);
                        long recoveredValue756 = recoveredValue755;
                        long recoveredValue757 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                        int recoveredValue758 = (recoveredValue757 > -1L ? 1 : recoveredValue757 == -1L ? 0 : -1);
                        if (recoveredValue758 == 0) {
                           long recoveredValue759 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                           int recoveredValue760 = (recoveredValue756 > recoveredValue759 ? 1 : recoveredValue756 == recoveredValue759 ? 0 : -1);
                           if (recoveredValue760 >= 0) {
                              java.util.logging.Logger recoveredValue761 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue762 = java.util.logging.Level.SEVERE;
                              java.lang.StringBuilder recoveredValue764 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue765 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue766 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue765));
                              java.lang.StringBuilder recoveredValue767 = ((java.lang.StringBuilder)(recoveredValue764)).insert((int)(0), (java.lang.String)(recoveredValue766));
                              java.lang.StringBuilder recoveredValue768 = ((java.lang.StringBuilder)(recoveredValue767)).append((java.lang.Object)(recoveredValue742));
                              java.lang.String recoveredValue769 = "c";
                              java.lang.String recoveredValue770 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue769));
                              java.lang.StringBuilder recoveredValue771 = ((java.lang.StringBuilder)(recoveredValue768)).append((java.lang.String)(recoveredValue770));
                              java.lang.String recoveredValue772 = ((java.lang.StringBuilder)(recoveredValue771)).toString();
                              ((java.util.logging.Logger)(recoveredValue761)).log((java.util.logging.Level)(recoveredValue762), (java.lang.String)(recoveredValue772));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue773 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue773;
                              javax.security.auth.x500.X500Principal recoveredValue774 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue774;
                              return;
                           } else {
                              java.util.logging.Logger recoveredValue775 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue776 = java.util.logging.Level.WARNING;
                              java.lang.StringBuilder recoveredValue778 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue779 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue780 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue779));
                              java.lang.StringBuilder recoveredValue781 = ((java.lang.StringBuilder)(recoveredValue778)).insert((int)(0), (java.lang.String)(recoveredValue780));
                              java.lang.StringBuilder recoveredValue782 = ((java.lang.StringBuilder)(recoveredValue781)).append((java.lang.Object)(recoveredValue742));
                              java.lang.String recoveredValue783 = "c";
                              java.lang.String recoveredValue784 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue783));
                              java.lang.StringBuilder recoveredValue785 = ((java.lang.StringBuilder)(recoveredValue782)).append((java.lang.String)(recoveredValue784));
                              java.lang.String recoveredValue786 = ((java.lang.StringBuilder)(recoveredValue785)).toString();
                              ((java.util.logging.Logger)(recoveredValue775)).log((java.util.logging.Level)(recoveredValue776), (java.lang.String)(recoveredValue786));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue787 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue787;
                              javax.security.auth.x500.X500Principal recoveredValue788 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue788;
                              return;
                           }
                        } else {
                           long recoveredValue789 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                           int recoveredValue790 = (recoveredValue789 > recoveredValue756 ? 1 : recoveredValue789 == recoveredValue756 ? 0 : -1);
                           if (!(recoveredValue790 >= 0)) {
                              throw recoveredValue721;
                           }
                           long recoveredValue791 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                           int recoveredValue792 = (recoveredValue756 > recoveredValue791 ? 1 : recoveredValue756 == recoveredValue791 ? 0 : -1);
                           if (recoveredValue792 >= 0) {
                              java.util.logging.Logger recoveredValue793 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue794 = java.util.logging.Level.SEVERE;
                              java.lang.StringBuilder recoveredValue796 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue797 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue798 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue797));
                              java.lang.StringBuilder recoveredValue799 = ((java.lang.StringBuilder)(recoveredValue796)).insert((int)(0), (java.lang.String)(recoveredValue798));
                              java.lang.StringBuilder recoveredValue800 = ((java.lang.StringBuilder)(recoveredValue799)).append((java.lang.Object)(recoveredValue742));
                              java.lang.String recoveredValue801 = "c";
                              java.lang.String recoveredValue802 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue801));
                              java.lang.StringBuilder recoveredValue803 = ((java.lang.StringBuilder)(recoveredValue800)).append((java.lang.String)(recoveredValue802));
                              java.lang.String recoveredValue804 = ((java.lang.StringBuilder)(recoveredValue803)).toString();
                              ((java.util.logging.Logger)(recoveredValue793)).log((java.util.logging.Level)(recoveredValue794), (java.lang.String)(recoveredValue804));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue805 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue805;
                              javax.security.auth.x500.X500Principal recoveredValue806 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue806;
                              return;
                           } else {
                              java.util.logging.Logger recoveredValue807 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue808 = java.util.logging.Level.WARNING;
                              java.lang.StringBuilder recoveredValue810 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue811 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                              java.lang.String recoveredValue812 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue811));
                              java.lang.StringBuilder recoveredValue813 = ((java.lang.StringBuilder)(recoveredValue810)).insert((int)(0), (java.lang.String)(recoveredValue812));
                              java.lang.StringBuilder recoveredValue814 = ((java.lang.StringBuilder)(recoveredValue813)).append((java.lang.Object)(recoveredValue742));
                              java.lang.String recoveredValue815 = "c";
                              java.lang.String recoveredValue816 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue815));
                              java.lang.StringBuilder recoveredValue817 = ((java.lang.StringBuilder)(recoveredValue814)).append((java.lang.String)(recoveredValue816));
                              java.lang.String recoveredValue818 = ((java.lang.StringBuilder)(recoveredValue817)).toString();
                              ((java.util.logging.Logger)(recoveredValue807)).log((java.util.logging.Level)(recoveredValue808), (java.lang.String)(recoveredValue818));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue819 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue819;
                              javax.security.auth.x500.X500Principal recoveredValue820 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue820;
                              return;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprgak recoveredValue844;
                     java.util.Date recoveredValue845;
                     tryExitrecoveredValue821: {
               try {
                        com.spire.presentation.packages.sprkgg recoveredValue825 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue738)))));
                        com.spire.presentation.packages.sprmdk recoveredValue826 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue825));
                        com.spire.presentation.packages.sprgak recoveredValue827 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
                        com.spire.presentation.packages.sprgak recoveredValue828 = recoveredValue827;
                        java.util.Date recoveredValue829 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                        java.util.Date recoveredValue830 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue827), (java.util.Date)(recoveredValue829));
                        java.util.Date recoveredValue831 = recoveredValue830;
                        java.util.Date recoveredValue832 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                        java.security.cert.X509Certificate recoveredValue833 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                        java.security.PublicKey recoveredValue834 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                        java.util.ArrayList recoveredValue836 = new java.util.ArrayList();
                        com.spire.presentation.packages.sprrr recoveredValue837 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue828), (java.util.Date)(recoveredValue832), (java.util.Date)(recoveredValue831), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue833), (java.security.PublicKey)(recoveredValue834), (java.util.List)(recoveredValue836), (com.spire.presentation.packages.sprrr)(recoveredValue837));
                        recoveredValue844 = (com.spire.presentation.packages.sprgak)(recoveredValue828);
               recoveredValue845 = (java.util.Date)(recoveredValue831);
                        break tryExitrecoveredValue821;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue839) {
                        java.security.cert.CertPathValidatorException recoveredValue843 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue839)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue839)).getCause())));
                        throw recoveredValue843;
                     }
                     }
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue846 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue846;
                     javax.security.auth.x500.X500Principal recoveredValue847 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue847;
                     return;
                  }
               }
               }
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
               java.security.PublicKey recoveredValue848 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue848;
               javax.security.auth.x500.X500Principal recoveredValue849 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue849;
               return;
            } else {
               int recoveredValue850 = 0;
               int recoveredValue851 = (int)(recoveredValue850);
               int recoveredValue852 = (int)(0);
               looprecoveredValue853: while (true) {
                  int recoveredValue854 = ((java.util.List)(recoveredValue611)).size();
                  if (recoveredValue852 == recoveredValue854) {
                     com.spire.presentation.packages.sprgak recoveredValue855 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
                     com.spire.presentation.packages.sprgak recoveredValue856 = recoveredValue855;
                     java.util.Date recoveredValue857 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                     java.util.Date recoveredValue858 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue855), (java.util.Date)(recoveredValue857));
                     java.util.Date recoveredValue859 = recoveredValue858;
                     tryExitrecoveredValue860: {
               try {
                        java.util.Date recoveredValue861 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                        java.security.cert.X509Certificate recoveredValue862 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                        java.security.PublicKey recoveredValue863 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                        java.util.ArrayList recoveredValue865 = new java.util.ArrayList();
                        com.spire.presentation.packages.sprrr recoveredValue866 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                        ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue856), (java.util.Date)(recoveredValue861), (java.util.Date)(recoveredValue859), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue862), (java.security.PublicKey)(recoveredValue863), (java.util.List)(recoveredValue865), (com.spire.presentation.packages.sprrr)(recoveredValue866));
                        
                        break tryExitrecoveredValue860;
                     } catch (com.spire.presentation.packages.sprglg recoveredValue868) {
                        java.security.cert.CertPathValidatorException recoveredValue872 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue868)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue868)).getCause())));
                        throw recoveredValue872;
                     } catch (com.spire.presentation.packages.sprmmg recoveredValue873) {
                        com.spire.presentation.packages.sprlem recoveredValue874 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                        java.lang.String recoveredValue875 = ((com.spire.presentation.packages.sprlem)(recoveredValue874)).spr_u2539__u2018_();
                        byte[] recoveredValue876 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue875));
                        if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue876)))) {
                           throw recoveredValue873;
                        }
                        java.util.Set recoveredValue890;
                        tryExitrecoveredValue877: {
                  try {
                           javax.security.auth.x500.X500Principal recoveredValue878 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                           com.spire.presentation.packages.sprlem recoveredValue879 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                           com.spire.presentation.packages.sprxgf recoveredValue880 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue879));
                           com.spire.presentation.packages.sprrr recoveredValue881 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                           java.util.Set recoveredValue882 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue878), (java.util.Date)(recoveredValue859), (com.spire.presentation.packages.sprxgf)(recoveredValue880), (com.spire.presentation.packages.sprrr)(recoveredValue881));
                           java.util.Set recoveredValue883 = recoveredValue882;
                           recoveredValue890 = (java.util.Set)(recoveredValue883);
                           break tryExitrecoveredValue877;
                        } catch (com.spire.presentation.packages.sprglg recoveredValue885) {
                           java.security.cert.CertPathValidatorException recoveredValue889 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue885)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue885)).getCause())));
                           throw recoveredValue889;
                        }
                        }
                        boolean recoveredValue891 = ((java.util.Set)(recoveredValue890)).isEmpty();
                        if ((recoveredValue891 ? 1 : 0) != 0) {
                           boolean recoveredValue892 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                           if (!((recoveredValue892 ? 1 : 0) != 0)) {
                              throw recoveredValue873;
                           }
                           javax.security.auth.x500.X500Principal recoveredValue893 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                           javax.security.auth.x500.X500Principal recoveredValue894 = recoveredValue893;
                           java.util.Map recoveredValue895 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                           java.lang.Object recoveredValue896 = ((java.util.Map)(recoveredValue895)).get((java.lang.Object)(recoveredValue894));
                           java.lang.Long recoveredValue897 = (java.lang.Long)((java.lang.Object)(recoveredValue896));
                           java.lang.Long recoveredValue898 = recoveredValue897;
                           if (recoveredValue897 == null) {
                              java.util.Map recoveredValue899 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                              long recoveredValue900 = java.lang.System.currentTimeMillis();
                              java.lang.Long recoveredValue901 = java.lang.Long.valueOf((long)(recoveredValue900));
                              java.lang.Object recoveredValue902 = ((java.util.Map)(recoveredValue899)).put((java.lang.Object)(recoveredValue894), (java.lang.Object)(recoveredValue901));
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                              java.security.PublicKey recoveredValue903 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue903;
                              javax.security.auth.x500.X500Principal recoveredValue904 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue904;
                              return;
                           } else {
                              long recoveredValue905 = java.lang.System.currentTimeMillis();
                              long recoveredValue906 = ((java.lang.Long)(recoveredValue898)).longValue();
                              long recoveredValue907 = (recoveredValue905 - recoveredValue906);
                              long recoveredValue908 = recoveredValue907;
                              long recoveredValue909 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                              int recoveredValue910 = (recoveredValue909 > -1L ? 1 : recoveredValue909 == -1L ? 0 : -1);
                              if (recoveredValue910 == 0) {
                                 long recoveredValue911 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                                 int recoveredValue912 = (recoveredValue908 > recoveredValue911 ? 1 : recoveredValue908 == recoveredValue911 ? 0 : -1);
                                 if (recoveredValue912 >= 0) {
                                    java.util.logging.Logger recoveredValue913 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue914 = java.util.logging.Level.SEVERE;
                                    java.lang.StringBuilder recoveredValue916 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue917 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue918 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue917));
                                    java.lang.StringBuilder recoveredValue919 = ((java.lang.StringBuilder)(recoveredValue916)).insert((int)(0), (java.lang.String)(recoveredValue918));
                                    java.lang.StringBuilder recoveredValue920 = ((java.lang.StringBuilder)(recoveredValue919)).append((java.lang.Object)(recoveredValue894));
                                    java.lang.String recoveredValue921 = "c";
                                    java.lang.String recoveredValue922 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue921));
                                    java.lang.StringBuilder recoveredValue923 = ((java.lang.StringBuilder)(recoveredValue920)).append((java.lang.String)(recoveredValue922));
                                    java.lang.String recoveredValue924 = ((java.lang.StringBuilder)(recoveredValue923)).toString();
                                    ((java.util.logging.Logger)(recoveredValue913)).log((java.util.logging.Level)(recoveredValue914), (java.lang.String)(recoveredValue924));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue925 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue925;
                                    javax.security.auth.x500.X500Principal recoveredValue926 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue926;
                                    return;
                                 } else {
                                    java.util.logging.Logger recoveredValue927 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue928 = java.util.logging.Level.WARNING;
                                    java.lang.StringBuilder recoveredValue930 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue931 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue932 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue931));
                                    java.lang.StringBuilder recoveredValue933 = ((java.lang.StringBuilder)(recoveredValue930)).insert((int)(0), (java.lang.String)(recoveredValue932));
                                    java.lang.StringBuilder recoveredValue934 = ((java.lang.StringBuilder)(recoveredValue933)).append((java.lang.Object)(recoveredValue894));
                                    java.lang.String recoveredValue935 = "c";
                                    java.lang.String recoveredValue936 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue935));
                                    java.lang.StringBuilder recoveredValue937 = ((java.lang.StringBuilder)(recoveredValue934)).append((java.lang.String)(recoveredValue936));
                                    java.lang.String recoveredValue938 = ((java.lang.StringBuilder)(recoveredValue937)).toString();
                                    ((java.util.logging.Logger)(recoveredValue927)).log((java.util.logging.Level)(recoveredValue928), (java.lang.String)(recoveredValue938));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue939 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue939;
                                    javax.security.auth.x500.X500Principal recoveredValue940 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue940;
                                    return;
                                 }
                              } else {
                                 long recoveredValue941 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                                 int recoveredValue942 = (recoveredValue941 > recoveredValue908 ? 1 : recoveredValue941 == recoveredValue908 ? 0 : -1);
                                 if (!(recoveredValue942 >= 0)) {
                                    throw recoveredValue873;
                                 }
                                 long recoveredValue943 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                                 int recoveredValue944 = (recoveredValue908 > recoveredValue943 ? 1 : recoveredValue908 == recoveredValue943 ? 0 : -1);
                                 if (recoveredValue944 >= 0) {
                                    java.util.logging.Logger recoveredValue945 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue946 = java.util.logging.Level.SEVERE;
                                    java.lang.StringBuilder recoveredValue948 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue949 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue950 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue949));
                                    java.lang.StringBuilder recoveredValue951 = ((java.lang.StringBuilder)(recoveredValue948)).insert((int)(0), (java.lang.String)(recoveredValue950));
                                    java.lang.StringBuilder recoveredValue952 = ((java.lang.StringBuilder)(recoveredValue951)).append((java.lang.Object)(recoveredValue894));
                                    java.lang.String recoveredValue953 = "c";
                                    java.lang.String recoveredValue954 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue953));
                                    java.lang.StringBuilder recoveredValue955 = ((java.lang.StringBuilder)(recoveredValue952)).append((java.lang.String)(recoveredValue954));
                                    java.lang.String recoveredValue956 = ((java.lang.StringBuilder)(recoveredValue955)).toString();
                                    ((java.util.logging.Logger)(recoveredValue945)).log((java.util.logging.Level)(recoveredValue946), (java.lang.String)(recoveredValue956));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue957 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue957;
                                    javax.security.auth.x500.X500Principal recoveredValue958 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue958;
                                    return;
                                 } else {
                                    java.util.logging.Logger recoveredValue959 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                    java.util.logging.Level recoveredValue960 = java.util.logging.Level.WARNING;
                                    java.lang.StringBuilder recoveredValue962 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue963 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                                    java.lang.String recoveredValue964 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue963));
                                    java.lang.StringBuilder recoveredValue965 = ((java.lang.StringBuilder)(recoveredValue962)).insert((int)(0), (java.lang.String)(recoveredValue964));
                                    java.lang.StringBuilder recoveredValue966 = ((java.lang.StringBuilder)(recoveredValue965)).append((java.lang.Object)(recoveredValue894));
                                    java.lang.String recoveredValue967 = "c";
                                    java.lang.String recoveredValue968 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue967));
                                    java.lang.StringBuilder recoveredValue969 = ((java.lang.StringBuilder)(recoveredValue966)).append((java.lang.String)(recoveredValue968));
                                    java.lang.String recoveredValue970 = ((java.lang.StringBuilder)(recoveredValue969)).toString();
                                    ((java.util.logging.Logger)(recoveredValue959)).log((java.util.logging.Level)(recoveredValue960), (java.lang.String)(recoveredValue970));
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                                    java.security.PublicKey recoveredValue971 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue971;
                                    javax.security.auth.x500.X500Principal recoveredValue972 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                                    ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue972;
                                    return;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprgak recoveredValue996;
                           java.util.Date recoveredValue997;
                           tryExitrecoveredValue973: {
                     try {
                              com.spire.presentation.packages.sprkgg recoveredValue977 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue890)))));
                              com.spire.presentation.packages.sprmdk recoveredValue978 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue977));
                              com.spire.presentation.packages.sprgak recoveredValue979 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
                              com.spire.presentation.packages.sprgak recoveredValue980 = recoveredValue979;
                              java.util.Date recoveredValue981 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                              java.util.Date recoveredValue982 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue979), (java.util.Date)(recoveredValue981));
                              java.util.Date recoveredValue983 = recoveredValue982;
                              java.util.Date recoveredValue984 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                              java.security.cert.X509Certificate recoveredValue985 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                              java.security.PublicKey recoveredValue986 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                              java.util.ArrayList recoveredValue988 = new java.util.ArrayList();
                              com.spire.presentation.packages.sprrr recoveredValue989 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                              ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue980), (java.util.Date)(recoveredValue984), (java.util.Date)(recoveredValue983), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue985), (java.security.PublicKey)(recoveredValue986), (java.util.List)(recoveredValue988), (com.spire.presentation.packages.sprrr)(recoveredValue989));
                              recoveredValue996 = (com.spire.presentation.packages.sprgak)(recoveredValue980);
                     recoveredValue997 = (java.util.Date)(recoveredValue983);
                              break tryExitrecoveredValue973;
                           } catch (com.spire.presentation.packages.sprglg recoveredValue991) {
                              java.security.cert.CertPathValidatorException recoveredValue995 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue991)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue991)).getCause())));
                              throw recoveredValue995;
                           }
                           }
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue998 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue998;
                           javax.security.auth.x500.X500Principal recoveredValue999 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue999;
                           return;
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue1000 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1000;
                     javax.security.auth.x500.X500Principal recoveredValue1001 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1001;
                     return;
                  } else {
                     java.util.logging.Logger recoveredValue1002 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                     java.util.logging.Level recoveredValue1003 = java.util.logging.Level.FINE;
                     java.lang.StringBuilder recoveredValue1005 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue1006 = "P\\]UZTFAZ]T\u0013DZG[\u0013pa\u007f\u0013U\\A\u0013Z@@FVA\u0013\u0011";
                     java.lang.String recoveredValue1007 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue1006));
                     java.lang.StringBuilder recoveredValue1008 = ((java.lang.StringBuilder)(recoveredValue1005)).insert((int)(0), (java.lang.String)(recoveredValue1007));
                     java.lang.Object recoveredValue1009 = ((java.util.List)(recoveredValue611)).get((int)(recoveredValue851));
                     java.lang.StringBuilder recoveredValue1010 = ((java.lang.StringBuilder)(recoveredValue1008)).append((java.lang.Object)(recoveredValue1009));
                     java.lang.String recoveredValue1011 = "c";
                     java.lang.String recoveredValue1012 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1011));
                     int recoveredValue1013 = recoveredValue851 + (1);
                     java.lang.StringBuilder recoveredValue1014 = ((java.lang.StringBuilder)(recoveredValue1010)).append((java.lang.String)(recoveredValue1012));
                     java.lang.String recoveredValue1015 = ((java.lang.StringBuilder)(recoveredValue1014)).toString();
                     ((java.util.logging.Logger)(recoveredValue1002)).log((java.util.logging.Level)(recoveredValue1003), (java.lang.String)(recoveredValue1015));
                     int recoveredValue1016 = (int)(recoveredValue1013);
                     int recoveredValue1017 = (int)(recoveredValue1013);
                     recoveredValue851 = recoveredValue1016;
                     recoveredValue852 = recoveredValue1017;
                     continue looprecoveredValue853;
                  }
               }
            }
         } else {
            java.util.logging.Logger recoveredValue1018 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue1019 = java.util.logging.Level.INFO;
            java.lang.String recoveredValue1020 = "\"&//(.4;$-a>(=)iqi1;$d-& -$-a\n\u0013\u00052";
            java.lang.String recoveredValue1021 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1020));
            ((java.util.logging.Logger)(recoveredValue1018)).log((java.util.logging.Level)(recoveredValue1019), (java.lang.String)(recoveredValue1021));
            com.spire.presentation.packages.sprgak recoveredValue1022 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprgak recoveredValue1023 = recoveredValue1022;
            java.util.Date recoveredValue1024 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
            java.util.Date recoveredValue1025 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue1022), (java.util.Date)(recoveredValue1024));
            java.util.Date recoveredValue1026 = recoveredValue1025;
            tryExitrecoveredValue1027: {
      try {
               java.util.Date recoveredValue1028 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
               java.security.cert.X509Certificate recoveredValue1029 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
               java.security.PublicKey recoveredValue1030 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
               java.util.ArrayList recoveredValue1032 = new java.util.ArrayList();
               com.spire.presentation.packages.sprrr recoveredValue1033 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue1023), (java.util.Date)(recoveredValue1028), (java.util.Date)(recoveredValue1026), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue1029), (java.security.PublicKey)(recoveredValue1030), (java.util.List)(recoveredValue1032), (com.spire.presentation.packages.sprrr)(recoveredValue1033));
               
               break tryExitrecoveredValue1027;
            } catch (com.spire.presentation.packages.sprglg recoveredValue1035) {
               java.security.cert.CertPathValidatorException recoveredValue1039 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue1035)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue1035)).getCause())));
               throw recoveredValue1039;
            } catch (com.spire.presentation.packages.sprmmg recoveredValue1040) {
               com.spire.presentation.packages.sprlem recoveredValue1041 = com.spire.presentation.packages.sprrdm.spr_u2046_;
               java.lang.String recoveredValue1042 = ((com.spire.presentation.packages.sprlem)(recoveredValue1041)).spr_u2539__u2018_();
               byte[] recoveredValue1043 = ((java.security.cert.X509Certificate)(recoveredValue1)).getExtensionValue((java.lang.String)(recoveredValue1042));
               if (!(((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue1043)))) {
                  throw recoveredValue1040;
               }
               java.util.Set recoveredValue1057;
               tryExitrecoveredValue1044: {
         try {
                  javax.security.auth.x500.X500Principal recoveredValue1045 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                  com.spire.presentation.packages.sprlem recoveredValue1046 = com.spire.presentation.packages.sprrdm.spr_u2046_;
                  com.spire.presentation.packages.sprxgf recoveredValue1047 = com.spire.presentation.packages.sprrjg.spr_u251E__u2327_((java.security.cert.X509Extension)(recoveredValue1), (com.spire.presentation.packages.sprlem)(recoveredValue1046));
                  com.spire.presentation.packages.sprrr recoveredValue1048 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                  java.util.Set recoveredValue1049 = this.spr_uFE3B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue1045), (java.util.Date)(recoveredValue1026), (com.spire.presentation.packages.sprxgf)(recoveredValue1047), (com.spire.presentation.packages.sprrr)(recoveredValue1048));
                  java.util.Set recoveredValue1050 = recoveredValue1049;
                  recoveredValue1057 = (java.util.Set)(recoveredValue1050);
                  break tryExitrecoveredValue1044;
               } catch (com.spire.presentation.packages.sprglg recoveredValue1052) {
                  java.security.cert.CertPathValidatorException recoveredValue1056 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue1052)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue1052)).getCause())));
                  throw recoveredValue1056;
               }
               }
               boolean recoveredValue1058 = ((java.util.Set)(recoveredValue1057)).isEmpty();
               if ((recoveredValue1058 ? 1 : 0) != 0) {
                  boolean recoveredValue1059 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00A9_;
                  if (!((recoveredValue1059 ? 1 : 0) != 0)) {
                     throw recoveredValue1040;
                  }
                  javax.security.auth.x500.X500Principal recoveredValue1060 = ((java.security.cert.X509Certificate)(recoveredValue1)).getIssuerX500Principal();
                  javax.security.auth.x500.X500Principal recoveredValue1061 = recoveredValue1060;
                  java.util.Map recoveredValue1062 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                  java.lang.Object recoveredValue1063 = ((java.util.Map)(recoveredValue1062)).get((java.lang.Object)(recoveredValue1061));
                  java.lang.Long recoveredValue1064 = (java.lang.Long)((java.lang.Object)(recoveredValue1063));
                  java.lang.Long recoveredValue1065 = recoveredValue1064;
                  if (recoveredValue1064 == null) {
                     java.util.Map recoveredValue1066 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2018_;
                     long recoveredValue1067 = java.lang.System.currentTimeMillis();
                     java.lang.Long recoveredValue1068 = java.lang.Long.valueOf((long)(recoveredValue1067));
                     java.lang.Object recoveredValue1069 = ((java.util.Map)(recoveredValue1066)).put((java.lang.Object)(recoveredValue1061), (java.lang.Object)(recoveredValue1068));
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                     java.security.PublicKey recoveredValue1070 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1070;
                     javax.security.auth.x500.X500Principal recoveredValue1071 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1071;
                     return;
                  } else {
                     long recoveredValue1072 = java.lang.System.currentTimeMillis();
                     long recoveredValue1073 = ((java.lang.Long)(recoveredValue1065)).longValue();
                     long recoveredValue1074 = (recoveredValue1072 - recoveredValue1073);
                     long recoveredValue1075 = recoveredValue1074;
                     long recoveredValue1076 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                     int recoveredValue1077 = (recoveredValue1076 > -1L ? 1 : recoveredValue1076 == -1L ? 0 : -1);
                     if (recoveredValue1077 == 0) {
                        long recoveredValue1078 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                        int recoveredValue1079 = (recoveredValue1075 > recoveredValue1078 ? 1 : recoveredValue1075 == recoveredValue1078 ? 0 : -1);
                        if (recoveredValue1079 >= 0) {
                           java.util.logging.Logger recoveredValue1080 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue1081 = java.util.logging.Level.SEVERE;
                           java.lang.StringBuilder recoveredValue1083 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue1084 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue1085 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue1084));
                           java.lang.StringBuilder recoveredValue1086 = ((java.lang.StringBuilder)(recoveredValue1083)).insert((int)(0), (java.lang.String)(recoveredValue1085));
                           java.lang.StringBuilder recoveredValue1087 = ((java.lang.StringBuilder)(recoveredValue1086)).append((java.lang.Object)(recoveredValue1061));
                           java.lang.String recoveredValue1088 = "c";
                           java.lang.String recoveredValue1089 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1088));
                           java.lang.StringBuilder recoveredValue1090 = ((java.lang.StringBuilder)(recoveredValue1087)).append((java.lang.String)(recoveredValue1089));
                           java.lang.String recoveredValue1091 = ((java.lang.StringBuilder)(recoveredValue1090)).toString();
                           ((java.util.logging.Logger)(recoveredValue1080)).log((java.util.logging.Level)(recoveredValue1081), (java.lang.String)(recoveredValue1091));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue1092 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1092;
                           javax.security.auth.x500.X500Principal recoveredValue1093 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1093;
                           return;
                        } else {
                           java.util.logging.Logger recoveredValue1094 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue1095 = java.util.logging.Level.WARNING;
                           java.lang.StringBuilder recoveredValue1097 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue1098 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue1099 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue1098));
                           java.lang.StringBuilder recoveredValue1100 = ((java.lang.StringBuilder)(recoveredValue1097)).insert((int)(0), (java.lang.String)(recoveredValue1099));
                           java.lang.StringBuilder recoveredValue1101 = ((java.lang.StringBuilder)(recoveredValue1100)).append((java.lang.Object)(recoveredValue1061));
                           java.lang.String recoveredValue1102 = "c";
                           java.lang.String recoveredValue1103 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1102));
                           java.lang.StringBuilder recoveredValue1104 = ((java.lang.StringBuilder)(recoveredValue1101)).append((java.lang.String)(recoveredValue1103));
                           java.lang.String recoveredValue1105 = ((java.lang.StringBuilder)(recoveredValue1104)).toString();
                           ((java.util.logging.Logger)(recoveredValue1094)).log((java.util.logging.Level)(recoveredValue1095), (java.lang.String)(recoveredValue1105));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue1106 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1106;
                           javax.security.auth.x500.X500Principal recoveredValue1107 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1107;
                           return;
                        }
                     } else {
                        long recoveredValue1108 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u00AC_;
                        int recoveredValue1109 = (recoveredValue1108 > recoveredValue1075 ? 1 : recoveredValue1108 == recoveredValue1075 ? 0 : -1);
                        if (!(recoveredValue1109 >= 0)) {
                           throw recoveredValue1040;
                        }
                        long recoveredValue1110 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2031_;
                        int recoveredValue1111 = (recoveredValue1075 > recoveredValue1110 ? 1 : recoveredValue1075 == recoveredValue1110 ? 0 : -1);
                        if (recoveredValue1111 >= 0) {
                           java.util.logging.Logger recoveredValue1112 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue1113 = java.util.logging.Level.SEVERE;
                           java.lang.StringBuilder recoveredValue1115 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue1116 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue1117 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue1116));
                           java.lang.StringBuilder recoveredValue1118 = ((java.lang.StringBuilder)(recoveredValue1115)).insert((int)(0), (java.lang.String)(recoveredValue1117));
                           java.lang.StringBuilder recoveredValue1119 = ((java.lang.StringBuilder)(recoveredValue1118)).append((java.lang.Object)(recoveredValue1061));
                           java.lang.String recoveredValue1120 = "c";
                           java.lang.String recoveredValue1121 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1120));
                           java.lang.StringBuilder recoveredValue1122 = ((java.lang.StringBuilder)(recoveredValue1119)).append((java.lang.String)(recoveredValue1121));
                           java.lang.String recoveredValue1123 = ((java.lang.StringBuilder)(recoveredValue1122)).toString();
                           ((java.util.logging.Logger)(recoveredValue1112)).log((java.util.logging.Level)(recoveredValue1113), (java.lang.String)(recoveredValue1123));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue1124 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1124;
                           javax.security.auth.x500.X500Principal recoveredValue1125 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1125;
                           return;
                        } else {
                           java.util.logging.Logger recoveredValue1126 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                           java.util.logging.Level recoveredValue1127 = java.util.logging.Level.WARNING;
                           java.lang.StringBuilder recoveredValue1129 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue1130 = "@\\UG\u0013URZ_Z]T\u0013U\\A\u0013Z@@FVA\t\u0013\u0011";
                           java.lang.String recoveredValue1131 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue1130));
                           java.lang.StringBuilder recoveredValue1132 = ((java.lang.StringBuilder)(recoveredValue1129)).insert((int)(0), (java.lang.String)(recoveredValue1131));
                           java.lang.StringBuilder recoveredValue1133 = ((java.lang.StringBuilder)(recoveredValue1132)).append((java.lang.Object)(recoveredValue1061));
                           java.lang.String recoveredValue1134 = "c";
                           java.lang.String recoveredValue1135 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue1134));
                           java.lang.StringBuilder recoveredValue1136 = ((java.lang.StringBuilder)(recoveredValue1133)).append((java.lang.String)(recoveredValue1135));
                           java.lang.String recoveredValue1137 = ((java.lang.StringBuilder)(recoveredValue1136)).toString();
                           ((java.util.logging.Logger)(recoveredValue1126)).log((java.util.logging.Level)(recoveredValue1127), (java.lang.String)(recoveredValue1137));
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                           java.security.PublicKey recoveredValue1138 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1138;
                           javax.security.auth.x500.X500Principal recoveredValue1139 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                           ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1139;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprgak recoveredValue1163;
                  java.util.Date recoveredValue1164;
                  tryExitrecoveredValue1140: {
            try {
                     com.spire.presentation.packages.sprkgg recoveredValue1144 = new com.spire.presentation.packages.sprkgg((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue1057)))));
                     com.spire.presentation.packages.sprmdk recoveredValue1145 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2510__u2444_((com.spire.presentation.packages.sprkl)(recoveredValue1144));
                     com.spire.presentation.packages.sprgak recoveredValue1146 = ((com.spire.presentation.packages.sprmdk)(recoveredValue656)).spr_u2535__u2013_();
                     com.spire.presentation.packages.sprgak recoveredValue1147 = recoveredValue1146;
                     java.util.Date recoveredValue1148 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                     java.util.Date recoveredValue1149 = com.spire.presentation.packages.sprrjg.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue1146), (java.util.Date)(recoveredValue1148));
                     java.util.Date recoveredValue1150 = recoveredValue1149;
                     java.util.Date recoveredValue1151 = ((com.spire.presentation.packages.sprzhg)(this)).spr_uFE3B_;
                     java.security.cert.X509Certificate recoveredValue1152 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_;
                     java.security.PublicKey recoveredValue1153 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_;
                     java.util.ArrayList recoveredValue1155 = new java.util.ArrayList();
                     com.spire.presentation.packages.sprrr recoveredValue1156 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020__u2326_((com.spire.presentation.packages.sprgak)(recoveredValue1147), (java.util.Date)(recoveredValue1151), (java.util.Date)(recoveredValue1150), (java.security.cert.X509Certificate)(recoveredValue1), (java.security.cert.X509Certificate)(recoveredValue1152), (java.security.PublicKey)(recoveredValue1153), (java.util.List)(recoveredValue1155), (com.spire.presentation.packages.sprrr)(recoveredValue1156));
                     recoveredValue1163 = (com.spire.presentation.packages.sprgak)(recoveredValue1147);
            recoveredValue1164 = (java.util.Date)(recoveredValue1150);
                     break tryExitrecoveredValue1140;
                  } catch (com.spire.presentation.packages.sprglg recoveredValue1158) {
                     java.security.cert.CertPathValidatorException recoveredValue1162 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprglg)(recoveredValue1158)).getMessage())), (java.lang.Throwable)((((com.spire.presentation.packages.sprglg)(recoveredValue1158)).getCause())));
                     throw recoveredValue1162;
                  }
                  }
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
                  java.security.PublicKey recoveredValue1165 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1165;
                  javax.security.auth.x500.X500Principal recoveredValue1166 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
                  ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1166;
                  return;
               }
            }
            }
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2122_ = recoveredValue1;
            java.security.PublicKey recoveredValue1167 = ((java.security.cert.X509Certificate)(recoveredValue1)).getPublicKey();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2020_ = recoveredValue1167;
            javax.security.auth.x500.X500Principal recoveredValue1168 = ((java.security.cert.X509Certificate)(recoveredValue1)).getSubjectX500Principal();
            ((com.spire.presentation.packages.sprzhg)(this)).spr_u2019_ = recoveredValue1168;
            return;
         }
      }
   }

   public void spr_u2020__u2326_/* $VF was: spr†⌦ */(
      sprgak sprgak, Date date, Date date1, X509Certificate x509certificate, X509Certificate x509certificate1, PublicKey publickey, List list, sprrr sprrr
   ) throws sprglg, CertPathValidatorException {
      sprvcm sprvcm;
      try {
         sprvcm = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrjg.spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509certificate, sprrdm.spr_u2046_));
      } catch (Exception exception1) {
         throw new sprglg(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("* '/&5i3, -a\n\u0013\u0005a-(:5;(+4=(&/i1&('5i$15,/:(&/"), exception1);
      }

      sprahg sprahg = new sprahg();
      sprdog sprdog = new sprdog();
      sprglg sprglgxxx = null;
      boolean flag = false;
      if (sprvcm != null) {
         sprjgm[] asprjgm;
         try {
            asprjgm = sprvcm.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
         } catch (Exception exception) {
            throw new sprglg(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("PR]]\\G\u0013AVRW\u0013WZ@GAZQFGZ\\]\u0013C\\Z]G@"), exception);
         }

         if (asprjgm != null) {
            sprmdk sprmdk = new sprmdk(sprgak);

            try {
               Iterator iterator = spr_u21A0__u2326_/* $VF was: spr↠⌦ */(sprvcm, sprgak.spr_u215E__u233E_/* $VF was: spr⅞⌾ */()).iterator();

               while (iterator.hasNext()) {
                  sprmdk.spr_u2510__u2444_/* $VF was: spr┐⑄ */((sprkl)iterator.next());
               }
            } catch (sprglg sprglgx) {
               throw new sprglg(
                  spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'.i -% 5 .' %a\n\u0013\u0005a%.* =(&/:a*.<--a+$i%,\"&%,%i';.$a\n\u0013\u0005a-(:5;(+4=(&/i1&('5i$15,/:(&/"),
                  sprglgx
               );
            }

            sprgak sprgakx;
            Date date2 = sprrjg.spr_u258F__u2327_/* $VF was: spr▏⌧ */(sprgakx = sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */(), date);

            int i;
            for (int j = i = 0; j < asprjgm.length && sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprdog.spr_u2553__u2030_/* $VF was: spr╓‰ */(); j = ++i) {
               try {
                  sprxkg.spr_u3028__u2327_/* $VF was: spr〨⌧ */(asprjgm[i], sprgakx, date, date2, x509certificate, x509certificate1, publickey, sprahg, sprdog, list, sprrr);
                  flag = true;
               } catch (sprglg sprglgx) {
                  sprglgxxx = sprglgx;
               }
            }
         }
      }

      boolean flag1;
      label74: {
         label73:
         if (sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprdog.spr_u2553__u2030_/* $VF was: spr╓‰ */()) {
            try {
               X500Principal x500principal = x509certificate.getIssuerX500Principal();
               boolean flag2 = false;
               sprjgm sprjgm = new sprjgm(new sprhhm(0, new spraem(new sprigm(4, sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded())))), null, null);
               sprgak sprgakx = (sprgak)sprgak.clone();
               sprxkg.spr_u3028__u2327_/* $VF was: spr〨⌧ */(sprjgm, sprgakx, date, date1, x509certificate, x509certificate1, publickey, sprahg, sprdog, list, sprrr);
               flag = true;
            } catch (sprglg sprglgx) {
               sprglgxxx = sprglgx;
               break label73;
            }

            flag1 = flag;
            break label74;
         }

         flag1 = flag;
      }

      if (!flag1) {
         if (sprglgxxx instanceof sprglg) {
            throw new sprmmg(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\\\u0013ER_ZW\u0013pa\u007f\u0013U\\F]W"), sprglgxxx);
         } else {
            throw new sprmmg(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'.i7(- %i\u0002\u001b\ri'&4'%"));
         }
      } else {
         if (sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() != 11) {
            SimpleDateFormat simpledateformat;
            (simpledateformat = new SimpleDateFormat(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("JJJJ\u001e~~\u001eWW\u0013{{\t^^\t@@\u0013i")))
               .setTimeZone(TimeZone.getTimeZone("UTC"));
            String s = new StringBuilder()
               .insert(0, spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\",3=(/(* =$i\u001a 2:4,3tc"))
               .append(x509certificate.getIssuerX500Principal())
               .append(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001f@VAZR_}F^QVA\u000e"))
               .append(x509certificate.getSerialNumber())
               .append(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e2<##$*5tc"))
               .append(x509certificate.getSubjectX500Principal())
               .append(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011n\u0013AVE\\XVW\u0013RUGVA\u0013"))
               .append(simpledateformat.format(sprahg.spr_u2504__u2030_/* $VF was: spr┄‰ */()))
               .toString();
            s = new StringBuilder()
               .insert(0, s)
               .append(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ea;$(2&/sa"))
               .append(spr_u00B6_[sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */()])
               .toString();
            throw new sprglg(s);
         }

         if (!sprdog.spr_u2553__u2030_/* $VF was: spr╓‰ */() && sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11) {
            sprahg.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(12);
         }

         if (sprahg.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 12) {
            throw new sprglg(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("PVAGZUZPRGV\u0013@GRGF@\u0013P\\F_W\u0013]\\G\u0013QV\u0013WVGVA^Z]VW"));
         }
      }
   }

   @Override
   public Set<String> getSupportedExtensions() {
      return null;
   }

   @Override
   public boolean isForwardCheckingSupported() {
      return false;
   }

   @Override
   public void init(boolean i) throws CertPathValidatorException {
      if (i) {
         throw new IllegalArgumentException(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("/.;6(3-a93&\",2:('&i/&5i2<19.;5,%"));
      }

      this.spr_uFE3B_ = new Date();
      this.spr_u2019_ = null;
   }

   private void spr_u00A7__u2326_(java.util.List<javax.security.auth.x500.X500Principal> arg0, com.spire.presentation.packages.sprug<java.security.cert.CRL> arg1) {
      com.spire.presentation.packages.sprvjg recoveredValue1 = new com.spire.presentation.packages.sprvjg((com.spire.presentation.packages.sprzhg)(this), (java.util.List)(arg0));
      java.util.Collection recoveredValue2 = ((com.spire.presentation.packages.sprug)(arg1)).spr_u2159_((com.spire.presentation.packages.sprhd)(recoveredValue1));
      return;
   }

   private void spr_u2154__u2328_(java.util.List<javax.security.auth.x500.X500Principal> arg0, java.security.cert.CertStore arg1) throws java.security.cert.CertStoreException {
      com.spire.presentation.packages.sprwgg recoveredValue1 = new com.spire.presentation.packages.sprwgg((com.spire.presentation.packages.sprzhg)(this), (java.util.List)(arg0));
      java.util.Collection recoveredValue2 = ((java.security.cert.CertStore)(arg1)).getCRLs((java.security.cert.CRLSelector)(recoveredValue1));
      return;
   }


   

   

   private java.util.Set<java.security.cert.CRL> spr_uFE3B__u2326_(javax.security.auth.x500.X500Principal arg0, java.util.Date arg1, com.spire.presentation.packages.sprxgf arg2, com.spire.presentation.packages.sprrr arg3) {
      com.spire.presentation.packages.sprvcm recoveredValue0 = com.spire.presentation.packages.sprvcm.spr_u2531__u201C_((java.lang.Object)(arg2));
      com.spire.presentation.packages.sprjgm[] recoveredValue1 = ((com.spire.presentation.packages.sprvcm)(recoveredValue0)).spr_u25A2__u21C7_();
      com.spire.presentation.packages.sprjgm[] recoveredValue2 = recoveredValue1;
      java.security.cert.CertificateFactory recoveredValue33;
      tryExitrecoveredValue3: {
try {
         java.lang.String recoveredValue4 = "k\u001d\u0006\u0003\n";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         java.security.cert.CertificateFactory recoveredValue6 = ((com.spire.presentation.packages.sprrr)(arg3)).spr_u2587_((java.lang.String)(recoveredValue5));
         java.security.cert.CertificateFactory recoveredValue7 = recoveredValue6;
         recoveredValue33 = (java.security.cert.CertificateFactory)(recoveredValue7);
         break tryExitrecoveredValue3;
      } catch (java.lang.Exception recoveredValue9) {
         java.util.logging.Logger recoveredValue10 = com.spire.presentation.packages.sprzhg.spr_u201C_;
         java.util.logging.Level recoveredValue11 = java.util.logging.Level.FINE;
         boolean recoveredValue12 = ((java.util.logging.Logger)(recoveredValue10)).isLoggable((java.util.logging.Level)(recoveredValue11));
         if ((recoveredValue12 ? 1 : 0) == 0) {
            java.util.logging.Logger recoveredValue13 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue14 = java.util.logging.Level.INFO;
            java.lang.StringBuilder recoveredValue16 = new java.lang.StringBuilder();
            java.lang.String recoveredValue17 = "P\\F_W\u0013]\\G\u0013PAVRGV\u0013PVAGuRPG\t\u0013";
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
            java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).insert((int)(0), (java.lang.String)(recoveredValue18));
            java.lang.String recoveredValue20 = ((java.lang.Exception)(recoveredValue9)).getMessage();
            java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue19)).append((java.lang.String)(recoveredValue20));
            java.lang.String recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
            ((java.util.logging.Logger)(recoveredValue13)).log((java.util.logging.Level)(recoveredValue14), (java.lang.String)(recoveredValue22));
            return (java.util.Set<java.security.cert.CRL>)((java.util.Set)(null));
         } else {
            java.util.logging.Logger recoveredValue23 = com.spire.presentation.packages.sprzhg.spr_u201C_;
            java.util.logging.Level recoveredValue24 = java.util.logging.Level.FINE;
            java.lang.StringBuilder recoveredValue26 = new java.lang.StringBuilder();
            java.lang.String recoveredValue27 = "\"&4%%i/&5i\";$(5,a*$;5\u000f *5sa";
            java.lang.String recoveredValue28 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
            java.lang.StringBuilder recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue26)).insert((int)(0), (java.lang.String)(recoveredValue28));
            java.lang.String recoveredValue30 = ((java.lang.Exception)(recoveredValue9)).getMessage();
            java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue29)).append((java.lang.String)(recoveredValue30));
            java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
            ((java.util.logging.Logger)(recoveredValue23)).log((java.util.logging.Level)(recoveredValue24), (java.lang.String)(recoveredValue32), (java.lang.Throwable)(recoveredValue9));
            return (java.util.Set<java.security.cert.CRL>)((java.util.Set)(null));
         }
      }
      }
      java.security.cert.X509CRLSelector recoveredValue35 = new java.security.cert.X509CRLSelector();
      java.security.cert.X509CRLSelector recoveredValue36 = recoveredValue35;
      ((java.security.cert.X509CRLSelector)(recoveredValue35)).addIssuer((javax.security.auth.x500.X500Principal)(arg0));
      com.spire.presentation.packages.sprwck recoveredValue38 = new com.spire.presentation.packages.sprwck((java.security.cert.CRLSelector)(recoveredValue36));
      com.spire.presentation.packages.sprlxj recoveredValue39 = ((com.spire.presentation.packages.sprwck)(recoveredValue38)).spr_u2535__u2013_();
      com.spire.presentation.packages.sprlxj recoveredValue40 = recoveredValue39;
      java.util.HashSet recoveredValue42 = new java.util.HashSet();
      java.util.HashSet recoveredValue43 = recoveredValue42;
      int recoveredValue44 = 0;
      int recoveredValue45 = (int)(recoveredValue44);
      int recoveredValue46 = (int)(0);
      looprecoveredValue47: while (true) {
         int recoveredValue48 = recoveredValue2.length;
         if (recoveredValue46 == recoveredValue48) {
            return (java.util.Set<java.security.cert.CRL>)((java.util.Set)(recoveredValue43));
         } else {
            com.spire.presentation.packages.sprjgm recoveredValue49 = recoveredValue2[recoveredValue45];
            com.spire.presentation.packages.sprhhm recoveredValue50 = ((com.spire.presentation.packages.sprjgm)(recoveredValue49)).spr_u3181__u21A0_();
            com.spire.presentation.packages.sprhhm recoveredValue51 = recoveredValue50;
            if (recoveredValue50 == null) {
               int recoveredValue52 = recoveredValue45 + (1);
               int recoveredValue53 = (int)(recoveredValue52);
               int recoveredValue54 = (int)(recoveredValue52);
               recoveredValue45 = recoveredValue53;
               recoveredValue46 = recoveredValue54;
               continue looprecoveredValue47;
            } else {
               int recoveredValue55 = ((com.spire.presentation.packages.sprhhm)(recoveredValue51)).spr_u2583_();
               if (recoveredValue55 != 0) {
                  int recoveredValue56 = recoveredValue45 + (1);
                  int recoveredValue57 = (int)(recoveredValue56);
                  int recoveredValue58 = (int)(recoveredValue56);
                  recoveredValue45 = recoveredValue57;
                  recoveredValue46 = recoveredValue58;
                  continue looprecoveredValue47;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue59 = ((com.spire.presentation.packages.sprhhm)(recoveredValue51)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.spraem recoveredValue60 = com.spire.presentation.packages.spraem.spr_u2531__u201C_((java.lang.Object)(recoveredValue59));
                  com.spire.presentation.packages.sprigm[] recoveredValue61 = ((com.spire.presentation.packages.spraem)(recoveredValue60)).spr_u2542__u2019_();
                  com.spire.presentation.packages.sprigm[] recoveredValue62 = recoveredValue61;
                  int recoveredValue63 = 0;
                  int recoveredValue64 = (int)(recoveredValue63);
                  int recoveredValue65 = (int)(0);
                  looprecoveredValue66: while (true) {
                     int recoveredValue67 = recoveredValue62.length;
                     if (recoveredValue65 == recoveredValue67) {
                        int recoveredValue68 = recoveredValue45 + (1);
                        int recoveredValue69 = (int)(recoveredValue68);
                        int recoveredValue70 = (int)(recoveredValue68);
                        recoveredValue45 = recoveredValue69;
                        recoveredValue46 = recoveredValue70;
                        continue looprecoveredValue47;
                     } else {
                        com.spire.presentation.packages.sprigm recoveredValue71 = recoveredValue62[recoveredValue64];
                        com.spire.presentation.packages.sprigm recoveredValue72 = recoveredValue71;
                        int recoveredValue73 = ((com.spire.presentation.packages.sprigm)(recoveredValue71)).spr_u2502__uFEFF__u2014_();
                        joinrecoveredValue74: {
                  if (recoveredValue73 != 6) {
                           
                           break joinrecoveredValue74;
                        } else {
                           java.lang.Object recoveredValue76 = null;
                           java.net.URI recoveredValue77 = (java.net.URI)((java.net.URI)(recoveredValue76));
                           java.net.URI recoveredValue130;
                           com.spire.presentation.packages.sprkl recoveredValue131;
                           tryExitrecoveredValue78: {
                     tryExitrecoveredValue79: {
                     try {
                              java.net.URI recoveredValue84 = new java.net.URI((java.lang.String)((((com.spire.presentation.packages.sprml)(((com.spire.presentation.packages.sprml)((java.lang.Object)((((com.spire.presentation.packages.sprigm)(recoveredValue72)).spr_u232D__uFEFF__u2014_())))))).spr_u2327_())));
                              java.net.URI recoveredValue85 = recoveredValue84;
                              recoveredValue77 = (java.net.URI)(recoveredValue85);
                              java.util.Date recoveredValue86 = ((com.spire.presentation.packages.sprzhg)(this)).spr_u2046_;
                              com.spire.presentation.packages.sprkl recoveredValue87 = com.spire.presentation.packages.sprtkg.spr_u2585__u2327_((java.security.cert.CertificateFactory)(recoveredValue33), (java.util.Date)(recoveredValue86), (java.net.URI)(recoveredValue85));
                              com.spire.presentation.packages.sprkl recoveredValue88 = recoveredValue87;
                              if (recoveredValue87 == null) {
                                 
                                 break tryExitrecoveredValue79;
                              } else {
                                 java.util.List recoveredValue90 = java.util.Collections.EMPTY_LIST;
                                 java.util.List recoveredValue91 = java.util.Collections.singletonList((java.lang.Object)(recoveredValue88));
                                 java.util.Set recoveredValue92 = com.spire.presentation.packages.sprgkg.spr_u2247__u2326_((com.spire.presentation.packages.sprlxj)(recoveredValue40), (java.util.Date)(arg1), (java.util.List)(recoveredValue90), (java.util.List)(recoveredValue91));
                                 boolean recoveredValue93 = ((java.util.Set)(recoveredValue43)).addAll((java.util.Collection)(recoveredValue92));
                                 recoveredValue130 = (java.net.URI)(recoveredValue85);
                     recoveredValue131 = (com.spire.presentation.packages.sprkl)(recoveredValue88);
                                 break tryExitrecoveredValue78;
                              }
                           } catch (java.lang.Exception recoveredValue95) {
                              java.net.URI recoveredValue96 = recoveredValue77;
                              java.util.logging.Logger recoveredValue97 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                              java.util.logging.Level recoveredValue98 = java.util.logging.Level.FINE;
                              boolean recoveredValue99 = ((java.util.logging.Logger)(recoveredValue97)).isLoggable((java.util.logging.Level)(recoveredValue98));
                              if ((recoveredValue99 ? 1 : 0) == 0) {
                                 java.util.logging.Logger recoveredValue100 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                 java.util.logging.Level recoveredValue101 = java.util.logging.Level.INFO;
                                 java.lang.StringBuilder recoveredValue103 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue104 = "\n3%\u0005\u0019a";
                                 java.lang.String recoveredValue105 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue104));
                                 java.lang.StringBuilder recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue103)).insert((int)(0), (java.lang.String)(recoveredValue105));
                                 java.lang.StringBuilder recoveredValue107 = ((java.lang.StringBuilder)(recoveredValue106)).append((java.lang.Object)(recoveredValue96));
                                 java.lang.String recoveredValue108 = "\u0013ZT]\\AVW\t\u0013";
                                 java.lang.String recoveredValue109 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                                 java.lang.StringBuilder recoveredValue110 = ((java.lang.StringBuilder)(recoveredValue107)).append((java.lang.String)(recoveredValue109));
                                 java.lang.String recoveredValue111 = ((java.lang.Exception)(recoveredValue95)).getMessage();
                                 java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue110)).append((java.lang.String)(recoveredValue111));
                                 java.lang.String recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue112)).toString();
                                 ((java.util.logging.Logger)(recoveredValue100)).log((java.util.logging.Level)(recoveredValue101), (java.lang.String)(recoveredValue113));
                                 
                                 break tryExitrecoveredValue79;
                              } else {
                                 java.util.logging.Logger recoveredValue115 = com.spire.presentation.packages.sprzhg.spr_u201C_;
                                 java.util.logging.Level recoveredValue116 = java.util.logging.Level.FINE;
                                 java.lang.StringBuilder recoveredValue118 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue119 = "\n3%\u0005\u0019a";
                                 java.lang.String recoveredValue120 = com.spire.presentation.packages.spravo.spr_u2156__u201C_((java.lang.String)(recoveredValue119));
                                 java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue118)).insert((int)(0), (java.lang.String)(recoveredValue120));
                                 java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).append((java.lang.Object)(recoveredValue96));
                                 java.lang.String recoveredValue123 = "\u0013ZT]\\AVW\t\u0013";
                                 java.lang.String recoveredValue124 = com.spire.presentation.packages.sprdfp.spr_u2156__u201C_((java.lang.String)(recoveredValue123));
                                 java.lang.StringBuilder recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue122)).append((java.lang.String)(recoveredValue124));
                                 java.lang.String recoveredValue126 = ((java.lang.Exception)(recoveredValue95)).getMessage();
                                 java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue125)).append((java.lang.String)(recoveredValue126));
                                 java.lang.String recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue127)).toString();
                                 ((java.util.logging.Logger)(recoveredValue115)).log((java.util.logging.Level)(recoveredValue116), (java.lang.String)(recoveredValue128), (java.lang.Throwable)(recoveredValue95));
                                 
                                 break tryExitrecoveredValue79;
                              }
                           }
                           }
                           
                           break joinrecoveredValue74;
                     
                           }
                           
                           break joinrecoveredValue74;
                        }
                        }
                        int recoveredValue134 = recoveredValue64 + (1);
                        int recoveredValue135 = (int)(recoveredValue134);
                        int recoveredValue136 = (int)(recoveredValue134);
                        recoveredValue64 = recoveredValue135;
                        recoveredValue65 = recoveredValue136;
                        continue looprecoveredValue66;
                     }
                  }
               }
            }
         }
      }
   }


   public sprzhg(com.spire.presentation.packages.sprqgg arg0, com.spire.presentation.packages.sprwgg arg1) {
      this((com.spire.presentation.packages.sprqgg)(arg0));
      return;
   }

   private sprzhg(com.spire.presentation.packages.sprqgg arg0) {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2018_ = (java.util.Map<javax.security.auth.x500.X500Principal, java.lang.Long>)(recoveredValue1);
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList((java.util.Collection)((com.spire.presentation.packages.sprqgg.spr_u2447__u2327_((com.spire.presentation.packages.sprqgg)(arg0)))));
      this.spr_u201D_ = (java.util.List<com.spire.presentation.packages.sprug<java.security.cert.CRL>>)(recoveredValue4);
      java.util.ArrayList recoveredValue7 = new java.util.ArrayList((java.util.Collection)((com.spire.presentation.packages.sprqgg.spr_u2508__u2327_((com.spire.presentation.packages.sprqgg)(arg0)))));
      this.spr_u00AE_ = (java.util.List<java.security.cert.CertStore>)(recoveredValue7);
      boolean recoveredValue8 = com.spire.presentation.packages.sprqgg.spr_u2153__u2328_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u2022_ = recoveredValue8;
      int recoveredValue9 = com.spire.presentation.packages.sprqgg.spr_u3020__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u2021_ = recoveredValue9;
      java.util.Set recoveredValue10 = com.spire.presentation.packages.sprqgg.spr_u222F__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u00A7_ = (java.util.Set<java.security.cert.TrustAnchor>)(recoveredValue10);
      boolean recoveredValue11 = com.spire.presentation.packages.sprqgg.spr_u00AE__u2326_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u00A9_ = recoveredValue11;
      long recoveredValue12 = com.spire.presentation.packages.sprqgg.spr_u203C__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u2031_ = recoveredValue12;
      long recoveredValue13 = com.spire.presentation.packages.sprqgg.spr_uFE3B__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u00AC_ = recoveredValue13;
      java.util.Date recoveredValue14 = com.spire.presentation.packages.sprqgg.spr_u25A2__u2328_((com.spire.presentation.packages.sprqgg)(arg0));
      this.spr_u2046_ = recoveredValue14;
      java.security.Provider recoveredValue15 = com.spire.presentation.packages.sprqgg.spr_u2504__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      if (!(recoveredValue15 == null)) {
         com.spire.presentation.packages.sprkhi recoveredValue18 = new com.spire.presentation.packages.sprkhi((java.security.Provider)((com.spire.presentation.packages.sprqgg.spr_u2504__u2327_((com.spire.presentation.packages.sprqgg)(arg0)))));
         this.spr_u203B_ = recoveredValue18;
         return;
      }
      java.lang.String recoveredValue19 = com.spire.presentation.packages.sprqgg.spr_u2506__u2327_((com.spire.presentation.packages.sprqgg)(arg0));
      if (!(recoveredValue19 == null)) {
         com.spire.presentation.packages.sprxil recoveredValue22 = new com.spire.presentation.packages.sprxil((java.lang.String)((com.spire.presentation.packages.sprqgg.spr_u2506__u2327_((com.spire.presentation.packages.sprqgg)(arg0)))));
         this.spr_u203B_ = recoveredValue22;
         return;
      }
      com.spire.presentation.packages.sprrul recoveredValue24 = new com.spire.presentation.packages.sprrul();
      this.spr_u203B_ = recoveredValue24;
      return;
   }
}
