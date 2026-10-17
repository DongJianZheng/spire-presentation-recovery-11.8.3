package com.spire.presentation.packages;

public class sprqfb {
   public static sprije spr_u252E__u2042_/* $VF was: spr┮⁂ */(sprnld sprnld) {
      int i;
      sprtzd sprtzd;
      if ((i = sprnld.spr_u2447_/* $VF was: spr⑇ */().length * 8) == 128) {
         sprtzd = sprae.spr_u2031_;
      } else if (i == 192) {
         sprtzd = sprae.spr_u2020_;
      } else {
         if (i != 256) {
            throw new IllegalArgumentException(
               sprvye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0014\u0001\u0011\b\u001a\f\u0011M\u0016\b\u0004\u001e\u0014\u0017\u0018M\u0014\u0003].\u001c\u0000\u0018\u0001\u0011\u0004\u001c"
               )
            );
         }

         sprtzd = sprae.spr_u2018_;
      }

      return new sprije(sprtzd);
   }
}
