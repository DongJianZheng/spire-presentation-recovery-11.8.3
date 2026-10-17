package com.spire.presentation.packages;


import com.spire.presentation.packages.spranj;
import com.spire.presentation.packages.sprbd;
import com.spire.presentation.packages.sprbrh;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdcm;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprexj;
import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprhve;
import com.spire.presentation.packages.sprile;
import com.spire.presentation.packages.sprine;
import com.spire.presentation.packages.sprjn;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlhi;
import com.spire.presentation.packages.sprloe;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprug;
import com.spire.presentation.packages.sprvbz;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxbi;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.spryim;
import com.spire.presentation.packages.spryue;
import com.spire.presentation.packages.sprzra;
import java.io.InputStream;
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

public class sprmle {
   public static final int spr_u2046_ = 6;
   public static final String spr_u2122_ = sprrdm.spr_u232C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2021_ = sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2022_ = sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00AE_ = sprrdm.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00A9_ = sprrdm.spr_u2023_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2019_ = "2.5.29.32.0";
   public static final String spr_u00B6_ = sprrdm.spr_uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u201C_ = sprrdm.spr_u2042_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String[] spr_u2018_;
   public static final String spr_u2020_ = sprrdm.spr_u2326_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final int spr_u2026_ = 5;
   public static final String spr_u203C_ = sprrdm.spr_u00A7_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u201D_ = sprrdm.spr_u21A0_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2031_ = sprrdm.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static boolean spr_u2514__u201C_/* $VF was: spr└“ */(Set set) {
      return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
   }

   public static X500Principal spr_u2449__u201C_/* $VF was: spr⑉“ */(X509Certificate x509certificate) {
      return x509certificate.getSubjectX500Principal();
   }

   public static Date spr_u25A0__u222C_/* $VF was: spr■∬ */(PKIXParameters pkixparameters, Date date) {
      Date date1 = pkixparameters.getDate();
      return null == date1 ? date : date1;
   }

   public static void spr_u2511__u201C_/* $VF was: spr┑“ */(X509Certificate x509certificate, PublicKey publickey, String s) throws GeneralSecurityException {
      if (s == null) {
         x509certificate.verify(publickey);
      } else {
         x509certificate.verify(publickey, s);
      }
   }

   public static sprddm spr_u2121__u201C_/* $VF was: spr℡“ */(PublicKey publickey) throws CertPathValidatorException {
      try {
         return sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprrzm(publickey.getEncoded()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u203B__u21AE_/* $VF was: spr※↮ */();
      } catch (Exception exception) {
         throw new sprxbi(
            sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("13\u0000,\u0007%\u0016f\u00123\u0000*\u000b%B-\u0007?B%\u0003(\f)\u0016f\u0000#B\"\u0007%\r\"\u0007\"L"),
            exception
         );
      }
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new CRLException(
            new StringBuilder()
               .insert(0, sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g?A\"R3K(LgP\"C#K)Egk4Q2K)E\u0003K4V5K%W3K(L\u0017M.L3\u0018g"))
               .append(exception)
               .toString()
         );
      }
   }

   public static boolean spr_u2505__u222D_/* $VF was: spr┅∭ */(int i, List[] alist, sprlem sprlem, Set set) {
      List list = alist[i - 1];

      int j;
      for (int k = j = 0; k < list.size(); k = ++j) {
         sprbrh sprbrhx;
         if ((sprbrhx = (sprbrh)list.get(j)).getExpectedPolicies().contains(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
            HashSet hashset;
            (hashset = new HashSet()).add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            sprbrh sprbrhx__local108_20 = new sprbrh(new ArrayList(), i, hashset, sprbrhx, set, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */(), false);
            sprbrhx__local108_20.spr_u252F__u233E_/* $VF was: spr┯⌾ */(sprbrhx__local108_20);
            alist[i].add(sprbrhx__local108_20);
            return true;
         }
      }

      return false;
   }

   public static Collection spr_u201C__u222D_/* $VF was: spr“∭ */(spryue spryue, List list) throws sprlhi {
      HashSet hashset = new HashSet();
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprile) {
            sprile sprile = (sprile)object;

            try {
               hashset.addAll(sprile.spr_u2159_/* $VF was: spr⅙ */(spryue));
            } catch (sprine sprine) {
               throw new sprlhi(
                  sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\u0010)\u0000*\u0007+B1\n/\u000e#B6\u000b%\t/\f!B%\u00074\u0016/\u0004/\u0001'\u0016#\u0011f\u00044\r+B\u001eLsR\u007fB5\u0016)\u0010#L"
                  ),
                  sprine
               );
            }
         }
      }

      return hashset;
   }

   public static void spr_u2584__u201C_/* $VF was: spr▄“ */(int i, List[] alist, String s, Map map, X509Certificate x509certificate) throws sprlhi, CertPathValidatorException {
      boolean flag = false;
      Iterator iterator = alist[i].iterator();

      boolean flag2;
      while (true) {
         if (iterator.hasNext()) {
            sprbrh sprbrhxxx;
            if (!(sprbrhxxx = (sprbrh)iterator.next()).getValidPolicy().equals(s)) {
               continue;
            }

            flag = true;
            sprbrhxxx.spr_u2527__u2327_/* $VF was: spr┧⌧ */((Set)map.get(s));
            flag2 = flag;
            break;
         }

         flag2 = flag;
         break;
      }

      if (!flag2) {
         for (Object __recoveredObject203 : alist[i]) { sprbrh sprbrh = (sprbrh)__recoveredObject203;
            if ("2.5.29.32.0".equals(sprbrh.getValidPolicy())) {
               Set set = null;
               sprszm sprszm = null;

               try {
                  sprszm = sprcen.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u2156__u2019_/* $VF was: spr⅖’ */(x509certificate, spr_u201D_));
               } catch (Exception exception1) {
                  throw new sprlhi(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004G5V.D.A&V\"\u00027M+K$K\"QgA&L)M3\u0002%GgF\"A(F\"Fi"), exception1);
               }

               Enumeration enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */();

               while (enumeration.hasMoreElements()) {
                  sprdcm sprdcm = null;

                  try {
                     sprdcm = sprdcm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
                  } catch (Exception exception) {
                     throw new sprlhi(
                        sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("2)\u000e/\u0001?B/\f \r4\u000f'\u0016/\r(B%\u0003(\f)\u0016f\u0000#B\"\u0007%\r\"\u0007\"L"),
                        exception
                     );
                  }

                  if ("2.5.29.32.0".equals(sprdcm.spr_u222B__u21C7_/* $VF was: spr∫⇇ */().spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
                     try {
                        set = spr_u2505__u222C_/* $VF was: spr┅∬ */(sprdcm.spr_u2527__u21AE_/* $VF was: spr┧↮ */());
                        break;
                     } catch (CertPathValidatorException certpathvalidatorexception) {
                        throw new sprxbi(
                           sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017M+K$[gS2C+K!K\"PgK)D(\u00024G3\u0002$M2N#\u0002)M3\u0002%Gg@2K+Vi"),
                           certpathvalidatorexception
                        );
                     }
                  }
               }

               boolean flag1 = false;
               if (x509certificate.getCriticalExtensionOIDs() != null) {
                  flag1 = x509certificate.getCriticalExtensionOIDs().contains(spr_u201D_);
               }

               sprbrh sprbrhx = (sprbrh)sprbrh.getParent();
               if ("2.5.29.32.0".equals(sprbrhx.getValidPolicy())) {
                  sprbrh sprbrhxx = new sprbrh(new ArrayList(), i, (Set)map.get(s), sprbrhx, set, s, flag1);
                  sprbrhx.spr_u252F__u233E_/* $VF was: spr┯⌾ */(sprbrhxx);
                  alist[i].add(sprbrhxx);
                  return;
               }
               break;
            }
         }
      }
   }

   public static sprbrh spr_u2547__u222C_/* $VF was: spr╇∬ */(int i, List[] alist, String s, sprbrh sprbrh) {
      Iterator iterator = alist[i].iterator();

      while (iterator.hasNext()) {
         sprbrh sprbrhx;
         if ((sprbrhx = (sprbrh)iterator.next()).getValidPolicy().equals(s)) {
            ((sprbrh)sprbrhx.getParent()).spr_u2532__u233E_/* $VF was: spr┲⌾ */(sprbrhx);
            iterator.remove();

            int j;
            for (int l = j = i - 1; l >= 0; l = --j) {
               List list = alist[j];
               int k;
               l = k = 0;

               sprbrh sprbrhxx;
               while (
                  l < list.size()
                     && ((sprbrhxx = (sprbrh)list.get(k)).spr_u224B__u2030_/* $VF was: spr≋‰ */() || (sprbrh = spr_u2544__u222C_/* $VF was: spr╄∬ */(sprbrh, alist, sprbrhxx)) != null)
               ) {
                  l = ++k;
               }
            }
         }
      }

      return sprbrh;
   }

   public static com.spire.presentation.packages.sprxgf spr_u2156__u2019_(java.security.cert.X509Extension arg0, java.lang.String arg1) throws com.spire.presentation.packages.sprlhi {
      byte[] recoveredValue0 = ((java.security.cert.X509Extension)(arg0)).getExtensionValue((java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprxgf recoveredValue2 = com.spire.presentation.packages.sprmle.spr_u250D__u201C_((java.lang.String)(arg1), (byte[])(recoveredValue1));
         return (com.spire.presentation.packages.sprxgf)(recoveredValue2);
      } else {
         return (com.spire.presentation.packages.sprxgf)(null);
      }
   }

   public static void spr_u2503__u222C_/* $VF was: spr┃∬ */(Date date, X509CRL x509crl, Object object, sprloe sprloe) throws sprlhi {
      X509CRLEntry x509crlentry = null;

      boolean flag;
      try {
         flag = spr_u2506__u2030_/* $VF was: spr┆‰ */(x509crl);
      } catch (CRLException crlexception) {
         throw new sprlhi(
            sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0003/\u000e#\u0006f\u0001.\u0007%\tf\u0004)\u0010f\u000b(\u0006/\u0010#\u00012B\u00050\nL"), crlexception
         );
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
            sprqvg = sprqvg.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u2156__u2019_/* $VF was: spr⅖’ */(x509crlentry, spryim.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
         } catch (Exception exception) {
            throw new sprlhi(
               sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015G&Q(LgA(F\"\u0002\u0004p\u000b\u0002\"L3P>\u0002\"Z3G)Q.M)\u0002$M2N#\u0002)M3\u0002%GgF\"A(F\"Fi"),
               exception
            );
         }
      }

      int i = null == sprqvg ? 0 : sprqvg.spr_u2122__u232E_/* $VF was: spr™⌮ */();
      if (date.getTime() >= x509crlentry.getRevocationDate().getTime() || i == 0 || i == 1 || i == 2 || i == 10) {
         sprloe.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(i);
         sprloe.spr_u222B__u2030_/* $VF was: spr∫‰ */(x509crlentry.getRevocationDate());
      }
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017(\u00116\u0007%\u000b \u000b#\u0006");
      astring[1] = sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",G>a(O7P(O.Q\"");
      astring[2] = sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("%#\u0005\r+\u00124\r+\u000b5\u0007");
      astring[3] = sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C!D.N.C3K(L\u0004J&L G#");
      astring[4] = sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u00176\u00074\u0011#\u0006#\u0006");
      astring[5] = sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\"Q4C3K(L\bD\bR\"P&V.M)");
      astring[6] = sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001#\u00102\u000b \u000b%\u00032\u0007\u000e\r*\u0006");
      astring[7] = "unknown";
      astring[8] = sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5G*M1G\u0001P(O\u0004p\u000b");
      astring[9] = sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0010/\u0014/\u000e#\u0005#5/\u0016.\u00064\u00031\f");
      astring[10] = sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0006a(O7P(O.Q\"");
      spr_u2018_ = astring;
   }

   public static Collection spr_u2578__u222C_/* $VF was: spr╸∬ */(sprexj sprexj, List list) throws sprlhi {
      HashSet hashset = new HashSet();
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprug) {
            sprug sprug = (sprug)object;

            try {
               hashset.addAll(sprug.spr_u2159_/* $VF was: spr⅙ */(sprexj));
            } catch (sprine sprine) {
               throw new sprlhi(
                  sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\u0010)\u0000*\u0007+B1\n/\u000e#B6\u000b%\t/\f!B%\u00074\u0016/\u0004/\u0001'\u0016#\u0011f\u00044\r+B\u001eLsR\u007fB5\u0016)\u0010#L"
                  ),
                  sprine
               );
            }
         } else {
            CertStore certstore = (CertStore)object;

            try {
               hashset.addAll(sprexj.spr_u2446__u2444_/* $VF was: spr⑆⑄ */(sprexj, certstore));
            } catch (CertStoreException certstoreexception) {
               throw new sprlhi(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r5M%N\"OgU/K+GgR.A,K)EgA\"P3K!K$C3G4\u0002!P(OgA\"P3K!K$C3GgQ3M5Gi"), certstoreexception);
            }
         }
      }

      return hashset;
   }

   public static X500Principal spr_u2550__u201C_/* $VF was: spr═“ */(X509CRL x509crl) {
      return x509crl.getIssuerX500Principal();
   }

   public static X500Principal spr_u2535__u201C_/* $VF was: spr┵“ */(Object object) {
      return object instanceof X509Certificate
         ? ((X509Certificate)object).getIssuerX500Principal()
         : (X500Principal)((sprbd)object).spr_u2022_/* $VF was: spr• */().spr_u2021__u201D_/* $VF was: spr‡” */()[0];
   }

   public static boolean spr_u2588__u2019_/* $VF was: spr█’ */(X509Certificate x509certificate) {
      return x509certificate.getSubjectDN().equals(x509certificate.getIssuerDN());
   }

      public static com.spire.presentation.packages.sprbrh spr_u2544__u222C_(com.spire.presentation.packages.sprbrh arg0, java.util.List[] arg1, com.spire.presentation.packages.sprbrh arg2) {
      java.security.cert.PolicyNode recoveredValue0 = ((com.spire.presentation.packages.sprbrh)(arg2)).getParent();
      com.spire.presentation.packages.sprbrh recoveredValue1 = (com.spire.presentation.packages.sprbrh)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprbrh recoveredValue2 = recoveredValue1;
      if (!(arg0 != null)) {
         return (com.spire.presentation.packages.sprbrh)(null);
      }
      if (recoveredValue2 != null) {
         ((com.spire.presentation.packages.sprbrh)(recoveredValue2)).spr_u2532__u233E_((com.spire.presentation.packages.sprbrh)(arg2));
         com.spire.presentation.packages.sprmle.spr_u2554__u222C_((java.util.List[])(arg1), (com.spire.presentation.packages.sprbrh)(arg2));
         return (com.spire.presentation.packages.sprbrh)(arg0);
      } else {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg1.length;
            if (recoveredValue5 >= recoveredValue7) {
               return (com.spire.presentation.packages.sprbrh)(null);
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


   public static void spr_u252A__u222C_/* $VF was: spr┪∬ */(int i, List[] alist, sprlem sprlem, Set set) {
      List list = alist[i - 1];

      int j;
      for (int k = j = 0; k < list.size(); k = ++j) {
         sprbrh sprbrhx = (sprbrh)list.get(j);
         if ("2.5.29.32.0".equals(sprbrhx.getValidPolicy())) {
            HashSet hashset;
            (hashset = new HashSet()).add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            sprbrh sprbrhx__local406_20 = new sprbrh(new ArrayList(), i, hashset, sprbrhx, set, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */(), false);
            sprbrhx__local406_20.spr_u252F__u233E_/* $VF was: spr┯⌾ */(sprbrhx__local406_20);
            alist[i].add(sprbrhx__local406_20);
            return;
         }
      }
   }

   public static Collection spr_u250D__u222D_/* $VF was: spr┍∭ */(sprhve sprhve, List list) throws sprlhi {
      HashSet hashset = new HashSet();
      Iterator iterator = list.iterator();
      spranj spranj = new spranj();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprug) {
            sprug sprug = (sprug)object;

            try {
               Iterator iterator1 = sprug.spr_u2159_/* $VF was: spr⅙ */(sprhve).iterator();

               while (iterator1.hasNext()) {
                  Object object1;
                  if ((object1 = iterator1.next()) instanceof sprjn) {
                     hashset.add(spranj.engineGenerateCertificate(new ByteArrayInputStream(((sprjn)object1).spr_u2018_/* $VF was: spr‘ */())));
                  } else {
                     if (!(object1 instanceof Certificate)) {
                        throw new sprlhi(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w)I)M0LgM%H\"A3\u0002!M2L#\u0002.LgA\"P3K!K$C3GgQ3M5Gi"));
                     }

                     hashset.add(object1);
                  }
               }
            } catch (sprine sprine) {
               throw new sprlhi(
                  sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0016\u0010)\u0000*\u0007+B1\n/\u000e#B6\u000b%\t/\f!B%\u00074\u0016/\u0004/\u0001'\u0016#\u0011f\u00044\r+B\u001eLsR\u007fB5\u0016)\u0010#L"
                  ),
                  sprine
               );
            } catch (IOException ioexception) {
               throw new sprlhi(
                  sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017P(@+G*\u00020J.N\"\u0002\"Z3P&A3K)EgA\"P3K!K$C3G4\u0002!P(Ogzi\u0017w\u001bgQ3M5Gi"), ioexception
               );
            } catch (CertificateException certificateexception) {
               throw new sprlhi(
                  sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "24\r$\u000e#\u000ff\u0015.\u000b*\u0007f\u0007>\u00164\u0003%\u0016/\f!B%\u00074\u0016/\u0004/\u0001'\u0016#\u0011f\u00044\r+B\u001eLsR\u007fB5\u0016)\u0010#L"
                  ),
                  certificateexception
               );
            }
         } else {
            CertStore certstore = (CertStore)object;

            try {
               hashset.addAll(certstore.getCertificates(sprhve));
            } catch (CertStoreException certstoreexception) {
               throw new sprlhi(sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r5M%N\"OgU/K+GgR.A,K)EgA\"P3K!K$C3G4\u0002!P(OgA\"P3K!K$C3GgQ3M5Gi"), certstoreexception);
            }
         }
      }

      return hashset;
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
               sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "&\u0015#f\u0012'\u0010'\u000f#\u0016#\u00105B%\u0003(\f)\u0016f\u0000#B/\f.\u00074\u000b2\u0007\"B \u0010)\u000ff\u00124\u00070\u000b)\u00175B%\u00074\u0016/\u0004/\u0001'\u0016#L"
               )
            );
         }

         DSAPublicKey dsapublickey1;
         if ((dsapublickey1 = (DSAPublicKey)publickey).getParams() != null) {
            DSAParams dsaparams = dsapublickey1.getParams();
            DSAPublicKeySpec dsapublickeyspec = new DSAPublicKeySpec(dsapublickey.getY(), dsaparams.getP(), dsaparams.getQ(), dsaparams.getG());

            try {
               return KeyFactory.getInstance("DSA", "BC").generatePublic(dsapublickeyspec);
            } catch (Exception exception) {
               throw new RuntimeException(exception.getMessage());
            }
         }
      }

      throw new CertPathValidatorException(
         sprvbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003q\u0006\u00027C5C*G3G5QgA&L)M3\u0002%GgK)J\"P.V\"FgD5M*\u00027P\"T.M2QgA\"P3K!K$C3Gi")
      );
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
            throw new sprxbi(
               sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0016\r*\u000b%\u001bf\u00133\u0003*\u000b \u000b#\u0010f\u000b(\u0004)B%\u0003(\f)\u0016f\u0000#B\"\u0007%\r\"\u0007\"L"
               ),
               ioexception
            );
         }

         bytearrayoutputstream.reset();
      }

      return hashset;
   }

   private static /* synthetic */ BigInteger spr_u2536__u201C_(Object arg0) {
        if (arg0 instanceof X509Certificate) {
            return ((X509Certificate)arg0).getSerialNumber();
        }
        return ((sprbd)arg0).spr_u00AC_();
    }

   private static void spr_u2554__u222C_(java.util.List[] arg0, com.spire.presentation.packages.sprbrh arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbrh)(arg1)).getDepth();
      java.util.List recoveredValue1 = arg0[recoveredValue0];
      boolean recoveredValue2 = ((java.util.List)(recoveredValue1)).remove((java.lang.Object)(arg1));
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprbrh)(arg1)).spr_u224B__u2030_();
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return;
      } else {
         java.util.Iterator recoveredValue4 = ((com.spire.presentation.packages.sprbrh)(arg1)).getChildren();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.sprbrh recoveredValue10 = (com.spire.presentation.packages.sprbrh)(recoveredValue9);
               com.spire.presentation.packages.sprbrh recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprmle.spr_u2554__u222C_((java.util.List[])(arg0), (com.spire.presentation.packages.sprbrh)(recoveredValue11));
               java.util.Iterator recoveredValue12 = (java.util.Iterator)(recoveredValue5);
               recoveredValue6 = recoveredValue12;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprxgf spr_u250D__u201C_(java.lang.String arg0, byte[] arg1) throws com.spire.presentation.packages.sprlhi {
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
         com.spire.presentation.packages.sprlhi recoveredValue20 = new com.spire.presentation.packages.sprlhi((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprzra.spr_u2156__u201C_((java.lang.String)(("\u0007>\u0001#\u00122\u000b)\ff\u00124\r%\u00075\u0011/\f!B#\u001a2\u0007(\u0011/\r(B"))))))))).append((java.lang.String)(arg0))))).toString())), (java.lang.Throwable)(recoveredValue11));
         throw recoveredValue20;
      }
   }
}
