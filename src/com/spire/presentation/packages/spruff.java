package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class spruff implements AlgorithmParameterSpec {
      private spruff(sprhvf parameters) {
      this.spr_u203C_ = parameters.spr_u232D__uFEFF__u2014_();
   }

   private static Map spr_u00B6_ = new HashMap();
   public static final spruff spr_u201C_ = new spruff(sprhvf.spr_u00B6_);
   public static final spruff spr_u2018_ = new spruff(sprhvf.spr_u00A9_);
   public static final spruff spr_u2020_ = new spruff(sprhvf.spr_u00AC_);
   public static final spruff spr_u2026_ = new spruff(sprhvf.spr_uFE3B_);
   private final String spr_u203C_;
   public static final spruff spr_u201D_ = new spruff(sprhvf.spr_u2019_);
   public static final spruff spr_u2031_ = new spruff(sprhvf.spr_u203C_);

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   static {
      spr_u00B6_.put(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("RqNpPuN3\t6"), spr_u2020_);
      spr_u00B6_.put(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(v4w*r45p3"), spr_u2031_);
      spr_u00B6_.put(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("RqNpPuN=\t2"), spr_u201C_);
      spr_u00B6_.put(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(v4w*r4;s1"), spr_u201D_);
      spr_u00B6_.put(sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("kHwIiLw\r5\r6"), spr_u2018_);
      spr_u00B6_.put(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("l2p3n6pw0q5"), spr_u2026_);
   }

   public static spruff spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (spruff)spr_u00B6_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }
}
