package com.spire.presentation.collections;

import com.spire.presentation.TextLineFormat;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;

public class LineStyleList implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2587__u3004_/* $VF was: spr▇〄 */(TextLineFormat textlineformat) {
      this.spr_u2031_.remove(textlineformat);
   }

   public int spr_u201C__u3020_/* $VF was: spr“〠 */(TextLineFormat textlineformat) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, textlineformat);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public TextLineFormat get(int i) {
      return (TextLineFormat)this.spr_u2031_.get(i);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public void spr_u232B__u3004_/* $VF was: spr⌫〄 */(int i, TextLineFormat textlineformat) {
      this.spr_u2031_.add(i, textlineformat);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }
}
