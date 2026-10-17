package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class spribf implements AlgorithmParameterSpec {
      private spribf(sprvmg parameters) {
      this.spr_u00B6_ = sprkoe.spr_u2543__u201D_(parameters.spr_u232D__uFEFF__u2014_());
   }

   private final String spr_u00B6_;
   public static final spribf spr_u201C_ = new spribf(sprvmg.spr_u2020_);
   public static final spribf spr_u2018_ = new spribf(sprvmg.spr_u2031_);
   public static final spribf spr_u2020_ = new spribf(sprvmg.spr_u203C_);
   public static final spribf spr_u2026_ = new spribf(sprvmg.spr_u2018_);
   private static Map spr_u203C_ = new HashMap();
   public static final spribf spr_u201D_ = new spribf(sprvmg.spr_u201D_);
   public static final spribf spr_u2031_ = new spribf(sprvmg.spr_u201C_);

   static {
      spr_u203C_.put(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00073\u0007+\u00066\u001b2\\"), spr_u2031_);
      spr_u203C_.put(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("wH\u007fHgIzT~\u0012"), spr_u2026_);
      spr_u203C_.put(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00073\u0007+\u00066\u001b2["), spr_u2018_);
      spr_u203C_.put(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("wH\u007fHgIzT~\u0013>@vR"), spr_u201C_);
      spr_u203C_.put(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u00073\u0007+\u00066\u001b2]r\u000f:\u001d"), spr_u2020_);
      spr_u203C_.put(sprxub.spr_u2156__u201C_/* $VF was: spr⅖“ */("wH\u007fHgIzT~\u0014>@vR"), spr_u201D_);
   }

   public static spribf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (spribf)spr_u203C_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }
}
