package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprqbf implements AlgorithmParameterSpec {
      private sprqbf(sprwuf parameters) {
      this.spr_u2026_ = sprkoe.spr_u2543__u201D_(parameters.spr_u232D__uFEFF__u2014_());
   }

   private static Map spr_u00B6_ = new HashMap();
   public static final sprqbf spr_u201C_ = new sprqbf(sprwuf.spr_u203C_);
   public static final sprqbf spr_u2018_ = new sprqbf(sprwuf.spr_u00B6_);
   public static final sprqbf spr_u2020_ = new sprqbf(sprwuf.spr_u00A9_);
   private final String spr_u2026_;
   public static final sprqbf spr_u203C_ = new sprqbf(sprwuf.spr_u201C_);
   public static final sprqbf spr_u201D_ = new sprqbf(sprwuf.spr_u2019_);
   public static final sprqbf spr_u2031_ = new sprqbf(sprwuf.spr_u201D_);

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      spr_u00B6_.put(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5*<6,foa"), spr_u201C_);
      spr_u00B6_.put(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFYZI\b\r\u0007"), spr_u2020_);
      spr_u00B6_.put(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("8'1;!oclg"), spr_u203C_);
      spr_u00B6_.put(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("PFYZI\n\n\r\u0016^^L"), spr_u2031_);
      spr_u00B6_.put(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5*<6,dhks2; "), spr_u201D_);
      spr_u00B6_.put(sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("TB]^M\n\u000f\t\u000b\u0016^^L"), spr_u2018_);
   }

   public static sprqbf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprqbf)spr_u00B6_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }
}
