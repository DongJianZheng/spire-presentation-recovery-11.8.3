package com.spire.presentation.packages;

public class sprfkba {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 1 << 1;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static byte spr_u2530__u322B__u20E1_/* $VF was: spr┰㈫⃡ */(sprmqja sprmqja) {
      return sprmqja.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
   }

   public static byte spr_u25A6__u322B__u20E1_/* $VF was: spr▦㈫⃡ */(sprmqja sprmqja) {
      return sprmqja.spr_u2584__u2020_/* $VF was: spr▄† */();
   }

   public static sprmqja spr_u2446__u25A2_/* $VF was: spr⑆▢ */() {
      return sprmqja.spr_u2446__u25A2_/* $VF was: spr⑆▢ */();
   }

   public static String spr_u3181__u322F__u20E0_/* $VF was: sprㆁ㈯⃠ */(sprmqja sprmqja) {
      return sprmqja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public static boolean spr_u2122__u322F__u20E0_/* $VF was: spr™㈯⃠ */(sprmqja sprmqja) {
      return sprmqja.spr_u2326__u233E__uFEFF__u2014_/* $VF was: spr⌦⌾﻿— */();
   }

   public static boolean spr_u2551__u322B__u20E1_/* $VF was: spr║㈫⃡ */(sprmqja sprmqja) {
      return sprmqja.spr_u250A__u2013_/* $VF was: spr┊– */();
   }

   public static byte spr_u2582__u322B__u20E1_/* $VF was: spr▂㈫⃡ */(sprmqja sprmqja) {
      return sprmqja.spr_u2026__u00A9_/* $VF was: spr…© */();
   }

   public static byte spr_u2540__u322F__u20E0_/* $VF was: spr╀㈯⃠ */(sprmqja sprmqja) {
      return sprmqja.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
   }
}
