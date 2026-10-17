package com.spire.presentation.packages;

public enum sprtfea {
   spr_u2020_,
   spr_u201D_,
   spr_u203C_,
   spr_u2031_,
   spr_u2026_;

   public boolean spr_u2159__u2013__uFEFF__u2014_/* $VF was: spr⅙–﻿— */() {
      return this == spr_u203C_;
   }

   static {
      sprtfea[] asprtfea = new sprtfea[5];
      boolean flag = true;
      asprtfea[0] = spr_u2020_;
      asprtfea[1] = spr_u201D_;
      asprtfea[2] = spr_u203C_;
      asprtfea[3] = spr_u2031_;
      asprtfea[4] = spr_u2026_;
   }

   public boolean spr_u2021__u2013__uFEFF__u2014_/* $VF was: spr‡–﻿— */() {
      return this == spr_u2031_ || this == spr_u201D_ || this == spr_u203C_;
   }

   public boolean spr_u2578__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╸﻿—﻿— */() {
      return this == spr_u201D_;
   }
}
