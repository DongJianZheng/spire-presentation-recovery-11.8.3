package com.spire.presentation.packages;

public class sprvqe extends sprkra {
   private sprije spr_u201D_;
   private sprmra spr_u2031_;

   public static sprvqe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvqe) {
         return (sprvqe)object;
      } else {
         return object != null ? new sprvqe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprije spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   public static sprvqe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   /** @deprecated */
   public sprvqe(sprbne sprbne) {
      this.spr_u201D_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2031_ = (sprmra)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprmra spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

   public sprvqe(sprije sprije, byte[] abyte) {
      this.spr_u201D_ = sprije;
      this.spr_u2031_ = new sprmra(abyte);
   }
}
