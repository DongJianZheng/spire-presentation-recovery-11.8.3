package com.spire.presentation.packages;

public class sprphga extends sprnrga {
   private sprvfia spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode();
   }

   public sprphga(sprvfia sprvfia, sprxna sprxna, sprswga sprswga, String s, sprvfia[] asprvfia) {
      super(s, asprvfia);
      if (sprswga != null) {
         sprghha sprghhax = new sprghha();
         sprswga.spr_u25CD__uFE3B__uFEFF__u2014_/* $VF was: spr◍︻﻿— */(sprghhax);
         this.spr_u201D_ = sprghhax.toString();
      }

      if (sprxna != null) {
         sprghha sprghha = new sprghha();
         sprniha.spr_u215F__u21A1__uFEFF__u2014_/* $VF was: spr⅟↡﻿— */(sprxna, sprghha);
         this.spr_u2031_ = sprghha.toString();
      }

      this.spr_u203C_ = sprvfia;
   }

   @Override
   public boolean equals(Object object) {
      sprphga sprphga = object instanceof sprphga ? (sprphga)object : null;
      if (sprphga == null) {
         return false;
      } else if (!this.spr_u203C_.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(sprphga.spr_u203C_)) {
         return false;
      } else if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprphga.spr_u2031_)) {
         return false;
      } else {
         return !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_, sprphga.spr_u201D_) ? false : super.spr_u222B__u2022__uFEFF__u2014_/* $VF was: spr∫•﻿— */(sprphga);
      }
   }
}
