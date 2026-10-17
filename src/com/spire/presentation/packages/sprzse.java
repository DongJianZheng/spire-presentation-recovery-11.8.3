package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprzse extends InputStream {
   private InputStream spr_u203C_;
   private final sprkwe spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ == null) {
         if (!this.spr_u2031_) {
            return -1;
         }

         sprwf sprwfx;
         if ((sprwfx = (sprwf)this.spr_u201D_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) == null) {
            return -1;
         }

         this.spr_u2031_ = false;
         this.spr_u203C_ = sprwfx.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      int l = 0;

      int k;
      do {
         while ((k = this.spr_u203C_.read(abyte, i + l, j - l)) < 0) {
            sprwf sprwf;
            if ((sprwf = (sprwf)this.spr_u201D_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) == null) {
               this.spr_u203C_ = null;
               if (l < 1) {
                  return -1;
               }

               return l;
            }

            this.spr_u203C_ = sprwf.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
         }
      } while ((l += k) != j);

      return l;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ == null) {
         if (!this.spr_u2031_) {
            return -1;
         }

         sprwf sprwfx;
         if ((sprwfx = (sprwf)this.spr_u201D_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) == null) {
            return -1;
         }

         this.spr_u2031_ = false;
         this.spr_u203C_ = sprwfx.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      sprzse sprzse = this;

      int i;
      while ((i = sprzse.spr_u203C_.read()) < 0) {
         sprwf sprwf;
         if ((sprwf = (sprwf)this.spr_u201D_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) == null) {
            this.spr_u203C_ = null;
            return -1;
         }

         sprzse = this;
         this.spr_u203C_ = sprwf.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */();
      }

      return i;
   }

   public sprzse(sprkwe sprkwe) {
      this.spr_u201D_ = sprkwe;
   }
}
