package com.spire.presentation.packages;

public class sprzpfa {
   public static int spr_u21C7__u201D__uFEFF__u2014_/* $VF was: spr⇇”﻿— */(int i) {
      return i >> 16 & 32768 | i >> 9 & 31744 | i >> 6 & 992 | i >> 3 & 31;
   }

   public static int spr_u222F__u201D__uFEFF__u2014_/* $VF was: spr∯”﻿— */(int i) {
      int j;
      j = (j = i >> 10 & 31) << 3 | j >> 2;
      int k;
      k = (k = i >> 5 & 31) << 3 | k >> 2;
      int l;
      l = (l = i & 31) << 3 | l >> 2;
      int i1 = (i >> 15 & 1) == 1 ? 255 : 0;
      return i1 << 24 | j << 16 | k << 8 | l;
   }

   public static int spr_u2103__u201D__uFEFF__u2014_/* $VF was: spr℃”﻿— */(int i) {
      int j;
      j = (j = i >> 11 & 31) << 3 | j >> 2;
      int k;
      k = (k = i >> 5 & 63) << 2 | k >> 4;
      int l;
      l = (l = i & 31) << 3 | l >> 2;
      return 0xFF000000 | j << 16 | k << 8 | l;
   }

   public static int spr_u2518__u201D__uFEFF__u2014_/* $VF was: spr┘”﻿— */(int i) {
      return i >> 8 & 63488 | i >> 5 & 2016 | i >> 3 & 31;
   }

   public static int spr_u257F__u201D__uFEFF__u2014_/* $VF was: spr╿”﻿— */(int i) {
      int j;
      j = (j = i >> 10 & 31) << 3 | j >> 2;
      int k;
      k = (k = i >> 5 & 31) << 3 | k >> 2;
      int l;
      l = (l = i & 31) << 3 | l >> 2;
      return 0xFF000000 | j << 16 | k << 8 | l;
   }

   public static int spr_u2042__u201D__uFEFF__u2014_/* $VF was: spr⁂”﻿— */(int i) {
      return i >> 9 & 31744 | i >> 6 & 992 | i >> 3 & 31;
   }
}
