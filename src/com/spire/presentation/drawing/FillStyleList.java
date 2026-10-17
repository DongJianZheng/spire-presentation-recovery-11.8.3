package com.spire.presentation.drawing;

import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;

public class FillStyleList implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u250D__u2539_/* $VF was: spr┍┹ */(int i, FillFormat fillformat) {
      this.spr_u2031_.add(i, fillformat);
   }

   public void spr_u21A1__u253A_/* $VF was: spr↡┺ */(FillFormat fillformat) {
      this.spr_u2031_.remove(fillformat);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public FillFormat get(int i) {
      return (FillFormat)this.spr_u2031_.get(i);
   }

   public int spr_u21C6__u253A_/* $VF was: spr⇆┺ */(FillFormat fillformat) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, fillformat);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }
}
