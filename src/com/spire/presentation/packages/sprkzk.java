package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprkzk {
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(2L);
   public static final sprkzk spr_u2031_ = new sprkzk();

   public BigInteger spr_u224B__u2447_/* $VF was: spr≋⑇ */(sprwsk sprwsk, SecureRandom securerandom) {
      int i;
      if ((i = sprwsk.spr_u2535__uFE3C_/* $VF was: spr┵︼ */()) != 0) {
         int l = i >>> 2;

         BigInteger biginteger4;
         while (sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger4 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(i, securerandom).setBit(i - 1)) < l) {
         }

         return biginteger4;
      } else {
         BigInteger biginteger = spr_u201D_;
         int j;
         if ((j = sprwsk.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()) != 0) {
            biginteger = spr_u203C_.shiftLeft(j - 1);
         }

         BigInteger biginteger1;
         if ((biginteger1 = sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()) == null) {
            biginteger1 = sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         }

         BigInteger biginteger2;
         int k = (biginteger2 = biginteger1.subtract(spr_u201D_)).bitLength() >>> 2;

         BigInteger biginteger3;
         while (sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger3 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(biginteger, biginteger2, securerandom)) < k) {
         }

         return biginteger3;
      }
   }

   public BigInteger spr_u2536__u2447_/* $VF was: spr┶⑇ */(sprwsk sprwsk, BigInteger biginteger) {
      return sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger, sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
   }
}
