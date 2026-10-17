package com.spire.presentation.packages;

public class sprfoea implements sprqpa {
   @Override
   public short[][] spr_u251E__u2019_/* $VF was: spr┞’ */(short[][] ashort) {
      short[][] ashort3 = new short[ashort.length][];
      boolean flag = true;
      short[][] ashort1 = ashort3;

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         short[] ashort2 = new short[ashort[i].length / 2];
         boolean flag1 = true;
         ashort1[i] = ashort2;
         byte b0 = 0;

         byte b1;
         for (byte b2 = b1 = 0; b2 < ashort1[i].length; b2 = b1) {
            ashort1[i][b1] = (short)(ashort[i][b1] + ashort[i][b1 + 1] + b0 >> 1);
            b1 += 2;
            b0 ^= 1;
         }
      }

      return ashort1;
   }
}
