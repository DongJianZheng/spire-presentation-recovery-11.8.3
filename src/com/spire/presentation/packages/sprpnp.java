package com.spire.presentation.packages;

@sprtea
public abstract class sprpnp extends sprhop {
   @sprtea
   public static int spr_u2594__u252A_/* $VF was: spr▔┪ */(byte i, byte j) {
      return (i & 0xFF & 0xFF) << 8 | j & 0xFF & 0xFF;
   }

   @sprtea
   public static int spr_u2550__u252A_/* $VF was: spr═┪ */(int i, int j) {
      int k;
      if (i == 0) {
         j -= 10;
         k = j;
      } else {
         if (i >= 32 && i <= 255 || i == 10) {
            j += 10;
         }

         k = j;
      }

      if (k < 0) {
         boolean flag = false;
         return 0;
      }

      if (j > 100) {
         j = 100;
      }

      return j;
   }
}
