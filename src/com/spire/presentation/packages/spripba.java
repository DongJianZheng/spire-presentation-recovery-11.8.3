package com.spire.presentation.packages;

import com.spire.presentation.drawing.FillFormat;

public class spripba implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u250D__u2539_/* $VF was: spr┍┹ */(int i, FillFormat fillformat) {
      this.spr_u2031_.add(i, fillformat);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public FillFormat get(int i) {
      return (FillFormat)this.spr_u2031_.get(i);
   }

   public void spr_u21A1__u253A_/* $VF was: spr↡┺ */(FillFormat fillformat) {
      this.spr_u2031_.remove(fillformat);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public int spr_u21C6__u253A_/* $VF was: spr⇆┺ */(FillFormat fillformat) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, fillformat);
   }
}
