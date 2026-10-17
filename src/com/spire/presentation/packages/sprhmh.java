package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhmh extends sprqqe {
   private final BigInteger spr_u2031_;

   public BigInteger spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprhmh(long i) {
      this(BigInteger.valueOf(i));
   }

   public sprhmh(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   public sprhmh(sprktm sprktm) {
      this.spr_u2031_ = sprktm.spr_u2540_/* $VF was: spr╀ */();
   }

   public static sprhmh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprbvg) {
         return (sprhmh)object;
      } else {
         return object != null ? new sprhmh(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   public sprhmh(int i) {
      this(BigInteger.valueOf(i));
   }
}
