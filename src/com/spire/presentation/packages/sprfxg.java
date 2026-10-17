package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfxg extends sprqqe {
   private final BigInteger spr_u2031_;

   public BigInteger spr_u203C__u232E_/* $VF was: spr‼⌮ */() {
      return this.spr_u2031_;
   }

   public static sprfxg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfxg) {
         return (sprfxg)object;
      } else {
         return object != null ? new sprfxg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */()) : null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprktm(this.spr_u2031_);
   }

   public sprfxg(long i) {
      this(BigInteger.valueOf(i));
   }

   public sprfxg(BigInteger biginteger) {
      if (biginteger.signum() < 0) {
         throw new IllegalStateException(sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("4(-?d61(0{&>d<6>%/!)d/,:*{>>64"));
      }

      this.spr_u2031_ = biginteger;
   }
}
