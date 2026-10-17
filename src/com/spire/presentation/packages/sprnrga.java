package com.spire.presentation.packages;

public abstract class sprnrga {
   private sprvfia[] spr_u203C_;
   private String spr_u201D_;
   private boolean spr_u2031_ = true;

   public boolean spr_u2517__u2022__uFEFF__u2014_/* $VF was: spr┗•﻿— */() {
      return this.spr_u2031_;
   }

   public boolean spr_u222B__u2022__uFEFF__u2014_/* $VF was: spr∫•﻿— */(sprnrga sprnrga) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_, sprnrga.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2031_ != sprnrga.spr_u2031_) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         return sprnrga.spr_u203C_ == null;
      }

      if (sprnrga.spr_u203C_ != null && this.spr_u203C_.length == sprnrga.spr_u203C_.length) {
         int i;
         for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
            if (!this.spr_u203C_[i].spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(sprnrga.spr_u203C_[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public sprnrga(String s, sprvfia[] asprvfia) {
      this.spr_u201D_ = s;
      this.spr_u203C_ = asprvfia;
   }

   public void spr_u322C__u20DD__u2031__uFEFF__u2014_/* $VF was: spr㈬⃝‱﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
