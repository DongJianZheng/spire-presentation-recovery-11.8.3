package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprvdf implements AlgorithmParameterSpec {
   private sprvdf(sprxuf value) {
      this.spr_u2026_ = value.spr_u232D__uFEFF__u2014_();
   }

   public static final sprvdf spr_u00AE_ = new sprvdf(sprxuf.spr_u203C_);
   public static final sprvdf spr_u00A9_ = new sprvdf(sprxuf.spr_u00B6_);
   public static final sprvdf spr_u2019_ = new sprvdf(sprxuf.spr_u2020_);
   public static final sprvdf spr_u00B6_ = new sprvdf(sprxuf.spr_u2046_);
   private static Map spr_u201C_ = new HashMap();
   public static final sprvdf spr_u2018_ = new sprvdf(sprxuf.spr_u00A7_);
   public static final sprvdf spr_u2020_ = new sprvdf(sprxuf.spr_u2022_);
   private final String spr_u2026_;
   public static final sprvdf spr_u203C_ = new sprvdf(sprxuf.spr_uFEFF__u2014_);
   public static final sprvdf spr_u201D_ = new sprvdf(sprxuf.spr_u2026_);
   public static final sprvdf spr_u2031_ = new sprvdf(sprxuf.spr_u203B_);

   public static sprvdf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprvdf)spr_u201C_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }
}
