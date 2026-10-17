package com.spire.presentation.packages;

@sprtea
public class sprlxo {
   public static com.spire.presentation.packages.sprtvp spr_u2587__u2516_(int arg0, int arg1) {
      com.spire.presentation.packages.sprtvp recoveredValue1 = new com.spire.presentation.packages.sprtvp((int)(10));
      com.spire.presentation.packages.sprtvp recoveredValue2 = recoveredValue1;
      int recoveredValue3 = com.spire.presentation.packages.sprlxo.spr_u252B__u251A_((int)(arg1));
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(arg0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = (recoveredValue5 % recoveredValue4);
         ((com.spire.presentation.packages.sprtvp)(recoveredValue2)).spr_u2554__u00B6_((int)(recoveredValue7));
         int recoveredValue8 = (recoveredValue5 / recoveredValue4);
         int recoveredValue9 = recoveredValue8;
         if (recoveredValue8 > 0) {
            int recoveredValue10 = (int)(recoveredValue9);
            recoveredValue5 = recoveredValue10;
            continue looprecoveredValue6;
         } else {
            return (com.spire.presentation.packages.sprtvp)(recoveredValue2);
         }
      }
   }

   private static int spr_u252B__u251A_(int arg0) {
      switch (arg0) {
         case 1: {
         int recoveredValue0 = (int)(10);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 2: default: {
         return (int)(0);
         }
         case 3: {
         return (int)(1000);
         }
         case 4: {
         return (int)(10000);
         }
      }
   }
}
