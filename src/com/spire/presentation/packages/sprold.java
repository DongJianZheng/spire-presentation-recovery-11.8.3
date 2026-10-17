package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprold extends sprccb {
   private int spr_u201D_;
   private BigInteger spr_u2031_;

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2157__uFE34_/* $VF was: spr⅗︴ */() {
      return this.spr_u2031_;
   }

   public sprold(BigInteger biginteger, SecureRandom securerandom, int i, int j) {
      super(securerandom, i);
      if (i < 12) {
         throw new IllegalArgumentException(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0000aEk\u0011j\u0000v\u0002l\r8\u0011w\n8\u0016u\u0004t\t"));
      }

      if (!biginteger.testBit(0)) {
         throw new IllegalArgumentException(
            sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0007\u0019\u001e\u0012\u0011[\u0017\u0003\u0002\u0014\u001c\u001e\u001c\u000fR\u0018\u0013\u0015\u001c\u0014\u0006[\u0010\u001eR\u001e\u0004\u001e\u001c"
            )
         );
      }

      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = j;
   }
}
