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

public class sprynh extends CertPathValidatorSpi {
   private final boolean spr_u201D_;
   private final sprrr spr_u2031_ = new sprdki();

   public sprynh(boolean i) {
      this.spr_u201D_ = (boolean)i;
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
                  .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("I3k3t7m7k!9?l!mr{7939"))
                  .append(PKIXParameters.class.getName())
                  .append(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("+De^\u007fLeNn\u0003"))
                  .toString()
            );
         }

         sprgakx = sprgak = (sprgak)certpathparameters;
      }

      if (sprgakx.spr_u252B__u2440_/* $VF was: spr┫⑀ */() == null) {
         throw new InvalidAlgorithmParameterException(
            sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("&k'j&X<z:v jrp!9<l>u~9&q;jrp!9<v&93u>v%|694v 91| m;\u007f;z3m;v<9\"x&qro3u;}3m;v<7")
         );
      }

      List list;
      List list1 = list = certpath.getCertificates();
      int k1 = list1.size();
      if (list1.isEmpty()) {
         throw new CertPathValidatorException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("HHyYbKbNjYbBe\r{L\u007fE+Dx\rn@{Yr\u0003"), null, certpath, -1);
      }

      Date date = new Date();
      Date date1 = sprgai.spr_u258F__u2327_/* $VF was: spr▏⌧ */(sprgak, date);
      Set set = sprgak.spr_u00AE__u2440_/* $VF was: spr®⑀ */();

      TrustAnchor trustanchor;
      try {
         if ((
               trustanchor = sprgai.spr_u2546__u201C_/* $VF was: spr╆“ */(
                  (X509Certificate)list.get(list.size() - 1), sprgak.spr_u252B__u2440_/* $VF was: spr┫⑀ */(), sprgak.spr_u2031__u2440_/* $VF was: spr‱⑀ */()
               )
            )
            == null) {
            throw new CertPathValidatorException(
               sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006k'j&93w1q=kr\u007f=krz7k&p4p1x&p=wri3m:9<v&94v'w67"), null, certpath, -1
            );
         }

         spr_u2592__u233C_/* $VF was: spr▒⌼ */(trustanchor.getTrustedCert());
      } catch (sprlhi sprlhi) {
         throw new CertPathValidatorException(sprlhi.getMessage(), sprlhi.spr_u251F__u201D_/* $VF was: spr┟” */(), certpath, list.size() - 1);
      }

      sprgak = new sprmdk(sprgak).spr_u232E__u2440_/* $VF was: spr⌮⑀ */(trustanchor).spr_u2535__u2013_/* $VF was: spr┵– */();
      sprke sprke = null;
      ArrayList arraylist = new ArrayList();
      Iterator iterator = sprgak.spr_u2042__u2444_/* $VF was: spr⁂⑄ */().iterator();

      while (iterator.hasNext()) {
         PKIXCertPathChecker pkixcertpathchecker;
         PKIXCertPathChecker pkixcertpathchecker1 = pkixcertpathchecker = (PKIXCertPathChecker)iterator.next();
         pkixcertpathchecker1.init(false);
         if (pkixcertpathchecker1 instanceof PKIXCertPathChecker) {
            if (sprke != null) {
               throw new CertPathValidatorException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("dCgT+BeH+}@dS\u007fn[dNjYbBencHhFn_+LgAdZnI"));
            }

            sprke = pkixcertpathchecker instanceof sprke ? (sprke)pkixcertpathchecker : new sprfyh(pkixcertpathchecker);
         } else {
            arraylist.add(pkixcertpathchecker);
         }
      }

      if (sprgak.spr_u233B__u2440_/* $VF was: spr⌻⑀ */() && sprke == null) {
         sprke = new sprzoh(this.spr_u2031_);
      }

      int l1 = 0;
      ArrayList[] aarraylist1 = new ArrayList[k1 + 1];
      boolean flag1 = true;
      ArrayList[] aarraylist = aarraylist1;

      int j;
      for (int i2 = j = 0; i2 < aarraylist.length; i2 = j) {
         int k2 = j;
         ArrayList arraylist1 = new ArrayList();
         j++;
         aarraylist[k2] = arraylist1;
      }

      HashSet hashset1;
      (hashset1 = new HashSet()).add("2.5.29.32.0");
      sprbrh sprbrhx = new sprbrh(new ArrayList(), 0, hashset1, null, new HashSet(), "2.5.29.32.0", false);
      aarraylist[0].add(sprbrhx);
      sprerh sprerh = new sprerh();
      HashSet hashset = new HashSet();
      int k;
      if (sprgak.spr_u2530__u2440_/* $VF was: spr┰⑀ */()) {
         k = 0;
         sprgakx = sprgak;
      } else {
         k = k1 + 1;
         sprgakx = sprgak;
      }

      int l;
      if (sprgakx.spr_u2588__u2440_/* $VF was: spr█⑀ */()) {
         l = 0;
         sprgakx = sprgak;
      } else {
         l = k1 + 1;
         sprgakx = sprgak;
      }

      int i1;
      TrustAnchor trustanchor1;
      if (sprgakx.spr_u232B__u2444_/* $VF was: spr⌫⑄ */()) {
         i1 = 0;
         trustanchor1 = trustanchor;
      } else {
         i1 = k1 + 1;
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
         throw new sprxbi(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("J'{8|1mrv49&k'j&93w1q=krz=l>}rw=mr{79zk707w1v6|67"), runtimeexception, certpath, -1);
      }

      sprddm sprddm = null;

      try {
         sprddm = sprgai.spr_u2121__u201C_/* $VF was: spr℡“ */(publickey);
      } catch (CertPathValidatorException certpathvalidatorexception1) {
         throw new sprxbi(
            sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("lgJd_bYc@+DoHeYbKbHy\rdK+]~OgDh\r`Hr\rdK+YyXxY+LeNcBy\rhB~Ao\reB\u007f\riH+_nLo\u0003"),
            certpathvalidatorexception1,
            certpath,
            -1
         );
      }

      sprlem sprlem = sprddm.spr_u250F_/* $VF was: spr┏ */();
      sprco sprco = sprddm.spr_u25D1_/* $VF was: spr◑ */();
      int j1 = k1;
      if (sprgak.spr_u2515__u201D_/* $VF was: spr┕” */() != null && !sprgak.spr_u2515__u201D_/* $VF was: spr┕” */().spr_u2547__u2440_/* $VF was: spr╇⑀ */((X509Certificate)list.get(0))) {
         throw new sprxbi(
            sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006x ~7mrz7k&p4p1x&|rp<91| m;\u007f;z3m;v<9\"x&qr}=|!9<v&9?x&z:9&x ~7m\u0011v<j&k3p<m!7"), null, certpath, 0
         );
      }

      X509Certificate x509certificate1 = null;

      for (int j2 = l1 = list.size() - 1; j2 >= 0; j2 = --l1) {
         int i = k1 - l1;
         x509certificate1 = (X509Certificate)list.get(l1);
         boolean flag = l1 == list.size() - 1;

         try {
            spr_u2592__u233C_/* $VF was: spr▒⌼ */(x509certificate1);
         } catch (sprlhi sprlhix) {
            throw new CertPathValidatorException(sprlhix.getMessage(), sprlhix.spr_u251F__u201D_/* $VF was: spr┟” */(), certpath, l1);
         }

         sprmuh.spr_u232C__u233B_/* $VF was: spr⌬⌻ */(certpath, sprgak, date1, sprke, l1, publickey, flag, sprnbm, x509certificate);
         sprmuh.spr_u2120__u233C_/* $VF was: spr℠⌼ */(certpath, l1, sprerh, this.spr_u201D_);
         sprbrh sprbrhx__local219_17 = sprmuh.spr_u2557__u233C_/* $VF was: spr╗⌼ */(certpath, l1, hashset, sprbrhx, aarraylist, l, this.spr_u201D_);
         sprbrhx__local219_17 = sprmuh.spr_u2326__u233C_/* $VF was: spr⌦⌼ */(certpath, l1, sprbrhx__local219_17);
         sprmuh.spr_u25A7__u233B_/* $VF was: spr▧⌻ */(certpath, l1, sprbrhx__local219_17, k);
         if (i != k1) {
            if (x509certificate1 != null && x509certificate1.getVersion() == 1) {
               if (i != 1 || !x509certificate1.equals(trustanchor.getTrustedCert())) {
                  throw new CertPathValidatorException(
                     sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("]Hy^bBe\r:\rhHyYbKbNjYn^+NjC,Y+On\r~^nI+Lx\rHl+BeHx\u0003"), null, certpath, l1
                  );
               }
            } else {
               sprmuh.spr_u222C__u2030_/* $VF was: spr∬‰ */(certpath, l1);
               sprbrhx__local219_17 = sprmuh.spr_u00AE__u233C_/* $VF was: spr®⌼ */(certpath, l1, aarraylist, sprbrhx__local219_17, i1);
               sprmuh.spr_u2532__u233B_/* $VF was: spr┲⌻ */(certpath, l1, sprerh);
               k = sprmuh.spr_u25CF__u2030_/* $VF was: spr●‰ */(certpath, l1, k);
               i1 = sprmuh.spr_u2030__u2031_/* $VF was: spr‰‱ */(certpath, l1, i1);
               l = sprmuh.spr_u2046__u2030_/* $VF was: spr⁆‰ */(certpath, l1, l);
               k = sprmuh.spr_u253E__u2030_/* $VF was: spr┾‰ */(certpath, l1, k);
               i1 = sprmuh.spr_u00A9__u2031_/* $VF was: spr©‱ */(certpath, l1, i1);
               l = sprmuh.spr_u2505__u2030_/* $VF was: spr┅‰ */(certpath, l1, l);
               sprmuh.spr_u2531__u2030_/* $VF was: spr┱‰ */(certpath, l1);
               j1 = sprmuh.spr_u2516__u2030_/* $VF was: spr┖‰ */(certpath, l1, j1);
               j1 = sprmuh.spr_u2504__u2031_/* $VF was: spr┄‱ */(certpath, l1, j1);
               sprmuh.spr_u252D__u2030_/* $VF was: spr┭‰ */(certpath, l1);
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

               sprmuh.spr_uFE34__u2031_/* $VF was: spr︴‱ */(certpath1, l1, set1, arraylist);
               x509certificate = x509certificate1;
               sprnbm = sprooh.spr_u2449__u201C_/* $VF was: spr⑉“ */(x509certificate1);

               try {
                  publickey = sprgai.spr_u203B__u2326_/* $VF was: spr※⌦ */(certpath.getCertificates(), l1, this.spr_u2031_);
               } catch (CertPathValidatorException certpathvalidatorexception) {
                  throw new CertPathValidatorException(
                     sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c|*mrn=k9p<~rr7`rz=l>}rw=mr{79 |&k;|$|67"), certpathvalidatorexception, certpath, l1
                  );
               }

               sprddm sprddmx = sprgai.spr_u2121__u201C_/* $VF was: spr℡“ */(publickey);
               sprlem = sprddmx.spr_u250F_/* $VF was: spr┏ */();
               sprco = sprddmx.spr_u25D1_/* $VF was: spr◑ */();
            }
         }
      }

      k = sprmuh.spr_u21AE__u2031_/* $VF was: spr↮‱ */(k, x509certificate1);
      k = sprmuh.spr_u224B__u2031_/* $VF was: spr≋‱ */(certpath, l1 + 1, k);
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

      sprmuh.spr_u2512__u2031_/* $VF was: spr┒‱ */(certpath2, l1 + 1, arraylist, set2);
      sprbrh sprbrhx__local315_14 = sprmuh.spr_u257D__u233B_/* $VF was: spr╽⌻ */(certpath, sprgak, set, l1 + 1, aarraylist, sprbrhx, hashset);
      if (k <= 0 && sprbrhx__local315_14 == null) {
         throw new CertPathValidatorException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("}jYc\r{_dNn^xDeJ+KjDgHo\rdC+]dAbNr\u0003"), null, certpath, l1);
      } else {
         return new PKIXCertPathValidatorResult(trustanchor, sprbrhx__local315_14, x509certificate1.getPublicKey());
      }
   }

   public PKIXCertPathChecker spr_u2122__u233C_/* $VF was: spr™⌼ */() {
      return new sprzoh(this.spr_u2031_);
   }

   public sprynh() {
      this(false);
   }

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

         throw new sprlhi(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'w3{>|rm=9\"k=z7j!9\u0006[\u0001Z7k&p4p1x&|"), runtimeexception);
      } else {
         try {
            sprdzl.spr_u2531__u201C_/* $VF was: spr┱“ */(x509certificate.getTBSCertificate());
         } catch (CertificateEncodingException certificateencodingexception) {
            throw new sprlhi(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("~CjOgH+Yd\r{_dNn^x\r_oXnn_\u007fDmDhL\u007fH"), certificateencodingexception);
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new sprlhi(illegalargumentexception.getMessage());
         }
      }
   }
}
