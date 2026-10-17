package com.spire.presentation.packages;

import java.util.ArrayList;

@sprtea
public class sprpro {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 4 << 3 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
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

   public static java.util.ArrayList<java.lang.String> spr_u2444__u251A_(java.lang.String arg0, boolean arg1) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      if ((arg1 ? 1 : 0) == 0) {
         java.lang.String[] recoveredValue3 = com.spire.presentation.packages.sprsyia.spr_u2018__u2326__uFEFF__u2014_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprovja.spr_u3004__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue2), (java.lang.String[])(recoveredValue3));
         return (java.util.ArrayList<java.lang.String>)((java.util.ArrayList)(recoveredValue2));
      } else {
         com.spire.presentation.packages.sprpro.spr_u25A6__u2516_((java.util.ArrayList)(recoveredValue2), (java.lang.String)(arg0));
         return (java.util.ArrayList<java.lang.String>)((java.util.ArrayList)(recoveredValue2));
      }
   }

   private static void spr_u25A6__u2516_(java.util.ArrayList<java.lang.String> arg0, java.lang.String arg1) {
      java.lang.String[] recoveredValue0 = com.spire.presentation.packages.sprsyia.spr_u2018__u2326__uFEFF__u2014_((java.lang.String)(arg1));
      com.spire.presentation.packages.sprovja.spr_u3004__u2444__uFEFF__u2014_((java.util.ArrayList)(arg0), (java.lang.String[])(recoveredValue0));
      java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprsyia.spr_u2444__u2326__uFEFF__u2014_((java.lang.String)(arg1));
      java.lang.String[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue4) {
            return;
         } else {
            java.lang.String recoveredValue9 = recoveredValue2[recoveredValue6];
            java.lang.String recoveredValue10 = recoveredValue9;
            int recoveredValue11 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprpro.spr_u25A6__u2516_((java.util.ArrayList)(arg0), (java.lang.String)(recoveredValue10));
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue11);
            recoveredValue6 = recoveredValue12;
            recoveredValue7 = recoveredValue13;
            continue looprecoveredValue8;
         }
      }
   }
}
