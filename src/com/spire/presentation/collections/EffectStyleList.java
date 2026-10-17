package com.spire.presentation.collections;

import com.spire.presentation.drawing.EffectStyle;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;

public class EffectStyleList implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2243__u3027_/* $VF was: spr≃〧 */(EffectStyle effectstyle) {
      this.spr_u2031_.remove(effectstyle);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public EffectStyle get(int i) {
      return (EffectStyle)this.spr_u2031_.get(i);
   }

   public void spr_u2536__u3020_/* $VF was: spr┶〠 */(int i, EffectStyle effectstyle) {
      this.spr_u2031_.add(i, effectstyle);
   }

   public int spr_u25D0__u3020_/* $VF was: spr◐〠 */(EffectStyle effectstyle) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, effectstyle);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }
}
