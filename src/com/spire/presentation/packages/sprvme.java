package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvme extends sprkra {
   private sprvme(sprooe value) {
      this.spr_u2020_ = value;
   }

   private sprvme(int value) {
      this(new sprooe((long)value));
   }

   public static final int spr_u2046_ = 3;
   public static final sprvme spr_u2122_ = new sprvme(3);
   public static final int spr_u2021_ = 2;
   public static final sprvme spr_u2022_ = new sprvme(2);
   public static final sprvme spr_u00AE_ = new sprvme(6);
   public static final int spr_u00A9_ = 0;
   public static final int spr_u2019_ = 6;
   public static final sprvme spr_u00B6_ = new sprvme(0);
   public static final int spr_u201C_ = 1;
   public static final sprvme spr_u2018_ = new sprvme(1);
   private sprooe spr_u2020_;
   public static final int spr_u2026_ = 5;
   public static final sprvme spr_u203C_ = new sprvme(5);
   public static final sprvme spr_u201D_ = new sprvme(4);
   public static final int spr_u2031_ = 4;

   public static sprvme spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvme) {
         return (sprvme)object;
      } else {
         return object != null ? new sprvme(sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2020_;
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
   }
}
