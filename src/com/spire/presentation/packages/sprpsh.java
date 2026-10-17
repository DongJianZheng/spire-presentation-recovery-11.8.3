package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class sprpsh extends CertPathValidatorSpi {
   private final boolean spr_u201D_;
   private final sprrr spr_u2031_ = new sprdki();

   public static void spr_u2592__u233C_/* $VF was: spr▒⌼ */(X509Certificate x509certificate) throws sprlhi {
      if (x509certificate instanceof sprtw) {
         RuntimeException runtimeexception = null;

         try {
            if (null != ((sprtw)x509certificate).spr_u2156__uFEFF__u2014_/* $VF was: spr⅖﻿— */()) {
               return;
            }
         } catch (RuntimeException runtimeexception1) {
            runtimeexception = runtimeexception1;
         }

         throw new sprlhi(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y-M!@&\f7Cc\\1C I0_cx\u0001\u007f\u0000I1X*J*O\"X&"), runtimeexception);
      } else {
         try {
            sprdzl.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getTBSCertificate());
         } catch (CertificateEncodingException certificateencodingexception) {
            throw new sprlhi(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("}BiNdI(Xg\fx^gOm_{\f\\n[om^|EnEkM|I"), certificateencodingexception);
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new sprlhi(illegalargumentexception.getMessage());
         }
      }
   }

   public sprpsh() {
      this(false);
   }

   @Override
   public CertPathValidatorResult engineValidate(CertPath certpath, CertPathParameters certpathparameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
      sprgak sprgak;
      sprgak sprgakx;
      if (certpathparameters instanceof PKIXParameters) {
         sprmdk sprmdk = new sprmdk((PKIXParameters)certpathparameters);
         if (certpathparameters instanceof sprpre) {
            sprpre sprpre = (sprpre)certpathparameters;
            sprmdk.spr_u2020__u2021_/* $VF was: spr†‡ */(sprpre.spr_u25A6__u201D_/* $VF was: spr▦” */());
            sprmdk.spr_u2506__u2021_/* $VF was: spr┆‡ */(sprpre.spr_u2516__u201D_/* $VF was: spr┖” */());
         }

         sprgakx = sprgak = sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */();
      } else if (certpathparameters instanceof sprivj) {
         sprgakx = sprgak = ((sprivj)certpathparameters).spr_u2022__u2440_/* $VF was: spr•⑀ */();
      } else {
         if (!(certpathparameters instanceof sprgak)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013M1M.I7I1_cA6_7\f!IcMc"))
                  .append(PKIXParameters.class.getName())
                  .append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("(Ef_|MfOm\u0002"))
                  .toString()
            );
         }

         sprgakx = sprgak = (sprgak)certpathparameters;
      }

      if (sprgakx.spr_u252B__u2440_/* $VF was: spr┫⑀ */() == null) {
         throw new InvalidAlgorithmParameterException(
            sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X1Y0X\u0002B D,^0\f*_cB6@/\u0000cX+E0\f*_cB,XcM/@,[&HcJ,^cO&^7E%E M7E,Bc\\\"X+\f5M/E'M7E,Bm")
         );
      }

      List list1;
      List list2 = list1 = certpath.getCertificates();
      int l1 = list2.size();
      if (list2.isEmpty()) {
         throw new CertPathValidatorException(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("KIzXaJaOiXaCf\fxM|D(E{\fmAxXq\u0002"), null, certpath, -1);
      }

      Date date = new Date();
      Date date1 = sprgai.spr_u258F__u2327_/* $VF was: spr▏⌧ */(sprgak, date);
      Set set = sprgak.spr_u00AE__u2440_/* $VF was: spr®⑀ */();

      TrustAnchor trustanchor;
      try {
         if ((
               trustanchor = sprgai.spr_u2546__u201C_/* $VF was: spr╆“ */(
                  (X509Certificate)list1.get(list1.size() - 1), sprgak.spr_u252B__u2440_/* $VF was: spr┫⑀ */(), sprgak.spr_u2031__u2440_/* $VF was: spr‱⑀ */()
               )
            )
            == null) {
            throw new CertPathValidatorException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x1Y0XcM-O+C1\f%C1\f I1X*J*O\"X*C-\f3M7DcB,XcJ,Y-Hm"), null, certpath, -1);
         }

         spr_u2592__u233C_/* $VF was: spr▒⌼ */(trustanchor.getTrustedCert());
      } catch (sprlhi sprlhi) {
         throw new CertPathValidatorException(sprlhi.getMessage(), sprlhi.spr_u251F__u201D_/* $VF was: spr┟” */(), certpath, list1.size() - 1);
      }

      sprgak = new sprmdk(sprgak).spr_u232E__u2440_/* $VF was: spr⌮⑀ */(trustanchor).spr_u2535__u2013_/* $VF was: spr┵– */();
      int i = 0;
      ArrayList[] aarraylist1 = new ArrayList[l1 + 1];
      boolean flag1 = true;
      ArrayList[] aarraylist = aarraylist1;

      int k;
      for (int i2 = k = 0; i2 < aarraylist.length; i2 = k) {
         int k2 = k;
         ArrayList arraylist = new ArrayList();
         k++;
         aarraylist[k2] = arraylist;
      }

      HashSet hashset1;
      (hashset1 = new HashSet()).add("2.5.29.32.0");
      sprbrh sprbrh = new sprbrh(new ArrayList(), 0, hashset1, null, new HashSet(), "2.5.29.32.0", false);
      aarraylist[0].add(sprbrh);
      sprerh sprerh = new sprerh();
      HashSet hashset = new HashSet();
      int l;
      if (sprgak.spr_u2530__u2440_/* $VF was: spr┰⑀ */()) {
         l = 0;
         sprgakx = sprgak;
      } else {
         l = l1 + 1;
         sprgakx = sprgak;
      }

      int i1;
      if (sprgakx.spr_u2588__u2440_/* $VF was: spr█⑀ */()) {
         i1 = 0;
         sprgakx = sprgak;
      } else {
         i1 = l1 + 1;
         sprgakx = sprgak;
      }

      int j1;
      TrustAnchor trustanchor1;
      if (sprgakx.spr_u232B__u2444_/* $VF was: spr⌫⑄ */()) {
         j1 = 0;
         trustanchor1 = trustanchor;
      } else {
         j1 = l1 + 1;
         trustanchor1 = trustanchor;
      }

      X509Certificate x509certificate = trustanchor1.getTrustedCert();

      PublicKey publickey;
      sprnbm sprnbm;
      try {
         if (x509certificate != null) {
            sprnbm = sprooh.spr_u2449__u201C_/* $VF was: spr⑉“ */(x509certificate);
            publickey = x509certificate.getPublicKey();
         } else {
            sprnbm = sprooh.spr_u2585__u233E_/* $VF was: spr▅⌾ */(trustanchor);
            publickey = trustanchor.getCAPublicKey();
         }
      } catch (RuntimeException runtimeexception) {
         throw new sprxbi(
            sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f}NbIkX(Cn\f|^}_|\fiBkDg^(OgYdH(BgX(Nm\f ^m\u0005mBkClIl\u0002"), runtimeexception, certpath, -1
         );
      }

      sprddm sprddmx = null;

      try {
         sprddmx = sprgai.spr_u2121__u201C_/* $VF was: spr℡“ */(publickey);
      } catch (CertPathValidatorException certpathvalidatorexception1) {
         throw new sprxbi(
            sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002@$C1E7D.\f*H&B7E%E&^cC%\f3Y!@*OcG&UcC%\f7^6_7\f\"B D,^cO,Y/HcB,XcN&\f1I\"Hm"),
            certpathvalidatorexception1,
            certpath,
            -1
         );
      }

      sprlem sprlem = sprddmx.spr_u250F_/* $VF was: spr┏ */();
      sprco sprco = sprddmx.spr_u25D1_/* $VF was: spr◑ */();
      int k1 = l1;
      if (sprgak.spr_u2515__u201D_/* $VF was: spr┕” */() != null && !sprgak.spr_u2515__u201D_/* $VF was: spr┕” */().spr_u2547__u2440_/* $VF was: spr╇⑀ */((X509Certificate)list1.get(0))) {
         throw new sprxbi(
            sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\MzKmX(Om^|EnEkM|I(Ef\fkIzXaJaOiXaCf\fxM|D(HgI{\ffC|\feM|O`\f|MzKmXKCf_|^iEfX{\u0002"), null, certpath, 0
         );
      }

      Iterator iterator;
      List list;
      for (Iterator iterator1 = iterator = (list = sprgak.spr_u2042__u2444_/* $VF was: spr⁂⑄ */()).iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((PKIXCertPathChecker)iterator.next()).init(false);
      }

      sprkyh sprkyh;
      if (sprgak.spr_u233B__u2440_/* $VF was: spr⌻⑀ */()) {
         sprkyh = new sprkyh(this.spr_u2031_);
      } else {
         sprkyh = null;
      }

      X509Certificate x509certificate1 = null;

      for (int j2 = i = list1.size() - 1; j2 >= 0; j2 = --i) {
         int j = l1 - i;
         x509certificate1 = (X509Certificate)list1.get(i);
         boolean flag = i == list1.size() - 1;

         try {
            spr_u2592__u233C_/* $VF was: spr▒⌼ */(x509certificate1);
         } catch (sprlhi sprlhix) {
            throw new CertPathValidatorException(sprlhix.getMessage(), sprlhix.spr_u251F__u201D_/* $VF was: spr┟” */(), certpath, i);
         }

         sprmuh.spr_u232C__u233B_/* $VF was: spr⌬⌻ */(certpath, sprgak, date1, sprkyh, i, publickey, flag, sprnbm, x509certificate);
         sprmuh.spr_u2120__u233C_/* $VF was: spr℠⌼ */(certpath, i, sprerh, this.spr_u201D_);
         sprbrh sprbrhx = sprmuh.spr_u2557__u233C_/* $VF was: spr╗⌼ */(certpath, i, hashset, sprbrh, aarraylist, i1, this.spr_u201D_);
         sprbrh = sprmuh.spr_u2326__u233C_/* $VF was: spr⌦⌼ */(certpath, i, sprbrhx);
         sprmuh.spr_u25A7__u233B_/* $VF was: spr▧⌻ */(certpath, i, sprbrh, l);
         if (j != l1) {
            if (x509certificate1 != null && x509certificate1.getVersion() == 1) {
               if (j != 1 || !x509certificate1.equals(trustanchor.getTrustedCert())) {
                  throw new CertPathValidatorException(
                     sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("z&^0E,Bc\u001dcO&^7E%E M7I0\f M-\u000b7\f!IcY0I'\f\"_co\u0002\f,B&_m"), null, certpath, i
                  );
               }
            } else {
               sprmuh.spr_u222C__u2030_/* $VF was: spr∬‰ */(certpath, i);
               sprbrh = sprmuh.spr_u00AE__u233C_/* $VF was: spr®⌼ */(certpath, i, aarraylist, sprbrh, j1);
               sprmuh.spr_u2532__u233B_/* $VF was: spr┲⌻ */(certpath, i, sprerh);
               l = sprmuh.spr_u25CF__u2030_/* $VF was: spr●‰ */(certpath, i, l);
               j1 = sprmuh.spr_u2030__u2031_/* $VF was: spr‰‱ */(certpath, i, j1);
               i1 = sprmuh.spr_u2046__u2030_/* $VF was: spr⁆‰ */(certpath, i, i1);
               l = sprmuh.spr_u253E__u2030_/* $VF was: spr┾‰ */(certpath, i, l);
               j1 = sprmuh.spr_u00A9__u2031_/* $VF was: spr©‱ */(certpath, i, j1);
               i1 = sprmuh.spr_u2505__u2030_/* $VF was: spr┅‰ */(certpath, i, i1);
               sprmuh.spr_u2531__u2030_/* $VF was: spr┱‰ */(certpath, i);
               k1 = sprmuh.spr_u2516__u2030_/* $VF was: spr┖‰ */(certpath, i, k1);
               k1 = sprmuh.spr_u2504__u2031_/* $VF was: spr┄‱ */(certpath, i, k1);
               sprmuh.spr_u252D__u2030_/* $VF was: spr┭‰ */(certpath, i);
               Set set1;
               Set set3 = set1 = x509certificate1.getCriticalExtensionOIDs();
               HashSet hashset2 = new HashSet();
               CertPath certpath1;
               if (set3 != null) {
                  hashset2 = new HashSet(set1);
                  set1 = hashset2;
                  certpath1 = certpath;
                  set1.remove(sprmuh.spr_u2018_);
                  set1.remove(sprmuh.spr_u203C_);
                  set1.remove(sprmuh.spr_u00AC_);
                  set1.remove(sprmuh.spr_u2021_);
                  set1.remove(sprmuh.spr_u2019_);
                  set1.remove(sprmuh.spr_u00B6_);
                  set1.remove(sprmuh.spr_u2031_);
                  set1.remove(sprmuh.spr_u2046_);
                  set1.remove(sprmuh.spr_u2122_);
                  set1.remove(sprmuh.spr_u203B_);
               } else {
                  hashset2 = new HashSet();
                  set1 = hashset2;
                  certpath1 = certpath;
               }

               sprmuh.spr_uFE34__u2031_/* $VF was: spr︴‱ */(certpath1, i, set1, list);
               x509certificate = x509certificate1;
               sprnbm = sprooh.spr_u2449__u201C_/* $VF was: spr⑉“ */(x509certificate1);

               try {
                  publickey = sprgai.spr_u203B__u2326_/* $VF was: spr※⌦ */(certpath.getCertificates(), i, this.spr_u2031_);
               } catch (CertPathValidatorException certpathvalidatorexception) {
                  throw new CertPathValidatorException(
                     sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("FIpX([g^cEfK(GmU(OgYdH(BgX(Nm\fzI|^aI~Il\u0002"), certpathvalidatorexception, certpath, i
                  );
               }

               sprddm sprddmx__local293_23 = sprgai.spr_u2121__u201C_/* $VF was: spr℡“ */(publickey);
               sprlem = sprddmx__local293_23.spr_u250F_/* $VF was: spr┏ */();
               sprco = sprddmx__local293_23.spr_u25D1_/* $VF was: spr◑ */();
            }
         }
      }

      l = sprmuh.spr_u21AE__u2031_/* $VF was: spr↮‱ */(l, x509certificate1);
      l = sprmuh.spr_u224B__u2031_/* $VF was: spr≋‱ */(certpath, i + 1, l);
      Set set2;
      Set set4 = set2 = x509certificate1.getCriticalExtensionOIDs();
      HashSet hashset3 = new HashSet();
      CertPath certpath2;
      if (set4 != null) {
         hashset3 = new HashSet(set2);
         set2 = hashset3;
         certpath2 = certpath;
         set2.remove(sprmuh.spr_u2018_);
         set2.remove(sprmuh.spr_u203C_);
         set2.remove(sprmuh.spr_u00AC_);
         set2.remove(sprmuh.spr_u2021_);
         set2.remove(sprmuh.spr_u2019_);
         set2.remove(sprmuh.spr_u00B6_);
         set2.remove(sprmuh.spr_u2031_);
         set2.remove(sprmuh.spr_u2046_);
         set2.remove(sprmuh.spr_u2122_);
         set2.remove(sprmuh.spr_u203B_);
         set2.remove(sprmuh.spr_u00A7_);
         set2.remove(sprrdm.spr_u00AC_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } else {
         hashset3 = new HashSet();
         set2 = hashset3;
         certpath2 = certpath;
      }

      sprmuh.spr_u2512__u2031_/* $VF was: spr┒‱ */(certpath2, i + 1, list, set2);
      sprbrh sprbrhx = sprmuh.spr_u257D__u233B_/* $VF was: spr╽⌻ */(certpath, sprgak, set, i + 1, aarraylist, sprbrh, hashset);
      if (l <= 0 && sprbrhx == null) {
         throw new CertPathValidatorException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013M7Dc\\1C I0_*B$\f%M*@&HcC-\f3C/E Um"), null, certpath, i);
      } else {
         return new PKIXCertPathValidatorResult(trustanchor, sprbrhx, x509certificate1.getPublicKey());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = 4 << 3 ^ 1;
      int i2 = 1 << 3 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprpsh(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }
}
