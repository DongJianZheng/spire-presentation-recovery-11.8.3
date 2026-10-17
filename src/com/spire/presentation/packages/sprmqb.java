package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprmqb implements spreb {
   public abstract sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger);

   @Override
   public sprrlb spr_u253C_/* $VF was: spr┼ */(sprrlb sprrlb, BigInteger biginteger) {
      int i;
      if ((i = biginteger.signum()) != 0 && !sprrlb.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         sprrlb sprrlbx = this.spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb, biginteger.abs());
         sprrlb sprrlbxx = i > 0 ? sprrlbx : sprrlbx.spr_u00AE__u2030_/* $VF was: spr®‰ */();
         return sprunb.spr_u250D__u2030_/* $VF was: spr┍‰ */(sprrlbxx);
      } else {
         return sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      }
   }
}
