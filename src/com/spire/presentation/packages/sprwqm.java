package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwqm extends sprqqe {
   private sprwqm(int value) {
      this(new sprktm((long)value));
   }

   private sprwqm(sprktm value) {
      this.spr_u2031_ = value;
   }

   public static final sprwqm spr_u2046_ = new sprwqm(4);
   public static final sprwqm spr_u2122_ = new sprwqm(2);
   public static final int spr_u2021_ = 6;
   public static final sprwqm spr_u2022_ = new sprwqm(5);
   public static final sprwqm spr_u00AE_ = new sprwqm(3);
   public static final sprwqm spr_u00A9_ = new sprwqm(1);
   public static final int spr_u2019_ = 2;
   public static final int spr_u00B6_ = 4;
   public static final sprwqm spr_u201C_ = new sprwqm(0);
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 0;
   public static final sprwqm spr_u203C_ = new sprwqm(6);
   public static final int spr_u201D_ = 5;
   private final sprktm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static sprwqm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprwqm) {
         return (sprwqm)object;
      } else {
         return object != null ? new sprwqm(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }
}
