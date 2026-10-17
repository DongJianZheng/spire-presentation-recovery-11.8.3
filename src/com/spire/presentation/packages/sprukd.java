package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprukd implements spry {
   private spreld spr_u2031_;

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2031_ = (spreld)sprccb;
   }

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      sprcfd sprcfd = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      SecureRandom securerandom = this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      BigInteger biginteger1 = sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
      BigInteger biginteger = sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      BigInteger biginteger2 = sprcfd.spr_u2026__u00A9_/* $VF was: spr…© */();
      byte b0 = 64;

      BigInteger biginteger3;
      do {
         while ((biginteger3 = new BigInteger(256, securerandom)).signum() < 1) {
         }
      } while (biginteger3.compareTo(biginteger1) >= 0 || sprotb.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger3) < b0);

      BigInteger biginteger4 = biginteger2.modPow(biginteger3, biginteger);
      return new sprwnd(new sprpcd(biginteger4, sprcfd), new sprshd(biginteger3, sprcfd));
   }
}
