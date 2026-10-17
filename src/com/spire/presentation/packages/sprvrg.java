package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Date;

public class sprvrg extends sprozg {
   public static long spr_u2031_ = 1072915200000L;

   public static sprvrg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprozg) {
         return new sprvrg((sprozg)object);
      } else {
         return object != null ? new sprvrg(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */()) : null;
      }
   }

   @Override
   public String toString() {
      return new Date(this.spr_u2026__u232E_/* $VF was: spr…⌮ */()).toString();
   }

   public sprvrg(BigInteger biginteger) {
      super(biginteger);
   }

   public sprvrg(sprozg sprozg) {
      this(sprozg.spr_u2540_/* $VF was: spr╀ */());
   }

   public sprvrg(long i) {
      super(i);
   }

   public static sprvrg spr_u2505__u232C_/* $VF was: spr┅⌬ */() {
      return spr_u2533__u232C_/* $VF was: spr┳⌬ */(System.currentTimeMillis());
   }

   public static sprvrg spr_u2533__u232C_/* $VF was: spr┳⌬ */(long i) {
      return new sprvrg((i - spr_u2031_) / 1000L);
   }

   public long spr_u2026__u232E_/* $VF was: spr…⌮ */() {
      return this.spr_u2540_/* $VF was: spr╀ */().longValue() * 1000L + spr_u2031_;
   }
}
