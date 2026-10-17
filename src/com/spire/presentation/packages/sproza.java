package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.PSource.PSpecified;

public class sproza {
   public sprije spr_u2544__u2042_/* $VF was: spr╄⁂ */(sprtzd sprtzd, AlgorithmParameters algorithmparameters) throws InvalidAlgorithmParameterException {
      try {
         sprvva sprvva = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded());
         return new sprije(sprtzd, sprvva);
      } catch (IOException ioexception) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("vqb}oz#kl?fq`pgz#obmbrfkfmp?l}iz`k9?")).append(ioexception.getMessage()).toString()
         );
      }
   }

   public sprije spr_u2581__u2042_/* $VF was: spr▁⁂ */(sprtzd sprtzd, AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof OAEPParameterSpec) {
         if (algorithmparameterspec.equals(OAEPParameterSpec.DEFAULT)) {
            return new sprije(sprtzd, new sprmge(sprmge.spr_u201D_, sprmge.spr_u2031_, sprmge.spr_u2026_));
         }

         OAEPParameterSpec oaepparameterspec;
         OAEPParameterSpec oaepparameterspec1 = oaepparameterspec = (OAEPParameterSpec)algorithmparameterspec;
         PSource psource = oaepparameterspec1.getPSource();
         if (!oaepparameterspec1.getMGFAlgorithm().equals(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u001d\u0004\nH"))
                  .append(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())
                  .append(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("#rblh?dzmzq~wpq?pjsolmwzg1"))
                  .toString()
            );
         }

         sprije sprijex = new sprggb().spr_u2524_/* $VF was: spr┤ */(oaepparameterspec.getDigestAlgorithm());
         sprije sprijex__local44_17 = new sprggb().spr_u2524_/* $VF was: spr┤ */(((MGF1ParameterSpec)oaepparameterspec.getMGFParameters()).getDigestAlgorithm());
         return new sprije(sprtzd, new sprmge(sprijex__local44_17, new sprije(sprm.spr_u2521_, sprijex__local44_17), new sprije(sprm.spr_u222E_, new sprlqe(((PSpecified)psource).getValue()))));
      } else {
         throw new InvalidAlgorithmParameterException(
            sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0006\u0006\u0018\u0006\u001c\u001f\u001dH\u0003\t\u0001\t\u001e\r\u0007\r\u0001H\u0000\u0018\u0016\u000bS\u0018\u0012\u001b\u0000\r\u0017F"
            )
         );
      }
   }
}
