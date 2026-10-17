package com.spire.presentation.packages;

@sprtea
public class sprgln implements Cloneable {
   private String spr_u203C_;
   private boolean spr_u201D_ = true;
   private String spr_u2031_;

   @sprtea
   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprgln spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprgln)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @sprtea
   public void spr_u2155__u2504_/* $VF was: spr⅕┄ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_u203C_ = s;
   }

   @sprtea
   public boolean spr_u2046__u2505_/* $VF was: spr⁆┅ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2031_ = s;
   }

   @sprtea
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }
}
