package com.spire.presentation.packages;

public class sprbfea extends sprxfea {
   private final boolean spr_u201D_;
   private final spreen spr_u2031_;

   public boolean spr_u232C__u00A9__uFEFF__u2014_/* $VF was: spr⌬©﻿— */() {
      return this.spr_u201D_;
   }

   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() {
      return this.spr_u2031_;
   }

   public sprbfea(spreen spreen, boolean i) {
      this.spr_u2031_ = spreen;
      this.spr_u201D_ = (boolean)i;
   }

   public sprbfea(spreen spreen) {
      this(spreen, false);
   }

   @Override
   public sprvsea spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */() {
      return new sprvsea(this.spr_u2031_, this.spr_u201D_);
   }
}
