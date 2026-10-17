package com.spire.presentation.packages;

public class sprurea implements sprqpa {
   @Override
   public short[][] spr_u251E__u2019_/* $VF was: spr┞’ */(short[][] ashort) {
      short[][] ashort4 = new short[ashort.length / 2][];
      short short1 = 1;
      short[][] ashort1 = ashort4;
      byte b0 = 0;

      int i;
      for (int k = i = 0; k < ashort.length / 2; k = ++i) {
         short[] ashort3 = new short[ashort.length / 2];
         boolean flag = true;
         ashort1[i] = ashort3;
         byte b1 = 0;

         int j;
         for (int l = j = 0; l < ashort.length / 2; l = ++j) {
            short[] ashort2 = ashort1[i];
            short1 = (short)(ashort[b0][b1] + ashort[b0][b1 + 1] + ashort[b0 + 1][b1] + ashort[b0 + 1][b1 + 1] >> 2);
            b1 += 2;
            ashort2[j] = short1;
         }

         b0 += 2;
      }

      return ashort1;
   }
}
