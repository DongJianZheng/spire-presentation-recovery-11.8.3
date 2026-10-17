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
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class spryth extends CertPathBuilderSpi {
   private Exception spr_u201D_;
   private final boolean spr_u2031_;

   public spryth() {
      this(false);
   }

   public spryth(boolean i) {
      this.spr_u2031_ = (boolean)i;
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
                  .insert(0, sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,H,W(N(H>\u001a O>NmX(\u001a,TmS#I9[#Y(\u001a\"\\m"))
                  .append(PKIXBuilderParameters.class.getName())
                  .append(sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("1ac."))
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

      if (certpathbuilderresult == null && this.spr_u201D_ != null) {
         if (this.spr_u201D_ instanceof sprlhi) {
            throw new CertPathBuilderException(this.spr_u201D_.getMessage(), this.spr_u201D_.getCause());
         } else {
            throw new CertPathBuilderException(
               sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\"I>S/V(\u001a._?N$\\$Y,N(\u001a.R,S#\u001a.U8V)\u001a#U9\u001a/_mL,V$^,N(^c"), this.spr_u201D_
            );
         }
      } else if (certpathbuilderresult == null && this.spr_u201D_ == null) {
         throw new CertPathBuilderException(sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u007fosbt.ea1hx`u.rkczxhxmpzt.rfpg\u007f "));
      } else {
         return certpathbuilderresult;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 4;
      int l1 = 5 << 4 ^ 2 << 1;
      int i2 = 2 << 3 ^ 1;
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

      spranj spranj;
      sprpsh sprpshx;
      try {
         spranj = new spranj();
         sprpshx = new sprpsh(this.spr_u2031_);
      } catch (Exception exception2) {
         throw new RuntimeException(sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bB._=N$U#\u001a.H([9S#]mI8J=U?NmY![>I(Ic"));
      }

      X509Certificate x509certificate2 = x509certificate;

      try {
         if (sprgai.spr_u2514__u233E_/* $VF was: spr└⌾ */(
            x509certificate2, sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u252B__u2440_/* $VF was: spr┫⑀ */(), sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2031__u2440_/* $VF was: spr‱⑀ */()
         )) {
            CertPath certpath = null;
            PKIXCertPathValidatorResult pkixcertpathvalidatorresult = null;

            try {
               certpath = spranj.engineGenerateCertPath(list);
            } catch (Exception exception1) {
               throw new sprlhi(sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rkczxhxmpzxa\u007f.aoef1m~{}j1`~z1lt.ra\u007f}e|dmeku.w|~c1mt|egwgroek1bx}e "), exception1);
            }

            try {
               pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)sprpshx.engineValidate(certpath, sprivj);
            } catch (Exception exception) {
               throw new sprlhi(sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y(H9S+S.[9S\"TmJ,N%\u001a.U8V)\u001a#U9\u001a/_mL,V$^,N(^c"), exception);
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
               sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("@~.pjugeg~`pb1V?;!71}eackb.ro\u007f.sk1oujtj1hca|.rkczxhxmpzt.}aroeg~`b "), certificateparsingexception
            );
         }

         HashSet hashset = new HashSet();

         try {
            hashset.addAll(sprgai.spr_u2476__u233E_/* $VF was: spr⑶⌾ */(x509certificate, sprivj.spr_u2022__u2440_/* $VF was: spr•⑀ */().spr_u2592__u2022_/* $VF was: spr▒• */(), arraylist));
         } catch (sprlhi sprlhix) {
            throw new sprlhi(
               sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e[#T\"Nm\\$T)\u001a$I>O(HmY(H9S+S.[9_m\\\"HmY(H9S+S.[9_mS#\u001a._?N$\\$Y,N$U#\u001a=[9Rc"), sprlhix
            );
         }

         if (hashset.isEmpty()) {
            throw new sprlhi(sprvxja.spr_u2156__u201C_/* $VF was: spr⅖“ */("_a1gb}dkc.rkczxhxmpzt.wac.rkczxhxmpzt.x`1mt|egwgroeg~`1~pzy.wad`u "));
         }

         Iterator iterator = hashset.iterator();

         while (iterator.hasNext() && certpathbuilderresult == null) {
            X509Certificate x509certificate1 = (X509Certificate)iterator.next();
            certpathbuilderresult = this.spr_u2547__u233C_/* $VF was: spr╇⌼ */(x509certificate1, sprivj, list);
         }
      } catch (sprlhi sprlhi) {
         this.spr_u201D_ = sprlhi;
      }

      if (certpathbuilderresult == null) {
         list.remove(x509certificate);
      }

      return certpathbuilderresult;
   }
}
