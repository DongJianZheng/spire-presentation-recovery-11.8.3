package com.spire.presentation.packages;

@sprila
public final class sprraja {
   public static final long spr_u201D_ = Long.MIN_VALUE;
   public static final long spr_u2031_ = Long.MAX_VALUE;

   public static long spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      return sproqda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
   }

   public static int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 11;
   }

   public static int spr_u2550__u21AE__uFEFF__u2014_/* $VF was: spr═↮﻿— */(long i, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Long.class) {
         throw new sprquha(
            sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0010Z\u0017S\u0006\u0010\u001fE\u0001DRR\u0017\u0010\u001dVRD\u000b@\u0017\u0010;^\u0006\u0006F")
         );
      } else {
         long j = sprpkja.spr_u250B__u2018_/* $VF was: spr┋‘ */(object);
         if (i < j) {
            return -1;
         } else {
            return i > j ? 1 : 0;
         }
      }
   }

   public static long spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return sproqda.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static boolean spr_u222D__u215A_/* $VF was: spr∭⅚ */(String s, long[] along) {
      return spr_u222F__u215A_/* $VF was: spr∯⅚ */(s, 7, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */(), along);
   }

   public static long spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return sproqda.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, i);
   }

   public static String spr_u2500__u21AE__uFEFF__u2014_/* $VF was: spr─↮﻿— */(long i, sprcta sprcta) {
      return sprxwda.spr_u2538__u215E_/* $VF was: spr┸⅞ */(null, i, sprcta);
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      return sprxwda.spr_u2538__u215E_/* $VF was: spr┸⅞ */(null, i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static String spr_u215B__u2528_/* $VF was: spr⅛┨ */(long i, String s) {
      return sprxwda.spr_u2538__u215E_/* $VF was: spr┸⅞ */(s, i, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   public static long spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return sproqda.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static String spr_u258C__u21AE__uFEFF__u2014_/* $VF was: spr▌↮﻿— */(long i, String s, sprcta sprcta) {
      return sprxwda.spr_u2538__u215E_/* $VF was: spr┸⅞ */(s, i, sprcta);
   }

   public static boolean spr_u2521__u21AE__uFEFF__u2014_/* $VF was: spr┡↮﻿— */(long i, Object object) {
      return object == null || object.getClass() != Long.class ? false : sprpkja.spr_u250B__u2018_/* $VF was: spr┋‘ */(object) == i;
   }

   public static boolean spr_u25A9__u21AE__uFEFF__u2014_/* $VF was: spr▩↮﻿— */(long i, long j) {
      return i == j;
   }

   public static boolean spr_u222F__u215A_/* $VF was: spr∯⅚ */(String s, int i, sprcta sprcta, long[] along) {
      try {
         along[0] = spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
         return true;
      } catch (sprcqq sprcqq) {
         return false;
      }
   }

   public static int spr_u25A4__u21A0__uFEFF__u2014_/* $VF was: spr▤↠﻿— */(long i) {
      return (int)i ^ (int)(i >> 32);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4 ^ 1;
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

   public static int spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(long i, long j) {
      if (i < j) {
         return -1;
      } else {
         return i > j ? 1 : 0;
      }
   }
}
