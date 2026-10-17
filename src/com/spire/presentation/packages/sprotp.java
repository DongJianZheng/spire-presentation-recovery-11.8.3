package com.spire.presentation.packages;

public final class sprotp {
   public static int spr_u2046__u2536_/* $VF was: spr⁆┶ */(String s, int i, String s1) {
      for (int j = i; j < s.length(); j = ++i) {
         if (s1.indexOf(s.charAt(i)) != -1) {
            return i;
         }
      }

      return i;
   }

   public static int spr_u250F__u2536_/* $VF was: spr┏┶ */(String s, int i) {
      try {
         long j;
         if ((j = Long.parseLong(s)) > 2147483647L) {
            return Integer.MAX_VALUE;
         } else {
            return j < 0L ? 0 : (int)j;
         }
      } catch (NumberFormatException numberformatexception) {
         return i;
      }
   }

   public static int spr_u2120__u252B_/* $VF was: spr℠┫ */(String s, int i) {
      for (int j = i; j < s.length(); j = ++i) {
         char c0;
         if ((c0 = s.charAt(i)) != ' ' && c0 != '\t') {
            return i;
         }
      }

      return i;
   }
}
