package com.spire.presentation.packages;

public class sprhrca {
   public static com.spire.presentation.packages.sprvlca spr_u25A2__u2159_(java.lang.Object arg0, int arg1, int arg2) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprrrca recoveredValue1 = new com.spire.presentation.packages.sprrrca((int)(arg1), (int)(arg2));
         return (com.spire.presentation.packages.sprvlca)(recoveredValue1);
      } else {
         if (arg1 < 0) {
            com.spire.presentation.packages.sprrrca recoveredValue3 = new com.spire.presentation.packages.sprrrca((int)(arg1), (int)(arg2));
            return (com.spire.presentation.packages.sprvlca)(recoveredValue3);
         } else {
            if (arg2 >= 0) {
               boolean recoveredValue4 = (arg0 instanceof byte[]);
               if ((recoveredValue4 ? 1 : 0) == 0) {
                  boolean recoveredValue5 = (arg0 instanceof short[]);
                  if ((recoveredValue5 ? 1 : 0) == 0) {
                     boolean recoveredValue6 = (arg0 instanceof int[]);
                     if ((recoveredValue6 ? 1 : 0) == 0) {
                        boolean recoveredValue7 = com.spire.presentation.packages.sprhrca.spr_u257C__u2158_((java.lang.Object)(arg0));
                        if ((recoveredValue7 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprxrca recoveredValue9 = new com.spire.presentation.packages.sprxrca((java.lang.Object)(arg0), (int)(arg1), (int)(arg2));
                           return (com.spire.presentation.packages.sprvlca)(recoveredValue9);
                        } else {
                           com.spire.presentation.packages.sprmoca recoveredValue13 = new com.spire.presentation.packages.sprmoca((long[])(((long[])(((long[])(arg0))))), (int)(arg1), (int)(arg2));
                           return (com.spire.presentation.packages.sprvlca)(recoveredValue13);
                        }
                     } else {
                        com.spire.presentation.packages.sprwrca recoveredValue17 = new com.spire.presentation.packages.sprwrca((int[])(((int[])(((int[])(arg0))))), (int)(arg1), (int)(arg2));
                        return (com.spire.presentation.packages.sprvlca)(recoveredValue17);
                     }
                  } else {
                     com.spire.presentation.packages.sprqsca recoveredValue21 = new com.spire.presentation.packages.sprqsca((short[])(((short[])(((short[])(arg0))))), (int)(arg1), (int)(arg2));
                     return (com.spire.presentation.packages.sprvlca)(recoveredValue21);
                  }
               } else {
                  com.spire.presentation.packages.sprkjca recoveredValue25 = new com.spire.presentation.packages.sprkjca((byte[])(((byte[])(((byte[])(arg0))))), (int)(arg1), (int)(arg2));
                  return (com.spire.presentation.packages.sprvlca)(recoveredValue25);
               }
            } else {
               com.spire.presentation.packages.sprrrca recoveredValue27 = new com.spire.presentation.packages.sprrrca((int)(arg1), (int)(arg2));
               return (com.spire.presentation.packages.sprvlca)(recoveredValue27);
            }
         }
      }
   }

   private static boolean spr_u257C__u2158_(java.lang.Object arg0) {
      if (arg0 != null) {
         try {
            long[] recoveredValue0 = (long[])((java.lang.Object)(arg0));
            long[] recoveredValue1 = (long[])((java.lang.Object)(recoveredValue0));
            long[] recoveredValue2 = recoveredValue1;
            int recoveredValue3 = 1;
            return ((recoveredValue3 & 1) != 0);
         } catch (java.lang.ClassCastException recoveredValue4) {
            int recoveredValue5 = 0;
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
