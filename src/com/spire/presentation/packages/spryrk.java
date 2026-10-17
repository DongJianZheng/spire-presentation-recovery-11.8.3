package com.spire.presentation.packages;

public class spryrk {
   public static byte[] spr_u2030__u2449_/* $VF was: spr‰⑉ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, abyte.length - i, abyte1, 0, i);
      return abyte1;
   }

   public static byte[] spr_u252F__u2447_/* $VF was: spr┯⑇ */(byte[] abyte, int i) {
      return sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte, i);
   }

   public static byte[] spr_u2120__u2447_/* $VF was: spr℠⑇ */(byte[] abyte, int i, int j) {
      if (abyte.length < i + j) {
         i = abyte.length - j;
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, j, abyte1, 0, i);
      return abyte1;
   }

   public static byte[] spr_u252E__u2447_/* $VF was: spr┮⑇ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte2 = abyte3;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         b0 = abyte[i];
         int k = i;
         b0 = (byte)(b0 ^ abyte1[i]);
         i++;
         abyte2[k] = b0;
      }

      return abyte2;
   }
}
