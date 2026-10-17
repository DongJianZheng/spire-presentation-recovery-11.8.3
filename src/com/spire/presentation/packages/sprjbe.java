package com.spire.presentation.packages;

public class sprjbe extends sprmhe {
   public static final sprok spr_u2339_ = new sprjbe();

      public boolean spr_u322E__u20DE_(com.spire.presentation.packages.spruhe arg0, com.spire.presentation.packages.spruhe arg1) {
      com.spire.presentation.packages.sprnke[] recoveredValue0 = ((com.spire.presentation.packages.spruhe)(arg0)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprnke[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprnke[] recoveredValue2 = ((com.spire.presentation.packages.spruhe)(arg1)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprnke[] recoveredValue3 = recoveredValue2;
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
            com.spire.presentation.packages.sprnke recoveredValue11 = recoveredValue1[recoveredValue7];
            com.spire.presentation.packages.sprnke recoveredValue12 = recoveredValue3[recoveredValue7];
            boolean recoveredValue13 = ((com.spire.presentation.packages.sprjbe)(this)).spr_u2326__u21C6_((com.spire.presentation.packages.sprnke)(recoveredValue11), (com.spire.presentation.packages.sprnke)(recoveredValue12));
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
