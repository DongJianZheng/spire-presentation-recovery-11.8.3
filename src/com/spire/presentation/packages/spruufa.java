package com.spire.presentation.packages;

public class spruufa {
   private static final int spr_u201C_ = 24;
   private static final int spr_u2018_ = sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */().spr_u2447__u2528_/* $VF was: spr⑇┨ */();
   private static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 0;
   private static final int spr_u203C_ = 0;
   private static final int spr_u201D_ = sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */().spr_u2447__u2528_/* $VF was: spr⑇┨ */();
   private static final int spr_u2031_ = 16;

   public static int spr_u2581__u2528_/* $VF was: spr▁┨ */(int i, int j, int k) {
      return spr_u2579__u2527_/* $VF was: spr╹┧ */(255, i, j, k);
   }

   public static int[] spr_u2500__u201D__uFEFF__u2014_/* $VF was: spr─”﻿— */(sprmqja[] asprmqja) {
      if (asprmqja == null) {
         return null;
      }

      int[] aint1 = new int[asprmqja.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         l = asprmqja[i].spr_u2447__u2528_/* $VF was: spr⑇┨ */();
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public static int spr_u2242__u201D__uFEFF__u2014_/* $VF was: spr≂”﻿— */() {
      return spr_u201D_;
   }

   public static int spr_u2551__u201D__uFEFF__u2014_/* $VF was: spr║”﻿— */() {
      return spr_u2018_;
   }

   public static sprmqja[] spr_u252E__u00B6__uFEFF__u2014_/* $VF was: spr┮¶﻿— */(int[] aint) {
      if (aint == null) {
         return null;
      }

      sprmqja[] asprmqja1 = new sprmqja[aint.length];
      boolean flag = true;
      sprmqja[] asprmqja = asprmqja1;

      int i;
      for (int j = i = 0; j < asprmqja.length; j = i) {
         sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(aint[i]).spr_u2046__u233E__uFEFF__u2014_/* $VF was: spr⁆⌾﻿— */(asprmqja[i++]);
      }

      return asprmqja;
   }

   public static int spr_u2579__u2527_/* $VF was: spr╹┧ */(int i, int j, int k, int l) {
      spr_u25A2__u201D__uFEFF__u2014_/* $VF was: spr▢”﻿— */(i, "alpha");
      spr_u25A2__u201D__uFEFF__u2014_/* $VF was: spr▢”﻿— */(j, "red");
      spr_u25A2__u201D__uFEFF__u2014_/* $VF was: spr▢”﻿— */(k, "green");
      spr_u25A2__u201D__uFEFF__u2014_/* $VF was: spr▢”﻿— */(l, "blue");
      return spr_u00A9__u2021__uFEFF__u2014_/* $VF was: spr©‡﻿— */(
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9), 6),
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j, 9), 6),
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(k, 9), 6),
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(l, 9), 6)
      );
   }

   private static void spr_u25A2__u201D__uFEFF__u2014_(int arg0, String arg1) {
      if (arg0 < 0 || arg0 > 255) {
         throw new sprawja(arg1);
      }
   }

   private static int spr_u00A9__u2021__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg0 << 24);
      int recoveredValue1 = (arg1 << 16);
      int recoveredValue2 = (recoveredValue0 | recoveredValue1);
      int recoveredValue3 = (arg2 << 8);
      int recoveredValue4 = (recoveredValue2 | recoveredValue3);
      int recoveredValue5 = (arg3 << 0);
      int recoveredValue6 = (recoveredValue4 | recoveredValue5);
      return (int)(recoveredValue6);
   }
}
