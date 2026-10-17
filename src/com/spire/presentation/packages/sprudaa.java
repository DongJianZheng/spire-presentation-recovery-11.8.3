package com.spire.presentation.packages;

import com.spire.presentation.drawing.EffectStyle;

@sprtea
public class sprudaa implements Cloneable {
   private sprwvn spr_u2020_;
   private sprwvn spr_u2026_;
   private String spr_u203C_;
   private sprwvn spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public sprudaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprudaa a;
      sprudaa sprudaax = a = (sprudaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprudaax.spr_u2031_ = new sprwvn();
      a.spr_u2026_ = new sprwvn();
      sprudaax.spr_u2020_ = new sprwvn();
      return sprudaax;
   }

   public sprudaa() {
      this.spr_u2026_ = new sprwvn();
      this.spr_u2020_ = new sprwvn();
      this.spr_u201D_ = new sprwvn();
   }

   @sprtea
   public EffectStyle spr_u250A__u25A9_/* $VF was: spr┊▩ */(int i) {
      if (this.spr_u201D_.size() == 0) {
         return new EffectStyle();
      }

      if (i >= this.spr_u201D_.size()) {
         i = this.spr_u201D_.size() - 1;
      }

      return (EffectStyle)this.spr_u201D_.get(i);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }
}
