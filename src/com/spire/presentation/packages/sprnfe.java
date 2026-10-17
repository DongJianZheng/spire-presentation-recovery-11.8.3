package com.spire.presentation.packages;

public class sprnfe extends sprkra {
   public spruee spr_u203C_;
   public sprmra spr_u201D_;
   public sprije spr_u2031_;

   public static sprnfe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprnfe) {
         return (sprnfe)object;
      } else {
         return object != null ? new sprnfe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprmra spr_u2535__u21C7_/* $VF was: spr┵⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public spruee spr_u251C__u21C7_/* $VF was: spr├⇇ */() {
      return this.spr_u203C_;
   }

   public sprnfe(spruee spruee, sprije sprije, sprmra sprmra) {
      this.spr_u203C_ = spruee;
      this.spr_u2031_ = sprije;
      this.spr_u201D_ = sprmra;
   }

   /** @deprecated */
   public sprnfe(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() != 3) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dB;\u0003,F.V:M<F\u007fP6Y:\u0019\u007f"))
               .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }

      this.spr_u203C_ = spruee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2031_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u201D_ = sprmra.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
   }

   public sprije spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u2031_;
   }
}
