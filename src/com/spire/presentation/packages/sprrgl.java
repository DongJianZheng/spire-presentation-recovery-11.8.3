package com.spire.presentation.packages;

public class sprrgl {
   public static byte[] spr_u215D__u2449_/* $VF was: spr⅝⑉ */(byte i) {
      byte[] abyte = spr_u25CF__u2449_/* $VF was: spr●⑉ */(8L);
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
   }

   public static byte[] spr_u2535__u244A_/* $VF was: spr┵⑊ */(long i) {
      byte b0 = 1;
      long i1 = i;

      long j;
      while ((j = i1 >> 8) != 0L) {
         b0++;
         i1 = j;
      }

      byte[] abyte1 = new byte[b0 + 1];
      byte b1 = 1;
      byte[] abyte = abyte1;
      int l = 0;
      abyte[b0] = b0;

      for (int k = 0; l < b0; l = k) {
         int j1 = k;
         b1 = (byte)(i >> 8 * (b0 - k - 1));
         k++;
         abyte[j1] = b1;
      }

      return abyte;
   }

   public static byte[] spr_u233B__u201D_/* $VF was: spr⌻” */(byte[] abyte, int i, int j) {
      return abyte.length == j
         ? sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(spr_u25CF__u2449_/* $VF was: spr●⑉ */(j * 8), abyte)
         : sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(spr_u25CF__u2449_/* $VF was: spr●⑉ */(j * 8), sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j));
   }

   public static byte[] spr_u25CF__u2449_/* $VF was: spr●⑉ */(long i) {
      byte b0 = 1;
      long i1 = i;

      long j;
      while ((j = i1 >> 8) != 0L) {
         b0++;
         i1 = j;
      }

      byte[] abyte1 = new byte[b0 + 1];
      byte b1 = 1;
      byte[] abyte = abyte1;
      int l = 1;
      abyte[0] = b0;

      for (int k = 1; l <= b0; l = k) {
         int j1 = k;
         b1 = (byte)(i >> 8 * (b0 - k));
         k++;
         abyte[j1] = b1;
      }

      return abyte;
   }
}
