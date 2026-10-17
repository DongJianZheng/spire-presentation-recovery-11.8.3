package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvzl extends sprqqe {
   private BigInteger spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   public sprvzl(BigInteger biginteger) {
      if (sprhdf.spr_u2020_.compareTo(biginteger) > 0) {
         throw new IllegalArgumentException(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\"Y-C%Kll\u001eclA9B.J>\u000fv\u000f\"@8\u000f%Al\u0007|\u0001bb\rwe"));
      }

      this.spr_u2031_ = biginteger;
   }

   public static sprvzl spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvzl) {
         return (sprvzl)object;
      } else {
         return object != null ? new sprvzl(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */()) : null;
      }
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprbfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0014`(y\u000bn\u0003~\\,")).append(this.spr_u251B__u21AE_/* $VF was: spr┛↮ */()).toString();
   }

   public BigInteger spr_u251B__u21AE_/* $VF was: spr┛↮ */() {
      return this.spr_u2031_;
   }
}
