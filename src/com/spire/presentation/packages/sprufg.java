package com.spire.presentation.packages;

public class sprufg {
   public static sprddm spr_u215E__u2326_/* $VF was: spr⅞⌦ */(sprtpk sprtpk) {
      int i;
      sprlem sprlem;
      if ((i = sprtpk.spr_u2447_/* $VF was: spr⑇ */().length * 8) == 128) {
         sprlem = sprwr.spr_u250B_;
      } else if (i == 192) {
         sprlem = sprwr.spr_u224C_;
      } else {
         if (i != 256) {
            throw new IllegalArgumentException(sprqvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f#\t*\u0002.\to\u000e*\u001c<\f5\u0000o\f!E\u000e \u001c"));
         }

         sprlem = sprwr.spr_u201D_;
      }

      return new sprddm(sprlem);
   }
}
