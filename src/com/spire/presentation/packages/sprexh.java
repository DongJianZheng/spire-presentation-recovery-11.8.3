package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprexh extends sprcph {
   @Override
   public spreuh spr_u2535__u233B_/* $VF was: spr┵⌻ */(spreuh spreuh, BigInteger biginteger) {
      int i = sprdvh.spr_u322D__u20DF__u203B_/* $VF was: spr㈭⃟※ */(biginteger.bitLength());
      sprssh sprssh = sprdvh.spr_u00AC__u233C_/* $VF was: spr¬⌼ */(spreuh, i, true);
      spreuh[] aspreuh = sprssh.spr_u2023__u203C_/* $VF was: spr‣‼ */();
      spreuh[] aspreuh1 = sprssh.spr_u2523__u203C_/* $VF was: spr┣‼ */();
      int j;
      int[] aint = sprdvh.spr_u258C__u203C_/* $VF was: spr▌‼ */(j = sprssh.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), biginteger);
      spreuh spreuhx = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u203C_/* $VF was: spr┭‼ */();
      int k;
      if ((k = aint.length) > 1) {
         int l;
         int i1 = (l = aint[--k]) >> 16;
         int j1 = l & 65535;
         int k1 = Math.abs(i1);
         spreuh[] aspreuh2 = i1 < 0 ? aspreuh1 : aspreuh;
         spreuh spreuhxx;
         if (k1 << 2 < 1 << j) {
            int l1 = 32 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(k1);
            int i2 = j - l1;
            int j2 = k1 ^ 1 << l1 - 1;
            int k2 = (1 << j - 1) - 1;
            int l2 = (j2 << i2) + 1;
            spreuhx = aspreuh2[k2 >>> 1].spr_u201C__u233C_/* $VF was: spr“⌼ */(aspreuh2[l2 >>> 1]);
            j1 -= i2;
            spreuhxx = spreuhx;
         } else {
            spreuhxx = spreuhx = aspreuh2[k1 >>> 1];
         }

         spreuhx = spreuhxx.spr_u25D1__u203B_/* $VF was: spr◑※ */(j1);
      }

      for (int i4 = k; i4 > 0; i4 = k) {
         int i3;
         int j3 = (i3 = aint[--k]) >> 16;
         int k3 = i3 & 65535;
         int l3 = Math.abs(j3);
         spreuh[] aspreuh3 = j3 < 0 ? aspreuh1 : aspreuh;
         spreuh spreuhxx = aspreuh3[l3 >>> 1];
         spreuhx = spreuhx.spr_u2514__u233C_/* $VF was: spr└⌼ */(spreuhxx).spr_u25D1__u203B_/* $VF was: spr◑※ */(k3);
      }

      return spreuhx;
   }
}
