package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzph extends sprcph {
   @Override
   public spreuh spr_u2535__u233B_/* $VF was: spr┵⌻ */(spreuh spreuh, BigInteger biginteger) {
      sprgxh sprgxh = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i = sproyh.spr_u250D__u233C_/* $VF was: spr┍⌼ */(sprgxh);
      if (biginteger.bitLength() > i) {
         throw new IllegalStateException(sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("r`llp$df}g`)wfyk4m{lgg3}4zaydff}4zwhxhfz4eu{slf)`aug4}|l4ja{bl4ffmq{"));
      }

      sprxnh sprxnhx;
      sprxnh sprxnhx__local15_14 = sprxnhx = sproyh.spr_u250A__u233C_/* $VF was: spr┊⌼ */(spreuh);
      sprfk sprfk = sprxnhx__local15_14.spr_u2557__u233B_/* $VF was: spr╗⌻ */();
      int j = sprxnhx__local15_14.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int k = (i + j - 1) / j;
      spreuh spreuhx = sprgxh.spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int l;
      int[] aint = sprvih.spr_u2554__u2042_/* $VF was: spr╔⁂ */(l = k * j, biginteger);
      int i1 = l - 1;

      int j1;
      for (int k2 = j1 = 0; k2 < k; k2 = j1) {
         int k1 = 0;

         int l1;
         for (int l2 = l1 = i1 - j1; l2 >= 0; l2 = l1 -= k) {
            int i2 = aint[l1 >>> 5] >>> (l1 & 31);
            int j2;
            k1 = (j2 = k1 ^ i2 >>> 1) << 1 ^ i2;
         }

         spreuh spreuhxx = sprfk.spr_u2501__u2013_/* $VF was: spr━– */(k1);
         j1++;
         spreuhx = spreuhx.spr_u2514__u233C_/* $VF was: spr└⌼ */(spreuhxx);
      }

      return spreuhx.spr_u201C__u233C_/* $VF was: spr“⌼ */(sprxnhx__local15_14.spr_u257B__u00A7_/* $VF was: spr╻§ */());
   }
}
