package com.spire.presentation.packages;

public class sprkse extends sprkra {
   private sprtzd spr_u201D_;
   private spra spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprkse(sprtzd sprtzd, spra spra) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2031_ = spra;
   }

   public static sprkse spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprkse) {
         return (sprkse)object;
      } else {
         return object != null ? new sprkse(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprtzd spr_u258E__u21C6_/* $VF was: spr▎⇆ */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   public sprkse(sprbne sprbne) {
      this.spr_u201D_ = (sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u2031_ = sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public spra spr_u2157__u21C6_/* $VF was: spr⅗⇆ */() {
      return this.spr_u2031_;
   }
}
