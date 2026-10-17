package com.spire.presentation.packages;

public class sprhob extends sprkra {
   public static final int spr_u00A9_ = 32768;
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 16;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 32;
   private int spr_u2020_ = 0;
   public static final int spr_u2026_ = 64;
   public static final int spr_u203C_ = 8;
   public static final int spr_u201D_ = 128;
   public static final int spr_u2031_ = 2;

   public sprhob(int i) {
      this.spr_u2020_ = i;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprzfe(this.spr_u2020_).spr_u201C_/* $VF was: spr“ */();
   }
}
