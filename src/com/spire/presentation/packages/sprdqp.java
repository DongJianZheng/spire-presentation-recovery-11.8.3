package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdqp {
   public static String spr_u233B__u252A_/* $VF was: spr⌻┪ */(String s, int[][] aint, int[][] aint1) {
      sprtvp sprtvpx = new sprtvp();
      sprtvp sprtvpx__local9_14 = new sprtvp();
      sprwvn sprwvn = sprbtp.spr_u2536__u252A_/* $VF was: spr┶┪ */(s);
      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator;
      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprbtp sprbtp = (sprbtp)iterator.next();
         iterator1 = iterator;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprbtp.spr_u2581__u252A_/* $VF was: spr▁┪ */());
         sprtvpx__local9_14.spr_u2593__u2522_/* $VF was: spr▓┢ */(sprbtp.spr_u322E__u20DE__u252A_/* $VF was: spr㈮⃞┪ */());
         sprtvpx__local9_14.spr_u2593__u2522_/* $VF was: spr▓┢ */(sprbtp.spr_u250D__u252A_/* $VF was: spr┍┪ */());
      }

      aint[0] = sprtvpx__local9_14.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      aint1[0] = sprtvpx__local9_14.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      return stringbuilder.toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 1;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public static String spr_u2502__u252A_/* $VF was: spr│┪ */(String s) {
      sprwvn sprwvn = sprbtp.spr_u2536__u252A_/* $VF was: spr┶┪ */(s);
      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator;
      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprbtp sprbtp = (sprbtp)iterator.next();
         iterator1 = iterator;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprbtp.spr_u2581__u252A_/* $VF was: spr▁┪ */());
      }

      return stringbuilder.toString();
   }
}
