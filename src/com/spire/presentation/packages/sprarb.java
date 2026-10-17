package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprarb {
   public static final sprbb spr_u201D_ = new sprytb(BigInteger.valueOf(3L));
   public static final sprbb spr_u2031_ = new sprytb(BigInteger.valueOf(2L));

   public static sprzb spr_u215D__u203C_/* $VF was: spr⅝‼ */(int[] aint) {
      if (aint[0] != 0) {
         throw new IllegalArgumentException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fp4g\"w%k$n#\"6m*{(m+k'n5\"/lfE\u0000*t+fo3q2\".c0gfa)l5v'l2\"2g4o"));
      }

      int i;
      for (int j = i = 1; j < aint.length; j = ++i) {
         if (aint[i] <= aint[i - 1]) {
            throw new IllegalArgumentException(
               sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")O\u0015Y\u0017O\u0014I\u0018LYE\u0001P\u0016N\u001cN\rSYM\fS\r\u0000\u001bEYM\u0016N\rO\u0017I\u001aA\u0015L\u0000\u0000\u0010N\u001aR\u001cA\nI\u0017G"
               )
            );
         }
      }

      return new sprtmb(spr_u2031_, new sprjlb(aint));
   }

   public static sprbb spr_uFE3B__u203C_/* $VF was: spr︻‼ */(BigInteger biginteger) {
      int i = biginteger.bitLength();
      if (biginteger.signum() <= 0 || i < 2) {
         throw new IllegalArgumentException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%%j'p'a2g4k5v/aa\"+w5vf`#\"x?f0"));
      }

      if (i < 3) {
         switch (biginteger.intValue()) {
            case 2:

               return spr_u2031_;
            case 3:
               return spr_u201D_;
         }
      }

      return new sprytb(biginteger);
   }
}
