package com.spire.presentation.packages;

public class sprpuea implements sprqpa {
   @Override
   public short[][] spr_u251E__u2019_/* $VF was: spr┞’ */(short[][] ashort) {
      short[][] ashort3 = new short[ashort.length / 2][];
      boolean flag = true;
      short[][] ashort1 = ashort3;
      byte b0 = 0;

      int i;
      for (int k = i = 0; k < ashort.length / 2; k = ++i) {
         short[] ashort2 = new short[ashort.length / 2];
         boolean flag1 = true;
         ashort1[i] = ashort2;
         byte b1 = 1;
         byte b2 = 0;

         int j;
         for (int l = j = 0; l < ashort.length / 2; l = ++j) {
            ashort1[i][j] = (short)(ashort[b0][b2] + ashort[b0][b2 + 1] + ashort[b0 + 1][b2] + ashort[b0 + 1][b2 + 1] + b1 >> 2);
            b2 += 2;
            b1 ^= 3;
         }

         b0 += 2;
      }

      return ashort1;
   }
}
