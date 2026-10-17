package com.spire.presentation.packages;

public final class sprtdq {
   private static final int spr_u2031_ = spr_u2557__u2532_/* $VF was: spr╗┲ */();

   public static boolean spr_u233B__u2531_/* $VF was: spr⌻┱ */() {
      return spr_u2031_ >= 9;
   }

   public static int spr_u3180__u2532_(java.lang.String arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtdq.spr_u2021__u2532_((java.lang.String)(arg0));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != -1) {
         if (recoveredValue1 != -1) {
            return (int)(recoveredValue1);
         } else {
            return (int)(6);
         }
      } else {
         int recoveredValue2 = com.spire.presentation.packages.sprtdq.spr_u25A8__u2532_((java.lang.String)(arg0));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue3 != -1) {
            return (int)(recoveredValue3);
         } else {
            return (int)(6);
         }
      }
   }

   public static int spr_u2042__u2531_/* $VF was: spr⁂┱ */() {
      return spr_u2031_;
   }

   private static int spr_u2557__u2532_() {
      java.lang.String recoveredValue0 = "\u0007m\u001bmCz\b~\u001ee\u0002b";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprnkr.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = java.lang.System.getProperty((java.lang.String)(recoveredValue1));
      int recoveredValue3 = com.spire.presentation.packages.sprtdq.spr_u3180__u2532_((java.lang.String)(recoveredValue2));
      return (int)(recoveredValue3);
   }

   private static int spr_u25A8__u2532_(java.lang.String arg0) {
      try {
         java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue2 = recoveredValue1;
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = ((java.lang.String)(arg0)).length();
            if (recoveredValue5 >= recoveredValue7) {
               java.lang.String recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
               int recoveredValue9 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue8));
               return (int)(recoveredValue9);
            } else {
               char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
               char recoveredValue11 = recoveredValue10;
               boolean recoveredValue12 = java.lang.Character.isDigit((char)(recoveredValue10));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                  int recoveredValue14 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue13));
                  return (int)(recoveredValue14);
               } else {
                  int recoveredValue15 = recoveredValue4 + (1);
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue2)).append((char)(recoveredValue11));
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue4 = recoveredValue17;
                  recoveredValue5 = recoveredValue18;
                  continue looprecoveredValue6;
               }
            }
         }
      } catch (java.lang.NumberFormatException recoveredValue19) {
         return (int)(-1);
      }
   }

   private static int spr_u2021__u2532_(java.lang.String arg0) {
      try {
         java.lang.String recoveredValue0 = "'\u001e#m";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprdhea.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         java.lang.String[] recoveredValue2 = ((java.lang.String)(arg0)).split((java.lang.String)(recoveredValue1));
         java.lang.String[] recoveredValue3 = recoveredValue2;
         java.lang.String recoveredValue4 = recoveredValue2[0];
         int recoveredValue5 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue4));
         int recoveredValue6 = recoveredValue5;
         if (recoveredValue5 != 1) {
            return (int)(recoveredValue6);
         } else {
            int recoveredValue7 = recoveredValue3.length;
            if (!(recoveredValue7 <= 1)) {
               java.lang.String recoveredValue8 = recoveredValue3[1];
               int recoveredValue9 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue8));
               return (int)(recoveredValue9);
            }
            return (int)(recoveredValue6);
         }
      } catch (java.lang.NumberFormatException recoveredValue10) {
         return (int)(-1);
      }
   }
}
