package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvib {
   public static final String spr_u2031_ = "bc_fixed_point";

   public static int spr_u2503__u2031_/* $VF was: spr┃‱ */(sprpib sprpib) {
      BigInteger biginteger;
      return (biginteger = sprpib.spr_u252D__u2013_/* $VF was: spr┭– */()) == null ? sprpib.spr_u2588_/* $VF was: spr█ */() + 1 : biginteger.bitLength();
   }

   public static sprapb spr_u2013__u2031_/* $VF was: spr–‱ */(sprrlb sprrlb, int i) {
      sprpib sprpib = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int j = 1 << i;
      sprapb sprapb;
      sprrlb[] asprrlb;
      if ((asprrlb = (sprapb = spr_u25A4__u2030_/* $VF was: spr▤‰ */(sprpib.spr_u2550__u203C_/* $VF was: spr═‼ */(sprrlb, "bc_fixed_point"))).spr_u2023__u203C_/* $VF was: spr‣‼ */()) == null
         || asprrlb.length < j) {
         int k = (spr_u2503__u2031_/* $VF was: spr┃‱ */(sprpib) + i - 1) / i;
         sprrlb[] asprrlb2 = new sprrlb[i];
         boolean flag = true;
         sprrlb[] asprrlb1 = asprrlb2;
         int l1 = 1;
         asprrlb1[0] = sprrlb;

         for (int l = 1; l1 < i; l1 = l) {
            int k2 = l;
            sprrlb sprrlbx = asprrlb1[l - 1].spr_u25D1__u203B_/* $VF was: spr◑※ */(k);
            l++;
            asprrlb1[k2] = sprrlbx;
         }

         sprpib.spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb1);
         asprrlb2 = new sprrlb[j];
         flag = true;
         asprrlb = asprrlb2;
         asprrlb[0] = sprpib.spr_u252D__u203C_/* $VF was: spr┭‼ */();

         int k1;
         for (int i2 = k1 = i - 1; i2 >= 0; i2 = --k1) {
            sprrlb sprrlbx = asprrlb1[k1];
            int i1;
            int j1 = i1 = 1 << k1;

            for (int j2 = j1; j2 < j; j2 = j1 += i1 << 1) {
               asprrlb[j1] = asprrlb[j1 - i1].spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlbx);
            }
         }

         sprpib.spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
         sprapb.spr_u2510__u203C_/* $VF was: spr┐‼ */(asprrlb);
         sprapb.spr_u2504__u00A7_/* $VF was: spr┄§ */(i);
         sprpib.spr_u257E__u203B_/* $VF was: spr╾※ */(sprrlb, "bc_fixed_point", sprapb);
      }

      return sprapb;
   }

   public static sprapb spr_u25A4__u2030_/* $VF was: spr▤‰ */(sprtb sprtb) {
      return sprtb != null && sprtb instanceof sprapb ? (sprapb)sprtb : new sprapb();
   }
}
