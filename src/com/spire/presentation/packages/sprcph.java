package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprcph implements sprfe {
   public abstract spreuh spr_u2535__u233B_/* $VF was: spr┵⌻ */(spreuh spreuh, BigInteger biginteger);

   @Override
   public spreuh spr_u2545__u2013_/* $VF was: spr╅– */(spreuh spreuh, BigInteger biginteger) {
      int i;
      if ((i = biginteger.signum()) != 0 && !spreuh.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         spreuh spreuhx = this.spr_u2535__u233B_/* $VF was: spr┵⌻ */(spreuh, biginteger.abs());
         spreuh spreuhxx = i > 0 ? spreuhx : spreuhx.spr_u00AE__u2030_/* $VF was: spr®‰ */();
         return this.spr_u2526__u233C_/* $VF was: spr┦⌼ */(spreuhxx);
      } else {
         return spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      }
   }

   public spreuh spr_u2526__u233C_/* $VF was: spr┦⌼ */(spreuh spreuh) {
      return sprmvh.spr_u2501__u233C_/* $VF was: spr━⌼ */(spreuh);
   }
}
