package com.spire.presentation.packages;

public class sprbwf {
   public static final int spr_u203C_ = 18;
   public static final int spr_u201D_ = 12287;
   public static final int spr_u2031_ = 262143;

   public static short spr_u2508__u224B_/* $VF was: spr┈≋ */(int i) {
      int j;
      return (short)(((j = i * 12287) & 262143) * 12289 + i >>> 18);
   }

   public static short spr_u2013__u224B_/* $VF was: spr–≋ */(short i) {
      int j;
      int k = ((j = i & 65535) * 5 >>> 16) * 12289;
      return (short)(j - k);
   }
}
