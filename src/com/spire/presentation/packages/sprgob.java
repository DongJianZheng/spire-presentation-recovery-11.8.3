package com.spire.presentation.packages;

import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

public class sprgob {
   public static ECPoint spr_u25D0__u2031_/* $VF was: spr◐‱ */(EllipticCurve ellipticcurve, byte[] abyte) {
      Object object = null;
      int[] aint;
      sprrlb sprrlb = (ellipticcurve.getField() instanceof ECFieldFp
            ? new sprtjb(((ECFieldFp)ellipticcurve.getField()).getP(), ellipticcurve.getA(), ellipticcurve.getB())
            : (
               (aint = ((ECFieldF2m)ellipticcurve.getField()).getMidTermsOfReductionPolynomial()).length == 3
                  ? new sprktb(((ECFieldF2m)ellipticcurve.getField()).getM(), aint[2], aint[1], aint[0], ellipticcurve.getA(), ellipticcurve.getB())
                  : new sprktb(((ECFieldF2m)ellipticcurve.getField()).getM(), aint[0], ellipticcurve.getA(), ellipticcurve.getB())
            ))
         .spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte);
      return new ECPoint(sprrlb.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), sprrlb.spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }
}
