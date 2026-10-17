package com.spire.presentation.packages;

import java.io.IOException;

public class sprabq extends sprmjq {
   public final sprpaq spr_u2031_;

   public long spr_u203C_;
   public long spr_u201D_;

   public sprabq(sprpaq sprpaq, sprwda sprwda) {
      super(sprwda);
      this.spr_u2031_ = sprpaq;
      this.spr_u203C_ = 0L;
      this.spr_u201D_ = 0L;
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      super.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
      if (this.spr_u201D_ == 0L) {
         this.spr_u201D_ = this.spr_u2031_.spr_u2592__u2536_/* $VF was: spr▒┶ */();
      }

      this.spr_u203C_ += i;
      sprpaq.spr_u3028__u2533_/* $VF was: spr〨┳ */(this.spr_u2031_).spr_u2514__u00AE_/* $VF was: spr└® */(this.spr_u203C_, this.spr_u201D_, this.spr_u203C_ == this.spr_u201D_);
   }
}
