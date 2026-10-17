package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprqna {
   public static int spr_u258D__u2020_/* $VF was: spr▍† */(SecureRandom securerandom, int i) {
      if ((i & -i) == i) {
         return (int)((long)i * (securerandom.nextInt() >>> 1) >> 31);
      }

      int j;
      int k;
      do {
         k = (j = securerandom.nextInt() >>> 1) % i;
      } while (j - k + (i - 1) < 0);

      return k;
   }
}
