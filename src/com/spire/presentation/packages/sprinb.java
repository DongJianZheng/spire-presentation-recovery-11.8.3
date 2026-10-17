package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprinb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprrlb sprrlbx;
      sprrlb sprrlbxx = sprrlbx = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      sprrlb sprrlbxxx = sprrlbxx.spr_u00AE__u2030_/* $VF was: spr®‰ */();
      sprrlb sprrlbxxxx = sprrlbxx;
      int i = biginteger.bitLength();
      int j = biginteger.getLowestSetBit();
      int k = i;

      while (--k > j) {
         sprrlbxxxx = sprrlbxxxx.spr_u2122__u203C_/* $VF was: spr™‼ */(biginteger.testBit(k) ? sprrlbx : sprrlbxxx);
      }

      return sprrlbxxxx.spr_u25D1__u203B_/* $VF was: spr◑※ */(j);
   }
}
