package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjpb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      asprrlb1[1] = sprrlb;
      sprrlb[] asprrlb = asprrlb1;
      int i = biginteger.bitLength();

      int j;
      for (int i1 = j = 0; i1 < i; i1 = j) {
         int k = biginteger.testBit(j) ? 1 : 0;
         int l = 1 - k;
         sprrlb sprrlbx = asprrlb[l].spr_u2122__u203C_/* $VF was: spr™‼ */(asprrlb[k]);
         j++;
         asprrlb[l] = sprrlbx;
      }

      return asprrlb[0];
   }
}
