package com.spire.presentation.packages;

import java.util.Collections;

@sprtea
public class sprpxp {
      public static boolean spr_u2540__u252B_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
      if (!(recoveredValue0 == recoveredValue1)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue2 = 1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
         if (recoveredValue6 >= recoveredValue8) {
            return ((recoveredValue4 & 1) != 0);
         } else {
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue5));
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue5));
            boolean recoveredValue11 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue10));
            int recoveredValue12 = (recoveredValue4 & (recoveredValue11 ? 1 : 0));
            int recoveredValue13 = recoveredValue12;
            if (!(recoveredValue12 != 0)) {
               return ((recoveredValue13 & 1) != 0);
            }
            int recoveredValue14 = recoveredValue5 + (1);
            int recoveredValue15 = (int)(recoveredValue13);
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue14);
            recoveredValue4 = recoveredValue15;
            recoveredValue5 = recoveredValue16;
            recoveredValue6 = recoveredValue17;
            continue looprecoveredValue7;
         }
      }
   }


   public static void spr_u25A2__u2523_/* $VF was: spr▢┣ */(sprwvn sprwvn, int i) {
      if (sprwvn.spr_u232D__u2507_/* $VF was: spr⌭┇ */() < i) {
         sprwvn.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
      }
   }

   public static sprwvn spr_u2540__u2523_/* $VF was: spr╀┣ */(sprww sprww) {
      sprwvn sprwvn = new sprwvn(sprww);
      Collections.reverse(sprwvn);
      return sprwvn;
   }
}
