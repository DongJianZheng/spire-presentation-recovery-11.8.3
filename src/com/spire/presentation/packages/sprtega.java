package com.spire.presentation.packages;

@Deprecated
public class sprtega {
   public static final boolean spr_u2031_ = !sprtega.class.desiredAssertionStatus();

   public static int spr_u2542__u252B_/* $VF was: spr╂┫ */(double d0) {
      return d0 > 2.147483647E9 ? Integer.MIN_VALUE : (int)d0;
   }

   public static String spr_u250F__u203B__uFEFF__u2014_/* $VF was: spr┏※﻿— */(int i, int j) {
      if (!spr_u2031_ && j <= 0) {
         throw new AssertionError();
      } else {
         return spr_u258B__u2042__uFEFF__u2014_/* $VF was: spr▋⁂﻿— */(Integer.toHexString(i), j);
      }
   }

   public static String spr_u258B__u2042__uFEFF__u2014_/* $VF was: spr▋⁂﻿— */(String s, int i) {
      int j;
      if ((j = s.length()) == i) {
         return s;
      } else {
         return j < i ? new StringBuilder().insert(0, sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */('0', i - j)).append(s).toString() : s.substring(j - i, j);
      }
   }
}
