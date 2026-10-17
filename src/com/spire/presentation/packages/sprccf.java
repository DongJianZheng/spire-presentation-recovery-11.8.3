package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprccf implements AlgorithmParameterSpec {
   private final String spr_u2018_;
   public static final sprccf spr_u2020_ = new sprccf(sprvuf.spr_u2018_);
   public static final sprccf spr_u2026_ = new sprccf(sprvuf.spr_u2031_);
   public static final sprccf spr_u203C_ = new sprccf(sprvuf.spr_u2026_);
   private static Map spr_u201D_ = new HashMap();
   public static final sprccf spr_u2031_ = new sprccf(sprvuf.spr_u2020_);

   public static sprccf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprccf)spr_u201D_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   static {
      spr_u201D_.put(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">z\"{8~#<`:h;`7"), spr_u203C_);
      spr_u201D_.put(spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001dA\u001c[\u0019@[\u0003]\u000b_\u0004^"), spr_u2031_);
      spr_u201D_.put(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */(">z\"{8~#:`7f6b?"), spr_u2020_);
      spr_u201D_.put(spralo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007G\u001bF\u0001A\u001a@^\u0003X"), spr_u2026_);
   }

   private sprccf(sprvuf value) {
      this.spr_u2018_ = value.spr_u232D__uFEFF__u2014_();
   }
}
