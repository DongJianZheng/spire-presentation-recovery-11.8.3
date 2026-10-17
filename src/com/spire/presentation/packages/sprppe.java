package com.spire.presentation.packages;

import java.io.IOException;

public class sprppe implements sprhg {
   private boolean spr_u203C_;
   private int spr_u201D_;
   private sprkwe spr_u2031_;

   @Override
   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public spra spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(int i, boolean j) throws IOException {
      if (j) {
         if (!this.spr_u203C_) {
            throw new IOException(
               sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "';\u0012/\u000b \u000b7B7\u0003$\u0011c\u000f6\u00117B!\u0007c\u0001,\f0\u00161\u0017 \u0016&\u0006cJ0\u0007&B\u001bLu[sB{LrVmPj"
               )
            );
         } else {
            return this.spr_u2031_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
         }
      } else {
         return this.spr_u2031_.spr_u25A0__u222B_/* $VF was: spr■∫ */(this.spr_u203C_, i);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new spraqe(ioexception.getMessage());
      }
   }

   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return this.spr_u2031_.spr_u2154__u222B_/* $VF was: spr⅔∫ */(this.spr_u203C_, this.spr_u201D_);
   }

   public sprppe(boolean i, int j, sprkwe sprkwe) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = sprkwe;
   }
}
