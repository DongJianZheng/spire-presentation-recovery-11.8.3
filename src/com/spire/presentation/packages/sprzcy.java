package com.spire.presentation.packages;

import com.spire.presentation.TriState;

@sprtea
public class sprzcy extends sprohy {
   public void spr_u3020__u2586_/* $VF was: spr〠▆ */(Short oshort) {
      if (oshort != null) {
         this.spr_u00AC_ = oshort;
      }

      this.spr_u2534__u2586_/* $VF was: spr┴▆ */(8388608, oshort != null);
   }

   public void spr_u2522__u2586_/* $VF was: spr┢▆ */(sprfey sprfey) {
      this.spr_u2122_ = sprfey;
      this.spr_u2534__u2586_/* $VF was: spr┴▆ */(16777216, sprfey != null);
   }

   public Short spr_u2578__u2586_/* $VF was: spr╸▆ */() {
      return this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(8388608) ? this.spr_u00AC_ : null;
   }

   public void spr_u2543__u2585_/* $VF was: spr╃▅ */(int i) {
      this.spr_uFE3B_ = i == TriState.TRUE.getValue();
      this.spr_u2534__u2586_/* $VF was: spr┴▆ */(33554432, i != TriState.NULL.getValue());
   }

   public int spr_u258F__u2585_/* $VF was: spr▏▅ */() {
      if (this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(33554432)) {
         return this.spr_uFE3B_ ? TriState.TRUE.getValue() : TriState.FALSE.getValue();
      } else {
         return TriState.NULL.getValue();
      }
   }

   public sprfey spr_u2446__u2586_/* $VF was: spr⑆▆ */() {
      return this.spr_u215C__u2585_/* $VF was: spr⅜▅ */(16777216) ? this.spr_u2122_ : null;
   }

   @Override
   public String toString() {
      StringBuilder a;
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a = new StringBuilder(), sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("2A\u001eP6b#\\\u0005A\u0016P\u000fK\b\u001d"));
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a, super.toString());
      return a.toString();
   }
}
