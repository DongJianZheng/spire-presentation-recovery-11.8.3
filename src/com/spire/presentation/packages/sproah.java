package com.spire.presentation.packages;

public class sproah {
   public static byte[] spr_u2046__u232B_/* $VF was: spr⁆⌫ */(byte[] abyte) {
      return spr_u2019__u232B_/* $VF was: spr’⌫ */(abyte, true);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ (3 ^ 5) << 1;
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

   public static byte[] spr_u2019__u232B_/* $VF was: spr’⌫ */(byte[] abyte, boolean i) {
      int j;
      int k = ((j = abyte.length) >>> 3) + 1 << 3;
      if (i) {
         k = Math.max(40, k);
      }

      byte b0 = (byte)(k - j);
      byte[] abyte2 = new byte[k];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int i1 = j;
      System.arraycopy(abyte, 0, abyte1, 0, j);

      for (int l = j; i1 < k; i1 = l) {
         abyte1[l++] = b0;
      }

      return abyte1;
   }

   public static byte[] spr_u2530__u2326_/* $VF was: spr┰⌦ */(byte[] abyte) throws sprtqg {
      int i = abyte.length;
      byte b0;
      int j = (b0 = abyte[i - 1]) & 255;
      int k;
      int l = (k = i - j) - 1;
      int i1 = 0;

      int j1;
      for (int l1 = j1 = 0; l1 < i; l1 = j1) {
         int k1 = l - j1 >> 31;
         int i2 = b0 ^ abyte[j1];
         j1++;
         i1 |= i2 & k1;
      }

      if (((i1 = i1 | i & 7) | 40 - i >> 31) != 0) {
         throw new sprtqg(
            spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bR\r\u0013\u0019R\rW\u0000]\u000e\u0013\u000f\\\u001c]\r\u0013\u0000]I@\f@\u001aZ\u0006]IW\bG\b")
         );
      }

      byte[] abyte2 = new byte[k];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, k);
      return abyte1;
   }
}
