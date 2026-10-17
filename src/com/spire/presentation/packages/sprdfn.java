package com.spire.presentation.packages;

import java.io.IOException;

public class sprdfn implements sprqp {
   private sprden spr_u2031_;

   public sprdfn(sprden sprden) {
      this.spr_u2031_ = sprden;
   }

   public static sprqcn spr_u2538__u2502_/* $VF was: spr┸│ */(sprden sprden) throws IOException {
      return new sprqcn(sprden.spr_u2581__u21C6_/* $VF was: spr▁⇆ */());
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return spr_u2538__u2502_/* $VF was: spr┸│ */(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(ioexception.getMessage());
      }
   }

   @Override
   public sprco spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      return this.spr_u2031_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }
}
