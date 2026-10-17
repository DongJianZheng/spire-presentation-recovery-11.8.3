package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgmg;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtea;
@sprtea
public class sprbrp {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ (2 ^ 5) << 1;
      int k1 = 5 << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public static Object spr_u2159__u2523_/* $VF was: spr⅙┣ */(sprmy sprmy, Object object) {
      return object == null ? null : sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(object);
   }

   @sprtea
   public static Object spr_u2507__u2523_/* $VF was: spr┇┣ */(sprmy sprmy, Object object) {
      return spr_u322B__u20E1__u2523_/* $VF was: spr㈫⃡┣ */(sprmy, object, null);
   }

   @sprtea
   public static Object spr_u322B__u20E1__u2523_/* $VF was: spr㈫⃡┣ */(sprmy sprmy, Object object, Object object1) {
      Object object2;
      if (object != null && (object2 = sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(object)) != null) {
         return object2;
      }

      if (object1 != null) {
         return object1;
      }

      String s = sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("g:J5K/\u00048K5R>V/\u0004|_kY|\n");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = object;
      throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
   }

      public static void spr_u2509__u2523_(java.lang.Object[] arg0, com.spire.presentation.packages.sprmy arg1, com.spire.presentation.packages.sprmy arg2) {
      com.spire.presentation.packages.sprbrp.spr_u2515__u252B_((java.lang.Object[])(arg0), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.sprmy)(arg2), (boolean)(((1 & 1) != 0)));
      return;
   }


   @sprtea
   public static Object spr_u244A__u252B_/* $VF was: spr⑊┫ */(sprmy sprmy, String s, Object object) {
      return spr_u322B__u20E1__u2523_/* $VF was: spr㈫⃡┣ */(sprmy, s.toLowerCase(), object);
   }

      public static void spr_u251A__u252B_(java.lang.Object[] arg0, com.spire.presentation.packages.sprmy arg1, com.spire.presentation.packages.sprmy arg2) {
      com.spire.presentation.packages.sprbrp.spr_u2515__u252B_((java.lang.Object[])(arg0), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.sprmy)(arg2), (boolean)(((0 & 1) != 0)));
      return;
   }


   private static /* synthetic */ void spr_u2515__u252B_(Object[] arg0, sprmy arg1, sprmy arg2, boolean arg3) {
        int n;
        int n2 = arg0.length / 2;
        int n3 = n = 0;
        while (n3 < n2) {
            try {
                Object object = arg0[n * 2];
                if (arg3 && object instanceof String) {
                    object = ((String)object).toLowerCase();
                }
                arg1.spr_u2545__u00AC_(object, arg0[n * 2 + 1]);
                if (arg2 != null) {
                    arg2.spr_u2545__u00AC_(arg0[n * 2 + 1], arg0[n * 2]);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            n3 = ++n;
        }
        return;
    }
}
