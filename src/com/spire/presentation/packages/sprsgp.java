package com.spire.presentation.packages;

@sprtea
public class sprsgp extends sprqep {
   private sprwvn spr_u201D_ = new sprwvn();
   private spralq spr_u2031_ = new spralq();

   @sprtea
   @Override
   public sprwvn spr_u2022__u250D_/* $VF was: spr•┍ */() {
      return this.spr_u201D_ != null && this.spr_u201D_.size() != 0 ? this.spr_u201D_ : new sprwvn();
   }

   @sprtea
   public void spr_u2587__u251F_/* $VF was: spr▇┟ */(byte[] abyte) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprwvn();
      }

      sprhkp sprhkp = new sprhkp(abyte);
      int i = sprhkp.hashCode();
      if (!this.spr_u2031_.containsKey(i)) {
         this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, sprhkp);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprhkp);
      }
   }

   @sprtea
   public void spr_u2551__u251F_/* $VF was: spr║┟ */(sprsgp sprsgp) {
      if (this.spr_u201D_.size() > 0) {
         for (Object __recoveredObject31 : this.spr_u201D_) { spriep spriep = (spriep)__recoveredObject31;
            int i = spriep.hashCode();
            if (!sprsgp.spr_u2031_.containsKey(i)) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprsgp.spr_u201D_, spriep);
               sprsgp.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, spriep);
            }
         }
      }
   }

   @sprtea
   public void spr_u201C__u2527_/* $VF was: spr“┧ */(String s) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprwvn();
      }

      sprxgp sprxgp = new sprxgp(s);
      int i = sprxgp.hashCode();
      if (!this.spr_u2031_.containsKey(i)) {
         this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, sprxgp);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprxgp);
      }
   }
}
