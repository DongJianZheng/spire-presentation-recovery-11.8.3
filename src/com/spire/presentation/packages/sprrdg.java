package com.spire.presentation.packages;

public class sprrdg {
   public static short spr_u3181__u2247_/* $VF was: sprㆁ≇ */(int i) {
      int j = (short)(i * 62209) * 3329;
      int k;
      return (short)((k = i - j) >> 16);
   }

   public static short spr_u21AE__u2328_/* $VF was: spr↮⌨ */(short i) {
      short short1;
      short short2 = short1 = (short)(i - 3329);
      return (short)(short2 + (short2 >> 15 & 3329));
   }

   public static short spr_u2522__u2247_/* $VF was: spr┢≇ */(short i) {
      short short1 = (short)((short)((short)((67108864L + 1664L) / 3329L) * i >> 26) * 3329);
      return (short)(i - short1);
   }
}
