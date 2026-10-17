package com.spire.presentation.packages;

public class sprwfg {
   public static sprddm spr_u215E__u2326_/* $VF was: spr⅞⌦ */(sprtpk sprtpk) {
      int i;
      sprlem sprlem;
      if ((i = sprtpk.spr_u2447_/* $VF was: spr⑇ */().length * 8) == 128) {
         sprlem = sprsx.spr_u2018_;
      } else if (i == 192) {
         sprlem = sprsx.spr_u2020_;
      } else {
         if (i != 256) {
            throw new IllegalArgumentException(
               spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0006(\u000f#\u000b(J/\u000f=\u0019-\u0010!J-\u0004d)%\u0007!\u0006(\u0003%")
            );
         }

         sprlem = sprsx.spr_u201D_;
      }

      return new sprddm(sprlem);
   }
}
