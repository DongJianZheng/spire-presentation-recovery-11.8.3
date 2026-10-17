package com.spire.presentation.packages;

public class sprjwe extends sprkra implements sprkj {
   private sprase spr_u201D_;
   private sprkte spr_u2031_;

   public sprjwe(sprkte sprkte) {
      this.spr_u2031_ = sprkte;
   }

   public static sprjwe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprjwe) {
         return (sprjwe)object;
      } else if (object instanceof spryte) {
         return new sprjwe(sprase.spr_u2516__u201C_/* $VF was: spr┖“ */((spryte)object, false));
      } else {
         return object instanceof sprkte ? new sprjwe((sprkte)object) : new sprjwe(sprkte.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      }
   }

   public sprjwe(sprase sprase) {
      this.spr_u201D_ = sprase;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : new sprhse(false, 0, this.spr_u201D_);
   }

   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_ : this.spr_u201D_;
   }

   public boolean spr_u2543__u222B_/* $VF was: spr╃∫ */() {
      return this.spr_u2031_ != null;
   }
}
