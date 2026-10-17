package com.spire.presentation.packages;

public class sprade extends sprkra {
   private sprtzd spr_u201D_;
   private sprere spr_u2031_;

   public sprtzd spr_u2509__u21C6_/* $VF was: spr┉⇆ */() {
      return this.spr_u201D_;
   }

   public static sprade spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprade) {
         return (sprade)object;
      } else if (object instanceof sprbne) {
         return new sprade((sprbne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u001cj\u001cn\u0005oRn\u0010k\u0017b\u0006!\u001boRg\u0013b\u0006n\u0000xH!"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprade(sprtzd sprtzd, sprere sprere) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2031_ = sprere;
   }

   public spra[] spr_u2500__u21C7_/* $VF was: spr─⇇ */() {
      return this.spr_u2031_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprade(sprbne sprbne) {
      this.spr_u201D_ = (sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u2031_ = (sprere)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprere spr_u251B__u21C6_/* $VF was: spr┛⇆ */() {
      return this.spr_u2031_;
   }
}
