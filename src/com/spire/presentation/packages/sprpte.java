package com.spire.presentation.packages;

import java.io.IOException;

public class sprpte implements sprbl {
   public final sprere spr_u2026_;
   public final sprere spr_u203C_;

   private final int spr_u201D_;
   private int spr_u2031_;

      public sprpte(com.spire.presentation.packages.sprere arg0, com.spire.presentation.packages.sprere arg1) {
      this.spr_u203C_ = arg0;
      this.spr_u2026_ = arg1;
      super();
      com.spire.presentation.packages.sprere recoveredValue0 = ((com.spire.presentation.packages.sprpte)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprere)(recoveredValue0)).spr_u2339_();
      this.spr_u201D_ = recoveredValue1;
      return;
   }


   @Override
   public spra spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      if (this.spr_u2031_ == this.spr_u201D_) {
         return null;
      } else {
         spra spra;
         if ((spra = this.spr_u203C_.spr_u2026__u222B_/* $VF was: spr…∫ */(this.spr_u2031_++)) instanceof sprbne) {
            return ((sprbne)spra).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         } else {
            return spra instanceof sprere ? ((sprere)spra).spr_u2515__u222B_/* $VF was: spr┕∫ */() : spra;
         }
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u2026_;
   }
}
