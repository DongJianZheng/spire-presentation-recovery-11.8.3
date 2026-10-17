package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.X509Certificate;
import java.util.Date;

public class sprcqb extends CertPathValidatorSpi {
   @Override
   public CertPathValidatorResult engineValidate(CertPath certpath, CertPathParameters certpathparameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
      if (!(certpathparameters instanceof sprlsa)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0006U\u0006J\u0002S\u0002U\u0014\u0007\nR\u0014SGE\u0002\u0007\u0006\u0007"))
               .append(sprlsa.class.getName())
               .append(sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0004S\u001eI\fS\u000eXC"))
               .toString()
         );
      }

      sprlsa sprlsa;
      sprb sprb;
      if (!((sprb = (sprlsa = (sprlsa)certpathparameters).spr_u2515__u201D_/* $VF was: spr┕” */()) instanceof sprkna)) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "s\u0006U\u0000B\u0013d\bI\u0014S\u0015F\u000eI\u0013TGJ\u0012T\u0013\u0007\u0005BGF\t\u0007\u000eI\u0014S\u0006I\u0004BGH\u0001\u0007"
                  )
               )
               .append(sprkna.class.getName())
               .append(sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */("M[\u0002OM"))
               .append(this.getClass().getName())
               .append(sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0004K\u0006T\u0014\t"))
               .toString()
         );
      }

      sprz sprz;
      CertPath certpath1 = sproqb.spr_u250C__u2031_/* $VF was: spr┌‱ */(sprz = ((sprkna)sprb).spr_u2582__u201C_/* $VF was: spr▂“ */(), sprlsa);
      CertPathValidatorResult certpathvalidatorresult = sproqb.spr_u246B__u2030_/* $VF was: spr⑫‰ */(certpath, sprlsa);
      X509Certificate x509certificate = (X509Certificate)certpath.getCertificates().get(0);
      sproqb.spr_u251D__u2031_/* $VF was: spr┝‱ */(x509certificate, sprlsa);
      sproqb.spr_u222B__u2031_/* $VF was: spr∫‱ */(x509certificate, sprlsa);
      sproqb.spr_u2538__u2030_/* $VF was: spr┸‰ */(sprz, sprlsa);
      sproqb.spr_u250F__u2031_/* $VF was: spr┏‱ */(sprz, certpath, certpath1, sprlsa);
      sproqb.spr_u232D__u2031_/* $VF was: spr⌭‱ */(sprz, sprlsa);
      Date date = null;

      try {
         date = sprmqa.spr_u2587__u2019_/* $VF was: spr▇’ */(sprlsa, null, -1);
      } catch (sprakb sprakb) {
         throw new sprgmb(
            sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".R\u0018Q\t\u001d\u0003R\u0019\u001d\nX\u0019\u001d\u001b\\\u0001T\tT\u0019DMY\fI\b\u001d\u000bO\u0002PM\\\u0019I\u001fT\u000fH\u0019XM^\bO\u0019T\u000bT\u000e\\\u0019XC"
            ),
            sprakb
         );
      }

      sproqb.spr_u2554__u2030_/* $VF was: spr╔‰ */(sprz, sprlsa, x509certificate, date, certpath.getCertificates());
      return certpathvalidatorresult;
   }
}
