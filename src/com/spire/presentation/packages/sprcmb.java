package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcmb extends sprmqb {
   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      int[] aint = sprotb.spr_u2581__u203C_/* $VF was: spr▁‼ */(biginteger);
      sprrlb sprrlbx;
      sprrlb sprrlbxx = (sprrlbx = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */()).spr_u00AE__u2030_/* $VF was: spr®‰ */();
      sprrlb sprrlbxxx = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int i = aint.length;

      while (--i >= 0) {
         int j;
         int k = (j = aint[i]) >> 16;
         int l = j & 65535;
         sprrlbxxx = sprrlbxxx.spr_u2122__u203C_/* $VF was: spr™‼ */(k < 0 ? sprrlbxx : sprrlbx).spr_u25D1__u203B_/* $VF was: spr◑※ */(l);
      }

      return sprrlbxxx;
   }
}
