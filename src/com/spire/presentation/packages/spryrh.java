package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class spryrh extends CertPathBuilderSpi {
   private Exception spr_u203C_;
   private final boolean spr_u201D_;
   private final sprrr spr_u2031_ = new sprdki();

   public PKIXCertPathChecker spr_u2122__u233C_/* $VF was: spr™⌼ */() {
      return new sprzoh(this.spr_u2031_);
   }

   public CertPathBuilderResult spr_u2547__u233C_/* $VF was: spr╇⌼ */(X509Certificate x509certificate, sprivj sprivj, List list) {
      if (list.contains(x509certificate)) {
         return null;
      }

      if (sprivj.spr_u21A1__u201D_/* $VF was: spr↡” */().contains(x509certificate)) {
         return null;
      }

      if (sprivj.spr_u2582__u201D_/* $VF was: spr▂” */() != -1 && list.size() - 1 > sprivj.spr_u2582__u201D_/* $VF was: spr▂” */()) {
         return null;
      }

      list.add(x509certificate);
      CertPathBuilderResult certpathbuilderresult = null;

      try {
         spranj spranj;
         sprynh sprynhx;
         try {
            spranj = new spranj();
            sprynhx = new sprynh(this.spr_u201D_);
         } catch (Exception exception2) {
            throw new RuntimeException(
               sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "m\u0004K\u0019X\bA\u0013F\\K\u000eM\u001d\\\u0015F\u001b\b\u000f]\fX\u0013Z\b\b\u001fD\u001d[\u000fM\u000f\u0006"
               )
            );
         }

         if (sprgai.spr_u2514__u233E_/* $VF was: spr└⌾ */(
            x509certificate, sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u252B__u2440_/* $VF was: spr┫⑀ */(), sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2031__u2440_/* $VF was: spr‱⑀ */()
         )) {
            CertPath certpath = null;
            PKIXCertPathValidatorResult pkixcertpathvalidatorresult = null;

            try {
               certpath = spranj.engineGenerateCertPath(list);
            } catch (Exception exception1) {
               throw new sprlhi(
                  sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\"\u0006\u0013\u0017\b\u0005\b\u0000\u0000\u0017\b\f\u000fC\u0011\u0002\u0015\u000bA\u0000\u000e\u0016\r\u0007A\r\u000e\u0017A\u0001\u0004C\u0002\f\u000f\u0010\u0015\u0011\u0014\u0000\u0015\u0006\u0005C\u0007\u0011\u000e\u000eA\u0000\u0004\u0011\u0015\n\u0007\n\u0002\u0002\u0015\u0006A\u000f\b\u0010\u0015M"
                  ),
                  exception1
               );
            }

            sprynh sprynhx__local77_20 = sprynhx;

            try {
               pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)sprynhx__local77_20.engineValidate(certpath, sprivj);
            } catch (Exception exception) {
               throw new sprlhi(
                  sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?M\u000e\\\u0015N\u0015K\u001d\\\u0015G\u0012\b\fI\b@\\K\u0013]\u0010L\\F\u0013\\\\J\u0019\b\nI\u0010A\u0018I\bM\u0018\u0006"
                  ),
                  exception
               );
            }

            return new PKIXCertPathBuilderResult(
               certpath, pkixcertpathvalidatorresult.getTrustAnchor(), pkixcertpathvalidatorresult.getPolicyTree(), pkixcertpathvalidatorresult.getPublicKey()
            );
         }

         ArrayList arraylist;
         (arraylist = new ArrayList()).addAll(sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2022__u2444_/* $VF was: spr•⑄ */());

         try {
            arraylist.addAll(
               sprgai.spr_u246B__u233E_/* $VF was: spr⑫⌾ */(
                  x509certificate.getExtensionValue(sprrdm.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2534__u2440_/* $VF was: spr┴⑀ */()
               )
            );
         } catch (CertificateParsingException certificateparsingexception) {
            throw new sprlhi(
               sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "-\u000eC\u0000\u0007\u0005\n\u0015\n\u000e\r\u0000\u000fA;OVQZA\u0010\u0015\f\u0013\u0006\u0012C\u0002\u0002\u000fC\u0003\u0006A\u0002\u0005\u0007\u0004\u0007A\u0005\u0013\f\fC\u0002\u0006\u0013\u0017\b\u0005\b\u0000\u0000\u0017\u0004C\r\f\u0002\u0002\u0015\n\u000e\r\u0012M"
               ),
               certificateparsingexception
            );
         }

         HashSet hashset = new HashSet();

         try {
            hashset.addAll(sprgai.spr_u2476__u233E_/* $VF was: spr⑶⌾ */(x509certificate, sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2592__u2022_/* $VF was: spr▒• */(), arraylist));
         } catch (sprlhi sprlhix) {
            throw new sprlhi(
               sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "k\u001dF\u0012G\b\b\u001aA\u0012L\\A\u000f[\tM\u000e\b\u001fM\u000e\\\u0015N\u0015K\u001d\\\u0019\b\u001aG\u000e\b\u001fM\u000e\\\u0015N\u0015K\u001d\\\u0019\b\u0015F\\K\u0019Z\bA\u001aA\u001fI\bA\u0013F\\X\u001d\\\u0014\u0006"
               ),
               sprlhix
            );
         }

         if (hashset.isEmpty()) {
            throw new sprlhi(
               sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "/\fA\n\u0012\u0010\u0014\u0006\u0013C\u0002\u0006\u0013\u0017\b\u0005\b\u0000\u0000\u0017\u0004C\u0007\f\u0013C\u0002\u0006\u0013\u0017\b\u0005\b\u0000\u0000\u0017\u0004C\b\rA\u0000\u0004\u0011\u0015\n\u0007\n\u0002\u0002\u0015\n\u000e\rA\u0013\u0000\u0017\tC\u0007\f\u0014\r\u0005M"
               )
            );
         }

         Iterator iterator = hashset.iterator();

         while (iterator.hasNext() && certpathbuilderresult == null) {
            X509Certificate x509certificate1 = (X509Certificate)iterator.next();
            certpathbuilderresult = this.spr_u2547__u233C_/* $VF was: spr╇⌼ */(x509certificate1, sprivj, list);
         }
      } catch (sprlhi sprlhi) {
         this.spr_u203C_ = sprlhi;
      }

      if (certpathbuilderresult == null) {
         list.remove(x509certificate);
      }

      return certpathbuilderresult;
   }

   public spryrh(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public CertPathBuilderResult engineBuild(CertPathParameters certpathparameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
      sprivj sprivj;
      if (certpathparameters instanceof PKIXBuilderParameters) {
         sprmdk sprmdk = new sprmdk((PKIXBuilderParameters)certpathparameters);
         spritj spritj;
         if (!(certpathparameters instanceof sprpre)) {
            spritj = new spritj((PKIXBuilderParameters)certpathparameters);
         } else {
            sprnve sprnve;
            Iterator iterator;
            for (Iterator iterator3 = iterator = (sprnve = (sprnve)certpathparameters).spr_u250C__u2021_/* $VF was: spr┌‡ */().iterator();
               iterator3.hasNext();
               iterator3 = iterator
            ) {
               sprmdk.spr_u2521__u2440_/* $VF was: spr┡⑀ */((sprgv)iterator.next());
            }

            spritj spritjx;
            (spritjx = new spritj(sprmdk.spr_u2535__u2013_/* $VF was: spr┵– */())).spr_u2155__u2440_/* $VF was: spr⅕⑀ */(sprnve.spr_u21A1__u201D_/* $VF was: spr↡” */());
            spritj = spritjx;
            spritjx.spr_u2593__u201D_/* $VF was: spr▓” */(sprnve.spr_u2582__u201D_/* $VF was: spr▂” */());
         }

         sprivj = spritj.spr_u2535__u2013_/* $VF was: spr┵– */();
      } else {
         if (!(certpathparameters instanceof sprivj)) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",I\u000eI\u0011M\bM\u000e[\\E\t[\b\b\u001eM\\I\u0012\b\u0015F\u000f\\\u001dF\u001fM\\G\u001a\b"))
                  .append(PKIXBuilderParameters.class.getName())
                  .append(sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\f\u0013C"))
                  .append(sprivj.class.getName())
                  .append(".")
                  .toString()
            );
         }

         sprivj = (sprivj)certpathparameters;
      }

      ArrayList arraylist = new ArrayList();
      Collection collection = sprgai.spr_u215D__u233C_/* $VF was: spr⅝⌼ */(sprivj);
      CertPathBuilderResult certpathbuilderresult = null;

      Iterator iterator1;
      for (Iterator iterator2 = iterator1 = collection.iterator(); iterator2.hasNext() && certpathbuilderresult == null; iterator2 = iterator1) {
         X509Certificate x509certificate = (X509Certificate)iterator1.next();
         certpathbuilderresult = this.spr_u2547__u233C_/* $VF was: spr╇⌼ */(x509certificate, sprivj, arraylist);
      }

      if (certpathbuilderresult == null && this.spr_u203C_ != null) {
         if (this.spr_u203C_ instanceof sprlhi) {
            throw new CertPathBuilderException(this.spr_u203C_.getMessage(), this.spr_u203C_.getCause());
         } else {
            throw new CertPathBuilderException(
               sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ",G\u000f[\u0015J\u0010M\\K\u0019Z\bA\u001aA\u001fI\bM\\K\u0014I\u0015F\\K\u0013]\u0010L\\F\u0013\\\\J\u0019\b\nI\u0010A\u0018I\bM\u0018\u0006"
               ),
               this.spr_u203C_
            );
         }
      } else if (certpathbuilderresult == null && this.spr_u203C_ == null) {
         throw new CertPathBuilderException(
            sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6\u000f\u0002\u0003\u000f\u0004C\u0015\fA\u0005\b\r\u0005C\u0002\u0006\u0013\u0017\b\u0005\b\u0000\u0000\u0017\u0004C\u0002\u000b\u0000\n\u000fM"
            )
         );
      } else {
         return certpathbuilderresult;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1 << 1;
      int i2 = (2 ^ 5) << 4;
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

   public spryrh() {
      this(false);
   }
}
