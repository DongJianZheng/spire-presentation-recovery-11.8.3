package com.spire.presentation.packages;

import java.io.IOException;

public class sprpme implements sprbl {
   private sprkwe spr_u2031_;

   public sprpme(sprkwe sprkwe) {
      this.spr_u2031_ = sprkwe;
   }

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
      return this.spr_u2031_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return new sprcwe(this.spr_u2031_.spr_u2581__u21C6_/* $VF was: spr▁⇆ */(), false);
   }
}
