package com.spire.presentation.packages;

public class sprhlha extends spryup {
   public final sprzeha spr_u201D_;
   public final sprqkha spr_u2031_;
   public final sprojha spr_u203C_;

   @Override
   public void spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */() {
      synchronized (this.spr_u203C_) {
         sprhlha sprhlha = this;

         while (sprhlha.spr_u201D_ != null && this.spr_u203C_ != null && !this.spr_u201D_.spr_u2500__u21C7__uFEFF__u2014_/* $VF was: spr─⇇﻿— */()) {
            this.spr_u203C_.spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
            sprhlha = this;
            this.spr_u201D_.spr_u3004__u21C7__uFEFF__u2014_/* $VF was: spr〄⇇﻿— */(false);
            this.spr_u201D_.run();
         }

         if (this.spr_u201D_ != null) {
            sprqkha.spr_u2594__u21C7__uFEFF__u2014_/* $VF was: spr▔⇇﻿— */(this.spr_u2031_).remove(this.spr_u201D_);
         }
      }
   }

   public sprhlha(sprqkha sprqkha, sprojha sprojha, sprzeha sprzeha) {
      this.spr_u2031_ = sprqkha;
      this.spr_u203C_ = sprojha;
      this.spr_u201D_ = sprzeha;
   }
}
