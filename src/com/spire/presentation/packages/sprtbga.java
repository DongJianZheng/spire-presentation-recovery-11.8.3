package com.spire.presentation.packages;

import java.awt.Color;

public final class sprtbga extends sprubga {
   private Color spr_u201D_;
   private int spr_u2031_;

   public sprtbga(int i, Color color) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = color;
   }

   @Override
   public void spr_u2521__u2021__uFEFF__u2014_/* $VF was: spr┡‡﻿— */(sprocga sprocga) {
      if (sprocga.spr_u21AE_.spr_u2031_) {
         sprocga.spr_u2243__u2026_/* $VF was: spr≃… */()
            .setPaint(new sprtxfa(this.spr_u2031_, sprocga.spr_u2030_, sprocga.spr_u2533__u2021__uFEFF__u2014_/* $VF was: spr┳‡﻿— */(this.spr_u201D_), sprocga.spr_u21AE_.spr_u2020_));
      } else {
         sprocga.spr_u2243__u2026_/* $VF was: spr≃… */().setPaint(new sprtxfa(this.spr_u2031_, sprocga.spr_u2030_, sprocga.spr_u2533__u2021__uFEFF__u2014_/* $VF was: spr┳‡﻿— */(this.spr_u201D_)));
      }
   }
}
