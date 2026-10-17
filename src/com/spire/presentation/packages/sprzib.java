package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidator;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class sprzib extends CertPathBuilderSpi {
   private Exception spr_u2031_;

   public CertPathBuilderResult spr_u2587__u2030_/* $VF was: spr▇‰ */(X509Certificate x509certificate, sprfua sprfua, List list) {
      if (list.contains(x509certificate)) {
         return null;
      }

      if (sprfua.spr_u21A1__u201D_/* $VF was: spr↡” */().contains(x509certificate)) {
         return null;
      }

      if (sprfua.spr_u2582__u201D_/* $VF was: spr▂” */() != -1 && list.size() - 1 > sprfua.spr_u2582__u201D_/* $VF was: spr▂” */()) {
         return null;
      }

      list.add(x509certificate);
      CertPathBuilderResult certpathbuilderresult = null;

      CertificateFactory certificatefactory;
      CertPathValidator certpathvalidator;
      try {
         certificatefactory = CertificateFactory.getInstance(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("bU\u000fK\u0003"), "BC");
         certpathvalidator = CertPathValidator.getInstance(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("zDcW"), "BC");
      } catch (Exception exception2) {
         throw new RuntimeException(
            sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0003Y\u001eJ\u000fS\u0014T[Y\t_\u001aN\u0012T\u001c\u001a\bO\u000bJ\u0014H\u000f\u001a\u0018V\u001aI\b_\b\u0014"
            )
         );
      }

      X509Certificate x509certificate2 = x509certificate;

      try {
         if (sprmqa.spr_u2546__u201C_/* $VF was: spr╆“ */(x509certificate2, sprfua.getTrustAnchors(), sprfua.getSigProvider()) != null) {
            CertPath certpath = null;
            PKIXCertPathValidatorResult pkixcertpathvalidatorresult = null;

            try {
               certpath = certificatefactory.generateCertPath(list);
            } catch (Exception exception1) {
               throw new sprakb(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ijX{CiClK{C`D/Zn^g\nlEzFk\naE{\nmO/I`D|^}_l^jN/L}Eb\nlO}^fLfIn^j\ncC|^!"), exception1);
            }

            CertPathValidator certpathvalidator1 = certpathvalidator;

            try {
               pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)certpathvalidator1.validate(certpath, sprfua);
            } catch (Exception exception) {
               throw new sprakb(
                  sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "8_\tN\u0012\\\u0012Y\u001aN\u0012U\u0015\u001a\u000b[\u000fR[Y\u0014O\u0017^[T\u0014N[X\u001e\u001a\r[\u0017S\u001f[\u000f_\u001f\u0014"
                  ),
                  exception
               );
            }

            return new PKIXCertPathBuilderResult(
               certpath, pkixcertpathvalidatorresult.getTrustAnchor(), pkixcertpathvalidatorresult.getPolicyTree(), pkixcertpathvalidatorresult.getPublicKey()
            );
         }

         try {
            sprmqa.spr_u2507__u201C_/* $VF was: spr┇“ */(x509certificate, sprfua);
         } catch (CertificateParsingException certificateparsingexception) {
            throw new sprakb(
               sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("d`\nnNkC{C`D{Kc\nW\u0004:\u001a6\n|^`XjY/InD/Hj\nnNkOk\niX`G/IjX{CiClK{O/F`In^fEaY!"),
               certificateparsingexception
            );
         }

         HashSet hashset = new HashSet();

         try {
            hashset.addAll(sprmqa.spr_u2019__u201D_/* $VF was: spr’” */(x509certificate, sprfua));
         } catch (sprakb sprakbx) {
            throw new sprakb(
               sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "y\u001aT\u0015U\u000f\u001a\u001dS\u0015^[S\bI\u000e_\t\u001a\u0018_\tN\u0012\\\u0012Y\u001aN\u001e\u001a\u001dU\t\u001a\u0018_\tN\u0012\\\u0012Y\u001aN\u001e\u001a\u0012T[Y\u001eH\u000fS\u001dS\u0018[\u000fS\u0014T[J\u001aN\u0013\u0014"
               ),
               sprakbx
            );
         }

         if (hashset.isEmpty()) {
            throw new sprakb(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("d`\nfY|_jX/IjX{CiClK{O/L`X/IjX{CiClK{O/Ca\nlO}^fLfIn^fEa\n\u007fK{B/L`_aN!"));
         }

         Iterator iterator = hashset.iterator();

         while (iterator.hasNext() && certpathbuilderresult == null) {
            X509Certificate x509certificate1 = (X509Certificate)iterator.next();
            certpathbuilderresult = this.spr_u2587__u2030_/* $VF was: spr▇‰ */(x509certificate1, sprfua, list);
         }
      } catch (sprakb sprakb) {
         this.spr_u2031_ = sprakb;
      }

      if (certpathbuilderresult == null) {
         list.remove(x509certificate);
      }

      return certpathbuilderresult;
   }

   @Override
   public CertPathBuilderResult engineBuild(CertPathParameters certpathparameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
      if (!(certpathparameters instanceof PKIXBuilderParameters) && !(certpathparameters instanceof sprfua)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0, sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("+[\t[\u0016_\u000f_\tI[W\u000eI\u000f\u001a\u0019_[[\u0015\u001a\u0012T\bN\u001aT\u0018_[U\u001d\u001a")
               )
               .append(PKIXBuilderParameters.class.getName())
               .append(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n`X/"))
               .append(sprfua.class.getName())
               .append(".")
               .toString()
         );
      }

      sprfua sprfua = null;
      if (certpathparameters instanceof sprfua) {
         sprfua = (sprfua)certpathparameters;
      } else {
         sprfua = (sprfua)sprfua.spr_u21C7__u201D_/* $VF was: spr⇇” */((PKIXBuilderParameters)certpathparameters);
      }

      ArrayList arraylist = new ArrayList();
      sprb sprb;
      if (!((sprb = sprfua.spr_u2515__u201D_/* $VF was: spr┕” */()) instanceof sprgma)) {
         throw new CertPathBuilderException(
            new StringBuilder()
               .insert(
                  0,
                  sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "n\u001aH\u001c_\u000fy\u0014T\bN\t[\u0012T\u000fI[W\u000eI\u000f\u001a\u0019_[[\u0015\u001a\u0012T\bN\u001aT\u0018_[U\u001d\u001a"
                  )
               )
               .append(sprgma.class.getName())
               .append(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/L`X/"))
               .append(this.getClass().getName())
               .append(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0018V\u001aI\b\u0014"))
               .toString()
         );
      }

      Collection collection;
      try {
         (collection = sprmqa.spr_u2579__u2019_/* $VF was: spr╹’ */((sprgma)sprb, sprfua.spr_u25A5__u201D_/* $VF was: spr▥” */()))
            .addAll(sprmqa.spr_u2579__u2019_/* $VF was: spr╹’ */((sprgma)sprb, sprfua.getCertStores()));
      } catch (sprakb sprakb) {
         throw new sprmsb(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("JX}E}\niCaNfDh\n{K}Mj^/IjX{CiClK{O!"), sprakb);
      }

      if (collection.isEmpty()) {
         throw new CertPathBuilderException(
            sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "t\u0014\u001a\u0018_\tN\u0012\\\u0012Y\u001aN\u001e\u001a\u001dU\u000eT\u001f\u001a\u0016[\u000fY\u0013S\u0015][N\u001aH\u001c_\u000fy\u0014T\u000fH\u001aS\u0015N\b\u0014"
            )
         );
      }

      CertPathBuilderResult certpathbuilderresult = null;

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext() && certpathbuilderresult == null; iterator1 = iterator) {
         X509Certificate x509certificate = (X509Certificate)iterator.next();
         certpathbuilderresult = this.spr_u2587__u2030_/* $VF was: spr▇‰ */(x509certificate, sprfua, arraylist);
      }

      if (certpathbuilderresult == null && this.spr_u2031_ != null) {
         if (this.spr_u2031_ instanceof sprakb) {
            throw new CertPathBuilderException(this.spr_u2031_.getMessage(), this.spr_u2031_.getCause());
         } else {
            throw new CertPathBuilderException(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z`Y|CmFj\nlO}^fLfIn^j\nlBnCa\nlEzFk\naE{\nmO/\\nFfNn^jN!"), this.spr_u2031_);
         }
      } else if (certpathbuilderresult == null && this.spr_u2031_ == null) {
         throw new CertPathBuilderException(
            sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "o\u0015[\u0019V\u001e\u001a\u000fU[\\\u0012T\u001f\u001a\u0018_\tN\u0012\\\u0012Y\u001aN\u001e\u001a\u0018R\u001aS\u0015\u0014"
            )
         );
      } else {
         return certpathbuilderresult;
      }
   }
}
