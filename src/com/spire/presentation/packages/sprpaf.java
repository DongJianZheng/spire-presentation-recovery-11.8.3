package com.spire.presentation.packages;

public final class sprpaf {
   public static byte[] spr_u2508__u2046_/* $VF was: spr┈⁆ */(char[] achar) {
      byte[] abyte2 = new byte[achar.length];
      byte b1 = 1;
      byte[] abyte = abyte2;

      int i;
      for (int l = i = 0; l < achar.length; l = i) {
         int k1 = i;
         b1 = (byte)achar[i];
         i++;
         abyte[k1] = b1;
      }

      abyte2 = new byte[(i = abyte.length * 2) + 2];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      int j = 0;

      int k;
      for (int i1 = k = 0; i1 < abyte.length; i1 = k) {
         int j1 = j = k * 2;
         abyte1[j] = 0;
         j1 += 1;
         b0 = abyte[k];
         k++;
         abyte1[j1] = b0;
      }

      abyte1[i] = 0;
      abyte1[i + 1] = 0;
      return abyte1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 4 << 3 ^ 5;
      int i1 = (3 ^ 5) << 3 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public static char[] spr_u2580__u2046_/* $VF was: spr▀⁆ */(char[] achar) {
      char[] achar2 = new char[achar.length];
      boolean flag = true;
      char[] achar1 = achar2;
      System.arraycopy(achar, 0, achar1, 0, achar.length);
      return achar1;
   }

   public static boolean spr_u2519__u2046_/* $VF was: spr┙⁆ */(char[] achar, char[] achar1) {
      if (achar.length != achar1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = achar.length - 1; j >= 0; j = i) {
         boolean flag1 = flag & achar[i] == achar1[i];
         i--;
         flag = flag1;
      }

      return flag;
   }

   public static byte[] spr_u2521__u201D_/* $VF was: spr┡” */(char[] achar) {
      byte[] abyte1 = new byte[achar.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = achar.length - 1; j >= 0; j = i) {
         int k = i;
         b0 = (byte)achar[i];
         i--;
         abyte[k] = b0;
      }

      return abyte;
   }
}
