package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprljb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      int[] aint = sprotb.spr_u2581__u203C_/* $VF was: spr▁‼ */(biginteger);
      sprrlb sprrlbx = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      sprrlb sprrlbxx = sprrlb;
      byte b0 = 0;

      int i;
      for (int i1 = i = 0; i1 < aint.length; i1 = i) {
         int j;
         int k = (j = aint[i]) >> 16;
         int l;
         sprrlbxx = sprrlbxx.spr_u25D1__u203B_/* $VF was: spr◑※ */(l = b0 + (j & 65535));
         sprrlb sprrlbxxx = sprrlbx.spr_u2500__u203C_/* $VF was: spr─‼ */(k < 0 ? sprrlbxx.spr_u00AE__u2030_/* $VF was: spr®‰ */() : sprrlbxx);
         i++;
         sprrlbx = sprrlbxxx;
         b0 = 1;
      }

      return sprrlbx;
   }
}
