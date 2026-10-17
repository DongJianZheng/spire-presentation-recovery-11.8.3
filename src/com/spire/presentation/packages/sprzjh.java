package com.spire.presentation.packages;

public abstract class sprzjh {
   public static long spr_u25A5__u233A_/* $VF was: spr▥⌺ */(long i, long j, int k) {
      return (i & j) << k | i >>> k & j;
   }

   public static int spr_u25D1__u2339_/* $VF was: spr◑⌹ */(int i, int j, int k) {
      return (i & j) << k | i >>> k & j;
   }

   public static int spr_u224C__u233A_/* $VF was: spr≌⌺ */(int i, int j, int k) {
      return (i ^ i >>> k) & j ^ ((i ^ i >>> k) & j) << k ^ i;
   }

   public static long spr_u25CF__u2339_/* $VF was: spr●⌹ */(long i, long j, int k) {
      return (i ^ i >>> k) & j ^ ((i ^ i >>> k) & j) << k ^ i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 5 << 1;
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
}
