package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprelb extends sprmqb {
   public int spr_u250D__u2031_/* $VF was: spr┍‱ */(int i) {
      return i > 257 ? 6 : 5;
   }

   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprpib sprpib = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i = sprvib.spr_u2503__u2031_/* $VF was: spr┃‱ */(sprpib);
      if (biginteger.bitLength() > i) {
         throw new IllegalStateException(
            sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("=R#^?\u0016+T2U/\u001b8T6Y{_4^(U|O{H.K+T)O{H8Z7Z)H{W:I<^)\u001b/S:U{O3^{X.I-^{T)_>I")
         );
      }

      int j = this.spr_u250D__u2031_/* $VF was: spr┍‱ */(i);
      sprapb sprapb = sprvib.spr_u2013__u2031_/* $VF was: spr–‱ */(sprrlb, j);
      sprrlb[] asprrlb = sprapb.spr_u2023__u203C_/* $VF was: spr‣‼ */();
      int k = sprapb.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int l = (i + k - 1) / k;
      sprrlb sprrlbx = sprpib.spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int i1 = l * k - 1;

      int j1;
      for (int l1 = j1 = 0; l1 < l; l1 = j1) {
         byte b0 = 0;

         int k1;
         for (int i2 = k1 = i1 - j1; i2 >= 0; i2 = k1 -= l) {
            b0 <<= 1;
            if (biginteger.testBit(k1)) {
               b0 |= 1;
            }
         }

         j1++;
         sprrlbx = sprrlbx.spr_u2122__u203C_/* $VF was: spr™‼ */(asprrlb[b0]);
      }

      return sprrlbx;
   }
}
