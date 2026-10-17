package com.spire.presentation.packages;

import java.io.IOException;

public class sprbse implements sprui {
   private final sprkwe spr_u201D_;
   private final int spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new spraqe(ioexception.getMessage(), ioexception);
      }
   }

   @Override
   public spra spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      return this.spr_u201D_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return new spriqe(this.spr_u2031_, this.spr_u201D_.spr_u2581__u21C6_/* $VF was: spr▁⇆ */());
   }

   public sprbse(int i, sprkwe sprkwe) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprkwe;
   }
}
