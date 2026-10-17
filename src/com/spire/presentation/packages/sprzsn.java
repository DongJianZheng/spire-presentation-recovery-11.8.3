package com.spire.presentation.packages;

@sprtea
public class sprzsn<T> {
   private sprszm spr_u201D_;
   private sprkdo spr_u2031_;

   public T spr_u232C__u250E_/* $VF was: spr⌬┎ */() {
      sprown sprown = null;
      switch (this.spr_u2031_.spr_u00B6_) {
         case 0:

            if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 2) {
               return (T)(new sprown(this.spr_u201D_));
            }
            break;
         case 1:
            if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 4) {
               sprown = new sprown(this.spr_u201D_);
            }
      }

      return (T)sprown;
   }

   public sprszm spr_u2328__u250E_/* $VF was: spr⌨┎ */() {
      return this.spr_u201D_;
   }

   public sprkdo spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public T spr_uFE34__u2512_/* $VF was: spr︴┒ */() {
      sprwao sprwao = null;
      switch (this.spr_u2031_.spr_u00B6_) {
         case 0:

            if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() == 2) {
               return (T)(new sprwao(this.spr_u201D_));
            }
            break;
         case 1:
            if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() >= 4) {
               sprwao = new sprwao(this.spr_u201D_);
            }
      }

      return (T)sprwao;
   }

   public sprzsn(sprkdo sprkdo, sprszm sprszm) {
      this.spr_u2031_ = sprkdo;
      this.spr_u201D_ = sprszm;
   }
}
