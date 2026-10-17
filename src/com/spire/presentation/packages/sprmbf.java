package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprmbf implements AlgorithmParameterSpec {
      private sprmbf(spryeg parameters) {
      this.spr_u201C_ = parameters.spr_u232D__uFEFF__u2014_();
   }

   public static final sprmbf spr_u00B6_ = new sprmbf(spryeg.spr_u2020_);
   private final String spr_u201C_;
   public static final sprmbf spr_u2018_ = new sprmbf(spryeg.spr_u2026_);
   public static final sprmbf spr_u2020_ = new sprmbf(spryeg.spr_u2122_);
   public static final sprmbf spr_u2026_ = new sprmbf(spryeg.spr_u2019_);
   public static final sprmbf spr_u203C_ = new sprmbf(spryeg.spr_u00A9_);
   private static Map spr_u201D_ = new HashMap();
   public static final sprmbf spr_u2031_ = new sprmbf(spryeg.spr_u2031_);

   static {
      spr_u201D_.put(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00071\u001b0\u0019s\\v"), spr_u203C_);
      spr_u201D_.put(sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]dZx[z\u0019<\u001f"), spr_u2026_);
      spr_u201D_.put(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00071\u001b0\u0019}\\r"), spr_u2031_);
      spr_u201D_.put(sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]dZx[z\u0017?\u001d"), spr_u2020_);
      spr_u201D_.put(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a+\u001d7\u001c5XuXv"), spr_u00B6_);
      spr_u201D_.put(sprjmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("y@~\\\u007f^;\u001c=\u0019"), spr_u2018_);
   }

   public static sprmbf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprmbf)spr_u201D_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }
}
