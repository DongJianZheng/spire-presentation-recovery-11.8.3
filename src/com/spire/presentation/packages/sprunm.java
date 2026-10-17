package com.spire.presentation.packages;

public class sprunm extends sprdye {
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 64;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 16;
   public static final int spr_u201D_ = 128;
   public static final int spr_u2031_ = 32;

   public sprunm(int i) {
      super(spr_u2587__u201D_/* $VF was: spr▇” */(i), spr_u2476__u201D_/* $VF was: spr⑶” */(i));
   }

   public boolean spr_u215A__u21AE_/* $VF was: spr⅚↮ */(int i) {
      return (this.spr_u25A1__u201C_/* $VF was: spr□“ */() & i) == i;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("<g\u0006q\u0011c\u0002g1g\u0000v&{\u0002gH\"Bz"))
         .append(Integer.toHexString(this.spr_u25A1__u201C_/* $VF was: spr□“ */()))
         .toString();
   }

   public sprunm(sprgbf sprgbf) {
      super(sprgbf.spr_u00A7__u00AC_/* $VF was: spr§¬ */(), sprgbf.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */());
   }
}
