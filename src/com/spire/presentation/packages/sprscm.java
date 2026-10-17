package com.spire.presentation.packages;

public class sprscm extends sprpnl {
   public sprscm(int i, boolean j, int[] aint) {
      super(i, (boolean)j, false, spr_u2339__u2500_/* $VF was: spr⌹─ */(aint));
   }

   public sprscm(int i, boolean j, boolean k, byte[] abyte) {
      super(i, (boolean)j, (boolean)k, abyte);
   }

   public int[] spr_u2020__u2476_/* $VF was: spr†⑶ */() {
      int[] aint1 = new int[this.spr_u203C_.length];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j != aint.length; j = i) {
         int k = i;
         l = this.spr_u203C_[i] & 255;
         i++;
         aint[k] = l;
      }

      return aint;
   }

   private static byte[] spr_u2339__u2500_(int[] arg0) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            return (byte[])(recoveredValue2);
         } else {
            int recoveredValue8 = arg0[recoveredValue4];
            byte recoveredValue9 = (byte)(recoveredValue8);
            int recoveredValue10 = recoveredValue4 + (1);
            recoveredValue2[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
