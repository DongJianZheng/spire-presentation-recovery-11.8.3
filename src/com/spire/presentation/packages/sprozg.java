package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprozg extends sprybh {
   private static final BigInteger spr_u201D_ = new BigInteger(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("zTzTzTzT"), 16);

   public sprozg(int i) {
      super(i);
   }

   public sprozg(sprktm sprktm) {
      super(sprktm);
   }

   public sprozg(BigInteger biginteger) {
      super(biginteger);
   }

   @Override
   public void spr_u25A0__u232C_/* $VF was: spr■⌬ */() {
      if (this.spr_u2031_.signum() < 0) {
         throw new IllegalArgumentException(sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("JsPgY2QgOf\u001c|Sf\u001cpY2Rw[sH{Jw"));
      }

      if (this.spr_u2031_.compareTo(spr_u201D_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001b3\u000f:Z2\u000f,\u000e\u007f\u00140\u000e\u007f\u001f'\u0019:\u001f;Z"))
               .append(spr_u201D_.toString(16))
               .toString()
         );
      }
   }

   public sprozg(long i) {
      super(i);
   }

   public static sprozg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprbvg) {
         return (sprozg)object;
      } else {
         return object != null ? new sprozg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
