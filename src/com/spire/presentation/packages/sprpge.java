package com.spire.presentation.packages;

public class sprpge extends sprmra {
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 8;
   public static final int spr_u2018_ = 16;
   public static final int spr_u2020_ = 64;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 32;
   public static final int spr_u201D_ = 128;

   public sprpge(sprmra sprmra) {
      super(sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */(), sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */());
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("sfIp^bMf~fOwizMf\u0007#\r{"))
         .append(Integer.toHexString(((sprmra)this).spr_u203C_[0] & 255))
         .toString();
   }

   public sprpge(int i) {
      super(spr_u2587__u201D_/* $VF was: spr▇” */(i), spr_u2476__u201D_/* $VF was: spr⑶” */(i));
   }
}
