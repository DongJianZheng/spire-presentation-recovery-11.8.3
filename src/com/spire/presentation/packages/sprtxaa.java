package com.spire.presentation.packages;

public class sprtxaa {
   public static int spr_u2536__u25A4_/* $VF was: spr┶▤ */(byte[] abyte, int i) {
      return (short)spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 2);
   }

   public static long spr_u2013__u25A4_/* $VF was: spr–▤ */(byte[] abyte, int i) {
      return spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 4);
   }

   public static void spr_u2031__u25A4_/* $VF was: spr‱▤ */(byte[] abyte, int i, int j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 2);
   }

   public static void spr_u21C7__u25A4_/* $VF was: spr⇇▤ */(byte[] abyte, int i) {
      spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0, i);
   }

   public static int spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen spreen) throws Exception {
      return spr_u2539__u25A5_/* $VF was: spr┹▥ */(spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 4));
   }

   public static void spr_u2527__u25A5_/* $VF was: spr┧▥ */(byte[] abyte, int i, long j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 8);
   }

   public static void spr_u252F__u25A5_/* $VF was: spr┯▥ */(spreen spreen, short i) throws Exception {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] a = abyte1;
      spr_u233E__u25A5_/* $VF was: spr⌾▥ */(a, 0, (short)i);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(a, 0, a.length);
   }

   public static long spr_u2243__u25A4_/* $VF was: spr≃▤ */(byte[] abyte) {
      return spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, 0);
   }

   public static void spr_u233E__u25A5_/* $VF was: spr⌾▥ */(byte[] abyte, int i, short j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 2);
   }

   public static byte[] spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen spreen, int i) throws Exception {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) == -1) {
         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte, 0, i);
         return abyte;
      } else if (a != i) {
         throw new sprdvaa();
      } else {
         return abyte;
      }
   }

   public static long spr_u2154__u25A5_/* $VF was: spr⅔▥ */(byte[] abyte, int i) {
      return spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 8);
   }

   public static long spr_u00AC__u25A4_/* $VF was: spr¬▤ */(spreen spreen) throws Exception {
      return spr_u253D__u25A5_/* $VF was: spr┽▥ */(spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 8));
   }

   public static short spr_u246B__u25A5_/* $VF was: spr⑫▥ */(byte[] abyte) {
      return spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 0);
   }

   public static long spr_u250A__u25A5_/* $VF was: spr┊▥ */(double d0) {
      double d1 = Math.floor(d0);
      if (d0 < 0.0) {
         int i = (short)d1;
         return (long)(65536 + i) << 16 & 4294967295L | (long)((1.0 - Math.abs(d0) + (Math.abs(d1) - 1.0)) * 65535.0) & 4294967295L & 65535L;
      } else {
         return (long)d1 << 16 & 4294967295L | (long)((d0 - d1) * 65535.0) & 4294967295L & 65535L;
      }
   }

   public static void spr_u2521__u25A4_/* $VF was: spr┡▤ */(byte[] abyte, int i, short[] ashort) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, ashort.length, 2);

      int a;
      for (int k = a = 0; k < ashort.length; k = a) {
         int l = i + 2 + a * 2;
         short short1 = ashort[a];
         a++;
         spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, l, short1, 2);
      }
   }

   public static double spr_uFE3C__u25A4_/* $VF was: spr︼▤ */(long i) {
      double d0 = (i & 4294967295L & 65535L) / 65535.0;
      int a;
      double d1;
      return ((a = (int)((i & 4294967295L) >> 16)) & 65535 & 32768) != 0 ? (a & 65535) - 65536 + d0 : (d1 = d0 + (a & 65535));
   }

   public static long spr_u253D__u25A5_/* $VF was: spr┽▥ */(byte[] abyte) {
      return spr_u2154__u25A5_/* $VF was: spr⅔▥ */(abyte, 0);
   }

   public static byte spr_u21A0__u25A4_/* $VF was: spr↠▤ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[1];
      boolean flag = true;
      byte[] a = abyte2;
      System.arraycopy(abyte, i, a, 0, 1);
      return abyte2[0];
   }

   public static double spr_u3020__u25A5_/* $VF was: spr〠▥ */(double d0) {
      return d0 / 8.0;
   }

   public static int spr_u251C__u25A5_/* $VF was: spr├▥ */(byte[] abyte, int i) {
      return (int)spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 4);
   }

   public static void spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(byte[] abyte, int i, int j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 4);
   }

   public static void spr_u2533__u25A4_/* $VF was: spr┳▤ */(byte[] abyte, int i, short j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 1);
   }

   public static void spr_u215B__u25A5_/* $VF was: spr⅛▥ */(byte[] abyte, long i) {
      spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 0, i);
   }

   public static byte[] spr_u322C__u20DD__u25A5_/* $VF was: spr㈬⃝▥ */(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, j);
      return abyte1;
   }

   public static void spr_u25CD__u25A5_/* $VF was: spr◍▥ */(byte[] abyte, long i) {
      spr_u2527__u25A5_/* $VF was: spr┧▥ */(abyte, 0, i);
   }

   public static int spr_u2591__u25A5_/* $VF was: spr░▥ */(byte[] abyte) {
      return spr_u2536__u25A4_/* $VF was: spr┶▤ */(abyte, 0);
   }

   public static int spr_u251A__u25A4_/* $VF was: spr┚▤ */(byte[] abyte) {
      return spr_u252C__u25A5_/* $VF was: spr┬▥ */(abyte, 0);
   }

   public static void spr_u3180__u25A5_/* $VF was: sprㆀ▥ */(spreen spreen, long i) throws Exception {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] a = abyte1;
      spr_u2527__u25A5_/* $VF was: spr┧▥ */(a, 0, i);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(a, 0, a.length);
   }

   public static int spr_u203B__u25A4_/* $VF was: spr※▤ */(byte i) {
      return (i & 0xFF & 128) == 0 ? i & 0xFF : (i & 0xFF & 127) + 128;
   }

   public static void spr_u2540__u25A5_/* $VF was: spr╀▥ */(byte[] abyte, int i, long j) {
      spr_u215C__u25A5_/* $VF was: spr⅜▥ */(abyte, i, j, 4);
   }

   public static short[] spr_u2536__u25A5_/* $VF was: spr┶▥ */(byte[] abyte, int i) {
      int a = (short)spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 2);
      return spr_u2327__u25A4_/* $VF was: spr⌧▤ */(abyte, i, a);
   }

   public static short[] spr_u2327__u25A4_/* $VF was: spr⌧▤ */(byte[] abyte, int i, int j) {
      short[] ashort1 = new short[j];
      short short1 = 1;
      short[] ashort = ashort1;

      int a;
      for (int l = a = 0; l < j; l = a) {
         int j1 = i + 2;
         int i1 = a;
         short1 = spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, j1 + a * 2);
         a++;
         ashort[i1] = short1;
      }

      return ashort;
   }

   public static int spr_u252C__u25A5_/* $VF was: spr┬▥ */(byte[] abyte, int i) {
      return (int)spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 1);
   }

   public static void spr_u2122__u25A4_/* $VF was: spr™▤ */(spreen spreen, int i) throws Exception {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] a = abyte1;
      spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(a, 0, i);
      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(a, 0, a.length);
   }

   public static int spr_u2539__u25A5_/* $VF was: spr┹▥ */(byte[] abyte) {
      return spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, 0);
   }

   public static short spr_u253B__u25A5_/* $VF was: spr┻▥ */(spreen spreen) throws Exception {
      return spr_u246B__u25A5_/* $VF was: spr⑫▥ */(spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 2));
   }

   public static void spr_u233A__u25A4_/* $VF was: spr⌺▤ */(byte[] abyte, short i) {
      spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 0, (short)i);
   }

   public static short spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(byte[] abyte, int i) {
      return (short)spr_u2595__u25A5_/* $VF was: spr▕▥ */(abyte, i, 2);
   }

   private static void spr_u215C__u25A5_(byte[] data, int offset, long value, int size) {
      int end = size + offset;
      long remaining = value;
      for (int index = offset; index < end; index++) {
         data[index] = (byte)(remaining & 255L);
         remaining >>= 8;
      }
   }

   private static long spr_u2595__u25A5_(byte[] arg0, int arg1, int arg2) {
      long recoveredValue0 = 0L;
      int recoveredValue1 = (arg1 + arg2);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (long)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue2);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 < arg1) {
            return (long)(recoveredValue4);
         } else {
            long recoveredValue8 = (recoveredValue4 << 8);
            long recoveredValue9 = recoveredValue8;
            byte recoveredValue10 = arg0[recoveredValue5];
            int recoveredValue11 = (recoveredValue10 & 255);
            int recoveredValue12 = (255 & recoveredValue11);
            byte recoveredValue13 = (byte)(recoveredValue12);
            int recoveredValue14 = (recoveredValue13 & 255);
            int recoveredValue15 = recoveredValue5 + (-1);
            long recoveredValue16 = (long)(recoveredValue14);
            long recoveredValue17 = (recoveredValue8 | recoveredValue16);
            long recoveredValue18 = recoveredValue17;
            long recoveredValue19 = (long)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue15);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue4 = recoveredValue19;
            recoveredValue5 = recoveredValue20;
            recoveredValue6 = recoveredValue21;
            continue looprecoveredValue7;
         }
      }
   }
}
