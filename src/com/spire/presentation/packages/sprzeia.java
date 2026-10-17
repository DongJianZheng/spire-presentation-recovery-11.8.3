package com.spire.presentation.packages;


import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprraia;
public class sprzeia {
   public static final boolean spr_u2031_ = !sprzeia.class.desiredAssertionStatus();

   public static final int spr_u201D_ = 8192;

   public static String spr_u2585__u2242__uFEFF__u2014_/* $VF was: spr▅≂﻿— */(long i, int j, int k, char l) {
      if (!spr_u2031_ && k <= 0) {
         throw new AssertionError();
      } else {
         return spr_u224C__u2242__uFEFF__u2014_/* $VF was: spr≌≂﻿— */(Long.toString(i, j), k, (char)l);
      }
   }

   public static int spr_u2019__u2243__uFEFF__u2014_/* $VF was: spr’≃﻿— */(String s, int i, int j, int[] aint) {
      if (s == null) {
         throw new sprkyja("s");
      }

      int k = aint[0];
      int l;
      String s1;
      if (j == 8192) {
         s1 = s;
         l = spr_u203B__u2242__uFEFF__u2014_/* $VF was: spr※≂﻿— */(s, i, k);
      } else {
         s1 = s;
         l = s.length();
      }

      s1 = s1.substring(k, l);
      aint[0] = l;
      return Integer.parseInt(s1, i);
   }

   public static int spr_u2515__u2242__uFEFF__u2014_/* $VF was: spr┕≂﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprkyja("s");
      }

      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = 0;
      int[] aint = aint1;
      return spr_u2019__u2243__uFEFF__u2014_/* $VF was: spr’≃﻿— */(s, i, j, aint);
   }

   public static long spr_u252B__u2242__uFEFF__u2014_/* $VF was: spr┫≂﻿— */(String s, int i, int j, int[] aint) {
      if (s == null) {
         throw new sprkyja("s");
      }

      int k = aint[0];
      int l;
      String s1;
      if (j == 8192) {
         s1 = s;
         l = spr_u203B__u2242__uFEFF__u2014_/* $VF was: spr※≂﻿— */(s, i, k);
      } else {
         s1 = s;
         l = s.length();
      }

      s1 = s1.substring(k, l);
      aint[0] = l;
      return Long.parseLong(s1, i);
   }

   public static long spr_u2154__u2242__uFEFF__u2014_/* $VF was: spr⅔≂﻿— */(String s, int i, int j) {
      if (s == null) {
         throw new sprkyja("s");
      }

      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = 0;
      int[] aint = aint1;
      return spr_u252B__u2242__uFEFF__u2014_/* $VF was: spr┫≂﻿— */(s, i, j, aint);
   }

   public static String spr_u2541__u2242__uFEFF__u2014_/* $VF was: spr╁≂﻿— */(int i, int j, int k, char l) {
      if (!spr_u2031_ && k <= 0) {
         throw new AssertionError();
      } else {
         return spr_u224C__u2242__uFEFF__u2014_/* $VF was: spr≌≂﻿— */(Integer.toString(i, j), k, (char)l);
      }
   }

   private static /* synthetic */ String spr_u224C__u2242__uFEFF__u2014_(String arg0, int arg1, char arg2) {
        int n = arg0.length();
        if (n == arg1) {
            return arg0;
        }
        if (n < arg1) {
            return new StringBuilder().insert(0, sprraia.spr_u203C__u222B__uFEFF__u2014_((char)arg2, (int)(arg1 - n))).append(arg0).toString();
        }
        return arg0.substring(n - arg1, n);
    }

   private static /* synthetic */ int spr_u203B__u2242__uFEFF__u2014_(String arg0, int arg1, int arg2) {
        int n = arg2;
        if (arg0.charAt(0) == '-') {
            // empty if block
        }
        int n2 = ++n;
        while (n2 < arg0.length() && Character.digit(arg0.charAt(n), arg1) != -1) {
            n2 = ++n;
        }
        return n;
    }
}
