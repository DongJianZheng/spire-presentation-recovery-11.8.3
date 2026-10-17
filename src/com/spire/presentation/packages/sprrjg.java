package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprahg;
import com.spire.presentation.packages.sprawc;
import com.spire.presentation.packages.sprexj;
import com.spire.presentation.packages.sprgak;
import com.spire.presentation.packages.sprgkg;
import com.spire.presentation.packages.sprglg;
import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprhhm;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.sprine;
import com.spire.presentation.packages.sprjgm;
import com.spire.presentation.packages.sprkdm;
import com.spire.presentation.packages.sprkl;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlxj;
import com.spire.presentation.packages.sprmmg;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprug;
import com.spire.presentation.packages.sprukq;
import com.spire.presentation.packages.sprvcm;
import com.spire.presentation.packages.sprwck;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxkg;
import java.security.KeyFactory;
import java.security.cert.CRLSelector;
import java.io.IOException;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprrjg {
   public static final String spr_u2031_ = sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public static PublicKey spr_u203B__u2326_/* $VF was: spr※⌦ */(List list, int i, sprrr sprrr) throws CertPathValidatorException {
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
               sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ep@\u0003qBsBlFuFsP!@`MoLu\u0003cF!JoKdQhWdG!EsLl\u0003qQdUhLtP!@dQuJgJbBuF/")
            );
         }

         DSAPublicKey dsapublickey1;
         if ((dsapublickey1 = (DSAPublicKey)publickey).getParams() != null) {
            DSAParams dsaparams = dsapublickey1.getParams();
            DSAPublicKeySpec dsapublickeyspec = new DSAPublicKeySpec(dsapublickey.getY(), dsaparams.getP(), dsaparams.getQ(), dsaparams.getG());

            try {
               return sprrr.spr_u2158_/* $VF was: spr⅘ */("DSA").generatePublic(dsapublickeyspec);
            } catch (Exception exception) {
               throw new RuntimeException(exception.getMessage());
            }
         }
      }

      throw new CertPathValidatorException(
         sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fvz\u0005KDIDV@O@IV\u001bFZKUJO\u0005Y@\u001bLUM^WRQ^A\u001bCIJV\u0005KW^SRJNV\u001bF^WOL]LXDO@\u0015")
      );
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new CRLException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fy@dSuJnM!QdBeJoD!jrPtJoDEJrWsJcVuJnMQLhMu"), exception);
      }
   }

   public static void spr_u21A0__u2327_/* $VF was: spr↠⌧ */(Date date, X509CRL x509crl, Object object, sprahg sprahg) throws sprglg {
      boolean flag;
      try {
         flag = spr_u2506__u2030_/* $VF was: spr┆‰ */(x509crl);
      } catch (CRLException crlexception) {
         throw new sprglg(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("cZLW@_\u0005XM^FP\u0005]JI\u0005RK_LI@XQ\u001bfii\u0015"), crlexception);
      }

      X509Certificate x509certificate;
      sprnbm sprnbmxxx = spr_u2030__u21C7_/* $VF was: spr‰⇇ */(x509certificate = (X509Certificate)object);
      if (!flag) {
         sprnbm sprnbmx = spr_u25A2__u2327_/* $VF was: spr▢⌧ */(x509crl);
         if (!sprnbmxxx.equals(sprnbmx)) {
            return;
         }
      }

      X509CRLEntry x509crlentry = x509crl.getRevokedCertificate(x509certificate.getSerialNumber());
      if (null != x509crlentry) {
         if (flag) {
            X500Principal x500principal = x509crlentry.getCertificateIssuer();
            sprnbm sprnbmx;
            sprnbm sprnbmxx;
            if (null == x500principal) {
               sprnbmx = spr_u25A2__u2327_/* $VF was: spr▢⌧ */(x509crl);
               sprnbmxx = sprnbmxxx;
            } else {
               sprnbmx = spr_u224B__u2326_/* $VF was: spr≋⌦ */(x500principal);
               sprnbmxx = sprnbmxxx;
            }

            if (!sprnbmxx.equals(sprnbmx)) {
               return;
            }
         }

         int i = 0;
         if (x509crlentry.hasExtensions()) {
            try {
               sprqvg sprqvg = com.spire.presentation.packages.sprqvg.spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crlentry, sprrdm.spr_u222E_));
               if (null != sprqvg) {
                  i = sprqvg.spr_u2122__u232E_/* $VF was: spr™⌮ */();
               }
            } catch (Exception exception) {
               throw new sprglg(
                  sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("SF`PnM!@nGd\u0003BqM\u0003dMuQx\u0003d[uFoPhLo\u0003bLtOe\u0003oLu\u0003cF!Gd@nGdG/"), exception
               );
            }
         }

         Date date1 = x509crlentry.getRevocationDate();
         if (date.before(date1)) {
            switch (i) {
               case 0:
               case 1:
               case 2:
               case 10:
                  break;
               default:
                  return;
            }
         }

         sprahg.spr_u322B__u20E1__u2030_/* $VF was: spr㈫⃡‰ */(i);
         sprahg.spr_u222B__u2030_/* $VF was: spr∫‰ */(date1);
      }
   }

   public static Date spr_u258F__u2327_/* $VF was: spr▏⌧ */(sprgak sprgak, Date date) {
      Date date1 = sprgak.spr_u201D__u2440_/* $VF was: spr”⑀ */();
      return null == date1 ? date : date1;
   }

   public static Set spr_u2587__u2327_/* $VF was: spr▇⌧ */(sprjgm sprjgm, Object object, Date date, List list, List list1) throws sprglg, sprmmg {
      X509CRLSelector x509crlselector = new X509CRLSelector();

      try {
         HashSet hashset;
         (hashset = new HashSet()).add(spr_u2030__u21C7_/* $VF was: spr‰⇇ */((X509Certificate)object));
         spr_u257E__u2327_/* $VF was: spr╾⌧ */(sprjgm, hashset, x509crlselector);
      } catch (sprglg sprglg) {
         throw new sprglg(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("BLtOe\u0003oLu\u0003fFu\u0003hPrVdQ!JoEnQlBuJnM!EsLl\u0003eJrWsJcVuJnM!SnJoW/"), sprglg);
      }

      if (object instanceof X509Certificate) {
         x509crlselector.setCertificateChecking((X509Certificate)object);
      }

      Set set = sprgkg.spr_u2247__u2326_/* $VF was: spr≇⌦ */(new sprwck(x509crlselector).spr_u2524__u201C_/* $VF was: spr┤“ */(true).spr_u2535__u2013_/* $VF was: spr┵– */(), date, list, list1);
      spr_u215B__u2327_/* $VF was: spr⅛⌧ */(set, object);
      return set;
   }

   public static void spr_u257E__u2327_/* $VF was: spr╾⌧ */(sprjgm sprjgm, Collection collection, X509CRLSelector x509crlselector) throws sprglg {
      ArrayList arraylist = new ArrayList();
      if (sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */() != null) {
         sprigm[] asprigm = sprjgm.spr_u215F__u21A0_/* $VF was: spr⅟↠ */().spr_u2542__u2019_/* $VF was: spr╂’ */();

         int i;
         for (int j = i = 0; j < asprigm.length; j = ++i) {
            if (asprigm[i].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 4) {
               try {
                  arraylist.add(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprigm[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
               } catch (IllegalArgumentException illegalargumentexception) {
                  throw new sprglg(
                     sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "xww\u0005RVHP^W\u001bLUCTWVDOLTK\u001bCIJV\u0005_LHQILYPOLTK\u001bUTLUQ\u001bFZKUJO\u0005Y@\u001bA^FTA^A\u0015"
                     ),
                     illegalargumentexception
                  );
               }
            }
         }
      } else {
         if (sprjgm.spr_u3181__u21A0_/* $VF was: sprㆁ↠ */() == null) {
            throw new sprglg(
               sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "BqM\u0003hPrVdQ!Jr\u0003nNhWuFe\u0003gQnN!GhPuQhAtWhLo\u0003qLhMu\u0003cVu\u0003oL!GhPuQhAtWhLosnJoW!EhFmG!SsFrFoW/"
               )
            );
         }

         Iterator iterator;
         Iterator iterator2 = iterator = collection.iterator();

         while (iterator2.hasNext()) {
            iterator2 = iterator;
            arraylist.add(iterator.next());
         }
      }

      Iterator iterator1;
      for (Iterator iterator3 = iterator1 = arraylist.iterator(); iterator3.hasNext(); iterator3 = iterator1) {
         try {
            x509crlselector.addIssuerName(((sprnbm)iterator1.next()).spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new sprglg(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("xDUKTQ\u001bA^FTA^\u0005xww\u0005RVHP^W\u001bLUCTWVDOLTK\u0015"), ioexception);
         }
      }
   }

   public static void spr_u215B__u2327_/* $VF was: spr⅛⌧ */(Set set, Object object) throws sprmmg {
      if (set.isEmpty()) {
         sprnbm sprnbm = spr_u2030__u21C7_/* $VF was: spr‰⇇ */((X509Certificate)object);
         throw new sprmmg(
            new StringBuilder()
               .insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("mn\u0003BqMP!EnVoG!EnQ!JrPtFs\u0003#"))
               .append(sprkdm.spr_u233A_.spr_u2518__u2013_/* $VF was: spr┘– */(sprnbm))
               .append(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019"))
               .toString()
         );
      }
   }

   public static List<sprkl> spr_u21A0__u2326_/* $VF was: spr↠⌦ */(sprvcm sprvcm, Map<sprigm, sprkl> map) throws sprglg {
      if (sprvcm == null) {
         return Collections.emptyList();
      }

      sprjgm[] asprjgm;
      try {
         asprjgm = sprvcm.spr_u25A2__u21C7_/* $VF was: spr▢⇇ */();
      } catch (Exception exception) {
         throw new sprglg(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ghPuQhAtWhLo\u0003qLhMuP!@nVmG!MnW!Ad\u0003sF`G/"), exception);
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

   public static com.spire.presentation.packages.sprxgf spr_u251E__u2327_(java.security.cert.X509Extension arg0, com.spire.presentation.packages.sprlem arg1) throws com.spire.presentation.packages.sprglg {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprlem)(arg1)).spr_u2539__u2018_();
      byte[] recoveredValue1 = ((java.security.cert.X509Extension)(arg0)).getExtensionValue((java.lang.String)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue2))) {
         com.spire.presentation.packages.sprxgf recoveredValue3 = com.spire.presentation.packages.sprrjg.spr_u258C__u2327_((com.spire.presentation.packages.sprlem)(arg1), (byte[])(recoveredValue2));
         return (com.spire.presentation.packages.sprxgf)(recoveredValue3);
      } else {
         return (com.spire.presentation.packages.sprxgf)(null);
      }
   }

   public static void spr_u2500__u2327_/* $VF was: spr─⌧ */(LinkedHashSet linkedhashset, sprexj sprexj, List list) throws sprglg {
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof sprug) {
            sprug sprug = (sprug)object;

            try {
               linkedhashset.addAll(sprug.spr_u2159_/* $VF was: spr⅙ */(sprexj));
            } catch (sprine sprine) {
               throw new sprglg(
                  sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "uIJYI^H\u001bRSLW@\u001bURFPLUB\u001bF^WOL]LXDO@H\u0005]WTH\u001b}\u0015\u0010\u000b\u001c\u001bVOJI@\u0015"
                  ),
                  sprine
               );
            }
         } else {
            CertStore certstore = (CertStore)object;

            try {
               linkedhashset.addAll(sprexj.spr_u2446__u2444_/* $VF was: spr⑆⑄ */(sprexj, certstore));
            } catch (CertStoreException certstoreexception) {
               throw new sprglg(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ssLcOdN!TiJmF!Sh@jJoD!@dQuJgJbBuFr\u0003gQnN!@dQuJgJbBuF!PuLsF/"), certstoreexception);
            }
         }
      }
   }

   public static Set spr_u252F__u2327_/* $VF was: spr┯⌧ */(Date date, X509CRL x509crl, List<CertStore> list, List<sprkl> list1) throws sprglg {
      X509CRLSelector x509crlselector = new X509CRLSelector();

      try {
         x509crlselector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
      } catch (IOException ioexception) {
         throw new sprglg(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("XDUKTQ\u001b@CQIDXQ\u001bLHVN@I\u0005]WTH\u001bfii\u0015"), ioexception);
      }

      BigInteger biginteger = null;

      try {
         sprxgf sprxgf;
         if ((sprxgf = spr_u251E__u2327_/* $VF was: spr┞⌧ */(x509crl, sprrdm.spr_u2326_)) != null) {
            biginteger = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
         }
      } catch (Exception exception1) {
         throw new sprglg(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("@`MoLu\u0003d[uQ`@u\u0003BqM\u0003oVlAdQ!FyWdMrJnM!EsLl\u0003BqM"), exception1);
      }

      byte[] abyte;
      try {
         abyte = x509crl.getExtensionValue(spr_u2031_);
      } catch (Exception exception) {
         throw new sprglg(
            sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("LHVNLUB\u001bARVOWRGNQRJU\u0005KJRKO\u0005^]O@UVRJU\u0005MDWP^\u0005XJNI_\u0005UJO\u0005Y@\u001bW^D_"), exception
         );
      }

      x509crlselector.setMinCRLNumber(biginteger == null ? null : biginteger.add(BigInteger.valueOf(1L)));
      sprwck sprwck = new sprwck(x509crlselector);
      sprwck.spr_u201D__u201C_/* $VF was: spr”“ */(abyte);
      sprwck.spr_u25A2__u201C_/* $VF was: spr▢“ */(true);
      sprwck.spr_u250A__u201C_/* $VF was: spr┊“ */(biginteger);
      Set set = sprgkg.spr_u2247__u2326_/* $VF was: spr≇⌦ */(sprwck.spr_u2535__u2013_/* $VF was: spr┵– */(), date, list, list1);
      HashSet hashset = new HashSet();
      Iterator iterator = set.iterator();

      while (iterator.hasNext()) {
         X509CRL x509crl1;
         if (spr_u2591__u2019_/* $VF was: spr░’ */(x509crl1 = (X509CRL)iterator.next())) {
            hashset.add(x509crl1);
         }
      }

      return hashset;
   }

   private static sprnbm spr_u2030__u21C7_(X509Certificate arg0) {
      return spr_u224B__u2326_(arg0.getIssuerX500Principal());
   }

   private static /* synthetic */ sprnbm spr_u224B__u2326_(X500Principal arg0) {
        return sprnbm.spr_u2531__u201C_((Object)arg0.getEncoded());
    }

   private static com.spire.presentation.packages.sprnbm spr_u25A2__u2327_(java.security.cert.X509CRL arg0) {
      javax.security.auth.x500.X500Principal recoveredValue0 = ((java.security.cert.X509CRL)(arg0)).getIssuerX500Principal();
      com.spire.presentation.packages.sprnbm recoveredValue1 = com.spire.presentation.packages.sprrjg.spr_u224B__u2326_((javax.security.auth.x500.X500Principal)(recoveredValue0));
      return recoveredValue1;
   }

   private static boolean spr_u2591__u2019_(java.security.cert.X509CRL arg0) {
      java.util.Set recoveredValue0 = ((java.security.cert.X509CRL)(arg0)).getCriticalExtensionOIDs();
      java.util.Set recoveredValue1 = recoveredValue0;
      if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue1))) {
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprxkg.spr_u2018_;
         boolean recoveredValue3 = ((java.util.Set)(recoveredValue1)).contains((java.lang.Object)(recoveredValue2));
         return recoveredValue3;
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static com.spire.presentation.packages.sprxgf spr_u258C__u2327_(com.spire.presentation.packages.sprlem arg0, byte[] arg1) throws com.spire.presentation.packages.sprglg {
      try {
         com.spire.presentation.packages.sproug recoveredValue0 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(arg1));
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sproug)(recoveredValue0)).spr_u222D__u21C6_();
         com.spire.presentation.packages.sprxgf recoveredValue2 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue1));
         return (com.spire.presentation.packages.sprxgf)(recoveredValue2);
      } catch (java.lang.Exception recoveredValue3) {
         com.spire.presentation.packages.sprglg recoveredValue12 = new com.spire.presentation.packages.sprglg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprukq.spr_u2156__u201C_((java.lang.String)(("^]X@KQRJU\u0005KWTF^VHLUB\u001b@CQ^KHLTK\u001b"))))))))).append((java.lang.Object)(arg0))))).toString())), (java.lang.Throwable)(recoveredValue3));
         throw recoveredValue12;
      }
   }
}
