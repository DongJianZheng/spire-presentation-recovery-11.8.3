package com.spire.presentation.packages;

public class sprwjb extends sprkra {
   public spryge spr_u203C_ = null;
   public sprije spr_u201D_ = null;
   public sprmra spr_u2031_ = null;

   public sprwjb(spryge spryge, sprije sprije, sprmra sprmra) {
      this.spr_u203C_ = spryge;
      this.spr_u201D_ = sprije;
      this.spr_u2031_ = sprmra;
   }

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u201D_;
   }

   public spryge spr_u2153__u2031_/* $VF was: spr⅓‱ */() {
      return this.spr_u203C_;
   }

   public sprwjb(sprbne sprbne) {
      this.spr_u203C_ = spryge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u201D_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u2031_ = (sprmra)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2);
   }

   public sprmra spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprwjb() {
   }

   public static sprwjb spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprwjb) {
         return (sprwjb)object;
      } else {
         return object != null ? new sprwjb(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
