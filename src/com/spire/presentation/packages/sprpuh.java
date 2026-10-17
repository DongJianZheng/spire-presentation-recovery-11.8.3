package com.spire.presentation.packages;

public abstract class sprpuh {
   public static void spr_u2476__u233C_/* $VF was: spr⑶⌼ */(int[] aint, int i, int j, byte[] abyte, int k) {
      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         spr_u2031__u233B_/* $VF was: spr‱⌻ */(aint[i + l], abyte, k + l++ * 4);
      }
   }

   public static void spr_u25A9__u233A_/* $VF was: spr▩⌺ */(int i, byte[] abyte, int j) {
      int l = j;
      byte b1 = (byte)i;
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = (byte)(i >>> 8);
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)(i >>> 16);
   }

   public static void spr_u2508__u233C_/* $VF was: spr┈⌼ */(byte[] abyte, int i, int[] aint, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = j + l;
         int k1 = spr_u2020__u233B_/* $VF was: spr†⌻ */(abyte, i + l * 4);
         l++;
         aint[j1] = k1;
      }
   }

   public static void spr_u232B__u233C_/* $VF was: spr⌫⌼ */(long i, byte[] abyte, int j) {
      spr_u2031__u233B_/* $VF was: spr‱⌻ */((int)i, abyte, j);
      spr_u25A9__u233A_/* $VF was: spr▩⌺ */((int)(i >>> 32), abyte, j + 4);
   }

   public static void spr_u2031__u233B_/* $VF was: spr‱⌻ */(int i, byte[] abyte, int j) {
      int i1 = j;
      byte b2 = (byte)i;
      j++;
      abyte[i1] = b2;
      int l = j;
      byte b1 = (byte)(i >>> 8);
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = (byte)(i >>> 16);
      j++;
      abyte[k] = b0;
      abyte[j] = (byte)(i >>> 24);
   }

   public static int spr_u233B__u233C_/* $VF was: spr⌻⌼ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8;
   }

   public static int spr_u2020__u233B_/* $VF was: spr†⌻ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16 | abyte[++i] << 24;
   }

   public static int spr_u2121__u233A_/* $VF was: spr℡⌺ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16;
   }
}
