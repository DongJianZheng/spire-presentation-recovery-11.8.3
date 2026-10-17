package com.spire.presentation.packages;

public class sprxne extends sprkra {
   private sprxue spr_u2026_;
   private sprkne spr_u203C_;
   private sprije spr_u201D_;
   private sprooe spr_u2031_;

   public sprkne spr_u2541__u222B_/* $VF was: spr╁∫ */() {
      return this.spr_u203C_;
   }

   public sprxne(sprbne sprbne) {
      this.spr_u2031_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u203C_ = sprkne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u201D_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      this.spr_u2026_ = (sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(3);
   }

   public static sprxne spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprxne(sprkne sprkne, sprije sprije, sprxue sprxue) {
      this.spr_u2031_ = new sprooe(4L);
      this.spr_u203C_ = sprkne;
      this.spr_u201D_ = sprije;
      this.spr_u2026_ = sprxue;
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprije spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u201D_;
   }

   public static sprxne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxne) {
         return (sprxne)object;
      } else {
         return object != null ? new sprxne(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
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

   public sprxue spr_u3180__u21C6_/* $VF was: sprㆀ⇆ */() {
      return this.spr_u2026_;
   }
}
