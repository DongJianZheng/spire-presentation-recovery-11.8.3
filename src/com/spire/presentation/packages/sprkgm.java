package com.spire.presentation.packages;

public class sprkgm extends sprpnl {
   public static final int spr_u00B6_ = 4;
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 16;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 128;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 32;

   public sprkgm(boolean i, int j) {
      super(27, (boolean)i, false, spr_u222B__u06E9_/* $VF was: spr∫۩ */(j));
   }

   public sprkgm(boolean i, boolean j, byte[] abyte) {
      super(27, (boolean)i, (boolean)j, abyte);
   }

   public int spr_u2528__u21C7_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprpnl)(this)).spr_u203C_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 == recoveredValue7) {
            return (int)(recoveredValue2);
         } else {
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprpnl)(this)).spr_u203C_;
            byte recoveredValue9 = recoveredValue8[recoveredValue3];
            int recoveredValue10 = (recoveredValue9 & 255);
            int recoveredValue11 = (recoveredValue3 * 8);
            int recoveredValue12 = recoveredValue3 + (1);
            int recoveredValue13 = (recoveredValue10 << recoveredValue11);
            int recoveredValue14 = (recoveredValue2 | recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue12);
            int recoveredValue18 = (int)(recoveredValue12);
            recoveredValue2 = recoveredValue16;
            recoveredValue3 = recoveredValue17;
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }

   private static byte[] spr_u222B__u06E9_(int arg0) {
      byte[] recoveredValue0 = new byte[4];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 == 4) {
            int recoveredValue8 = (recoveredValue4 + 1);
            byte[] recoveredValue9 = new byte[recoveredValue8];
            byte[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = recoveredValue10.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue11));
            return (byte[])(recoveredValue10);
         } else {
            int recoveredValue12 = (recoveredValue5 * 8);
            int recoveredValue13 = (arg0 >> recoveredValue12);
            byte recoveredValue14 = (byte)(recoveredValue13);
            recoveredValue1[recoveredValue5] = recoveredValue14;
            byte recoveredValue15 = recoveredValue1[recoveredValue5];
            if (recoveredValue15 == 0) {
               int recoveredValue16 = recoveredValue5 + (1);
               int recoveredValue17 = (int)(recoveredValue4);
               int recoveredValue18 = (int)(recoveredValue16);
               int recoveredValue19 = (int)(recoveredValue16);
               recoveredValue4 = recoveredValue17;
               recoveredValue5 = recoveredValue18;
               recoveredValue6 = recoveredValue19;
               continue looprecoveredValue7;
            } else {
               int recoveredValue20 = recoveredValue5;
               int recoveredValue21 = recoveredValue5 + (1);
               int recoveredValue22 = (int)(recoveredValue20);
               int recoveredValue23 = (int)(recoveredValue21);
               int recoveredValue24 = (int)(recoveredValue21);
               recoveredValue4 = recoveredValue22;
               recoveredValue5 = recoveredValue23;
               recoveredValue6 = recoveredValue24;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
