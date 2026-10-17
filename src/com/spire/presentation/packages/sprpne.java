package com.spire.presentation.packages;

import java.io.IOException;

public class sprpne implements sprao {
   public final sprbne spr_u2026_;
   public final sprbne spr_u2031_;

   private int spr_u203C_;
   private final int spr_u201D_;

      public sprpne(com.spire.presentation.packages.sprbne arg0, com.spire.presentation.packages.sprbne arg1) {
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      super();
      com.spire.presentation.packages.sprbne recoveredValue0 = ((com.spire.presentation.packages.sprpne)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprbne)(recoveredValue0)).spr_u2339_();
      this.spr_u201D_ = recoveredValue1;
      return;
   }


   @Override
   public spra spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      if (this.spr_u203C_ == this.spr_u201D_) {
         return null;
      } else {
         spra spra;
         if ((spra = this.spr_u2026_.spr_u2026__u222B_/* $VF was: spr…∫ */(this.spr_u203C_++)) instanceof sprbne) {
            return ((sprbne)spra).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         } else {
            return spra instanceof sprere ? ((sprere)spra).spr_u2515__u222B_/* $VF was: spr┕∫ */() : spra;
         }
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u2031_;
   }
}
