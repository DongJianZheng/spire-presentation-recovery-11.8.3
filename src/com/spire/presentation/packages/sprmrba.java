package com.spire.presentation.packages;

import com.spire.presentation.TextLineFormat;

public class sprmrba implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u232B__u3004_/* $VF was: spr⌫〄 */(int i, TextLineFormat textlineformat) {
      this.spr_u2031_.add(i, textlineformat);
   }

   public TextLineFormat spr_u2534_/* $VF was: spr┴ */(int i) {
      return (TextLineFormat)this.spr_u2031_.get(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public int spr_u201C__u3020_/* $VF was: spr“〠 */(TextLineFormat textlineformat) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, textlineformat);
   }

   public void spr_u2587__u3004_/* $VF was: spr▇〄 */(TextLineFormat textlineformat) {
      this.spr_u2031_.remove(textlineformat);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }
}
