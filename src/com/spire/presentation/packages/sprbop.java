package com.spire.presentation.packages;

public abstract class sprbop extends sprpnp {
   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      byte[] abyte = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
      int i = spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */() / 4 * 4;
      int j = 0;
      int k = 0;
      boolean flag = false;
      byte b0 = 0;
      if (i == 0) {
         return null;
      }

      if (this.spr_u2243__u252A_/* $VF was: spr≃┪ */(abyte, 0) == 65279) {
         flag = true;
      }

      byte b1;
      for (byte b3 = b1 = 0; b3 < i; b3 = b1) {
         int l;
         if ((l = this.spr_u2243__u252A_/* $VF was: spr≃┪ */(abyte, b1)) >= 0 && l < 1114111 && (l < 55296 || l > 57343)) {
            j++;
         } else {
            k++;
         }

         b1 += 4;
      }

      byte b2;
      if (flag && k == 0) {
         b2 = b0 = 100;
      } else if (flag && j > k * 10) {
         b2 = b0 = 80;
      } else if (j > 3 && k == 0) {
         b2 = b0 = 100;
      } else if (j > 0 && k == 0) {
         b2 = b0 = 80;
      } else {
         if (j > k * 10) {
            b0 = 25;
         }

         b2 = b0;
      }

      return b2 == 0 ? null : new sprxrp(spronp, this, b0);
   }

   public abstract int spr_u2243__u252A_/* $VF was: spr≃┪ */(byte[] abyte, int i);
}
