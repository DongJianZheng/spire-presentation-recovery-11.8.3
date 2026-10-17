package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprstg extends sprobh {
   public static long spr_u2031_ = sprvrg.spr_u2031_ * 1000L;

   public long spr_u2026__u232E_/* $VF was: spr…⌮ */() {
      return (sprhdf.spr_u232B__u222C_/* $VF was: spr⌫∬ */(this.spr_u2540_/* $VF was: spr╀ */()) + spr_u2031_) / 1000L;
   }

   public sprstg(long i) {
      this(BigInteger.valueOf(i));
   }

   public sprstg(sprobh sprobh) {
      this(sprobh.spr_u2540_/* $VF was: spr╀ */());
   }

   public static sprstg spr_u2533__u232C_/* $VF was: spr┳⌬ */(long i) {
      return new sprstg(i * 1000L - spr_u2031_);
   }

   public sprstg(BigInteger biginteger) {
      super(biginteger);
   }

   public static sprstg spr_u2505__u232C_/* $VF was: spr┅⌬ */() {
      return new sprstg(1000L * System.currentTimeMillis() - spr_u2031_);
   }

   public static sprstg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprobh) {
         return new sprstg((sprobh)object);
      } else {
         return object != null ? new sprstg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */()) : null;
      }
   }
}
