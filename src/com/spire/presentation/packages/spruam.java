package com.spire.presentation.packages;

public class spruam extends sprebm {
   public static final spruu spr_u06E9_ = new spruam();

      public boolean spr_u25D1__u2013_(com.spire.presentation.packages.sprnbm arg0, com.spire.presentation.packages.sprnbm arg1) {
      com.spire.presentation.packages.sprxjm[] recoveredValue0 = ((com.spire.presentation.packages.sprnbm)(arg0)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprxjm[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxjm[] recoveredValue2 = ((com.spire.presentation.packages.sprnbm)(arg1)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprxjm[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = recoveredValue1.length;
      int recoveredValue5 = recoveredValue3.length;
      if (!(recoveredValue4 == recoveredValue5)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = recoveredValue1.length;
         if (recoveredValue8 == recoveredValue10) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprxjm recoveredValue11 = recoveredValue1[recoveredValue7];
            com.spire.presentation.packages.sprxjm recoveredValue12 = recoveredValue3[recoveredValue7];
            boolean recoveredValue13 = ((com.spire.presentation.packages.spruam)(this)).spr_u253C__u2501_((com.spire.presentation.packages.sprxjm)(recoveredValue11), (com.spire.presentation.packages.sprxjm)(recoveredValue12));
            if (!((recoveredValue13 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue14 = recoveredValue7 + (1);
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue7 = recoveredValue15;
            recoveredValue8 = recoveredValue16;
            continue looprecoveredValue9;
         }
      }
   }

}
