package com.spire.presentation.packages;

import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

public class sprhbi {
   public static ECPoint spr_u25D0__u2031_/* $VF was: spr◐‱ */(EllipticCurve ellipticcurve, byte[] abyte) {
      Object object = null;
      int[] aint;
      return sprnlj.spr_u252E__u233E_/* $VF was: spr┮⌾ */(
         (ellipticcurve.getField() instanceof ECFieldFp
               ? new sprvth(((ECFieldFp)ellipticcurve.getField()).getP(), ellipticcurve.getA(), ellipticcurve.getB(), null, null)
               : (
                  (aint = ((ECFieldF2m)ellipticcurve.getField()).getMidTermsOfReductionPolynomial()).length == 3
                     ? new sprgoh(
                        ((ECFieldF2m)ellipticcurve.getField()).getM(), aint[2], aint[1], aint[0], ellipticcurve.getA(), ellipticcurve.getB(), null, null
                     )
                     : new sprgoh(((ECFieldF2m)ellipticcurve.getField()).getM(), aint[0], ellipticcurve.getA(), ellipticcurve.getB(), null, null)
               ))
            .spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte)
      );
   }
}
