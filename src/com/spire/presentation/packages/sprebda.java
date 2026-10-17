package com.spire.presentation.packages;

public final class sprebda {
   private static final int spr_u2031_ = 512;

      public static long spr_u2542__u2158_(com.spire.presentation.packages.spreen arg0, long arg1, com.spire.presentation.packages.spreen arg2) {
      byte[] recoveredValue0 = new byte[512];
      byte[] recoveredValue1 = recoveredValue0;
      long recoveredValue2 = 0L;
      long recoveredValue3 = (long)(recoveredValue2);
      com.spire.presentation.packages.spreen recoveredValue4 = (com.spire.presentation.packages.spreen)(arg0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue1.length;
         int recoveredValue7 = ((com.spire.presentation.packages.spreen)(recoveredValue4)).spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue6));
         int recoveredValue8 = recoveredValue7;
         if (recoveredValue7 <= 0) {
            return (long)(recoveredValue3);
         } else {
            long recoveredValue9 = (long)(recoveredValue8);
            long recoveredValue10 = (recoveredValue3 + recoveredValue9);
            long recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (recoveredValue10 > arg1 ? 1 : recoveredValue10 == arg1 ? 0 : -1);
            if (!(recoveredValue12 <= 0)) {
               com.spire.presentation.packages.sprcyca recoveredValue16 = new com.spire.presentation.packages.sprcyca((java.lang.String)((com.spire.presentation.packages.sprrob.spr_u2156__u201C_((java.lang.String)(("\u000eN>Nj`<J8I&@="))))));
               throw recoveredValue16;
            }
            ((com.spire.presentation.packages.spreen)(arg2)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue8));
            long recoveredValue17 = (long)(recoveredValue11);
            com.spire.presentation.packages.spreen recoveredValue18 = (com.spire.presentation.packages.spreen)(arg0);
            recoveredValue3 = recoveredValue17;
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }


   public static int spr_u258B__u2159_/* $VF was: spr▋⅙ */(spreen spreen, byte[] abyte, int i, int j) {
      int k;
      int i1 = k = 0;

      while (i1 < j) {
         int l;
         if ((l = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i + k, j - k)) < 1) {
            return k;
         }

         i1 = k += l;
      }

      return k;
   }

   public static byte[] spr_u2553__u2159_/* $VF was: spr╓⅙ */(spreen spreen) {
      sprpdja sprpdja = new sprpdja();
      spr_u2046__u2159_/* $VF was: spr⁆⅙ */(spreen, sprpdja);
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public static int spr_u21A0__u2159_/* $VF was: spr↠⅙ */(spreen spreen, byte[] abyte) {
      return spr_u258B__u2159_/* $VF was: spr▋⅙ */(spreen, abyte, 0, abyte.length);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = (2 ^ 5) << 4;
      int l1 = 3 << 3 ^ 2;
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

   public static byte[] spr_u2581__u2158_/* $VF was: spr▁⅘ */(spreen spreen, int i) {
      sprpdja sprpdjax;
      sprpdja sprpdjax__local83_15 = sprpdjax = new sprpdja();
      spr_u2542__u2158_/* $VF was: spr╂⅘ */(spreen, i, sprpdjax__local83_15);
      return sprpdjax__local83_15.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public static void spr_u25A9__u2159_/* $VF was: spr▩⅙ */(spreen spreen) {
      byte[] abyte1 = new byte[512];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen spreenx = spreen;

      while (spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length) > 0) {
         spreenx = spreen;
      }
   }

      public static void spr_u2046__u2159_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      byte[] recoveredValue0 = new byte[512];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spreen recoveredValue2 = (com.spire.presentation.packages.spreen)(arg0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = recoveredValue1.length;
         int recoveredValue5 = ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue4));
         int recoveredValue6 = recoveredValue5;
         if (recoveredValue5 <= 0) {
            return;
         } else {
            ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue6));
            com.spire.presentation.packages.spreen recoveredValue7 = (com.spire.presentation.packages.spreen)(arg0);
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }

}
