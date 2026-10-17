package com.spire.presentation.packages;

import java.util.Comparator;

@sprtea
public class sprtip implements Comparator {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = 3 ^ 5;
      int i2 = 3 << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public int compare(java.lang.Object arg0, java.lang.Object arg1) {
      java.lang.String recoveredValue0 = (java.lang.String)(arg0);
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = (java.lang.String)(arg1);
      java.lang.String recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.lang.String)(recoveredValue1)).length();
      int recoveredValue5 = ((java.lang.String)(recoveredValue3)).length();
      int recoveredValue6 = com.spire.presentation.packages.sprmija.spr_u215D__u21C7__uFEFF__u2014_((int)(recoveredValue4), (int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 != 0) {
         return (int)(recoveredValue7);
      } else {
         int recoveredValue8 = com.spire.presentation.packages.sprtip.spr_u222B__u2527_((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue3));
         int recoveredValue9 = recoveredValue8;
         return (int)(recoveredValue9);
      }
   }

   private static int spr_u222B__u2527_(java.lang.String arg0, java.lang.String arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.lang.String)(arg1)).length();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue1), (int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue5);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = recoveredValue7 + (-1);
         if (recoveredValue9 == 0) {
            int recoveredValue12 = (recoveredValue1 - recoveredValue3);
            return (int)(recoveredValue12);
         } else {
            char recoveredValue13 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue8));
            char recoveredValue14 = com.spire.presentation.packages.sprznp.spr_u2584__u252A_((char)(recoveredValue13));
            char recoveredValue15 = recoveredValue14;
            char recoveredValue16 = ((java.lang.String)(arg1)).charAt((int)(recoveredValue8));
            char recoveredValue17 = com.spire.presentation.packages.sprznp.spr_u2584__u252A_((char)(recoveredValue16));
            char recoveredValue18 = recoveredValue17;
            if (recoveredValue15 == recoveredValue18) {
               int recoveredValue19 = recoveredValue8 + (1);
               int recoveredValue20 = (int)(recoveredValue11);
               int recoveredValue21 = (int)(recoveredValue19);
               int recoveredValue22 = (int)(recoveredValue11);
               recoveredValue7 = recoveredValue20;
               recoveredValue8 = recoveredValue21;
               recoveredValue9 = recoveredValue22;
               continue looprecoveredValue10;
            } else {
               int recoveredValue23 = (recoveredValue15 - recoveredValue18);
               return (int)(recoveredValue23);
            }
         }
      }
   }
}
