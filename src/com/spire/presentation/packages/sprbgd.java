package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbgd {
   private SecureRandom spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2532__uFE3C_/* $VF was: spr┲︼ */(int i, int j, SecureRandom securerandom) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
      this.spr_u2026_ = securerandom;
   }

   public sprzmd spr_u2580__uFE3B_/* $VF was: spr▀︻ */() {
      BigInteger[] abiginteger = spryfd.spr_u250E__uFE3C_/* $VF was: spr┎︼ */(this.spr_u2031_, this.spr_u201D_, this.spr_u2026_);
      BigInteger biginteger = abiginteger[0];
      BigInteger biginteger1 = abiginteger[1];
      BigInteger biginteger2 = spryfd.spr_u2023__uFE3C_/* $VF was: spr‣︼ */(biginteger, biginteger1, this.spr_u2026_);
      return new sprzmd(biginteger, biginteger2, biginteger1, spr_u203C_, null);
   }
}
