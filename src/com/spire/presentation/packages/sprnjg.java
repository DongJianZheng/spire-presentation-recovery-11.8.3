package com.spire.presentation.packages;


import com.spire.presentation.packages.sprahg;
import com.spire.presentation.packages.sprbjo;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdcm;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.spreog;
import com.spire.presentation.packages.sprexj;
import com.spire.presentation.packages.sprglg;
import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprine;
import com.spire.presentation.packages.sprjn;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnmy;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprug;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvog;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxgf;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.cert.CertSelector;
import java.security.cert.PolicyNode;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprnjg {
   public static final String spr_uFE3B_ = sprrdm.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u203B_ = sprrdm.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00A7_ = sprrdm.spr_u2326_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2046_ = sprrdm.spr_u00A7_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String[] spr_u2122_;
   public static final String spr_u2021_ = sprrdm.spr_u2046_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2022_ = sprrdm.spr_uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final int spr_u00AE_ = 5;
   public static final int spr_u00A9_ = 6;
   public static final String spr_u2019_ = sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00B6_ = sprrdm.spr_u232C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u201C_ = sprrdm.spr_u21A0_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2018_ = sprrdm.spr_u2042_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2020_ = sprrdm.spr_u203B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2026_ = "2.5.29.32.0";
   public static final String spr_u203C_ = sprrdm.spr_u2023_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u201D_ = sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2031_ = sprrdm.spr_u2243_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static sprddm spr_u2121__u201C_/* $VF was: spr℡“ */(PublicKey publickey) throws CertPathValidatorException {
      try {
         return sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprrzm(publickey.getEncoded()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u250F_/* $VF was: spr┏ */();
      } catch (Exception exception) {
         throw new CertPathValidatorException(
            sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\u001aC\u0005D\fUOQ\u001aC\u0003H\f\u0001\u0004D\u0016\u0001\f@\u0001O\u0000UOC\n\u0001\u000bD\fN\u000bD\u000b\u000f"
            ),
            exception
         );
      }
   }

   public static X500Principal spr_u2449__u201C_/* $VF was: spr⑉“ */(X509Certificate x509certificate) {
      return x509certificate.getSubjectX500Principal();
   }

   public static void spr_u2584__u201C_/* $VF was: spr▄“ */(int i, List[] alist, String s, Map map, X509Certificate x509certificate) throws sprglg, CertPathValidatorException {
      boolean flag = false;
      Iterator iterator = alist[i].iterator();

      boolean flag2;
      while (true) {
         if (iterator.hasNext()) {
            spreog spreogxxx;
            if (!(spreogxxx = (spreog)iterator.next()).getValidPolicy().equals(s)) {
               continue;
            }

            flag = true;
            spreogxxx.spr_u2527__u2327_/* $VF was: spr┧⌧ */((Set)map.get(s));
            flag2 = flag;
            break;
         }

         flag2 = flag;
         break;
      }

      if (!flag2) {
         for (Object __recoveredObject126 : alist[i]) { spreog spreog = (spreog)__recoveredObject126;
            if ("2.5.29.32.0".equals(spreog.getValidPolicy())) {
               Set set = null;
               sprszm sprszm = null;

               try {
                  sprszm = sprcen.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u2156__u2019_/* $VF was: spr⅖’ */(x509certificate, spr_u201C_));
               } catch (Exception exception1) {
                  throw new sprglg(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("QZ`K{Y{\\sKw\u001fbP~VqVwL2\\sQ|Pf\u001fpZ2[w\\}[w[<"), exception1);
               }

               Enumeration enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */();

               while (enumeration.hasMoreElements()) {
                  sprdcm sprdcm = null;

                  try {
                     sprdcm = sprdcm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
                  } catch (Exception exception) {
                     throw new sprglg(
                        sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "q\u0000M\u0006B\u0016\u0001\u0006O\tN\u001dL\u000eU\u0006N\u0001\u0001\f@\u0001O\u0000UOC\n\u0001\u000bD\fN\u000bD\u000b\u000f"
                        ),
                        exception
                     );
                  }

                  if ("2.5.29.32.0".equals(sprdcm.spr_u222B__u21C7_/* $VF was: spr∫⇇ */().spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
                     try {
                        set = spr_u2505__u222C_/* $VF was: spr┅∬ */(sprdcm.spr_u2527__u21AE_/* $VF was: spr┧↮ */());
                        break;
                     } catch (CertPathValidatorException certpathvalidatorexception) {
                        throw new CertPathValidatorException(
                           sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("BP~VqF2Ng^~VtVwM2V|Y}\u001faZf\u001fqPgSv\u001f|Pf\u001fpZ2]gV~K<"), certpathvalidatorexception
                        );
                     }
                  }
               }

               boolean flag1 = false;
               if (x509certificate.getCriticalExtensionOIDs() != null) {
                  flag1 = x509certificate.getCriticalExtensionOIDs().contains(spr_u201C_);
               }

               spreog spreogx = (spreog)spreog.getParent();
               if ("2.5.29.32.0".equals(spreogx.getValidPolicy())) {
                  spreog spreogxx = new spreog(new ArrayList(), i, (Set)map.get(s), spreogx, set, s, flag1);
                  spreogx.spr_u2155__u2328_/* $VF was: spr⅕⌨ */(spreogxx);
                  alist[i].add(spreogxx);
                  return;
               }
               break;
            }
         }
      }
   }

   public static X500Principal spr_u2550__u201C_/* $VF was: spr═“ */(X509CRL x509crl) {
      return x509crl.getIssuerX500Principal();
   }

   public static PublicKey spr_u25D0__u2019_/* $VF was: spr◐’ */(List list, int i) throws CertPathValidatorException {
      PublicKey publickey;
      if (!((publickey = ((Certificate)list.get(i)).getPublicKey()) instanceof DSAPublicKey)) {
         return publickey;
      }

      DSAPublicKey dsapublickey;
      if ((dsapublickey = (DSAPublicKey)publickey).getParams() != null) {
         return dsapublickey;
      }

      int j;
      for (int k = j = i + 1; k < list.size(); k = ++j) {
         if (!((publickey = ((X509Certificate)list.get(j)).getPublicKey()) instanceof DSAPublicKey)) {
            throw new CertPathValidatorException(
               sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "e<`OQ\u000eS\u000eL\nU\nS\u001c\u0001\f@\u0001O\u0000UOC\n\u0001\u0006O\u0007D\u001dH\u001bD\u000b\u0001\tS\u0000LOQ\u001dD\u0019H\u0000T\u001c\u0001\fD\u001dU\u0006G\u0006B\u000eU\n\u000f"
               )
            );
         }

         DSAPublicKey dsapublickey1;
         if ((dsapublickey1 = (DSAPublicKey)publickey).getParams() != null) {
            DSAParams dsaparams = dsapublickey1.getParams();
            DSAPublicKeySpec dsapublickeyspec = new DSAPublicKeySpec(dsapublickey.getY(), dsaparams.getP(), dsaparams.getQ(), dsaparams.getG());

            try {
               return KeyFactory.getInstance("DSA").generatePublic(dsapublickeyspec);
            } catch (Exception exception) {
               throw new RuntimeException(exception.getMessage());
            }
         }
      }

      throw new CertPathValidatorException(
         sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("VlS\u001fb^`^\u007fZfZ`L2\\sQ|Pf\u001fpZ2V|WwM{Kw[2Y`P\u007f\u001fbMwI{PgL2\\wMfVtVq^fZ<")
      );
   }

   public static spreog spr_u3027__u2327_/* $VF was: spr〧⌧ */(int i, List[] alist, String s, spreog spreog) {
      Iterator iterator = alist[i].iterator();

      while (iterator.hasNext()) {
         spreog spreogx;
         if ((spreogx = (spreog)iterator.next()).getValidPolicy().equals(s)) {
            ((spreog)spreogx.getParent()).spr_u215B__u2328_/* $VF was: spr⅛⌨ */(spreogx);
            iterator.remove();

            int j;
            for (int l = j = i - 1; l >= 0; l = --j) {
               List list = alist[j];
               int k;
               l = k = 0;

               spreog spreogxx;
               while (
                  l < list.size()
                     && ((spreogxx = (spreog)list.get(k)).spr_u224B__u2030_/* $VF was: spr≋‰ */() || (spreog = spr_u21AE__u2326_/* $VF was: spr↮⌦ */(spreog, alist, spreogxx)) != null)
               ) {
                  l = ++k;
               }
            }
         }
      }

      return spreog;
   }

   public static void spr_u252A__u222C_/* $VF was: spr┪∬ */(int i, List[] alist, sprlem sprlem, Set set) {
      List list = alist[i - 1];

      int j;
      for (int k = j = 0; k < list.size(); k = ++j) {
         spreog spreogx = (spreog)list.get(j);
         if ("2.5.29.32.0".equals(spreogx.getValidPolicy())) {
            HashSet hashset;
            (hashset = new HashSet()).add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            spreog spreogx__local234_20 = new spreog(new ArrayList(), i, hashset, spreogx, set, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */(), false);
            spreogx__local234_20.spr_u2155__u2328_/* $VF was: spr⅕⌨ */(spreogx__local234_20);
            alist[i].add(spreogx__local234_20);
            return;
         }
      }
   }

   public static void spr_u21A0__u2327_/* $VF was: spr↠⌧ */(Date date, X509CRL x509crl, Object object, sprahg sprahg) throws sprglg {
      X509CRLEntry x509crlentry = null;

      boolean flag;
      try {
         flag = spr_u2506__u2030_/* $VF was: spr┆‰ */(x509crl);
      } catch (CRLException crlexception) {
         throw new sprglg(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ysV~Zv\u001fqWw\\y\u001ftP`\u001f{QvV`ZqK2|@s<"), crlexception);
      }

      if (flag) {
         if ((x509crlentry = x509crl.getRevokedCertificate(spr_u2536__u201C_/* $VF was: spr┶“ */(object))) == null) {
            return;
         }

         X500Principal x500principal;
         if ((x500principal = x509crlentry.getCertificateIssuer()) == null) {
            x500principal = spr_u2550__u201C_/* $VF was: spr═“ */(x509crl);
         }

         if (!spr_u2535__u201C_/* $VF was: spr┵“ */(object).equals(x500principal)) {
            return;
         }
      } else {
         if (!spr_u2535__u201C_/* $VF was: spr┵“ */(object).equals(spr_u2550__u201C_/* $VF was: spr═“ */(x509crl))) {
            return;
         }

         if ((x509crlentry = x509crl.getRevokedCertificate(spr_u2536__u201C_/* $VF was: spr┶“ */(object))) == null) {
            return;
         }
      }

      sprqvg sprqvg = null;
      if (x509crlentry.hasExtensions()) {
         try {
            sprqvg = sprqvg.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u2156__u2019_/* $VF was: spr⅖’ */(x509crlentry, sprrdm.spr_u222E_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
         } catch (Exception exception) {
            throw new sprglg(
               sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "s\n@\u001cN\u0001\u0001\fN\u000bDOb=mOD\u0001U\u001dXOD\u0017U\nO\u001cH\u0000OOB\u0000T\u0003EOO\u0000UOC\n\u0001\u000bD\fN\u000bD\u000b\u000f"
               ),
               exception
            );
         }
      }

      int i = null == sprqvg ? 0 : sprqvg.spr_u2540_/* $VF was: spr╀ */().intValue();
      if (date.getTime() >= x509crlentry.getRevocationDate().getTime() || i == 0 || i == 1 || i == 2 || i == 10) {
         sprahg.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(i);
         sprahg.spr_u222B__u2030_/* $VF was: spr∫‰ */(x509crlentry.getRevocationDate());
      }
   }

   public static boolean spr_u2505__u222D_/* $VF was: spr┅∭ */(int i, List[] alist, sprlem sprlem, Set set) {
      List list = alist[i - 1];

      int j;
      for (int k = j = 0; k < list.size(); k = ++j) {
         spreog spreogx;
         if ((spreogx = (spreog)list.get(j)).getExpectedPolicies().contains(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
            HashSet hashset;
            (hashset = new HashSet()).add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            spreog spreogx__local305_20 = new spreog(new ArrayList(), i, hashset, spreogx, set, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */(), false);
            spreogx__local305_20.spr_u2155__u2328_/* $VF was: spr⅕⌨ */(spreogx__local305_20);
            alist[i].add(spreogx__local305_20);
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2588__u2019_/* $VF was: spr█’ */(X509Certificate x509certificate) {
      return x509certificate.getSubjectDN().equals(x509certificate.getIssuerDN());
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("gQaOw\\{Y{Zv");
      astring[1] = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\nX,N\u0002Q\u001dN\u0002H\u001cD");
      astring[2] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\S|}RbM}R{Lw");
      astring[3] = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eG\tH\u0003H\u000eU\u0006N\u0001b\u0007@\u0001F\nE");
      astring[4] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("LgOwMaZvZv");
      astring[5] = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fD\u001cR\u000eU\u0006N\u0001n\tn\u001fD\u001d@\u001bH\u0000O");
      astring[6] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("qZ`K{Y{\\sKww}Sv");
      astring[7] = "unknown";
      astring[8] = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\nL\u0000W\ng\u001dN\u0002b=m");
      astring[9] = sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O`VdV~ZuZEVfWvMsH|");
      astring[10] = sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e`,N\u0002Q\u001dN\u0002H\u001cD");
      spr_u2122_ = astring;
   }

   public static Collection spr_u2578__u222C_/* $VF was: spr╸∬ */(sprexj sprexj, List list) throws sprglg {
      HashSet hashset = new HashSet();
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprug) {
            sprug sprug = (sprug)object;

            try {
               hashset.addAll(sprug.spr_u2159_/* $VF was: spr⅙ */(sprexj));
            } catch (sprine sprine) {
               throw new sprglg(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("o`PpSwR2HzV~Z2O{\\yV|X2\\wMfVtVq^fZa\u001ftM}R2g<\n\"\u00062LfP`Z<"), sprine);
            }
         } else {
            CertStore certstore = (CertStore)object;

            try {
               hashset.addAll(sprexj.spr_u2446__u2444_/* $VF was: spr⑆⑄ */(sprexj, certstore));
            } catch (CertStoreException certstoreexception) {
               throw new sprglg(
                  sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?S\u0000C\u0003D\u0002\u0001\u0018I\u0006M\n\u0001\u001fH\fJ\u0006O\b\u0001\fD\u001dU\u0006G\u0006B\u000eU\nROG\u001dN\u0002\u0001\fD\u001dU\u0006G\u0006B\u000eU\n\u0001\u001cU\u0000S\n\u000f"
                  ),
                  certstoreexception
               );
            }
         }
      }

      return hashset;
   }

   public static void spr_u2511__u201C_/* $VF was: spr┑“ */(X509Certificate x509certificate, PublicKey publickey, String s) throws GeneralSecurityException {
      if (s == null) {
         x509certificate.verify(publickey);
      } else {
         x509certificate.verify(publickey, s);
      }
   }

      public static com.spire.presentation.packages.spreog spr_u21AE__u2326_(com.spire.presentation.packages.spreog arg0, java.util.List[] arg1, com.spire.presentation.packages.spreog arg2) {
      java.security.cert.PolicyNode recoveredValue0 = ((com.spire.presentation.packages.spreog)(arg2)).getParent();
      com.spire.presentation.packages.spreog recoveredValue1 = (com.spire.presentation.packages.spreog)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.spreog recoveredValue2 = recoveredValue1;
      if (!(arg0 != null)) {
         return (com.spire.presentation.packages.spreog)(null);
      }
      if (recoveredValue2 != null) {
         ((com.spire.presentation.packages.spreog)(recoveredValue2)).spr_u215B__u2328_((com.spire.presentation.packages.spreog)(arg2));
         com.spire.presentation.packages.sprnjg.spr_u00A9__u2326_((java.util.List[])(arg1), (com.spire.presentation.packages.spreog)(arg2));
         return (com.spire.presentation.packages.spreog)(arg0);
      } else {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg1.length;
            if (recoveredValue5 >= recoveredValue7) {
               return (com.spire.presentation.packages.spreog)(null);
            } else {
               java.util.ArrayList recoveredValue9 = new java.util.ArrayList();
               int recoveredValue10 = recoveredValue4 + (1);
               ((java.lang.Object[])(arg1))[recoveredValue4] = recoveredValue9;
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               recoveredValue5 = recoveredValue12;
               continue looprecoveredValue6;
            }
         }
      }
   }


   public static Collection spr_u00AC__u2326_/* $VF was: spr¬⌦ */(sprvog sprvog, List list) throws sprglg {
      HashSet hashset = new HashSet();
      Iterator iterator = list.iterator();
      CertificateFactory certificatefactory = null;

      try {
         certificatefactory = CertificateFactory.getInstance(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0011'\u000f+"));
      } catch (CertificateException certificateexception) {
         throw new sprglg(certificateexception.getMessage(), certificateexception);
      }

      for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
         Object object;
         if ((object = iterator.next()) instanceof sprug) {
            sprug sprug = (sprug)object;

            try {
               Iterator iterator1 = sprug.spr_u2159_/* $VF was: spr⅙ */(sprvog).iterator();

               while (iterator1.hasNext()) {
                  Object object1;
                  if ((object1 = iterator1.next()) instanceof sprjn) {
                     hashset.add(certificatefactory.generateCertificate(new ByteArrayInputStream(((sprjn)object1).spr_u2018_/* $VF was: spr‘ */())));
                  } else {
                     if (!(object1 instanceof Certificate)) {
                        throw new sprglg(
                           sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              ":O\u0004O\u0000V\u0001\u0001\u0000C\u0005D\fUOG\u0000T\u0001EOH\u0001\u0001\fD\u001dU\u0006G\u0006B\u000eU\n\u0001\u001cU\u0000S\n\u000f"
                           )
                        );
                     }

                     hashset.add(object1);
                  }
               }
            } catch (sprine sprine) {
               throw new sprglg(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("o`PpSwR2HzV~Z2O{\\yV|X2\\wMfVtVq^fZa\u001ftM}R2g<\n\"\u00062LfP`Z<"), sprine);
            } catch (IOException ioexception) {
               throw new sprglg(
                  sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "q\u001dN\rM\nLOV\u0007H\u0003DOD\u0017U\u001d@\fU\u0006O\b\u0001\fD\u001dU\u0006G\u0006B\u000eU\nROG\u001dN\u0002\u00017\u000fZ\u0011V\u0001\u001cU\u0000S\n\u000f"
                  ),
                  ioexception
               );
            } catch (CertificateException certificateexception1) {
               throw new sprglg(
                  sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("BM}]~Z\u007f\u001feW{Sw\u001fwGfMs\\fV|X2\\wMfVtVq^fZa\u001ftM}R2g<\n\"\u00062LfP`Z<"),
                  certificateexception1
               );
            }
         } else {
            CertStore certstore = (CertStore)object;

            try {
               hashset.addAll(certstore.getCertificates(sprvog));
            } catch (CertStoreException certstoreexception) {
               throw new sprglg(
                  sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?S\u0000C\u0003D\u0002\u0001\u0018I\u0006M\n\u0001\u001fH\fJ\u0006O\b\u0001\fD\u001dU\u0006G\u0006B\u000eU\nROG\u001dN\u0002\u0001\fD\u001dU\u0006G\u0006B\u000eU\n\u0001\u001cU\u0000S\n\u000f"
                  ),
                  certstoreexception
               );
            }
         }
      }

      return hashset;
   }

   public static com.spire.presentation.packages.sprxgf spr_u2156__u2019_(java.security.cert.X509Extension arg0, java.lang.String arg1) throws com.spire.presentation.packages.sprglg {
      byte[] recoveredValue0 = ((java.security.cert.X509Extension)(arg0)).getExtensionValue((java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprxgf recoveredValue2 = com.spire.presentation.packages.sprnjg.spr_u250D__u201C_((java.lang.String)(arg1), (byte[])(recoveredValue1));
         return (com.spire.presentation.packages.sprxgf)(recoveredValue2);
      } else {
         return (com.spire.presentation.packages.sprxgf)(null);
      }
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new CRLException(
            new StringBuilder().insert(0, sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zj\\wOfV}Q2Mw^vV|X2vaLgV|XVVaK`VpJfV}QBP{Qf\u00052")).append(exception).toString()
         );
      }
   }

   public static Date spr_u25A0__u222C_/* $VF was: spr■∬ */(PKIXParameters pkixparameters, Date date) {
      Date date1 = pkixparameters.getDate();
      return null == date1 ? date : date1;
   }

   public static final Set spr_u2505__u222C_/* $VF was: spr┅∬ */(sprszm sprszm) throws CertPathValidatorException {
      HashSet hashset = new HashSet();
      if (sprszm == null) {
         return hashset;
      }

      ByteArrayOutputStream bytearrayoutputstream;
      sproen sproen = com.spire.presentation.packages.sproen.spr_u25D0__u2501_/* $VF was: spr◐━ */(bytearrayoutputstream = new ByteArrayOutputStream());

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         try {
            sproen.spr_u2156__u2501_/* $VF was: spr⅖━ */((sprco)enumeration.nextElement());
            hashset.add(new PolicyQualifierInfo(bytearrayoutputstream.toByteArray()));
         } catch (IOException ioexception) {
            throw new CertPathValidatorException(
               sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "?N\u0003H\fXOP\u001a@\u0003H\tH\nSOH\u0001G\u0000\u0001\f@\u0001O\u0000UOC\n\u0001\u000bD\fN\u000bD\u000b\u000f"
               ),
               ioexception
            );
         }

         bytearrayoutputstream.reset();
      }

      return hashset;
   }

   public static boolean spr_u2514__u201C_/* $VF was: spr└“ */(Set set) {
      return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
   }

   public static Date spr_u2520__u201C_/* $VF was: spr┠“ */(PKIXParameters pkixparameters) {
      Date date;
      if ((date = pkixparameters.getDate()) == null) {
         date = new Date();
      }

      return date;
   }

   public static X500Principal spr_u2535__u201C_/* $VF was: spr┵“ */(Object object) {
      if (object instanceof X509Certificate) {
         return ((X509Certificate)object).getIssuerX500Principal();
      } else {
         throw new IllegalArgumentException(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("J|T|PeQ2\\wMfVtVq^fZ2KkOw"));
      }
   }

   private static /* synthetic */ BigInteger spr_u2536__u201C_(Object arg0) {
        return ((X509Certificate)arg0).getSerialNumber();
    }

   private static void spr_u00A9__u2326_(java.util.List[] arg0, com.spire.presentation.packages.spreog arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.spreog)(arg1)).getDepth();
      java.util.List recoveredValue1 = arg0[recoveredValue0];
      boolean recoveredValue2 = ((java.util.List)(recoveredValue1)).remove((java.lang.Object)(arg1));
      boolean recoveredValue3 = ((com.spire.presentation.packages.spreog)(arg1)).spr_u224B__u2030_();
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return;
      } else {
         java.util.Iterator recoveredValue4 = ((com.spire.presentation.packages.spreog)(arg1)).getChildren();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.spreog recoveredValue10 = (com.spire.presentation.packages.spreog)(recoveredValue9);
               com.spire.presentation.packages.spreog recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprnjg.spr_u00A9__u2326_((java.util.List[])(arg0), (com.spire.presentation.packages.spreog)(recoveredValue11));
               java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue5);
               recoveredValue6 = recoveredValue12;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprxgf spr_u250D__u201C_(java.lang.String arg0, byte[] arg1) throws com.spire.presentation.packages.sprglg {
      try {
         com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((byte[])(arg1));
         com.spire.presentation.packages.sprrzm recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprxgf recoveredValue3 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sproug recoveredValue4 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sproug recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprrzm recoveredValue8 = new com.spire.presentation.packages.sprrzm((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue5)).spr_u222D__u21C6_())));
         com.spire.presentation.packages.sprrzm recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprxgf recoveredValue10 = ((com.spire.presentation.packages.sprrzm)(recoveredValue8)).spr_u2500__uFEFF__u2014_();
         return (com.spire.presentation.packages.sprxgf)(recoveredValue10);
      } catch (java.lang.Exception recoveredValue11) {
         com.spire.presentation.packages.sprglg recoveredValue20 = new com.spire.presentation.packages.sprglg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnmy.spr_u2156__u201C_((java.lang.String)(("D\u0017B\nQ\u001bH\u0000OOQ\u001dN\fD\u001cR\u0006O\b\u0001\nY\u001bD\u0001R\u0006N\u0001\u0001"))))))))).append((java.lang.String)(arg0))))).toString())), (java.lang.Throwable)(recoveredValue11));
         throw recoveredValue20;
      }
   }
}
