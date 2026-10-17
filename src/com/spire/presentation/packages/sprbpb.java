package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbpb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      asprrlb1[1] = sprrlb;
      sprrlb[] asprrlb = asprrlb1;
      int i = biginteger.bitLength();

      while (--i >= 0) {
         int j = biginteger.testBit(i) ? 1 : 0;
         int k = 1 - j;
         asprrlb[k] = asprrlb[k].spr_u2500__u203C_/* $VF was: spr─‼ */(asprrlb[j]);
         asprrlb[j] = asprrlb[j].spr_u2586__u203B_/* $VF was: spr▆※ */();
      }

      return asprrlb[0];
   }
}
