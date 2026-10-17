package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprvfja;
public class sprzmq {
   public static double spr_u2120__u2530_/* $VF was: spr℠┰ */(String s) {
      double d0 = -Double.MAX_VALUE;
      double[] adouble1 = new double[1];
      boolean flag = true;
      adouble1[0] = d0;
      double[] adouble = adouble1;
      sprssja.spr_u258D__u2042__uFEFF__u2014_/* $VF was: spr▍⁂﻿— */(spr_u00A9__u252F_/* $VF was: spr©┯ */(s.toString()), 167, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), adouble);
      return adouble[0];
   }

   public static boolean spr_u2022__u252F_/* $VF was: spr•┯ */(byte[] abyte, int i) {
      if ((char)(abyte[i] & 0xFF) == '-') {
         return i + 1 <= abyte.length - 1 ? spr_u322F__u20E0__u252F_/* $VF was: spr㈯⃠┯ */(abyte[i + 1]) : false;
      } else {
         return spr_u322F__u20E0__u252F_/* $VF was: spr㈯⃠┯ */(abyte[i]);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = 5 << 4 ^ 1;
      int i2 = 4 << 3 ^ 3 ^ 5;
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

   public static String spr_u00A9__u252F_/* $VF was: spr©┯ */(String s) {
      return s.replace(".", sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */())
         .replace(",", sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */().spr_u2156__u322C__u20DD_/* $VF was: spr⅖㈬⃝ */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
   }

   private static /* synthetic */ boolean spr_u322F__u20E0__u252F_(byte testByte) {
        double a = 0.0;
        byte[] byArray = new byte[1];
        byArray[0] = testByte;
        String a2 = sprszca.spr_u2536__u215B_().spr_u2532__u2518_(byArray);
        double[] dArray = new double[1];
        dArray[0] = a;
        double[] a3 = dArray;
        boolean a4 = sprssja.spr_u2339__u203B__uFEFF__u2014_((String)a2, (double[])a3);
        a = a3[0];
        return a4;
    }
}
