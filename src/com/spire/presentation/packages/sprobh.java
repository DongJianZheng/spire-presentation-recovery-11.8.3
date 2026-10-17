package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprobh extends sprybh {
   private static final BigInteger spr_u201D_ = new BigInteger("18446744073709551615");

   public sprobh(long i) {
      super(i);
   }

   public sprobh(sprktm sprktm) {
      super(sprktm);
   }

   public sprobh(BigInteger biginteger) {
      super(biginteger);
   }

   public sprobh(int i) {
      super(i);
   }

   public static sprobh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprobh) {
         return (sprobh)object;
      } else {
         return object != null ? new sprobh(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public void spr_u25A0__u232C_/* $VF was: spr■⌬ */() {
      if (this.spr_u2031_.signum() < 0) {
         throw new IllegalArgumentException(sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("'/=;4n<;\":q >:q,4n?+6/%''+"));
      }

      if (this.spr_u2031_.compareTo(spr_u201D_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" V:B3\u0017;B%CvY9CvR.T3R2\u0017")).append(spr_u201D_.toString(16)).toString()
         );
      }
   }
}
