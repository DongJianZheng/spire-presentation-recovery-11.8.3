package com.spire.presentation.packages;

public class sprmqe extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   public static sprmqe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprmqe) {
         return (sprmqe)object;
      } else {
         return object != null ? new sprmqe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprmqe(sprtzd sprtzd, spra spra) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2031_ = spra;
   }

   public static sprmqe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprtzd spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   public sprmqe(sprbne sprbne) {
      this.spr_u201D_ = sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2031_ = sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }
}
