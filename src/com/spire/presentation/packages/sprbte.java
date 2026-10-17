package com.spire.presentation.packages;

public class sprbte extends sprkra {
   private sprxue spr_u2026_;
   private sprrte spr_u203C_;
   private sprije spr_u201D_;
   private sprooe spr_u2031_;

   public sprxue spr_u3180__u21C6_/* $VF was: sprㆀ⇆ */() {
      return this.spr_u2026_;
   }

   public sprrte spr_u2553__u21C6_/* $VF was: spr╓⇆ */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   public sprbte(sprbne sprbne) {
      this.spr_u2031_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u203C_ = sprrte.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u201D_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      this.spr_u2026_ = (sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(3);
   }

   public sprije spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u201D_;
   }

   public static sprbte spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprbte) {
         return (sprbte)object;
      } else {
         return object != null ? new sprbte(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprbte(sprrte sprrte, sprije sprije, sprxue sprxue) {
      sprbte sprbte;
      if (sprrte.spr_u201C_/* $VF was: spr“ */() instanceof spryte) {
         sprbte = this;
         this.spr_u2031_ = new sprooe(2L);
      } else {
         sprbte = this;
         this.spr_u2031_ = new sprooe(0L);
      }

      sprbte.spr_u203C_ = sprrte;
      this.spr_u201D_ = sprije;
      this.spr_u2026_ = sprxue;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      return new sprpse(sprlre);
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }
}
