package com.spire.presentation.packages;

public class sprecga {
   public static final boolean spr_u2026_ = !sprecga.class.desiredAssertionStatus();

   public static final char spr_u2019_ = '\udbff';
   public static final char spr_u00B6_ = '\udc00';
   public static final char spr_u201C_ = '\udfff';
   public static final int spr_u2018_ = 1114111;
   public static final char spr_u2020_ = '\udfff';
   public static final char spr_u203C_ = '\ud800';
   public static final int spr_u201D_ = 65536;
   public static final char spr_u2031_ = '\ud800';

   public static int spr_u25CF__u2042__uFEFF__u2014_/* $VF was: spr●⁂﻿— */(char i, char j) {
      if (spr_u2026_ || spr_u2021__u203B__uFEFF__u2014_/* $VF was: spr‡※﻿— */(i) && spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(j)) {
         return ((i & 1023) << 10 | j & 1023) + 65536;
      } else {
         throw new AssertionError();
      }
   }

   public static char spr_u250D__u2042__uFEFF__u2014_/* $VF was: spr┍⁂﻿— */(int i) {
      if (!spr_u2026_ && !spr_u25CD__u2042__uFEFF__u2014_/* $VF was: spr◍⁂﻿— */(i)) {
         throw new AssertionError();
      } else {
         return (char)(56320 | i - 65536 & 1023);
      }
   }

   public static char spr_u2519__u203B__uFEFF__u2014_/* $VF was: spr┙※﻿— */(int i) {
      if (!spr_u2026_ && !spr_u25CD__u2042__uFEFF__u2014_/* $VF was: spr◍⁂﻿— */(i)) {
         throw new AssertionError();
      } else {
         return (char)(55296 | i - 65536 >> 10 & 1023);
      }
   }

   public static boolean spr_u2515__u203B__uFEFF__u2014_/* $VF was: spr┕※﻿— */(int i) {
      return 55296 <= i && i <= 57343;
   }

   public static boolean spr_u2021__u203B__uFEFF__u2014_/* $VF was: spr‡※﻿— */(int i) {
      return 55296 <= i && i <= 56319;
   }

   public static boolean spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(int i) {
      return 56320 <= i && i <= 57343;
   }

   public static boolean spr_u25CD__u2042__uFEFF__u2014_/* $VF was: spr◍⁂﻿— */(int i) {
      return i >= 65536 && i <= 1114111;
   }
}
