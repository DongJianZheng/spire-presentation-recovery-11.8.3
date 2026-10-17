package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprakb;
import com.spire.presentation.packages.sprasb;
import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.sprefe;
import com.spire.presentation.packages.sprfua;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprgma;
import com.spire.presentation.packages.sprgmb;
import com.spire.presentation.packages.sprlsa;
import com.spire.presentation.packages.sprmae;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprmqa;
import com.spire.presentation.packages.sprosb;
import com.spire.presentation.packages.sprreaa;
import com.spire.presentation.packages.sprssa;
import com.spire.presentation.packages.sprtae;
import com.spire.presentation.packages.sprude;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprwmb;
import com.spire.presentation.packages.spryee;
import com.spire.presentation.packages.spryke;
import com.spire.presentation.packages.sprz;
import java.security.PublicKey;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CRL;
import java.security.cert.X509Extension;
import java.util.Collection;
import com.spire.presentation.charts.entity.ChartRotationThreeD;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sproqb {
   private static final String spr_u2026_ = sprude.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u203C_ = sprude.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u201D_ = sprude.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private static final String spr_u2031_ = sprude.spr_u00AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static void spr_u2554__u2030_/* $VF was: spr╔‰ */(sprz sprz, sprlsa sprlsa, X509Certificate x509certificate, Date date, List list) throws CertPathValidatorException {
      boolean flag1;
      if (sprlsa.isRevocationEnabled()) {
         if (sprz.getExtensionValue(spr_u2026_) == null) {
            sprefe sprefe = null;

            try {
               sprefe = sprefe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmqa.spr_u2156__u2019_/* $VF was: spr⅖’ */(sprz, spr_u2031_));
            } catch (sprakb sprakbxxx) {
               throw new CertPathValidatorException(
                  sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "%=*O\u0002\u0006\u0015\u001b\u0014\u0006\u0004\u001a\u0012\u0006\t\u0001F\u001f\t\u0006\b\u001bF\n\u001e\u001b\u0003\u0001\u0015\u0006\t\u0001F\f\t\u001a\n\u000bF\u0001\t\u001bF\r\u0003O\u0014\n\u0007\u000bH"
                  ),
                  sprakbxxx
               );
            }

            sprefe sprefex = sprefe;

            try {
               sprmqa.spr_u2525__u201C_/* $VF was: spr┥“ */(sprefex, sprlsa);
            } catch (sprakb sprakbx) {
               throw new CertPathValidatorException(
                  ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "iP\u0007^C[NKNPI^K\u001fdmk\u001fKPD^SVHQT\u001fDPRSC\u001fEZ\u0007[B\\H[B[\u0007YUPJ\u001fdmk\u001fCVTKUVEJSVHQ\u0007OHVIK\u0007Z_KBQTVHQ\t"
                  ),
                  sprakbx
               );
            }

            sprosb sprosb = new sprosb();
            sprasb sprasb = new sprasb();
            sprakb sprakbxxxx = null;
            boolean flag = false;
            if (sprefe != null) {
               Object object = null;

               try {
                  object = sprefe.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
               } catch (Exception exception1) {
                  throw new sprgmb(
                     sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "+\u000f\u001c\u0012\u001d\u000f\r\u0013\u001b\u000f\u0000\bO\u0016\u0000\u000f\u0001\u0012\u001cF\f\t\u001a\n\u000bF\u0001\t\u001bF\r\u0003O\u0014\n\u0007\u000bH"
                     ),
                     exception1
                  );
               }

               try {
                  for (int i = 0; i < ((Object[])object).length && sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprasb.spr_u2553__u2030_/* $VF was: spr╓‰ */(); flag = true) {
                     sprlsa sprlsax = (sprlsa)sprlsa.clone();
                     spryke sprykex = (spryke)((Object[])object)[i];
                     i++;
                     spr_u21A1__u2031_/* $VF was: spr↡‱ */(sprykex, sprz, sprlsax, date, x509certificate, sprosb, sprasb, list);
                  }
               } catch (sprakb sprakbx) {
                  sprakbxxxx = new sprakb(
                     ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("qH\u001fQ^KVC\u001fdmk\u001fAPU\u001fCVTKUVEJSVHQ\u0007OHVIK\u0007YHJI[\t"), sprakbx
                  );
               }
            }

            label83: {
               label82:
               if (sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11 && !sprasb.spr_u2553__u2030_/* $VF was: spr╓‰ */()) {
                  try {
                     spra spra = null;

                     try {
                        spra = new sprgle(((X500Principal)sprz.spr_u2022_/* $VF was: spr• */().spr_u2021__u201D_/* $VF was: spr‡” */()[0]).getEncoded())
                           .spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
                     } catch (Exception exception) {
                        throw new sprakb(
                           sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "/\u001c\u0015\u001a\u0003\u001dF\t\u0014\u0000\u000bO\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u0000\u0000\u0014O%=*O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\u001d\u0003\n\b\f\t\u000b\u0003\u000bH"
                           ),
                           exception
                        );
                     }

                     boolean flag2 = false;
                     spryke spryke = new spryke(new sprtae(0, new spryee(new sprmee(4, spra))), null, null);
                     sprlsa sprlsax = (sprlsa)sprlsa.clone();
                     spr_u21A1__u2031_/* $VF was: spr↡‱ */(spryke, sprz, sprlsax, date, x509certificate, sprosb, sprasb, list);
                     flag = true;
                  } catch (sprakb sprakbx) {
                     sprakbxxxx = new sprakb(
                        ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("qH\u001fQ^KVC\u001fdmk\u001fAPU\u001fCVTKUVEJSVHQ\u0007OHVIK\u0007YHJI[\t"), sprakbx
                     );
                     break label82;
                  }

                  flag1 = flag;
                  break label83;
               }

               flag1 = flag;
            }

            if (!flag1) {
               throw new sprgmb(sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0000F\u0019\u0007\u0003\u000f\u000bF,4#F\t\t\u001a\b\u000bH"), sprakbxxxx);
            }

            if (sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */() != 11) {
               String s = new StringBuilder()
                  .insert(0, ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKSMN]RKB\u001fDZUKNYN\\FKB\u001fUZQPD^SVHQ\u0007^AKBM\u0007"))
                  .append(sprosb.spr_u2504__u2030_/* $VF was: spr┄‰ */())
                  .toString();
               s = new StringBuilder()
                  .insert(0, s)
                  .append(sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("CF\u001d\u0003\u000e\u0015\u0000\bUF"))
                  .append(sprwmb.spr_u00A9_[sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */()])
                  .toString();
               throw new CertPathValidatorException(s);
            }

            if (!sprasb.spr_u2553__u2030_/* $VF was: spr╓‰ */() && sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 11) {
               sprosb.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(12);
            }

            if (sprosb.spr_u250C__u2030_/* $VF was: spr┌‰ */() == 12) {
               throw new CertPathValidatorException(
                  ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKSMN]RKB\u001fDZUKNYN\\FKB\u001fTKFKRL\u0007\\HJK[\u0007QHK\u0007]B\u001fCZSZURNQB[\t")
               );
            }
         } else if (sprz.getExtensionValue(spr_u2031_) != null || sprz.getExtensionValue(spr_u201D_) != null) {
            throw new CertPathValidatorException(
               sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "(\u0000F\u001d\u0003\u0019F\u000e\u0010\u000e\u000f\u0003F\n\u001e\u001b\u0003\u0001\u0015\u0006\t\u0001F\u0006\u0015O\u0015\n\u0012CF\r\u0013\u001bF\u000e\n\u001c\tO\u0007\u0001F.%O\u0014\n\u0010\u0000\u0005\u000e\u0012\u0006\t\u0001F\u001f\t\u0006\b\u001b\u0003\u001dH"
               )
            );
         }
      }
   }

   public static void spr_u251D__u2031_/* $VF was: spr┝‱ */(X509Certificate x509certificate, sprlsa sprlsa) throws CertPathValidatorException {
      if (x509certificate.getKeyUsage() != null && !x509certificate.getKeyUsage()[0] && !x509certificate.getKeyUsage()[1]) {
         throw new CertPathValidatorException(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "~SKUVEJSZ\u0007\\BMSVAVD^SZ\u0007VTLRZU\u001fWJESN\\\u0007TBF\u0007\\FQIPS\u001fEZ\u0007JTZC\u001fSP\u0007IFSN[FKB\u001fCV@VS^K\u001fTV@QFKRMBL\t"
            )
         );
      }

      if (x509certificate.getBasicConstraints() != -1) {
         throw new CertPathValidatorException(
            sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u001b\u0012\u001d\u000f\r\u0013\u001b\u0003O\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u000f\u001c\u0015\u001a\u0003\u001dF\u0006\u0015O\u0007\u0003\u0015\u0000F\u000eF\u001f\u0013\r\n\u0006\u0005O\r\n\u001fO\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u000f\u001c\u0015\u001a\u0003\u001dH"
            )
         );
      }
   }

   public static void spr_u250F__u2031_/* $VF was: spr┏‱ */(sprz sprz, CertPath certpath, CertPath certpath1, sprlsa sprlsa) throws CertPathValidatorException {
      Set set;
      Set set1;
      if ((set = sprz.getCriticalExtensionOIDs()).contains(spr_u203C_)) {
         try {
            sprmae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmqa.spr_u2156__u2019_/* $VF was: spr⅖’ */(sprz, spr_u203C_));
         } catch (sprakb sprakb) {
            throw new sprgmb(
               ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("s^UXBK\u0007VIYHMJ^SVHQ\u0007Z_KBQTVHQ\u0007\\HJK[\u0007QHK\u0007]B\u001fUZF[\t"), sprakb
            );
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new sprgmb(
               sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "2\u000e\u0014\b\u0003\u001bF\u0006\b\t\t\u001d\u000b\u000e\u0012\u0006\t\u0001F\n\u001e\u001b\u0003\u0001\u0015\u0006\t\u0001F\f\t\u001a\n\u000bF\u0001\t\u001bF\r\u0003O\u0014\n\u0007\u000bH"
               ),
               illegalargumentexception
            );
         }

         set1 = set;
      } else {
         set1 = set;
      }

      set1.remove(spr_u203C_);
      Iterator iterator = sprlsa.spr_u2579__u201D_/* $VF was: spr╹” */().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         ((sprssa)iterator.next()).spr_uFE34__u201D_/* $VF was: spr︴” */(sprz, certpath, certpath1, set);
      }

      if (!set.isEmpty()) {
         throw new CertPathValidatorException(
            new StringBuilder()
               .insert(
                  0,
                  ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "~SKUVEJSZ\u0007\\BMSVAVD^SZ\u0007\\HQS^NQT\u001fRQTJWOHMSZC\u001fDMNKN\\FS\u0007Z_KBQTVHQT\u0005\u0007"
                  )
               )
               .append(set)
               .toString()
         );
      }
   }

   public static java.security.cert.CertPath spr_u250C__u2031_(com.spire.presentation.packages.sprz arg0, com.spire.presentation.packages.sprlsa arg1) throws java.security.cert.CertPathValidatorException {
      java.lang.Object recoveredValue0 = null;
      java.util.HashSet recoveredValue2 = new java.util.HashSet();
      java.util.HashSet recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprrva recoveredValue4 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
      java.security.Principal[] recoveredValue5 = ((com.spire.presentation.packages.sprrva)(recoveredValue4)).spr_u2022_();
      if (recoveredValue5 == null) {
         com.spire.presentation.packages.sprrva recoveredValue6 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
         java.security.Principal[] recoveredValue7 = ((com.spire.presentation.packages.sprrva)(recoveredValue6)).spr_u2529__u201D_();
         if (recoveredValue7 == null) {
            com.spire.presentation.packages.sprlsa recoveredValue8 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(arg1));
            com.spire.presentation.packages.sprfua recoveredValue9 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprfua recoveredValue10 = recoveredValue9;
            java.lang.Object recoveredValue11 = null;
            java.util.Iterator recoveredValue12 = ((java.util.Set)(recoveredValue3)).iterator();
            java.util.Iterator recoveredValue13 = recoveredValue12;
            java.security.cert.CertPathBuilderResult recoveredValue14 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue0));
            com.spire.presentation.packages.sprgmb recoveredValue15 = (com.spire.presentation.packages.sprgmb)((com.spire.presentation.packages.sprgmb)(recoveredValue11));
            looprecoveredValue16: while (true) {
               boolean recoveredValue17 = ((java.util.Iterator)(recoveredValue13)).hasNext();
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  if (!(recoveredValue15 == null)) {
                     throw recoveredValue15;
                  }
                  java.security.cert.CertPath recoveredValue18 = ((java.security.cert.CertPathBuilderResult)(recoveredValue14)).getCertPath();
                  return (java.security.cert.CertPath)(recoveredValue18);
               } else {
                  com.spire.presentation.packages.sprgma recoveredValue20 = new com.spire.presentation.packages.sprgma();
                  com.spire.presentation.packages.sprgma recoveredValue21 = recoveredValue20;
                  java.lang.Object recoveredValue22 = ((java.util.Iterator)(recoveredValue13)).next();
                  java.security.cert.X509Certificate recoveredValue23 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue22));
                  ((com.spire.presentation.packages.sprgma)(recoveredValue20)).setCertificate((java.security.cert.X509Certificate)(recoveredValue23));
                  ((com.spire.presentation.packages.sprfua)(recoveredValue10)).spr_u2586__u201D_((com.spire.presentation.packages.sprb)(recoveredValue21));
                  java.lang.Object recoveredValue24 = null;
                  java.security.cert.CertPathBuilder recoveredValue42;
                  tryExitrecoveredValue25: {
            try {
                     java.lang.String recoveredValue26 = "?-&>";
                     java.lang.String recoveredValue27 = com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
                     java.lang.String recoveredValue28 = "BC";
                     java.security.cert.CertPathBuilder recoveredValue29 = java.security.cert.CertPathBuilder.getInstance((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28));
                     java.security.cert.CertPathBuilder recoveredValue30 = recoveredValue29;
                     recoveredValue42 = (java.security.cert.CertPathBuilder)(recoveredValue30);
                     break tryExitrecoveredValue25;
                  } catch (java.security.NoSuchProviderException recoveredValue32) {
                     com.spire.presentation.packages.sprgmb recoveredValue36 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("tJWOHMS\u001fDSFLT\u001fDPRSC\u001fIPS\u001fEZ\u0007\\UZFKB[\t"))))), (java.lang.Throwable)(recoveredValue32));
                     throw recoveredValue36;
                  } catch (java.security.NoSuchAlgorithmException recoveredValue37) {
                     com.spire.presentation.packages.sprgmb recoveredValue41 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("5\u001a\u0016\u001f\t\u001d\u0012O\u0005\u0003\u0007\u001c\u0015O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\f\u0014\n\u0007\u001b\u0003\u000bH"))))), (java.lang.Throwable)(recoveredValue37));
                     throw recoveredValue41;
                  }
                  }
                  java.security.cert.CertPathBuilderResult recoveredValue43 = (java.security.cert.CertPathBuilderResult)(recoveredValue14);
                  java.security.cert.CertPathBuilderResult recoveredValue62;
                  tryExitrecoveredValue44: {
            try {
                     com.spire.presentation.packages.sprlsa recoveredValue45 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue10));
                     java.security.cert.CertPathBuilderResult recoveredValue46 = ((java.security.cert.CertPathBuilder)(recoveredValue42)).build((java.security.cert.CertPathParameters)(recoveredValue45));
                     java.security.cert.CertPathBuilderResult recoveredValue47 = recoveredValue46;
                     recoveredValue43 = (java.security.cert.CertPathBuilderResult)(recoveredValue47);
                     recoveredValue62 = (java.security.cert.CertPathBuilderResult)(recoveredValue47);
                     break tryExitrecoveredValue44;
                  } catch (java.security.cert.CertPathBuilderException recoveredValue49) {
                     java.security.cert.CertPathBuilderResult recoveredValue50 = recoveredValue43;
                     com.spire.presentation.packages.sprgmb recoveredValue54 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("|BMSVAVD^SVHQ\u0007OFKO\u001fAPU\u001fWJESN\\\u0007TBF\u0007\\BMSVAVD^SZ\u0007PA\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fDPRSC\u001fIPS\u001fEZ\u0007]RVK[\t"))))), (java.lang.Throwable)(recoveredValue49));
                     com.spire.presentation.packages.sprgmb recoveredValue55 = recoveredValue54;
                     java.security.cert.CertPathBuilderResult recoveredValue56 = (java.security.cert.CertPathBuilderResult)(recoveredValue50);
                     com.spire.presentation.packages.sprgmb recoveredValue57 = (com.spire.presentation.packages.sprgmb)(recoveredValue55);
                     recoveredValue14 = recoveredValue56;
                     recoveredValue15 = recoveredValue57;
                     continue looprecoveredValue16;
                  } catch (java.security.InvalidAlgorithmParameterException recoveredValue58) {
                     java.lang.RuntimeException recoveredValue61 = new java.lang.RuntimeException((java.lang.String)((((java.security.InvalidAlgorithmParameterException)(recoveredValue58)).getMessage())));
                     throw recoveredValue61;
                  }
                  }
                  java.security.cert.CertPathBuilderResult recoveredValue63 = (java.security.cert.CertPathBuilderResult)(recoveredValue62);
                  com.spire.presentation.packages.sprgmb recoveredValue64 = (com.spire.presentation.packages.sprgmb)(recoveredValue15);
                  recoveredValue14 = recoveredValue63;
                  recoveredValue15 = recoveredValue64;
                  continue looprecoveredValue16;
               }
            }
         } else {
            com.spire.presentation.packages.sprgma recoveredValue66 = new com.spire.presentation.packages.sprgma();
            com.spire.presentation.packages.sprgma recoveredValue67 = recoveredValue66;
            com.spire.presentation.packages.sprrva recoveredValue68 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
            java.security.Principal[] recoveredValue69 = ((com.spire.presentation.packages.sprrva)(recoveredValue68)).spr_u2529__u201D_();
            java.security.Principal[] recoveredValue70 = recoveredValue69;
            int recoveredValue71 = 0;
            int recoveredValue72 = (int)(recoveredValue71);
            int recoveredValue73 = (int)(0);
            looprecoveredValue74: while (true) {
               int recoveredValue75 = recoveredValue70.length;
               if (recoveredValue73 >= recoveredValue75) {
                  boolean recoveredValue76 = ((java.util.Set)(recoveredValue3)).isEmpty();
                  if (!((recoveredValue76 ? 1 : 0) == 0)) {
                     java.security.cert.CertPathValidatorException recoveredValue80 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("oR]KVD\u001fLZ^\u001fDZUKNYN\\FKB\u001fTOB\\NYNZC\u001fNQ\u0007ZIKNK^\u001fI^JZ\u0007YHM\u0007^SKUVEJSZ\u0007\\BMSVAVD^SZ\u0007\\FQIPS\u001fEZ\u0007YHJI[\t"))))));
                     throw recoveredValue80;
                  }
                  com.spire.presentation.packages.sprlsa recoveredValue81 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(arg1));
                  com.spire.presentation.packages.sprfua recoveredValue82 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue81));
                  com.spire.presentation.packages.sprfua recoveredValue83 = recoveredValue82;
                  java.lang.Object recoveredValue84 = null;
                  java.util.Iterator recoveredValue85 = ((java.util.Set)(recoveredValue3)).iterator();
                  java.util.Iterator recoveredValue86 = recoveredValue85;
                  java.security.cert.CertPathBuilderResult recoveredValue87 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue0));
                  com.spire.presentation.packages.sprgmb recoveredValue88 = (com.spire.presentation.packages.sprgmb)((com.spire.presentation.packages.sprgmb)(recoveredValue84));
                  looprecoveredValue89: while (true) {
                     boolean recoveredValue90 = ((java.util.Iterator)(recoveredValue86)).hasNext();
                     if ((recoveredValue90 ? 1 : 0) == 0) {
                        if (!(recoveredValue88 == null)) {
                           throw recoveredValue88;
                        }
                        java.security.cert.CertPath recoveredValue91 = ((java.security.cert.CertPathBuilderResult)(recoveredValue87)).getCertPath();
                        return (java.security.cert.CertPath)(recoveredValue91);
                     } else {
                        com.spire.presentation.packages.sprgma recoveredValue93 = new com.spire.presentation.packages.sprgma();
                        com.spire.presentation.packages.sprgma recoveredValue94 = recoveredValue93;
                        java.lang.Object recoveredValue95 = ((java.util.Iterator)(recoveredValue86)).next();
                        java.security.cert.X509Certificate recoveredValue96 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue95));
                        ((com.spire.presentation.packages.sprgma)(recoveredValue93)).setCertificate((java.security.cert.X509Certificate)(recoveredValue96));
                        ((com.spire.presentation.packages.sprfua)(recoveredValue83)).spr_u2586__u201D_((com.spire.presentation.packages.sprb)(recoveredValue94));
                        java.lang.Object recoveredValue97 = null;
                        java.security.cert.CertPathBuilder recoveredValue115;
                        tryExitrecoveredValue98: {
                  try {
                           java.lang.String recoveredValue99 = "?-&>";
                           java.lang.String recoveredValue100 = com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(recoveredValue99));
                           java.lang.String recoveredValue101 = "BC";
                           java.security.cert.CertPathBuilder recoveredValue102 = java.security.cert.CertPathBuilder.getInstance((java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue101));
                           java.security.cert.CertPathBuilder recoveredValue103 = recoveredValue102;
                           recoveredValue115 = (java.security.cert.CertPathBuilder)(recoveredValue103);
                           break tryExitrecoveredValue98;
                        } catch (java.security.NoSuchProviderException recoveredValue105) {
                           com.spire.presentation.packages.sprgmb recoveredValue109 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("tJWOHMS\u001fDSFLT\u001fDPRSC\u001fIPS\u001fEZ\u0007\\UZFKB[\t"))))), (java.lang.Throwable)(recoveredValue105));
                           throw recoveredValue109;
                        } catch (java.security.NoSuchAlgorithmException recoveredValue110) {
                           com.spire.presentation.packages.sprgmb recoveredValue114 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("5\u001a\u0016\u001f\t\u001d\u0012O\u0005\u0003\u0007\u001c\u0015O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\f\u0014\n\u0007\u001b\u0003\u000bH"))))), (java.lang.Throwable)(recoveredValue110));
                           throw recoveredValue114;
                        }
                        }
                        java.security.cert.CertPathBuilderResult recoveredValue116 = (java.security.cert.CertPathBuilderResult)(recoveredValue87);
                        java.security.cert.CertPathBuilderResult recoveredValue135;
                        tryExitrecoveredValue117: {
                  try {
                           com.spire.presentation.packages.sprlsa recoveredValue118 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue83));
                           java.security.cert.CertPathBuilderResult recoveredValue119 = ((java.security.cert.CertPathBuilder)(recoveredValue115)).build((java.security.cert.CertPathParameters)(recoveredValue118));
                           java.security.cert.CertPathBuilderResult recoveredValue120 = recoveredValue119;
                           recoveredValue116 = (java.security.cert.CertPathBuilderResult)(recoveredValue120);
                           recoveredValue135 = (java.security.cert.CertPathBuilderResult)(recoveredValue120);
                           break tryExitrecoveredValue117;
                        } catch (java.security.cert.CertPathBuilderException recoveredValue122) {
                           java.security.cert.CertPathBuilderResult recoveredValue123 = recoveredValue116;
                           com.spire.presentation.packages.sprgmb recoveredValue127 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("|BMSVAVD^SVHQ\u0007OFKO\u001fAPU\u001fWJESN\\\u0007TBF\u0007\\BMSVAVD^SZ\u0007PA\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fDPRSC\u001fIPS\u001fEZ\u0007]RVK[\t"))))), (java.lang.Throwable)(recoveredValue122));
                           com.spire.presentation.packages.sprgmb recoveredValue128 = recoveredValue127;
                           java.security.cert.CertPathBuilderResult recoveredValue129 = (java.security.cert.CertPathBuilderResult)(recoveredValue123);
                           com.spire.presentation.packages.sprgmb recoveredValue130 = (com.spire.presentation.packages.sprgmb)(recoveredValue128);
                           recoveredValue87 = recoveredValue129;
                           recoveredValue88 = recoveredValue130;
                           continue looprecoveredValue89;
                        } catch (java.security.InvalidAlgorithmParameterException recoveredValue131) {
                           java.lang.RuntimeException recoveredValue134 = new java.lang.RuntimeException((java.lang.String)((((java.security.InvalidAlgorithmParameterException)(recoveredValue131)).getMessage())));
                           throw recoveredValue134;
                        }
                        }
                        java.security.cert.CertPathBuilderResult recoveredValue136 = (java.security.cert.CertPathBuilderResult)(recoveredValue135);
                        com.spire.presentation.packages.sprgmb recoveredValue137 = (com.spire.presentation.packages.sprgmb)(recoveredValue88);
                        recoveredValue87 = recoveredValue136;
                        recoveredValue88 = recoveredValue137;
                        continue looprecoveredValue89;
                     }
                  }
               } else {
                  tryExitrecoveredValue138: {
            try {
                     java.security.Principal recoveredValue139 = recoveredValue70[recoveredValue72];
                     boolean recoveredValue140 = ((java.lang.Object)(recoveredValue139) instanceof javax.security.auth.x500.X500Principal);
                     if ((recoveredValue140 ? 1 : 0) == 0) {
                        java.util.List recoveredValue141 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                        java.util.Collection recoveredValue142 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue67), (java.util.List)(recoveredValue141));
                        boolean recoveredValue143 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue142));
                        
                        break tryExitrecoveredValue138;
                     } else {
                        java.security.Principal recoveredValue145 = recoveredValue70[recoveredValue72];
                        javax.security.auth.x500.X500Principal recoveredValue146 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue145));
                        byte[] recoveredValue147 = ((javax.security.auth.x500.X500Principal)(recoveredValue146)).getEncoded();
                        ((com.spire.presentation.packages.sprgma)(recoveredValue67)).setIssuer((byte[])(recoveredValue147));
                        java.util.List recoveredValue148 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                        java.util.Collection recoveredValue149 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue67), (java.util.List)(recoveredValue148));
                        boolean recoveredValue150 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue149));
                        
                        break tryExitrecoveredValue138;
                     }
                  } catch (com.spire.presentation.packages.sprakb recoveredValue152) {
                     com.spire.presentation.packages.sprgmb recoveredValue156 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("oR]KVD\u001fLZ^\u001fDZUKNYN\\FKB\u001fAPU\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fD^IQHK\u0007]B\u001fTZFMDWB[\t"))))), (java.lang.Throwable)(recoveredValue152));
                     throw recoveredValue156;
                  } catch (java.io.IOException recoveredValue157) {
                     com.spire.presentation.packages.sprgmb recoveredValue161 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)((":\b\u000e\u0004\u0003\u0003O\u0012\u0000F\n\b\f\t\u000b\u0003O>ZV_F\u001f\u0014\u0006\b\f\u000f\u001f\u0007\u0003H"))))), (java.lang.Throwable)(recoveredValue157));
                     throw recoveredValue161;
                  }
                  }
                  int recoveredValue162 = recoveredValue72 + (1);
                  int recoveredValue163 = (int)(recoveredValue162);
                  int recoveredValue164 = (int)(recoveredValue162);
                  recoveredValue72 = recoveredValue163;
                  recoveredValue73 = recoveredValue164;
                  continue looprecoveredValue74;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprgma recoveredValue166 = new com.spire.presentation.packages.sprgma();
         com.spire.presentation.packages.sprgma recoveredValue167 = recoveredValue166;
         com.spire.presentation.packages.sprrva recoveredValue168 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
         java.math.BigInteger recoveredValue169 = ((com.spire.presentation.packages.sprrva)(recoveredValue168)).spr_u00AC_();
         ((com.spire.presentation.packages.sprgma)(recoveredValue166)).setSerialNumber((java.math.BigInteger)(recoveredValue169));
         com.spire.presentation.packages.sprrva recoveredValue170 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
         java.security.Principal[] recoveredValue171 = ((com.spire.presentation.packages.sprrva)(recoveredValue170)).spr_u2022_();
         java.security.Principal[] recoveredValue172 = recoveredValue171;
         int recoveredValue173 = 0;
         int recoveredValue174 = (int)(recoveredValue173);
         int recoveredValue175 = (int)(0);
         looprecoveredValue176: while (true) {
            int recoveredValue177 = recoveredValue172.length;
            if (recoveredValue175 >= recoveredValue177) {
               boolean recoveredValue178 = ((java.util.Set)(recoveredValue3)).isEmpty();
               if (!((recoveredValue178 ? 1 : 0) == 0)) {
                  java.security.cert.CertPathValidatorException recoveredValue182 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("?\u0013\r\n\u0006\u0005O\r\n\u001fO\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u0015\u001f\u0003\f\u000f\t\u000f\n\u0002O\u000f\u0001F\r\u0007\u001c\u0003O\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O/+F\t\t\u001dF\u000e\u0012\u001b\u0014\u0006\u0004\u001a\u0012\nF\f\u0003\u001d\u0012\u0006\u0000\u0006\u0005\u000e\u0012\nF\f\u0007\u0001\b\u0000\u0012O\u0004\nF\t\t\u001a\b\u000bH"))))));
                  throw recoveredValue182;
               }
               com.spire.presentation.packages.sprrva recoveredValue183 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
               java.security.Principal[] recoveredValue184 = ((com.spire.presentation.packages.sprrva)(recoveredValue183)).spr_u2529__u201D_();
               if (recoveredValue184 == null) {
                  com.spire.presentation.packages.sprlsa recoveredValue185 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(arg1));
                  com.spire.presentation.packages.sprfua recoveredValue186 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue185));
                  com.spire.presentation.packages.sprfua recoveredValue187 = recoveredValue186;
                  java.lang.Object recoveredValue188 = null;
                  java.util.Iterator recoveredValue189 = ((java.util.Set)(recoveredValue3)).iterator();
                  java.util.Iterator recoveredValue190 = recoveredValue189;
                  java.security.cert.CertPathBuilderResult recoveredValue191 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue0));
                  com.spire.presentation.packages.sprgmb recoveredValue192 = (com.spire.presentation.packages.sprgmb)((com.spire.presentation.packages.sprgmb)(recoveredValue188));
                  looprecoveredValue193: while (true) {
                     boolean recoveredValue194 = ((java.util.Iterator)(recoveredValue190)).hasNext();
                     if ((recoveredValue194 ? 1 : 0) == 0) {
                        if (!(recoveredValue192 == null)) {
                           throw recoveredValue192;
                        }
                        java.security.cert.CertPath recoveredValue195 = ((java.security.cert.CertPathBuilderResult)(recoveredValue191)).getCertPath();
                        return (java.security.cert.CertPath)(recoveredValue195);
                     } else {
                        com.spire.presentation.packages.sprgma recoveredValue197 = new com.spire.presentation.packages.sprgma();
                        com.spire.presentation.packages.sprgma recoveredValue198 = recoveredValue197;
                        java.lang.Object recoveredValue199 = ((java.util.Iterator)(recoveredValue190)).next();
                        java.security.cert.X509Certificate recoveredValue200 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue199));
                        ((com.spire.presentation.packages.sprgma)(recoveredValue197)).setCertificate((java.security.cert.X509Certificate)(recoveredValue200));
                        ((com.spire.presentation.packages.sprfua)(recoveredValue187)).spr_u2586__u201D_((com.spire.presentation.packages.sprb)(recoveredValue198));
                        java.lang.Object recoveredValue201 = null;
                        java.security.cert.CertPathBuilder recoveredValue219;
                        tryExitrecoveredValue202: {
                  try {
                           java.lang.String recoveredValue203 = "?-&>";
                           java.lang.String recoveredValue204 = com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(recoveredValue203));
                           java.lang.String recoveredValue205 = "BC";
                           java.security.cert.CertPathBuilder recoveredValue206 = java.security.cert.CertPathBuilder.getInstance((java.lang.String)(recoveredValue204), (java.lang.String)(recoveredValue205));
                           java.security.cert.CertPathBuilder recoveredValue207 = recoveredValue206;
                           recoveredValue219 = (java.security.cert.CertPathBuilder)(recoveredValue207);
                           break tryExitrecoveredValue202;
                        } catch (java.security.NoSuchProviderException recoveredValue209) {
                           com.spire.presentation.packages.sprgmb recoveredValue213 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("tJWOHMS\u001fDSFLT\u001fDPRSC\u001fIPS\u001fEZ\u0007\\UZFKB[\t"))))), (java.lang.Throwable)(recoveredValue209));
                           throw recoveredValue213;
                        } catch (java.security.NoSuchAlgorithmException recoveredValue214) {
                           com.spire.presentation.packages.sprgmb recoveredValue218 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("5\u001a\u0016\u001f\t\u001d\u0012O\u0005\u0003\u0007\u001c\u0015O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\f\u0014\n\u0007\u001b\u0003\u000bH"))))), (java.lang.Throwable)(recoveredValue214));
                           throw recoveredValue218;
                        }
                        }
                        java.security.cert.CertPathBuilderResult recoveredValue220 = (java.security.cert.CertPathBuilderResult)(recoveredValue191);
                        java.security.cert.CertPathBuilderResult recoveredValue239;
                        tryExitrecoveredValue221: {
                  try {
                           com.spire.presentation.packages.sprlsa recoveredValue222 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue187));
                           java.security.cert.CertPathBuilderResult recoveredValue223 = ((java.security.cert.CertPathBuilder)(recoveredValue219)).build((java.security.cert.CertPathParameters)(recoveredValue222));
                           java.security.cert.CertPathBuilderResult recoveredValue224 = recoveredValue223;
                           recoveredValue220 = (java.security.cert.CertPathBuilderResult)(recoveredValue224);
                           recoveredValue239 = (java.security.cert.CertPathBuilderResult)(recoveredValue224);
                           break tryExitrecoveredValue221;
                        } catch (java.security.cert.CertPathBuilderException recoveredValue226) {
                           java.security.cert.CertPathBuilderResult recoveredValue227 = recoveredValue220;
                           com.spire.presentation.packages.sprgmb recoveredValue231 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("|BMSVAVD^SVHQ\u0007OFKO\u001fAPU\u001fWJESN\\\u0007TBF\u0007\\BMSVAVD^SZ\u0007PA\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fDPRSC\u001fIPS\u001fEZ\u0007]RVK[\t"))))), (java.lang.Throwable)(recoveredValue226));
                           com.spire.presentation.packages.sprgmb recoveredValue232 = recoveredValue231;
                           java.security.cert.CertPathBuilderResult recoveredValue233 = (java.security.cert.CertPathBuilderResult)(recoveredValue227);
                           com.spire.presentation.packages.sprgmb recoveredValue234 = (com.spire.presentation.packages.sprgmb)(recoveredValue232);
                           recoveredValue191 = recoveredValue233;
                           recoveredValue192 = recoveredValue234;
                           continue looprecoveredValue193;
                        } catch (java.security.InvalidAlgorithmParameterException recoveredValue235) {
                           java.lang.RuntimeException recoveredValue238 = new java.lang.RuntimeException((java.lang.String)((((java.security.InvalidAlgorithmParameterException)(recoveredValue235)).getMessage())));
                           throw recoveredValue238;
                        }
                        }
                        java.security.cert.CertPathBuilderResult recoveredValue240 = (java.security.cert.CertPathBuilderResult)(recoveredValue239);
                        com.spire.presentation.packages.sprgmb recoveredValue241 = (com.spire.presentation.packages.sprgmb)(recoveredValue192);
                        recoveredValue191 = recoveredValue240;
                        recoveredValue192 = recoveredValue241;
                        continue looprecoveredValue193;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprgma recoveredValue243 = new com.spire.presentation.packages.sprgma();
                  com.spire.presentation.packages.sprgma recoveredValue244 = recoveredValue243;
                  com.spire.presentation.packages.sprrva recoveredValue245 = ((com.spire.presentation.packages.sprz)(arg0)).spr_u00AE_();
                  java.security.Principal[] recoveredValue246 = ((com.spire.presentation.packages.sprrva)(recoveredValue245)).spr_u2529__u201D_();
                  java.security.Principal[] recoveredValue247 = recoveredValue246;
                  int recoveredValue248 = 0;
                  int recoveredValue249 = (int)(recoveredValue248);
                  int recoveredValue250 = (int)(0);
                  looprecoveredValue251: while (true) {
                     int recoveredValue252 = recoveredValue247.length;
                     if (recoveredValue250 >= recoveredValue252) {
                        boolean recoveredValue253 = ((java.util.Set)(recoveredValue3)).isEmpty();
                        if (!((recoveredValue253 ? 1 : 0) == 0)) {
                           java.security.cert.CertPathValidatorException recoveredValue257 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("oR]KVD\u001fLZ^\u001fDZUKNYN\\FKB\u001fTOB\\NYNZC\u001fNQ\u0007ZIKNK^\u001fI^JZ\u0007YHM\u0007^SKUVEJSZ\u0007\\BMSVAVD^SZ\u0007\\FQIPS\u001fEZ\u0007YHJI[\t"))))));
                           throw recoveredValue257;
                        }
                        com.spire.presentation.packages.sprlsa recoveredValue258 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(arg1));
                        com.spire.presentation.packages.sprfua recoveredValue259 = (com.spire.presentation.packages.sprfua)((java.lang.Object)(recoveredValue258));
                        com.spire.presentation.packages.sprfua recoveredValue260 = recoveredValue259;
                        java.lang.Object recoveredValue261 = null;
                        java.util.Iterator recoveredValue262 = ((java.util.Set)(recoveredValue3)).iterator();
                        java.util.Iterator recoveredValue263 = recoveredValue262;
                        java.security.cert.CertPathBuilderResult recoveredValue264 = (java.security.cert.CertPathBuilderResult)((java.security.cert.CertPathBuilderResult)(recoveredValue0));
                        com.spire.presentation.packages.sprgmb recoveredValue265 = (com.spire.presentation.packages.sprgmb)((com.spire.presentation.packages.sprgmb)(recoveredValue261));
                        looprecoveredValue266: while (true) {
                           boolean recoveredValue267 = ((java.util.Iterator)(recoveredValue263)).hasNext();
                           if ((recoveredValue267 ? 1 : 0) == 0) {
                              if (!(recoveredValue265 == null)) {
                                 throw recoveredValue265;
                              }
                              java.security.cert.CertPath recoveredValue268 = ((java.security.cert.CertPathBuilderResult)(recoveredValue264)).getCertPath();
                              return (java.security.cert.CertPath)(recoveredValue268);
                           } else {
                              com.spire.presentation.packages.sprgma recoveredValue270 = new com.spire.presentation.packages.sprgma();
                              com.spire.presentation.packages.sprgma recoveredValue271 = recoveredValue270;
                              java.lang.Object recoveredValue272 = ((java.util.Iterator)(recoveredValue263)).next();
                              java.security.cert.X509Certificate recoveredValue273 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue272));
                              ((com.spire.presentation.packages.sprgma)(recoveredValue270)).setCertificate((java.security.cert.X509Certificate)(recoveredValue273));
                              ((com.spire.presentation.packages.sprfua)(recoveredValue260)).spr_u2586__u201D_((com.spire.presentation.packages.sprb)(recoveredValue271));
                              java.lang.Object recoveredValue274 = null;
                              java.security.cert.CertPathBuilder recoveredValue292;
                              tryExitrecoveredValue275: {
                        try {
                                 java.lang.String recoveredValue276 = "?-&>";
                                 java.lang.String recoveredValue277 = com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(recoveredValue276));
                                 java.lang.String recoveredValue278 = "BC";
                                 java.security.cert.CertPathBuilder recoveredValue279 = java.security.cert.CertPathBuilder.getInstance((java.lang.String)(recoveredValue277), (java.lang.String)(recoveredValue278));
                                 java.security.cert.CertPathBuilder recoveredValue280 = recoveredValue279;
                                 recoveredValue292 = (java.security.cert.CertPathBuilder)(recoveredValue280);
                                 break tryExitrecoveredValue275;
                              } catch (java.security.NoSuchProviderException recoveredValue282) {
                                 com.spire.presentation.packages.sprgmb recoveredValue286 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("tJWOHMS\u001fDSFLT\u001fDPRSC\u001fIPS\u001fEZ\u0007\\UZFKB[\t"))))), (java.lang.Throwable)(recoveredValue282));
                                 throw recoveredValue286;
                              } catch (java.security.NoSuchAlgorithmException recoveredValue287) {
                                 com.spire.presentation.packages.sprgmb recoveredValue291 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("5\u001a\u0016\u001f\t\u001d\u0012O\u0005\u0003\u0007\u001c\u0015O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\f\u0014\n\u0007\u001b\u0003\u000bH"))))), (java.lang.Throwable)(recoveredValue287));
                                 throw recoveredValue291;
                              }
                              }
                              java.security.cert.CertPathBuilderResult recoveredValue293 = (java.security.cert.CertPathBuilderResult)(recoveredValue264);
                              java.security.cert.CertPathBuilderResult recoveredValue312;
                              tryExitrecoveredValue294: {
                        try {
                                 com.spire.presentation.packages.sprlsa recoveredValue295 = com.spire.presentation.packages.sprfua.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue260));
                                 java.security.cert.CertPathBuilderResult recoveredValue296 = ((java.security.cert.CertPathBuilder)(recoveredValue292)).build((java.security.cert.CertPathParameters)(recoveredValue295));
                                 java.security.cert.CertPathBuilderResult recoveredValue297 = recoveredValue296;
                                 recoveredValue293 = (java.security.cert.CertPathBuilderResult)(recoveredValue297);
                                 recoveredValue312 = (java.security.cert.CertPathBuilderResult)(recoveredValue297);
                                 break tryExitrecoveredValue294;
                              } catch (java.security.cert.CertPathBuilderException recoveredValue299) {
                                 java.security.cert.CertPathBuilderResult recoveredValue300 = recoveredValue293;
                                 com.spire.presentation.packages.sprgmb recoveredValue304 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("|BMSVAVD^SVHQ\u0007OFKO\u001fAPU\u001fWJESN\\\u0007TBF\u0007\\BMSVAVD^SZ\u0007PA\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fDPRSC\u001fIPS\u001fEZ\u0007]RVK[\t"))))), (java.lang.Throwable)(recoveredValue299));
                                 com.spire.presentation.packages.sprgmb recoveredValue305 = recoveredValue304;
                                 java.security.cert.CertPathBuilderResult recoveredValue306 = (java.security.cert.CertPathBuilderResult)(recoveredValue300);
                                 com.spire.presentation.packages.sprgmb recoveredValue307 = (com.spire.presentation.packages.sprgmb)(recoveredValue305);
                                 recoveredValue264 = recoveredValue306;
                                 recoveredValue265 = recoveredValue307;
                                 continue looprecoveredValue266;
                              } catch (java.security.InvalidAlgorithmParameterException recoveredValue308) {
                                 java.lang.RuntimeException recoveredValue311 = new java.lang.RuntimeException((java.lang.String)((((java.security.InvalidAlgorithmParameterException)(recoveredValue308)).getMessage())));
                                 throw recoveredValue311;
                              }
                              }
                              java.security.cert.CertPathBuilderResult recoveredValue313 = (java.security.cert.CertPathBuilderResult)(recoveredValue312);
                              com.spire.presentation.packages.sprgmb recoveredValue314 = (com.spire.presentation.packages.sprgmb)(recoveredValue265);
                              recoveredValue264 = recoveredValue313;
                              recoveredValue265 = recoveredValue314;
                              continue looprecoveredValue266;
                           }
                        }
                     } else {
                        tryExitrecoveredValue315: {
                  try {
                           java.security.Principal recoveredValue316 = recoveredValue247[recoveredValue249];
                           boolean recoveredValue317 = ((java.lang.Object)(recoveredValue316) instanceof javax.security.auth.x500.X500Principal);
                           if ((recoveredValue317 ? 1 : 0) == 0) {
                              java.util.List recoveredValue318 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                              java.util.Collection recoveredValue319 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue318));
                              boolean recoveredValue320 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue319));
                              
                              break tryExitrecoveredValue315;
                           } else {
                              java.security.Principal recoveredValue322 = recoveredValue247[recoveredValue249];
                              javax.security.auth.x500.X500Principal recoveredValue323 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue322));
                              byte[] recoveredValue324 = ((javax.security.auth.x500.X500Principal)(recoveredValue323)).getEncoded();
                              ((com.spire.presentation.packages.sprgma)(recoveredValue244)).setIssuer((byte[])(recoveredValue324));
                              java.util.List recoveredValue325 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                              java.util.Collection recoveredValue326 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue244), (java.util.List)(recoveredValue325));
                              boolean recoveredValue327 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue326));
                              
                              break tryExitrecoveredValue315;
                           }
                        } catch (com.spire.presentation.packages.sprakb recoveredValue329) {
                           com.spire.presentation.packages.sprgmb recoveredValue333 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("oR]KVD\u001fLZ^\u001fDZUKNYN\\FKB\u001fAPU\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fD^IQHK\u0007]B\u001fTZFMDWB[\t"))))), (java.lang.Throwable)(recoveredValue329));
                           throw recoveredValue333;
                        } catch (java.io.IOException recoveredValue334) {
                           com.spire.presentation.packages.sprgmb recoveredValue338 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)((":\b\u000e\u0004\u0003\u0003O\u0012\u0000F\n\b\f\t\u000b\u0003O>ZV_F\u001f\u0014\u0006\b\f\u000f\u001f\u0007\u0003H"))))), (java.lang.Throwable)(recoveredValue334));
                           throw recoveredValue338;
                        }
                        }
                        int recoveredValue339 = recoveredValue249 + (1);
                        int recoveredValue340 = (int)(recoveredValue339);
                        int recoveredValue341 = (int)(recoveredValue339);
                        recoveredValue249 = recoveredValue340;
                        recoveredValue250 = recoveredValue341;
                        continue looprecoveredValue251;
                     }
                  }
               }
            } else {
               tryExitrecoveredValue342: {
         try {
                  java.security.Principal recoveredValue343 = recoveredValue172[recoveredValue174];
                  boolean recoveredValue344 = ((java.lang.Object)(recoveredValue343) instanceof javax.security.auth.x500.X500Principal);
                  if ((recoveredValue344 ? 1 : 0) == 0) {
                     java.util.List recoveredValue345 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                     java.util.Collection recoveredValue346 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue167), (java.util.List)(recoveredValue345));
                     boolean recoveredValue347 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue346));
                     
                     break tryExitrecoveredValue342;
                  } else {
                     java.security.Principal recoveredValue349 = recoveredValue172[recoveredValue174];
                     javax.security.auth.x500.X500Principal recoveredValue350 = (javax.security.auth.x500.X500Principal)((java.lang.Object)(recoveredValue349));
                     byte[] recoveredValue351 = ((javax.security.auth.x500.X500Principal)(recoveredValue350)).getEncoded();
                     ((com.spire.presentation.packages.sprgma)(recoveredValue167)).setIssuer((byte[])(recoveredValue351));
                     java.util.List recoveredValue352 = ((com.spire.presentation.packages.sprlsa)(arg1)).spr_u25A5__u201D_();
                     java.util.Collection recoveredValue353 = com.spire.presentation.packages.sprmqa.spr_u2579__u2019_((com.spire.presentation.packages.sprgma)(recoveredValue167), (java.util.List)(recoveredValue352));
                     boolean recoveredValue354 = ((java.util.Set)(recoveredValue3)).addAll((java.util.Collection)(recoveredValue353));
                     
                     break tryExitrecoveredValue342;
                  }
               } catch (com.spire.presentation.packages.sprakb recoveredValue356) {
                  com.spire.presentation.packages.sprgmb recoveredValue360 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprreaa.spr_u2156__u201C_((java.lang.String)(("?\u0013\r\n\u0006\u0005O\r\n\u001fO\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u0000\u0000\u0014O\u0007\u001b\u0012\u001d\u000f\r\u0013\u001b\u0003O\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u0005\u000e\b\u0001\t\u001bF\r\u0003O\u0015\n\u0007\u001d\u0005\u0007\u0003\u000bH"))))), (java.lang.Throwable)(recoveredValue356));
                  throw recoveredValue360;
               } catch (java.io.IOException recoveredValue361) {
                  com.spire.presentation.packages.sprgmb recoveredValue365 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.charts.entity.ChartRotationThreeD.spr_u2156__u201C_((java.lang.String)(("jI^ESB\u001fSP\u0007ZI\\H[B\u001f\u007f\n\u0017\u000f\u0007OUVI\\NOFS\t"))))), (java.lang.Throwable)(recoveredValue361));
                  throw recoveredValue365;
               }
               }
               int recoveredValue366 = recoveredValue174 + (1);
               int recoveredValue367 = (int)(recoveredValue366);
               int recoveredValue368 = (int)(recoveredValue366);
               recoveredValue174 = recoveredValue367;
               recoveredValue175 = recoveredValue368;
               continue looprecoveredValue176;
            }
         }
      }
   }

   public static CertPathValidatorResult spr_u246B__u2030_/* $VF was: spr⑫‰ */(CertPath certpath, sprlsa sprlsa) throws CertPathValidatorException {
      Object object = null;

      try {
         object = CertPathValidator.getInstance(sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?-&>"), "BC");
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprgmb(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("tJWOHMS\u001fDSFLT\u001fDPRSC\u001fIPS\u001fEZ\u0007\\UZFKB[\t"), nosuchproviderexception
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprgmb(
            sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u001a\u0016\u001f\t\u001d\u0012O\u0005\u0003\u0007\u001c\u0015O\u0005\u0000\u0013\u0003\u0002O\b\u0000\u0012O\u0004\nF\f\u0014\n\u0007\u001b\u0003\u000bH"
            ),
            nosuchalgorithmexception
         );
      }

      CertPathValidator certpathvalidator = (CertPathValidator)object;

      try {
         return certpathvalidator.validate(certpath, sprlsa);
      } catch (CertPathValidatorException certpathvalidatorexception) {
         throw new sprgmb(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "|BMSVAVD^SVHQ\u0007OFKO\u001fAPU\u001fNLTJBM\u0007\\BMSVAVD^SZ\u0007PA\u001fFKSMN]RKB\u001fDZUKNYN\\FKB\u001fDPRSC\u001fIPS\u001fEZ\u0007IFSN[FKB[\t"
            ),
            certpathvalidatorexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new RuntimeException(invalidalgorithmparameterexception.getMessage());
      }
   }

   public static void spr_u222B__u2031_/* $VF was: spr∫‱ */(X509Certificate x509certificate, sprlsa sprlsa) throws CertPathValidatorException {
      Set set = sprlsa.spr_u2507__u201D_/* $VF was: spr┇” */();
      boolean flag = false;

      for (Object __recoveredObject424 : set) { TrustAnchor trustanchor = (TrustAnchor)__recoveredObject424;
         if (x509certificate.getSubjectX500Principal().getName(sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4)%]TZU")).equals(trustanchor.getCAName())
            || x509certificate.equals(trustanchor.getTrustedCert())) {
            flag = true;
         }
      }

      if (!flag) {
         throw new CertPathValidatorException(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKSMN]RKB\u001fDZUKNYN\\FKB\u001fNLTJBM\u0007VT\u001fIPS\u001fCVUZDKKF\u0007KUJTKB[\t")
         );
      }
   }

   public static void spr_u232D__u2031_/* $VF was: spr⌭‱ */(sprz sprz, sprlsa sprlsa) throws CertPathValidatorException {
      for (Object __recoveredObject439 : sprlsa.spr_u258F__u201D_/* $VF was: spr▏” */()) { String s = (String)__recoveredObject439;
         if (sprz.spr_u00B6_/* $VF was: spr¶ */(s) != null) {
            throw new CertPathValidatorException(
               new StringBuilder()
                  .insert(
                     0,
                     sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "'\u001b\u0012\u001d\u000f\r\u0013\u001b\u0003O\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u0005\u0000\b\u001b\u0007\u0006\b\u001cF\u001f\u0014\u0000\u000e\u0006\u0004\u0006\u0012\n\u0002O\u0007\u001b\u0012\u001d\u000f\r\u0013\u001b\u0003UF"
                     )
                  )
                  .append(s)
                  .append(".")
                  .toString()
            );
         }
      }

      for (Object __recoveredObject456 : sprlsa.spr_u2508__u2021_/* $VF was: spr┈‡ */()) { String s1 = (String)__recoveredObject456;
         if (sprz.spr_u00B6_/* $VF was: spr¶ */(s1) == null) {
            throw new CertPathValidatorException(
               new StringBuilder()
                  .insert(
                     0,
                     ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "~SKUVEJSZ\u0007\\BMSVAVD^SZ\u0007[HZT\u001fIPS\u001fDPIKFVI\u001fIZDZTLFM^\u001fFKSMN]RKB\u0005\u0007"
                     )
                  )
                  .append(s1)
                  .append(".")
                  .toString()
            );
         }
      }
   }

   public static void spr_u2538__u2030_/* $VF was: spr┸‰ */(sprz sprz, sprlsa sprlsa) throws CertPathValidatorException {
      try {
         sprz.spr_uFE3B_/* $VF was: spr︻ */(sprmqa.spr_u2520__u201C_/* $VF was: spr┠“ */(sprlsa));
      } catch (CertificateExpiredException certificateexpiredexception) {
         throw new sprgmb(
            sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u001b\u0012\u001d\u000f\r\u0013\u001b\u0003O\u0005\n\u0014\u001b\u000f\t\u000f\f\u0007\u001b\u0003O\u000f\u001cF\u0001\t\u001bF\u0019\u0007\u0003\u000f\u000bH"
            ),
            certificateexpiredexception
         );
      } catch (CertificateNotYetValidException certificatenotyetvalidexception) {
         throw new sprgmb(
            ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKSMN]RKB\u001fDZUKNYN\\FKB\u001fNL\u0007QHK\u0007IFSN[\t"), certificatenotyetvalidexception
         );
      }
   }

   private static /* synthetic */ void spr_u21A1__u2031_(spryke arg0, sprz arg1, sprlsa arg2, Date arg3, X509Certificate arg4, sprosb arg5, sprasb arg6, List arg7) throws sprakb {
        Iterator iterator;
        if (arg1.getExtensionValue(sprude.spr_u2122_.spr_u2539__u2018_()) != null) {
            return;
        }
        Date date = new Date(System.currentTimeMillis());
        if (arg3.getTime() > date.getTime()) {
            throw new sprakb(ChartRotationThreeD.spr_u2156__u201C_((String)"q^KVC^SVHQ\u0007KNRB\u001fNL\u0007VI\u001fAJSJUZ\t"));
        }
        Set set = sprmqa.spr_u00A9__u201C_(arg0, arg1, date, arg2);
        boolean bl = false;
        sprakb sprakb2 = null;
        Iterator iterator2 = iterator = set.iterator();
        while (iterator2.hasNext() && arg5.spr_u250C__u2030_() == 11 && !arg6.spr_u2553__u2030_()) {
            sprasb sprasb2;
            X509CRL x509CRL;
            block10: {
                x509CRL = (X509CRL)iterator.next();
                sprasb2 = sprwmb.spr_u25A6__u2030_((X509CRL)x509CRL, (spryke)arg0);
                if (sprasb2.spr_u3028__u2030_(arg6)) break block10;
                iterator2 = iterator;
            }
            try {
                X509CRL x509CRL2 = x509CRL;
                PublicKey publicKey = sprwmb.spr_u2158__u2030_((X509CRL)x509CRL2, (Set)sprwmb.spr_u2535__u2030_((X509CRL)x509CRL2, (Object)arg1, null, null, (sprlsa)arg2, (List)arg7));
                X509CRL x509CRL3 = null;
                if (arg2.spr_u25A6__u201D_()) {
                    x509CRL3 = sprwmb.spr_u322C__u20DD__u2030_((Set)sprmqa.spr_u2588__u201C_(date, arg2, x509CRL), (PublicKey)publicKey);
                }
                if (arg2.spr_u2516__u201D_() != 1 && arg1.spr_u00A9_().getTime() < x509CRL.getThisUpdate().getTime()) {
                    throw new sprakb(sprreaa.spr_u2156__u201C_((String)"!\tO\u0010\u000e\n\u0006\u0002O%=*O\u0000\u0000\u0014O\u0005\u001a\u0014\u001d\u0003\u0001\u0012O\u0012\u0006\u000b\nF\t\t\u001a\b\u000bH"));
                }
                sprz sprz2 = arg1;
                sprwmb.spr_u25A5__u2030_((spryke)arg0, (Object)sprz2, (X509CRL)x509CRL);
                sprwmb.spr_u2510__u2030_((spryke)arg0, (Object)sprz2, (X509CRL)x509CRL);
                X509CRL x509CRL4 = x509CRL;
                sprwmb.spr_u2247__u2031_((X509CRL)x509CRL3, (X509CRL)x509CRL4, (sprlsa)arg2);
                Date date2 = arg3;
                sprwmb.spr_u251F__u2030_((Date)date2, (X509CRL)x509CRL3, (Object)arg1, (sprosb)arg5, (sprlsa)arg2);
                sprwmb.spr_u3020__u2030_((Date)date2, (X509CRL)x509CRL4, (Object)arg1, (sprosb)arg5);
                if (arg5.spr_u250C__u2030_() == 8) {
                    arg5.spr_u322B__u20E1__u2030_(11);
                }
                arg6.spr_u252E__u2030_(sprasb2);
                bl = true;
                iterator2 = iterator;
            }
            catch (sprakb sprakb3) {
                sprakb2 = sprakb3;
                iterator2 = iterator;
            }
        }
        if (!bl) {
            throw sprakb2;
        }
    }


   public sproqb() {
      super();
      return;
   }
}
