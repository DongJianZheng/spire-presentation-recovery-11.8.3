package com.spire.presentation.packages;

import java.io.IOException;

public class sprpcn implements sprno {
   private sprden spr_u2031_;

   @Override
   public sprco spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      return this.spr_u2031_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   public static sprrym spr_u2538__u2502_/* $VF was: spr┸│ */(sprden sprden) throws IOException {
      try {
         return new sprrym(new sprfdn(sprden.spr_u2581__u21C6_/* $VF was: spr▁⇆ */()));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprign(illegalargumentexception.getMessage(), illegalargumentexception);
      }
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return spr_u2538__u2502_/* $VF was: spr┸│ */(this.spr_u2031_);
   }

   public sprpcn(sprden sprden) {
      this.spr_u2031_ = sprden;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("tz`vmq!`n4fqu4EQS4nvkqb`"), ioexception);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprhbn(spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010e\u0004i\tnE\u007f\n+\u0002n\u0011+!N7+\ni\u000fn\u0006\u007f"), illegalargumentexception);
      }
   }
}
