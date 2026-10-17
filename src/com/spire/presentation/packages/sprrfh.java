package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrfh extends sprybh {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(65535L);

   @Override
   public void spr_u25A0__u232C_/* $VF was: spr■⌬ */() {
      if (this.spr_u2031_.signum() < 0) {
         throw new IllegalArgumentException(
            sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0007U\u0013\\FT\u0013J\u0012\u0019\bV\u0012\u0019\u0004\\FW\u0003^\u0007M\u000fO\u0003")
         );
      }

      if (this.spr_u2031_.compareTo(spr_u201D_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0003T\u0017]BU\u0017K\u0016\u0018\fW\u0016\u0018\u0007@\u0001]\u0007\\B"))
               .append(spr_u201D_.toString(16))
               .toString()
         );
      }
   }

   public sprrfh(BigInteger biginteger) {
      super(biginteger);
   }

   public static sprrfh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprrfh) {
         return (sprrfh)object;
      } else {
         return object != null ? new sprrfh(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprrfh(long i) {
      super(i);
   }

   public sprrfh(int i) {
      super(i);
   }

   public static sprrfh spr_u2449__u201D_/* $VF was: spr⑉” */(int i) {
      return new sprrfh(i);
   }

   public sprrfh(sprktm sprktm) {
      super(sprktm);
   }
}
