package com.spire.presentation.packages;

public class sprceea {
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 256;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 32;
   public static final int spr_u2020_ = 128;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 64;
   public static final int spr_u201D_ = 16;
   public static final int spr_u2031_ = 1;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = 5 << 4 ^ 3;
      int i2 = 2 << 3 ^ 2 ^ 5;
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

   public static spruja spr_u2584__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▄﻿—﻿— */(int i, sprndea sprndea) {
      return new sprphea(sprndea, i);
   }

   public static boolean spr_u2526__u233B_(int arg0, int arg1) {
      return spr_u258C__u2013__uFEFF__u2014_(arg0, arg1);
   }


    private static  boolean spr_u258C__u2013__uFEFF__u2014_(int arg0, int arg1) {
        return (arg0 & arg1) != 0;
    }
}
