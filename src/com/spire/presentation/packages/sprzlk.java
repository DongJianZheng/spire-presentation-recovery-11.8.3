package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprzlk extends sprgye {
   private BigInteger spr_u201D_;
   private int spr_u2031_;

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u201D_;
   }

   public sprzlk(BigInteger biginteger, SecureRandom securerandom, int i, int j) {
      super(securerandom, i);
      if (i < 12) {
         throw new IllegalArgumentException(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("h(zmp9q(m*w%#9l\"#>n,o!"));
      }

      if (!biginteger.testBit(0)) {
         throw new IllegalArgumentException(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001c\u0011\u000e\b\u0005\u0007L\u0001\u0014\u0014\u0003\n\t\n\u0018D\u000f\u0005\u0002\n\u0003\u0010L\u0006\tD\t\u0012\t\n"
            )
         );
      }

      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = j;
   }
}
