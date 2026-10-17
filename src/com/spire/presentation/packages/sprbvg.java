package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbvg extends sprybh {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(255L);

   public sprbvg(int i) {
      super(i);
   }

   @Override
   public void spr_u25A0__u232C_/* $VF was: spr■⌬ */() {
      if (this.spr_u2031_.signum() < 0) {
         throw new IllegalArgumentException(
            sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0011v\u0005\u007fPw\u0005i\u0004:\u001eu\u0004:\u0012\u007fPt\u0015}\u0011n\u0019l\u0015")
         );
      }

      if (this.spr_u2031_.compareTo(spr_u201D_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002]\u0018I\u0011\u001cDD"))
               .append(this.spr_u2031_.toString(16))
               .append(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":Pw\u0005i\u0004:\u001eu\u0004:\u0015b\u0013\u007f\u0015~P*\b"))
               .append(spr_u201D_.toString(16))
               .toString()
         );
      }
   }

   public sprbvg(BigInteger biginteger) {
      super(biginteger);
   }

   public sprbvg(long i) {
      super(i);
   }

   public sprbvg(sprktm sprktm) {
      super(sprktm);
   }

   public static sprbvg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprbvg) {
         return (sprbvg)object;
      } else {
         return object != null ? new sprbvg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
