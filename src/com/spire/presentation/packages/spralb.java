package com.spire.presentation.packages;

import java.math.BigInteger;

public class spralb extends sprmqb {
   public int spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(int i) {
      return sprotb.spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(i);
   }

   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      int i = Math.max(2, Math.min(16, this.spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(biginteger.bitLength())));
      sprxob sprxob = sprotb.spr_u2026__u2030_/* $VF was: spr…‰ */(sprrlb, i, true);
      sprrlb[] asprrlb = sprxob.spr_u2023__u203C_/* $VF was: spr‣‼ */();
      sprrlb[] asprrlb1 = sprxob.spr_u2523__u203C_/* $VF was: spr┣‼ */();
      int[] aint = sprotb.spr_u258C__u203C_/* $VF was: spr▌‼ */(i, biginteger);
      sprrlb sprrlbx = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int j;
      if ((j = aint.length) > 1) {
         int k;
         int l = (k = aint[--j]) >> 16;
         int i1 = k & 65535;
         int j1 = Math.abs(l);
         sprrlb[] asprrlb2 = l < 0 ? asprrlb1 : asprrlb;
         sprrlb sprrlbxx;
         if (j1 << 2 < 1 << i) {
            byte b0 = sprfmb.spr_u201D_[j1];
            int k1 = i - b0;
            int l1 = j1 ^ 1 << b0 - 1;
            int i2 = (1 << i - 1) - 1;
            int j2 = (l1 << k1) + 1;
            sprrlbx = asprrlb2[i2 >>> 1].spr_u2500__u203C_/* $VF was: spr─‼ */(asprrlb2[j2 >>> 1]);
            i1 -= k1;
            sprrlbxx = sprrlbx;
         } else {
            sprrlbxx = sprrlbx = asprrlb2[j1 >>> 1];
         }

         sprrlbx = sprrlbxx.spr_u25D1__u203B_/* $VF was: spr◑※ */(i1);
      }

      for (int k3 = j; k3 > 0; k3 = j) {
         int k2;
         int l2 = (k2 = aint[--j]) >> 16;
         int i3 = k2 & 65535;
         int j3 = Math.abs(l2);
         sprrlb[] asprrlb3 = l2 < 0 ? asprrlb1 : asprrlb;
         sprrlb sprrlbxx = asprrlb3[j3 >>> 1];
         sprrlbx = sprrlbx.spr_u2122__u203C_/* $VF was: spr™‼ */(sprrlbxx).spr_u25D1__u203B_/* $VF was: spr◑※ */(i3);
      }

      return sprrlbx;
   }
}
