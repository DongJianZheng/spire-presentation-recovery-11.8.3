package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.List;

public class sprkci {
   private List<String> spr_u201D_ = new ArrayList<>();
   private List<AlgorithmParameterSpec> spr_u2031_ = new ArrayList<>();

   public sprkci spr_u2327__u233E_/* $VF was: spr⌧⌾ */(String s, AlgorithmParameterSpec algorithmparameterspec) {
      this.spr_u201D_.add(s);
      this.spr_u2031_.add(algorithmparameterspec);
      return this;
   }

   public sprpzh spr_u2535__u2013_/* $VF was: spr┵– */() {
      if (this.spr_u201D_.isEmpty()) {
         throw new IllegalStateException(
            sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "R\u001d_\u0012^\b\u0011\u001fP\u0010]\\S\tX\u0010U\\F\u0015E\u0014\u0011\u0012^\\P\u0010V\u0013C\u0015E\u0014\\\\_\u001d\\\u0019B\\P\u0018U\u0019U"
            )
         );
      } else {
         return new sprpzh(this);
      }
   }

   public sprkci spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      this.spr_u201D_.add(s);
      this.spr_u2031_.add(null);
      return this;
   }

   public static java.util.List spr_u251E__u233E_(com.spire.presentation.packages.sprkci arg0) {
      java.util.List recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static java.util.List spr_u2589__u233E_(com.spire.presentation.packages.sprkci arg0) {
      java.util.List recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
