package com.spire.presentation.packages;

import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public abstract class sprpfi extends AlgorithmParametersSpi {
   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(
            sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "h\u001cn\u001bd\u000bg\u001a)\u001afNn\u000b}>h\u001ch\u0003l\u001al\u001cZ\u001el\r)\u0003|\u001d}Ng\u0001}Nk\u000b)\u0000|\u0002e"
            )
         );
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   public abstract AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException;

   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }
}
