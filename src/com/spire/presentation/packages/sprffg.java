package com.spire.presentation.packages;

public final class sprffg {
   public static void spr_u253B__u2247_/* $VF was: spr┻≇ */(sprjuf sprjuf, byte[] abyte, int i) {
      int l;
      switch (i) {
         case 3:
            int k2 = 0;


            for (int l1 = 0; k2 < 64; k2 = ++l1) {
               long j1;
               long k1 = ((j1 = spr_u2526__u2247_/* $VF was: spr┦≇ */(abyte, 3 * l1)) & 2396745L) + (j1 >> 1 & 2396745L) + (j1 >> 2 & 2396745L);

               int i2;
               for (int l2 = i2 = 0; l2 < 4; l2 = i2) {
                  short short3 = (short)(k1 >> 6 * i2 + 0 & 7L);
                  short short4 = (short)(k1 >> 6 * i2 + 3 & 7L);
                  int i3 = 4 * l1 + i2;
                  i2++;
                  sprjuf.spr_u2584__u2328_/* $VF was: spr▄⌨ */(i3, (short)(short3 - short4));
               }
            }
            break;
         default:
            for (int j3 = l = 0; j3 < 32; j3 = ++l) {
               long j;
               long k = ((j = spr_u2529__u2247_/* $VF was: spr┩≇ */(abyte, 4 * l)) & 1431655765L) + (j >> 1 & 1431655765L);

               int i1;
               for (int j2 = i1 = 0; j2 < 8; j2 = i1) {
                  short short1 = (short)(k >> 4 * i1 + 0 & 3L);
                  short short2 = (short)(k >> 4 * i1 + i & 3L);
                  int k3 = 8 * l + i1;
                  i1++;
                  sprjuf.spr_u2584__u2328_/* $VF was: spr▄⌨ */(k3, (short)(short1 - short2));
               }
            }
      }
   }

   private static long spr_u2529__u2247_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      long recoveredValue2 = (long)(recoveredValue1);
      long recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 + 1);
      byte recoveredValue5 = arg0[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 & 255);
      long recoveredValue7 = (long)(recoveredValue6);
      long recoveredValue8 = (recoveredValue7 << 8);
      long recoveredValue9 = (recoveredValue2 | recoveredValue8);
      long recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (arg1 + 2);
      byte recoveredValue12 = arg0[recoveredValue11];
      int recoveredValue13 = (recoveredValue12 & 255);
      long recoveredValue14 = (long)(recoveredValue13);
      long recoveredValue15 = (recoveredValue14 << 16);
      long recoveredValue16 = (recoveredValue9 | recoveredValue15);
      long recoveredValue17 = recoveredValue16;
      int recoveredValue18 = (arg1 + 3);
      byte recoveredValue19 = arg0[recoveredValue18];
      int recoveredValue20 = (recoveredValue19 & 255);
      long recoveredValue21 = (long)(recoveredValue20);
      long recoveredValue22 = (recoveredValue21 << 24);
      long recoveredValue23 = (recoveredValue16 | recoveredValue22);
      long recoveredValue24 = recoveredValue23;
      return (long)(recoveredValue23);
   }

   private static long spr_u2526__u2247_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      long recoveredValue2 = (long)(recoveredValue1);
      long recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 + 1);
      byte recoveredValue5 = arg0[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 & 255);
      long recoveredValue7 = (long)(recoveredValue6);
      long recoveredValue8 = (recoveredValue7 << 8);
      long recoveredValue9 = (recoveredValue2 | recoveredValue8);
      long recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (arg1 + 2);
      byte recoveredValue12 = arg0[recoveredValue11];
      int recoveredValue13 = (recoveredValue12 & 255);
      long recoveredValue14 = (long)(recoveredValue13);
      long recoveredValue15 = (recoveredValue14 << 16);
      long recoveredValue16 = (recoveredValue9 | recoveredValue15);
      long recoveredValue17 = recoveredValue16;
      return (long)(recoveredValue16);
   }
}
