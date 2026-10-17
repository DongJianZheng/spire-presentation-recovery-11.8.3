package com.spire.presentation.packages;

public class spruaf {
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 32;

   public static Integer spr_u2449__u201D_/* $VF was: spr⑉” */(int i) {
      return i;
   }

   public static int spr_u2444__u222C_/* $VF was: spr⑄∬ */(int i) {
      return Integer.numberOfLeadingZeros(i);
   }

   public static int spr_u2551__u2021_/* $VF was: spr║‡ */(int i) {
      return Integer.bitCount(i);
   }

   public static int spr_u2550__u201D_/* $VF was: spr═” */(int i, int j) {
      return Integer.rotateRight(i, j);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 2 ^ 5;
      int l1 = 1 << 3 ^ 3;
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

   public static int spr_u2122__u222D_/* $VF was: spr™∭ */(int i) {
      return Integer.reverseBytes(i);
   }

   public static int spr_u2506__u222D_/* $VF was: spr┆∭ */(int i) {
      return Integer.numberOfTrailingZeros(i);
   }

   public static int spr_u233C__u222C_/* $VF was: spr⌼∬ */(int i) {
      return Integer.highestOneBit(i);
   }

   public static int spr_u00AE__u2021_/* $VF was: spr®‡ */(int i, int j) {
      return Integer.rotateLeft(i, j);
   }

   public static int spr_u2046__u222C_/* $VF was: spr⁆∬ */(int i) {
      return Integer.reverse(i);
   }

   public static int spr_u2031__u222C_/* $VF was: spr‱∬ */(int i) {
      return Integer.lowestOneBit(i);
   }
}
