package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprptg extends sprybh {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(7L);

   @Override
   public void spr_u25A0__u232C_/* $VF was: spr■⌬ */() {
      if (this.spr_u2031_.signum() < 0) {
         throw new IllegalArgumentException(sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("iYsMz\u0018rMlL?VpL?Zz\u0018q]xYkQi]"));
      }

      if (this.spr_u2031_.compareTo(spr_u201D_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0010x\u0004qQy\u0004g\u00054\u001f{\u00054\u0014l\u0012q\u0014pQ"))
               .append(spr_u201D_.toString(16))
               .toString()
         );
      }
   }

   public sprptg(int i) {
      super(i);
   }

   public sprptg(sprktm sprktm) {
      super(sprktm);
   }

   public static sprptg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprptg) {
         return (sprptg)object;
      } else {
         return object != null ? new sprptg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprptg(BigInteger biginteger) {
      super(biginteger);
   }

   public sprptg(long i) {
      super(i);
   }
}
