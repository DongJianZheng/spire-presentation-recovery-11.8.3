package com.spire.presentation.packages;

public class sprihf {
   public static boolean spr_u2023__u2046_/* $VF was: spr‣⁆ */(short[][][] ashort, short[][][] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         short[][] ashort2 = ashort[i];
         short[][] ashort3 = ashort1[i];
         i--;
         flag &= spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(ashort2, ashort3);
      }

      return flag;
   }

   public static byte[][] spr_u215E__u2020_/* $VF was: spr⅞† */(short[][] ashort) {
      byte[][] abyte = new byte[ashort.length][ashort[0].length];

      int i;
      int j;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         for (int k = j = 0; k < ashort[0].length; k = j) {
            byte[] abyte1 = abyte[i];
            short[] ashort1 = ashort[i];
            int i1 = j;
            byte b0 = (byte)ashort1[j];
            j++;
            abyte1[i1] = b0;
         }
      }

      return abyte;
   }

   public static int[] spr_u201C__u2042_/* $VF was: spr“⁂ */(byte[] abyte) {
      int[] aint1 = new int[abyte.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         l = abyte[i] & 255;
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public static byte[] spr_u2500__u2046_/* $VF was: spr─⁆ */(short[] ashort) {
      byte[] abyte1 = new byte[ashort.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         int k = i;
         b0 = (byte)ashort[i];
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static short[] spr_u2026__u2042_/* $VF was: spr…⁂ */(byte[] abyte) {
      short[] ashort1 = new short[abyte.length];
      short short1 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         short1 = (short)(abyte[i] & 0xFF);
         i++;
         ashort[k] = short1;
      }

      return ashort;
   }

   public static short[][] spr_u2530__u2046_/* $VF was: spr┰⁆ */(byte[][] abyte) {
      short[][] ashort = new short[abyte.length][abyte[0].length];

      int i;
      int j;
      for (int l = i = 0; l < abyte.length; l = ++i) {
         for (int k = j = 0; k < abyte[0].length; k = j) {
            short[] ashort1 = ashort[i];
            byte[] abyte1 = abyte[i];
            int i1 = j;
            short short1 = (short)(abyte1[j] & 0xFF);
            j++;
            ashort1[i1] = short1;
         }
      }

      return ashort;
   }

   public static byte[][][] spr_uFE34__u2042_/* $VF was: spr︴⁂ */(short[][][] ashort) {
      byte[][][] abyte = new byte[ashort.length][ashort[0].length][ashort[0][0].length];

      int i;
      int j;
      for (int j1 = i = 0; j1 < ashort.length; j1 = ++i) {
         int k;
         for (int l = j = 0; l < ashort[0].length; l = ++j) {
            for (int i1 = k = 0; i1 < ashort[0][0].length; i1 = k) {
               byte[] abyte1 = abyte[i][j];
               short[] ashort1 = ashort[i][j];
               int k1 = k;
               byte b0 = (byte)ashort1[k];
               k++;
               abyte1[k1] = b0;
            }
         }
      }

      return abyte;
   }

   public static byte[] spr_u258C__u2046_/* $VF was: spr▌⁆ */(int[] aint) {
      byte[] abyte1 = new byte[aint.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         int k = i;
         b0 = (byte)aint[i];
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static boolean spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(short[][] ashort, short[][] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         short[] ashort2 = ashort[i];
         short[] ashort3 = ashort1[i];
         i--;
         flag &= spr_u2531__u2046_/* $VF was: spr┱⁆ */(ashort2, ashort3);
      }

      return flag;
   }

   public static short[][][] spr_u25CF__u2046_/* $VF was: spr●⁆ */(byte[][][] abyte) {
      short[][][] ashort = new short[abyte.length][abyte[0].length][abyte[0][0].length];

      int i;
      int j;
      for (int j1 = i = 0; j1 < abyte.length; j1 = ++i) {
         int k;
         for (int l = j = 0; l < abyte[0].length; l = ++j) {
            for (int i1 = k = 0; i1 < abyte[0][0].length; i1 = k) {
               short[] ashort1 = ashort[i][j];
               byte[] abyte1 = abyte[i][j];
               int k1 = k;
               short short1 = (short)(abyte1[k] & 0xFF);
               k++;
               ashort1[k1] = short1;
            }
         }
      }

      return ashort;
   }

   public static boolean spr_u2531__u2046_/* $VF was: spr┱⁆ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         boolean flag1 = flag & ashort[i] == ashort1[i];
         i--;
         flag = flag1;
      }

      return flag;
   }
}
