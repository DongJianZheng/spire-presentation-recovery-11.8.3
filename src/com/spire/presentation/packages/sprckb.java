package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprckb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprrlb sprrlbx = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int i = biginteger.bitLength();
      int j;
      sprrlb sprrlbxx = sprrlb.spr_u25D1__u203B_/* $VF was: spr◑※ */(j = biginteger.getLowestSetBit());

      for (int k = j; ++k < i; sprrlbxx = sprrlbxx.spr_u2586__u203B_/* $VF was: spr▆※ */()) {
         sprrlbx = sprrlbx.spr_u2500__u203C_/* $VF was: spr─‼ */(biginteger.testBit(k) ? sprrlbxx : sprrlbxx.spr_u00AE__u2030_/* $VF was: spr®‰ */());
      }

      return sprrlbx.spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlbxx);
   }
}
