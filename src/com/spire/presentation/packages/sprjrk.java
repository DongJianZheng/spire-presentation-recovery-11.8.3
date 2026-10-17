package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprjrk {
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(2L);
   private int spr_u203C_;
   private int spr_u201D_;
   private SecureRandom spr_u2031_;

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = securerandom;
   }

   public sprwsk spr_u2580__uFE3B_/* $VF was: spr▀︻ */() {
      BigInteger[] abiginteger = sprtvk.spr_u250E__uFE3C_/* $VF was: spr┎︼ */(this.spr_u203C_, this.spr_u201D_, this.spr_u2031_);
      BigInteger biginteger = abiginteger[0];
      BigInteger biginteger1 = abiginteger[1];
      BigInteger biginteger2 = sprtvk.spr_u2023__uFE3C_/* $VF was: spr‣︼ */(biginteger, biginteger1, this.spr_u2031_);
      return new sprwsk(biginteger, biginteger2, biginteger1, spr_u2026_, null);
   }
}
