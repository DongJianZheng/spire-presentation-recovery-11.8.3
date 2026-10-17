package com.spire.presentation.packages;

import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public abstract class sprpmc extends AlgorithmParametersSpi {
   public boolean spr_u2520__u2031_/* $VF was: spr┠‱ */(String s) {
      return s == null || s.equals("ASN.1");
   }

   @Override
   public AlgorithmParameterSpec engineGetParameterSpec(Class oclass) throws InvalidParameterSpecException {
      if (oclass == null) {
         throw new NullPointerException(
            sprwfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0001[\u0007\\\rL\u000e]@]\u000f\t\u0007L\u0014y\u0001[\u0001D\u0005]\u0005[3Y\u0005J@D\u0015Z\u0014\t\u000eF\u0014\t\u0002L@G\u0015E\f"
            )
         );
      } else {
         return this.spr_u2556__u2022_/* $VF was: spr╖• */(oclass);
      }
   }

   public abstract AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException;
}
