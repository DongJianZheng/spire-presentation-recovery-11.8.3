package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprrhh {
   public static final sprjd spr_u201D_ = new sprbdh(BigInteger.valueOf(3L));
   public static final sprjd spr_u2031_ = new sprbdh(BigInteger.valueOf(2L));

   public static sprik spr_u215D__u203C_/* $VF was: spr⅝‼ */(int[] aint) {
      if (aint[0] != 0) {
         throw new IllegalArgumentException(sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Gu|bjrmnlkk'~hb~`hcnok}'gi.@H/<..j{tz'ffxb.dai}soiz'zb|j"));
      }

      int i;
      for (int j = i = 1; j < aint.length; j = ++i) {
         if (aint[i] <= aint[i - 1]) {
            throw new IllegalArgumentException(spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V?@=V>P2Us\\+I<W6W'JsT&J'\u00191\\sT<W<M<W:Z2U?@sP=Z!\\2J:W4"));
         }
      }

      return new sprskh(spr_u2031_, new sprohh(aint));
   }

   public static sprjd spr_uFE3B__u203C_/* $VF was: spr︻‼ */(BigInteger biginteger) {
      int i = biginteger.bitLength();
      if (biginteger.signum() <= 0 || i < 2) {
         throw new IllegalArgumentException(sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */(" moouodzb|n}sgd)'cr}s.ek'0:.5"));
      }

      if (i < 3) {
         switch (sprhdf.spr_u253C__u222C_/* $VF was: spr┼∬ */(biginteger)) {
            case 2:

               return spr_u2031_;
            case 3:
               return spr_u201D_;
         }
      }

      return new sprbdh(biginteger);
   }
}
